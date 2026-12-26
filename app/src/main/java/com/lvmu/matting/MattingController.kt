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
import java.nio.ByteOrder
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

/**
 * 相机 + 推理 + 合成 的控制器（与 Compose 解耦，画面经 onPreview 每帧上抛）。
 *
 * 健壮性设计：任何一环失败都不黑屏——
 *  - 引擎初始化失败：照常绑定相机，分析线程仅做「原始帧直显」；
 *  - 单帧推理/合成失败：该帧直接显示原始画面。
 *
 * 方向处理：在帧内用 Matrix 完成「传感器旋转 + 前置镜像」（经过真机验证的方案）。
 * 显示分辨率限制到 [DISP_W]x[DISP_H]，导出 PNG 仍走全尺寸 [lastRaw]。
 */
class MattingController(private val ctx: Context) {

    companion object {
        private const val TAG = "MattingDemo"
        private const val MODEL = "selfie_multiclass_256x256.tflite"
        private const val DISP_W = 480
        private const val DISP_H = 360
    }

    /** 每帧回调（已切主线程）：最新合成画面，供预览直接刷新。 */
    var onPreview: ((Bitmap) -> Unit)? = null
    var onError: ((String) -> Unit)? = null

    @Volatile var mode: BgMode = BgMode.GREEN

    private var engine: SegmentationEngine? = null
    private var provider: ProcessCameraProvider? = null
    private val exec: ExecutorService = Executors.newSingleThreadExecutor()
    @Volatile private var latest: Bitmap? = null
    @Volatile private var lastRaw: Bitmap? = null
    private val mainHandler = Handler(Looper.getMainLooper())
    private var pxBufInt = IntArray(0)   // 采集通道重排用的复用缓冲
    private var rawBmp: Bitmap? = null    // 采集目标位图复用（按尺寸重建）
    private var rowBuf = ByteArray(0)     // 慢路径行缓冲复用
    private var lineBuf = IntArray(0)    // 慢路径行像素复用
    private val previewScratch = MattingScratch()  // 预览合成缓冲（分析线程）
    private val exportScratch = MattingScratch()   // 导出合成缓冲（主线程，与预览隔离）

    private var frames = 0
    private var fpsStart = System.currentTimeMillis()

    fun start(owner: LifecycleOwner) {
        // 引擎初始化失败不阻断相机启动（宁可无抠像，也不能黑屏）
        if (engine == null) {
            try {
                val eng = SegmentationEngine(ctx, MODEL)
                eng.onDegraded = { msg -> Log.w(TAG, msg); mainHandler.post { onError?.invoke(msg) } }
                engine = eng
                Log.i(TAG, "backend=${eng.backend}")
            } catch (t: Throwable) {
                engine = null
                Log.e(TAG, "engine init failed, 降级为原始帧预览", t)
                mainHandler.post { onError?.invoke("模型加载失败，正在以原始画面上屏") }
            }
        }
        ProcessCameraProvider.getInstance(ctx).addListener({
            try {
                val p = ProcessCameraProvider.getInstance(ctx).get()
                provider = p
                // 采集上限：推理只吃 256x256，这里只需覆盖显示分辨率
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
                mainHandler.post { onError?.invoke("相机启动失败: ${t.message}") }
            }
        }, ContextCompat.getMainExecutor(ctx))
    }

    fun stop() {
        try { provider?.unbindAll() } catch (_: Throwable) {}
    }

    fun snapshot(): Bitmap? = latest

    /** 导出带 alpha 的 PNG（透明背景），返回文件绝对路径。用原始全尺寸帧推理，避免导出换过背景的画面。 */
    fun savePng(): String? = try {
        val raw = lastRaw ?: return null
        val eng = engine ?: return null
        val mask = eng.segment(raw)
        val rgba = Matting.composite(raw, mask, BgMode.ALPHA, false, exportScratch)
        val dir = File(ctx.getExternalFilesDir(null), "out").apply { mkdirs() }
        val f = File(dir, "matting_${System.currentTimeMillis()}.png")
        FileOutputStream(f).use { rgba.compress(Bitmap.CompressFormat.PNG, 100, it) }
        f.absolutePath
    } catch (t: Throwable) {
        Log.e(TAG, "save png failed", t); null
    }

