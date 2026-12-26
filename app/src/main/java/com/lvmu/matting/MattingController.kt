package com.lvmu.matting

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Matrix
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.util.Size
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.core.resolutionselector.ResolutionSelector
import androidx.camera.core.resolutionselector.ResolutionStrategy
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

/**
 * 相机 + 推理 + 合成 的控制器（与 Compose 解耦，状态通过回调上抛）。
 *
 * 帧管线刻意保持精简：分析线程只做「取像素 → 缩放推理 → 合成」，
 * 旋转/镜像不在此做位图变换（交给显示层 ImageView 的 rotation/scaleX），
 * 导出 PNG 时才补做方向变换。
 */
class MattingController(private val ctx: Context) {

    companion object {
        private const val TAG = "MattingDemo"
        private const val MODEL = "selfie_multiclass_256x256.tflite"
    }

    /** 每帧回调（已切主线程）：最新合成画面，供预览直接刷新。 */
    var onPreview: ((Bitmap) -> Unit)? = null
    /** 每秒回调一次：帧率 + 当前推理后端标签。 */
    var onFps: ((Float, String) -> Unit)? = null
    var onError: ((String) -> Unit)? = null
    /** 传感器方向变化时回调（度）。显示层据此设置 ImageView rotation。 */
    var onRotationChanged: ((Int) -> Unit)? = null

    @Volatile var running: Boolean = true
    @Volatile var mode: BgMode = BgMode.GREEN
    @Volatile var invert: Boolean = false
    @Volatile var displayRotation: Int = 0
        private set

    private var engine: SegmentationEngine? = null
    private var provider: ProcessCameraProvider? = null
    private val exec: ExecutorService = Executors.newSingleThreadExecutor()
    @Volatile private var latest: Bitmap? = null
    @Volatile private var lastRaw: Bitmap? = null
    private val mainHandler = Handler(Looper.getMainLooper())

    private var frames = 0
    private var fpsStart = System.currentTimeMillis()

    fun start(owner: LifecycleOwner) {
        try {
            if (engine == null) {
                val eng = SegmentationEngine(ctx, MODEL)
                eng.onDegraded = { msg -> mainHandler.post { onError?.invoke(msg) } }
                engine = eng
            }
        } catch (t: Throwable) {
            Log.e(TAG, "engine init failed", t)
            onError?.invoke("模型加载失败: ${t.message}")
            return
        }
        ProcessCameraProvider.getInstance(ctx).addListener({
            try {
                val p = ProcessCameraProvider.getInstance(ctx).get()
                provider = p
                // 限制分析分辨率：推理只吃 256x256，超大帧纯属浪费
                val rs = ResolutionSelector.Builder()
                    .setResolutionStrategy(
                        ResolutionStrategy(Size(640, 480), ResolutionStrategy.FALLBACK_RULE_CLOSEST_LOWER_THEN_HIGHER)
                    )
                    .build()
                val analysis = ImageAnalysis.Builder()
                    .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                    .setOutputImageFormat(ImageAnalysis.OUTPUT_IMAGE_FORMAT_RGBA_8888)
                    .setResolutionSelector(rs)
                    .build()
                analysis.setAnalyzer(exec) { img -> analyze(img) }
                p.unbindAll()
                p.bindToLifecycle(owner, CameraSelector.DEFAULT_FRONT_CAMERA, analysis)
            } catch (t: Throwable) {
                Log.e(TAG, "camera bind failed", t)
                onError?.invoke("相机启动失败: ${t.message}")
            }
        }, ContextCompat.getMainExecutor(ctx))
    }

    fun stop() {
        try { provider?.unbindAll() } catch (_: Throwable) {}
    }

    fun snapshot(): Bitmap? = latest

    /** 当前推理后端标签（GPU / NNAPI / CPU），用于界面展示。 */
    fun backendLabel(): String = (engine?.backend ?: "初始化…").uppercase()

    /**
     * 导出带 alpha 的 PNG（透明背景），返回文件绝对路径。
     * 用原始帧按当前显示方向（旋转+前置镜像）变换后再推理合成，保证方向正确。
     */
    fun savePng(): String? = try {
        val raw = lastRaw ?: return null
        val eng = engine ?: return null
        val rot = displayRotation
        val m = Matrix().apply {
            if (rot != 0) postRotate(rot.toFloat())
            postScale(-1f, 1f, raw.width / 2f, raw.height / 2f)
        }
        val src = if (m.isIdentity) raw
                   else Bitmap.createBitmap(raw, 0, 0, raw.width, raw.height, m, false)
        val mask = eng.segment(src)
        val rgba = Matting.composite(src, mask, BgMode.ALPHA, invert)
        val dir = File(ctx.getExternalFilesDir(null), "out").apply { mkdirs() }
        val f = File(dir, "matting_${System.currentTimeMillis()}.png")
        FileOutputStream(f).use { rgba.compress(Bitmap.CompressFormat.PNG, 100, it) }
        f.absolutePath
    } catch (t: Throwable) {
        Log.e(TAG, "save png failed", t); null
    }

    private fun analyze(image: ImageProxy) {
        try {
            if (!running || engine == null) return
            val w = image.width
            val h = image.height
            val plane = image.planes[0]
            val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
            val rowStride = plane.rowStride
            val pixStride = plane.pixelStride
            if (rowStride == w * pixStride && pixStride == 4) {
                bmp.copyPixelsFromBuffer(plane.buffer)
            } else {
                val buf = plane.buffer
                val row = ByteArray(rowStride)
                for (y in 0 until h) {
                    buf.position(y * rowStride)
                    buf.get(row, 0, minOf(rowStride, w * pixStride))
                    // 逐行拷进临时数组再交给 Bitmap（像素跨距异常时退化为近邻采样）
                    val line = IntArray(w)
                    for (x in 0 until w) {
                        val o = x * pixStride
                        val r = row[o].toInt() and 0xFF
                        val g = if (o + 1 < row.size) row[o + 1].toInt() and 0xFF else 0
                        val b = if (o + 2 < row.size) row[o + 2].toInt() and 0xFF else 0
                        line[x] = (0xFF shl 24) or (r shl 16) or (g shl 8) or b
                    }
                    bmp.setPixels(line, 0, w, 0, y, w, 1)
                }
            }

            val rot = image.imageInfo.rotationDegrees
            if (rot != displayRotation) {
                displayRotation = rot
                mainHandler.post { onRotationChanged?.invoke(rot) }
            }

            // 不做旋转/镜像位图变换：推理与合成都在传感器坐标系进行，
            // 预览方向由显示层（ImageView rotation + scaleX=-1）统一负责。
            val eng = engine ?: return
            val mask = eng.segment(bmp)
            val out = Matting.composite(bmp, mask, mode, invert)
            latest = out
            lastRaw = bmp

            // 预览每帧直推（不再被 fps 节流卡成 1Hz）
            mainHandler.post { onPreview?.invoke(out) }

            frames++
            val now = System.currentTimeMillis()
            if (now - fpsStart >= 1000) {
                val fps = frames * 1000f / (now - fpsStart)
                frames = 0
                fpsStart = now
                val label = backendLabel()
                mainHandler.post { onFps?.invoke(fps, label) }
            }
        } catch (t: Throwable) {
            Log.w(TAG, "analyze skipped: ${t.message}")
        } finally {
            try { image.close() } catch (_: Throwable) {}
        }
    }
}
