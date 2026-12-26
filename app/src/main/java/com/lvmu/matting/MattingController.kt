package com.lvmu.matting

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Matrix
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
 */
class MattingController(private val ctx: Context) {

    companion object {
        private const val TAG = "MattingDemo"
        private const val MODEL = "selfie_multiclass_256x256.tflite"
    }

    var onFrame: ((Bitmap, Float) -> Unit)? = null
    var onError: ((String) -> Unit)? = null

    @Volatile var running: Boolean = true
    @Volatile var mode: BgMode = BgMode.GREEN
    @Volatile var invert: Boolean = false

    private var engine: SegmentationEngine? = null
    private var provider: ProcessCameraProvider? = null
    private val exec: ExecutorService = Executors.newSingleThreadExecutor()
    @Volatile private var latest: Bitmap? = null
    @Volatile private var lastRaw: Bitmap? = null

    private var frames = 0
    private var fpsStart = System.currentTimeMillis()

    fun start(owner: LifecycleOwner) {
        try {
            if (engine == null) engine = SegmentationEngine(ctx, MODEL)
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

    /** 导出带 alpha 的 PNG（透明背景），返回文件绝对路径。用原始帧推理，避免导出换过背景的画面。 */
    fun savePng(): String? = try {
        val src = lastRaw ?: return null
        val eng = engine ?: return null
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

            // 旋转/镜像：前置摄像头需水平翻转，rotation 按传感器角度
            val rot = image.imageInfo.rotationDegrees
            val m = Matrix()
            if (rot != 0) m.postRotate(rot.toFloat())
            // 前置摄像头固定水平镜像（自拍视角符合直觉）
            m.postScale(-1f, 1f, bmp.width / 2f, bmp.height / 2f)
            val fixed = Bitmap.createBitmap(bmp, 0, 0, bmp.width, bmp.height, m, false)

            val eng = engine ?: return
            val mask = eng.segment(fixed)
            val out = Matting.composite(fixed, mask, mode, invert)
            latest = out
            lastRaw = fixed

            frames++
            val now = System.currentTimeMillis()
            if (now - fpsStart >= 1000) {
                val fps = frames * 1000f / (now - fpsStart)
                frames = 0
                fpsStart = now
                android.os.Handler(android.os.Looper.getMainLooper()).post {
                    onFrame?.invoke(out, fps)
                }
            }
        } catch (t: Throwable) {
            Log.w(TAG, "analyze skipped: ${t.message}")
        } finally {
            try { image.close() } catch (_: Throwable) {}
        }
    }
}