    private fun analyze(image: ImageProxy) {
        try {
            val w = image.width
            val h = image.height
            val plane = image.planes[0]
            // 采集目标位图按尺寸复用（后续 copyPixelsFromBuffer / setPixels 均整幅覆盖）
            val bmp = rawBmp?.takeIf { it.width == w && it.height == h }
                ?: Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888).also { rawBmp = it }
            val rowStride = plane.rowStride
            val pixStride = plane.pixelStride
            if (rowStride == w * pixStride && pixStride == 4) {
                // CameraX RGBA_8888 平面的字节序是 R,G,B,A；而 Bitmap ARGB_8888 原生内存的字节序是 B,G,R,A。
                // 直接 copyPixelsFromBuffer 会让整帧 R/B 互换：绿幕背景显示发黄、蓝幕显示发红，
                // 且喂给分割模型的 RGB 也是反的（色相反常导致 mask 错乱、人像失真）。
                // 这里按小端 int 逐像素读出并交换 R/B，统一成标准 0xAARRGGBB 再写入位图。
                if (pxBufInt.size < w * h) pxBufInt = IntArray(w * h)
                plane.buffer.duplicate().order(ByteOrder.LITTLE_ENDIAN).asIntBuffer()
                    .get(pxBufInt, 0, w * h)
                for (i in 0 until w * h) {
                    val p = pxBufInt[i]
                    pxBufInt[i] = (p and -0x1000000) or          // A 不动
                            ((p and 0x000000FF) shl 16) or        // R: 低8位 -> 16-23位
                            (p and 0x0000FF00) or                // G 不动
                            ((p and 0x00FF0000) shr 16)         // B: 16-23位 -> 低8位
                }
                bmp.setPixels(pxBufInt, 0, w, 0, 0, w, h)
            } else {
                val buf = plane.buffer
                if (rowBuf.size < rowStride) rowBuf = ByteArray(rowStride)
                if (lineBuf.size < w) lineBuf = IntArray(w)
                val row = rowBuf
                val line = lineBuf
                for (y in 0 until h) {
                    buf.position(y * rowStride)
                    buf.get(row, 0, minOf(rowStride, w * pixStride))
                    // 逐行拷进临时数组再交给 Bitmap（像素跨距异常时退化为近邻采样）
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

            // 旋转 + 前置镜像（一次性矩阵变换）
            val rot = image.imageInfo.rotationDegrees
            val m = Matrix()
            if (rot != 0) m.postRotate(rot.toFloat())
            m.postScale(-1f, 1f, bmp.width / 2f, bmp.height / 2f)
            val fixed = Bitmap.createBitmap(bmp, 0, 0, bmp.width, bmp.height, m, false)

            // 显示链路降采样到 480x360
            val disp = if (fixed.width == DISP_W && fixed.height == DISP_H) fixed
                       else Bitmap.createScaledBitmap(fixed, DISP_W, DISP_H, true)

            val eng = engine
            if (eng == null) {
                // 引擎不可用：原始帧直显，保证画面不黑
                lastRaw = fixed
                mainHandler.post { onPreview?.invoke(disp) }
                return
            }
            val mask = try {
                eng.segment(disp)
            } catch (t: Throwable) {
                Log.w(TAG, "segment failed, 该帧降级为原始画面: ${t.message}")
                null
            }
            if (mask == null) {
                latest = disp
                lastRaw = fixed
                mainHandler.post { onPreview?.invoke(disp) }
                return
            }
            val out = try {
                Matting.composite(disp, mask, mode, false, previewScratch)
            } catch (t: Throwable) {
                Log.w(TAG, "composite failed, 该帧降级为原始画面: ${t.message}")
                disp
            }
            latest = out
            lastRaw = fixed

            mainHandler.post { onPreview?.invoke(out) }

            frames++
            val now = System.currentTimeMillis()
            if (now - fpsStart >= 1000) {
                val fps = frames * 1000f / (now - fpsStart)
                frames = 0
                fpsStart = now
                Log.i(TAG, "fps=$fps backend=${eng.backend}")
            }
        } catch (t: Throwable) {
            Log.w(TAG, "analyze skipped: ${t.message}")
        } finally {
            try { image.close() } catch (_: Throwable) {}
        }
    }
}
