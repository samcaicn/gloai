package com.lvmu.livematting.camera

import android.content.Context
import android.graphics.Bitmap
import android.hardware.camera2.CaptureRequest
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.core.content.ContextCompat
import androidx.camera.core.Camera
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.core.SurfaceRequest
import androidx.camera.camera2.interop.Camera2Interop
import androidx.camera.camera2.interop.ExperimentalCamera2Interop
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.lifecycle.LifecycleOwner
import com.lvmu.livematting.BuildConfig
import com.lvmu.livematting.ai.SegmentationEngine
import com.lvmu.livematting.bg.BackgroundRestorer
import com.lvmu.livematting.gl.LiveMattingRenderer
import java.nio.ByteBuffer
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicBoolean

/**
 * CameraX 装配：预览直接喂给 GL 的 SurfaceTexture（零拷贝）；
 * ImageAnalysis(RGBA_8888) 每帧产出两路降采样数据：
 *  - 256x256 ARGB → 人像分割引擎（保留区识别）；
 *  - [BG_W]x[BG_H] ARGB → 时域背景重建器（去除区内容拼合）。
 *
 * AE/AWB 锁定保留自 version2：时域中值对光照漂移同样敏感，锁住后背景板更稳。
 */
class CameraController(
    private val context: Context,
    private val lifecycleOwner: LifecycleOwner,
    private val renderer: LiveMattingRenderer,
) {
    companion object {
        private const val TAG = "LiveMatting"
        private const val SEG = 256
    }

    private var provider: ProcessCameraProvider? = null
    private var camera: Camera? = null
    private var analysis: ImageAnalysis? = null
    private var engine: SegmentationEngine? = null
    @Volatile private var restorer = BackgroundRestorer(BuildConfig.BG_W, BuildConfig.BG_H)
    private val ioExecutor: ExecutorService = Executors.newSingleThreadExecutor()
    private val mainHandler = Handler(Looper.getMainLooper())

    /** AI 推理后端变化回调（mp-gpu / mp-npu / mp-cpu / init-failed）。 */
    var onBackendChanged: ((String) -> Unit)? = null

    /** 重建器状态回调（hole% / 已缓存帧 / 刷新耗时），供 UI 显示。 */
    var onRestorerStats: ((Float, Int, Long) -> Unit)? = null

    @Volatile var front: Boolean = false
    @Volatile var lensFacing: Int = CameraSelector.LENS_FACING_BACK

    private val inferring = AtomicBoolean(false)
    private var infSamples = 0
    private var infTotalMs = 0L
    private var statSamples = 0

    private val segPx = IntArray(SEG * SEG)
    private var segBmp: Bitmap? = null
    private var bgFrame = IntArray(BuildConfig.BG_W * BuildConfig.BG_H)
    private var bgMask = FloatArray(BuildConfig.BG_W * BuildConfig.BG_H)

    /** 已提供给相机的 SurfaceTexture（GL context 重建换纹理后需重新绑定）。 */
    @Volatile private var lastProvidedSt: android.graphics.SurfaceTexture? = null

    /** SurfaceTexture 未就绪时是否已挂了一次性监听（防重复注册）。 */
    @Volatile private var waitingForSt = false

    @Volatile private var shutDown = false

    fun start() {
        val future = ProcessCameraProvider.getInstance(context)
        future.addListener({
            try {
                provider = future.get()
                // 模型加载放后台线程，避免主线程卡顿；完成后挂 analysis
                ioExecutor.execute { ensureEngine() }
                bind()
            } catch (t: Throwable) {
                Log.e(TAG, "camera init failed: ${t.message}", t)
            }
        }, ContextCompat.getMainExecutor(context))
    }

    private fun ensureEngine() {
        if (shutDown) return
        try {
            val e = SegmentationEngine(context.applicationContext)
            e.onBackendChanged = { b ->
                Log.i(TAG, "AI 后端: $b")
                mainHandler.post { onBackendChanged?.invoke("AI $b") }
            }
            engine = e
            mainHandler.post {
                onBackendChanged?.invoke("AI ${e.backend}")
                rebindAnalysis()
            }
        } catch (t: Throwable) {
            Log.e(TAG, "SegmentationEngine 初始化失败: ${t.message}", t)
            mainHandler.post { onBackendChanged?.invoke("AI init-failed") }
        }
    }

    fun shutdown() {
        shutDown = true
        try { provider?.unbindAll() } catch (_: Throwable) {}
        try { engine?.close() } catch (_: Throwable) {}
        engine = null
        analysis = null
        camera = null
        lastProvidedSt = null
        ioExecutor.shutdown()
    }

    fun switchLens(): Boolean {
        lensFacing = if (lensFacing == CameraSelector.LENS_FACING_BACK) {
            CameraSelector.LENS_FACING_FRONT
        } else {
            CameraSelector.LENS_FACING_BACK
        }
        front = lensFacing == CameraSelector.LENS_FACING_FRONT
        restorer.reset()          // 镜头切换后画面内容无连续性，丢弃旧窗口
        bind()
        return front
    }

    /** UI 调整背景重建窗口档位：重建器实例化参数变化，直接换新。 */
    fun setWindow(size: Int) {
        if (size <= 0) return
        restorer = BackgroundRestorer(BuildConfig.BG_W, BuildConfig.BG_H, size)
        Log.i(TAG, "背景重建窗口 -> $size 帧")
    }

    @androidx.annotation.OptIn(markerClass = [ExperimentalCamera2Interop::class])
    private fun bind() {
        val p = provider ?: return

        val stNow = renderer.surfaceTexture
        if (stNow == null) {
            // GL 尚未建好相机纹理：挂一次性监听，就绪后自动重绑（防重复注册）
            if (!waitingForSt) {
                waitingForSt = true
                renderer.onSurfaceTextureReadyOnce { readySt ->
                    waitingForSt = false
                    mainHandler.post {
                        if (renderer.surfaceTexture === readySt && provider != null) bind()
                    }
                }
            }
            Log.w(TAG, "SurfaceTexture 尚未就绪，等待 GL 初始化")
            return
        }
        waitingForSt = false
        lastProvidedSt = stNow

        p.unbindAll()

        val preview = Preview.Builder().also { builder ->
            // 锁定自动曝光/白平衡：时域中值背景板对亮度与色温漂移极敏感，
            // 锁定后各帧统计基准一致，背景板不随灯光摆动。
            Camera2Interop.Extender(builder).apply {
                setCaptureRequestOption(CaptureRequest.CONTROL_AE_LOCK, true)
                setCaptureRequestOption(CaptureRequest.CONTROL_AWB_LOCK, true)
            }
        }.build().also { pv ->
            pv.setSurfaceProvider { request ->
                val st = renderer.surfaceTexture
                if (st == null) {
                    Log.w(TAG, "provideSurface: SurfaceTexture 暂不可用")
                } else {
                    provideSurface(request, st)
                }
            }
        }

        val selector = CameraSelector.Builder().requireLensFacing(lensFacing).build()
        camera = p.bindToLifecycle(lifecycleOwner, selector, preview)

        val res = preview.resolutionInfo?.resolution
        val cam = camera
        if (res != null && cam != null) {
            val displayRot = displayRotation()
            val relRotation = (cam.cameraInfo.sensorRotationDegrees - displayRot + 360) % 360
            renderer.setSourceInfo(res.width, res.height, relRotation, front)
        }

        attachAnalysis(p, selector)
        Log.i(TAG, "bound lens=$lensFacing resolution=${res?.width}x${res?.height}")
    }

    @Suppress("DEPRECATION")
    private fun displayRotation(): Int {
        return try {
            val wm = context.getSystemService(Context.WINDOW_SERVICE) as? android.view.WindowManager
            wm?.defaultDisplay?.rotation ?: 0
        } catch (_: Throwable) {
            0
        }
    }

    /** 生命周期回到前台后兜底检查：GL 重建换过纹理就重新绑定相机。 */
    fun retryBind() {
        if (shutDown || provider == null) return
        val current = renderer.surfaceTexture
        if (current != null && current !== lastProvidedSt) {
            Log.i(TAG, "检测到 SurfaceTexture 已更换，重新绑定相机")
            bind()
        }
    }

    private fun provideSurface(request: SurfaceRequest, st: android.graphics.SurfaceTexture) {
        val size = request.resolution
        // 缓冲尺寸必须在提供 Surface 之前设定，否则首帧尺寸错乱
        st.setDefaultBufferSize(size.width, size.height)
        val surface = android.view.Surface(st)
        request.provideSurface(surface, ContextCompat.getMainExecutor(context)) { result ->
            surface.release()
            Log.d(TAG, "preview surface released: $result")
        }
        lastProvidedSt = st
    }

    private fun attachAnalysis(p: ProcessCameraProvider, selector: CameraSelector) {
        if (engine == null) return
        val an = ImageAnalysis.Builder()
            .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
            .setOutputImageFormat(ImageAnalysis.OUTPUT_IMAGE_FORMAT_RGBA_8888)
            .build()
        an.setAnalyzer(ioExecutor) { image -> onFrame(image) }
        analysis = an
        p.bindToLifecycle(lifecycleOwner, selector, an)
        Log.i(TAG, "analysis attached")
    }

    private fun rebindAnalysis() {
        val p = provider ?: return
        try {
            analysis?.let { p.unbind(it) }
            analysis = null
            val selector = CameraSelector.Builder().requireLensFacing(lensFacing).build()
            attachAnalysis(p, selector)
        } catch (t: Throwable) {
            Log.w(TAG, "rebind analysis failed: ${t.message}")
        }
    }

    private fun onFrame(image: ImageProxy) {
        val e = engine
        if (e == null) { image.close(); return }
        if (!inferring.compareAndSet(false, true)) { image.close(); return }   // 上一帧还没算完就丢弃
        try {
            sampleRgbaSeg(image)
            val bmp = segBmp ?: Bitmap.createBitmap(SEG, SEG, Bitmap.Config.ARGB_8888).also { segBmp = it }
            bmp.setPixels(segPx, 0, SEG, 0, 0, SEG, SEG)
            val t0 = android.os.SystemClock.elapsedRealtime()
            val mask256 = e.segment(bmp)
            val segMs = android.os.SystemClock.elapsedRealtime() - t0

            // 背景重建网格与分割同帧输入，但尺寸独立（240x180 统计更省）
            sampleBg(image)
            val t1 = android.os.SystemClock.elapsedRealtime()
            val maskBg = downsampleMask(mask256, SEG, SEG, BuildConfig.BG_W, BuildConfig.BG_H)
            restorer.push(bgFrame, maskBg)
            val pushMs = android.os.SystemClock.elapsedRealtime() - t1

            infSamples++
            infTotalMs += segMs
            if (infSamples >= 30) {
                Log.i(TAG, "分割均耗 ${infTotalMs / infSamples}ms；本帧采样+重建 $pushMs ms（backend=${e.backend}）")
                infSamples = 0
                infTotalMs = 0L
            }

            renderer.submitMask(mask256)

            if (restorer.consumeDirty()) {
                // 拷贝快照交给 GL：重建器原地覆写背景板，避免跨线程读写竞态
                renderer.submitBackground(
                    restorer.background.copyOf(),
                    restorer.blurred.copyOf(),
                    BuildConfig.BG_W, BuildConfig.BG_H,
                )
            }

            statSamples++
            if (statSamples >= 30) {
                statSamples = 0
                mainHandler.post {
                    onRestorerStats?.invoke(
                        restorer.holeRatio,
                        restorer.bufferedFrames,
                        restorer.lastRefreshMs,
                    )
                }
            }
        } catch (t: Throwable) {
            Log.w(TAG, "inference frame failed: ${t.message}")
        } finally {
            image.close()
            inferring.set(false)
        }
    }

    /** RGBA_8888 → 256x256 ARGB 采样（双线性），喂分割引擎。 */
    private fun sampleRgbaSeg(image: ImageProxy) {
        val plane = image.planes[0]
        val buf: ByteBuffer = plane.buffer
        val w = image.width
        val h = image.height
        val rowStride = plane.rowStride
        val pixStride = plane.pixelStride
        for (y in 0 until SEG) {
            val fy = (y + 0.5f) * h / SEG - 0.5f
            val y0 = fy.toInt().coerceIn(0, h - 1)
            val y1 = (y0 + 1).coerceAtMost(h - 1)
            val ty = fy - y0
            for (x in 0 until SEG) {
                val fx = (x + 0.5f) * w / SEG - 0.5f
                val x0 = fx.toInt().coerceIn(0, w - 1)
                val x1 = (x0 + 1).coerceAtMost(w - 1)
                val tx = fx - x0
                val p00 = px(buf, rowStride, pixStride, y0, x0)
                val p01 = px(buf, rowStride, pixStride, y0, x1)
                val p10 = px(buf, rowStride, pixStride, y1, x0)
                val p11 = px(buf, rowStride, pixStride, y1, x1)
                val rr = lerpCh(p00, p01, p10, p11, tx, ty, 16)
                val gg = lerpCh(p00, p01, p10, p11, tx, ty, 8)
                val bb = lerpCh(p00, p01, p10, p11, tx, ty, 0)
                segPx[y * SEG + x] = (0xFF shl 24) or (rr shl 16) or (gg shl 8) or bb
            }
        }
    }

    /** RGBA_8888 → BG_W x BG_H ARGB 采样（双线性），喂背景重建器。 */
    private fun sampleBg(image: ImageProxy) {
        val plane = image.planes[0]
        val buf: ByteBuffer = plane.buffer
        val w = image.width
        val h = image.height
        val rowStride = plane.rowStride
        val pixStride = plane.pixelStride
        val dw = BuildConfig.BG_W
        val dh = BuildConfig.BG_H
        val out = bgFrame
        for (y in 0 until dh) {
            val fy = (y + 0.5f) * h / dh - 0.5f
            val y0 = fy.toInt().coerceIn(0, h - 1)
            val y1 = (y0 + 1).coerceAtMost(h - 1)
            val ty = fy - y0
            for (x in 0 until dw) {
                val fx = (x + 0.5f) * w / dw - 0.5f
                val x0 = fx.toInt().coerceIn(0, w - 1)
                val x1 = (x0 + 1).coerceAtMost(w - 1)
                val tx = fx - x0
                val p00 = px(buf, rowStride, pixStride, y0, x0)
                val p01 = px(buf, rowStride, pixStride, y0, x1)
                val p10 = px(buf, rowStride, pixStride, y1, x0)
                val p11 = px(buf, rowStride, pixStride, y1, x1)
                val rr = lerpCh(p00, p01, p10, p11, tx, ty, 16)
                val gg = lerpCh(p00, p01, p10, p11, tx, ty, 8)
                val bb = lerpCh(p00, p01, p10, p11, tx, ty, 0)
                out[y * dw + x] = (0xFF shl 24) or (rr shl 16) or (gg shl 8) or bb
            }
        }
    }

    /** 双线性单通道：tx/ty ∈ [0,1]，shift 为通道位移。 */
    private fun lerpCh(p00: Int, p01: Int, p10: Int, p11: Int, tx: Float, ty: Float, shift: Int): Int {
        val t0 = ch(p00, shift) + ((ch(p01, shift) - ch(p00, shift)) * tx).toInt()
        val t1 = ch(p10, shift) + ((ch(p11, shift) - ch(p10, shift)) * tx).toInt()
        return t0 + ((t1 - t0) * ty).toInt()
    }

    /** 256x256 前景概率双线性下采样到背景重建网格（阈值判定在重建器内进行，插值更稳）。 */
    private fun downsampleMask(mask: FloatArray, sw: Int, sh: Int, dw: Int, dh: Int): FloatArray {
        val out = bgMask
        for (y in 0 until dh) {
            val fy = (y + 0.5f) * sh / dh - 0.5f
            val y0 = fy.toInt().coerceIn(0, sh - 1)
            val y1 = (y0 + 1).coerceAtMost(sh - 1)
            val ty = fy - y0
            for (x in 0 until dw) {
                val fx = (x + 0.5f) * sw / dw - 0.5f
                val x0 = fx.toInt().coerceIn(0, sw - 1)
                val x1 = (x0 + 1).coerceAtMost(sw - 1)
                val tx = fx - x0
                val m00 = mask[y0 * sw + x0]; val m01 = mask[y0 * sw + x1]
                val m10 = mask[y1 * sw + x0]; val m11 = mask[y1 * sw + x1]
                out[y * dw + x] = (m00 * (1 - tx) + m01 * tx) * (1 - ty) +
                        (m10 * (1 - tx) + m11 * tx) * ty
            }
        }
        return out
    }

    private fun px(buf: ByteBuffer, rowStride: Int, pixStride: Int, y: Int, x: Int): Int {
        val off = y * rowStride + x * pixStride
        return buf.getInt(off)
    }

    private fun ch(v: Int, shift: Int): Int = (v shr shift) and 0xFF
}
