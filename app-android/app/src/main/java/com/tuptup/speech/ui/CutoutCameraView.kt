package com.tuptup.speech.ui

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ImageFormat
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.RectF
import android.hardware.Camera
import android.os.Handler
import android.os.HandlerThread
import android.view.View
import com.google.mediapipe.framework.image.BitmapImageBuilder
import com.google.mediapipe.tasks.core.BaseOptions
import com.google.mediapipe.tasks.vision.core.RunningMode
import com.google.mediapipe.tasks.vision.imagesegmenter.ImageSegmenter
import com.google.mediapipe.tasks.vision.imagesegmenter.ImageSegmenterOptions
import kotlin.math.abs
import kotlin.math.max

/**
 * 实时抠像相机预览：把相机帧处理成「带透明通道的人物层」，叠在背景（视频/图）之上。
 * - 实景：原画面，不抠像
 * - 绿幕 / 蓝幕：色度键（HSV 阈值），去除绿/蓝背景
 * - AI：ML Kit 人像分割，无需幕布
 * 渲染用普通 View.onDraw（下层为 VideoView 背景时，透明区域可透出）。
 */
class CutoutCameraView(ctx: Context) : View(ctx) {

    companion object {
        const val MODE_SCENE = "实景"
        const val MODE_GREEN = "绿幕"
        const val MODE_BLUE = "蓝幕"
        const val MODE_AI = "AI"

        /** 处理分辨率目标：接近此尺寸的预览帧，平衡清晰度与帧率 */
        private const val TARGET_W = 480
        private const val TARGET_H = 360

        /** MediaPipe 人像分割模型（assets 内，离线可用） */
        private const val MODEL_PATH = "mediapipe/selfie_multiclass_256x256.tflite"
    }

    @Volatile
    private var mode = MODE_AI

    private var camera: Camera? = null
    private var camW = 0
    private var camH = 0
    private var orient = 0            // 图像需顺时针旋转的角度
    private var front = true
    private var worker: HandlerThread? = null
    private var handler: Handler? = null
    private var segmenter: ImageSegmenter? = null
    private var ts = 0L          // VIDEO 模式要求时间戳单调递增

    private val paint = Paint(Paint.FILTER_BITMAP_FLAG or Paint.ANTI_ALIAS_FLAG)
    private var frame: Bitmap? = null          // 最近一帧（已旋转/抠像）

    fun setMode(m: String) { mode = m }

    fun start() {
        if (worker != null) return
        worker = HandlerThread("cutout-camera").apply { start() }
        handler = Handler(worker!!.looper)
        handler?.post { openCamera() }
    }

    fun stop() {
        runCatching {
            camera?.setPreviewCallbackWithBuffer(null)
            camera?.stopPreview()
            camera?.release()
        }
        camera = null
        worker?.quitSafely()
        worker = null
        handler = null
        runCatching { segmenter?.close() }
        segmenter = null
    }

    // ---------------- 相机 ----------------

    private fun openCamera() { openCamera(true) }

    /** 切换前后摄像头（开播界面「翻转」按钮调用） */
    fun switchCamera() {
        handler?.post {
            runCatching { camera?.setPreviewCallbackWithBuffer(null); camera?.stopPreview(); camera?.release() }
            camera = null
            openCamera(!front)
        }
    }

    private fun openCamera(preferFront: Boolean) {
        try {
            val want = if (preferFront) Camera.CameraInfo.CAMERA_FACING_FRONT else Camera.CameraInfo.CAMERA_FACING_BACK
            var id = -1
            for (i in 0 until Camera.getNumberOfCameras()) {
                val info = Camera.CameraInfo()
                Camera.getCameraInfo(i, info)
                if (info.facing == want) { id = i; break }
            }
            if (id < 0) id = 0

            val cam = Camera.open(id)
            val params = cam.parameters
            val size = pickSize(params.supportedPreviewSizes)
            camW = size.width
            camH = size.height
            params.previewFormat = ImageFormat.NV21
            params.setPreviewSize(camW, camH)
            runCatching { params.focusMode = Camera.Parameters.FOCUS_MODE_CONTINUOUS_VIDEO }
            cam.parameters = params

            val info = Camera.CameraInfo()
            Camera.getCameraInfo(id, info)
            front = info.facing == Camera.CameraInfo.CAMERA_FACING_FRONT
            val rot = (context.getSystemService(Context.WINDOW_SERVICE) as? android.view.WindowManager)
                ?.defaultDisplay?.rotation ?: 0
            val deg = rot * 90
            orient = if (front) (info.orientation + deg) % 360
            else (info.orientation - deg + 360) % 360
            cam.setDisplayOrientation(if (front) (360 - orient) % 360 else orient)

            cam.setPreviewCallbackWithBuffer { data, c -> if (data != null) onFrame(data, c) }
            val bytes = camW * camH * 3 / 2
            repeat(3) { cam.addCallbackBuffer(ByteArray(bytes)) }
            camera = cam
            cam.startPreview()
        } catch (e: Exception) {
            // 相机不可用时仅重绘（显示空）
            postInvalidate()
        }
    }

    private fun pickSize(sizes: List<Camera.Size>): Camera.Size {
        var best = sizes.firstOrNull() ?: throw IllegalStateException("camera has no preview size")
        var bestScore = Int.MAX_VALUE
        for (s in sizes) {
            if (s.width > 720 || s.height > 720) continue
            val score = abs(s.width * s.height - TARGET_W * TARGET_H)
            if (score < bestScore) { bestScore = score; best = s }
        }
        return best
    }

    // ---------------- 帧处理 ----------------

    private fun onFrame(data: ByteArray, cam: Camera) {
        val src = yuvToArgb(data, camW, camH)
        if (src == null) { runCatching { cam.addCallbackBuffer(data) }; return }
        val rotated = rotateMirror(src, orient, front)
        if (rotated !== src) src.recycle()

        val out = when (mode) {
            MODE_GREEN -> chromaKey(rotated, 120f, 42f)
            MODE_BLUE -> chromaKey(rotated, 215f, 42f)
            MODE_AI -> aiMask(rotated)
            else -> rotated
        }
        if (out !== rotated) rotated.recycle()

        frame = out
        postInvalidateOnAnimation()
        runCatching { cam.addCallbackBuffer(data) }
    }

    /** NV21 -> ARGB_8888 */
    private fun yuvToArgb(data: ByteArray, w: Int, h: Int): Bitmap? {
        val out = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val ySize = w * h
        val px = IntArray(w * h)
        var idx = 0
        for (y in 0 until h) {
            for (x in 0 until w) {
                val yy = data[y * w + x].toInt() and 0xFF
                val off = y shr 1
                val uv = ySize + off * w + (x and 1.inv())
                val u = data[uv].toInt() and 0xFF
                val v = data[uv + 1].toInt() and 0xFF
                var r = yy + 1.402f * (v - 128)
                var g = yy - 0.344136f * (u - 128) - 0.714136f * (v - 128)
                var b = yy + 1.772f * (u - 128)
                r = r.coerceIn(0f, 255f); g = g.coerceIn(0f, 255f); b = b.coerceIn(0f, 255f)
                px[idx++] = (0xFF shl 24) or (r.toInt() shl 16) or (g.toInt() shl 8) or b.toInt()
            }
        }
        out.setPixels(px, 0, w, 0, 0, w, h)
        return out
    }

    private fun rotateMirror(src: Bitmap, degrees: Int, mirror: Boolean): Bitmap {
        if (degrees == 0 && !mirror) return src
        val m = Matrix()
        m.postRotate(degrees.toFloat())
        if (mirror) m.postScale(-1f, 1f)
        val out = Bitmap.createBitmap(src, 0, 0, src.width, src.height, m, false)
        return out ?: src
    }

    /** 色度键：命中绿/蓝幕的像素变透明（alpha=0） */
    private fun chromaKey(src: Bitmap, targetHue: Float, tol: Float): Bitmap {
        val w = src.width
        val h = src.height
        val px = IntArray(w * h)
        src.getPixels(px, 0, w, 0, 0, w, h)
        val hsv = FloatArray(3)
        for (i in px.indices) {
            val p = px[i]
            val r = (p shr 16) and 0xFF
            val g = (p shr 8) and 0xFF
            val b = p and 0xFF
            Color.RGBToHSV(r, g, b, hsv)
            val hue = hsv[0]
            var dh = abs(hue - targetHue)
            if (dh > 180f) dh = 360f - dh
            if (dh <= tol && hsv[1] >= 0.25f && hsv[2] >= 0.15f) {
                px[i] = p and 0x00FFFFFF       // 去掉 alpha -> 透明
            }
        }
        val out = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        out.setPixels(px, 0, w, 0, 0, w, h)
        return out
    }

    /**
     * AI 人像分割（MediaPipe，端侧离线）：person 类别的概率写回像素 alpha。
     * 用 VIDEO 模式 + 单调递增时间戳同步推理，单线程串行保证顺序。
     * Mask/MPImage 均提供 width()/height()/floatBuffer()，这里用类型推断，避免强绑定具体类名。
     */
    private fun aiMask(src: Bitmap): Bitmap {
        return try {
            val seg = segmenter ?: run {
                val opts = ImageSegmenterOptions.builder()
                    .setBaseOptions(BaseOptions.builder().setModelAssetPath(MODEL_PATH).build())
                    .setRunningMode(RunningMode.VIDEO)
                    .setOutputConfidenceMasks(true)
                    .build()
                ImageSegmenter.createFromOptions(context, opts).also { segmenter = it }
            }
            ts += 33
            val img = BitmapImageBuilder(src).build()
            val res = seg.segmentForVideo(img, ts)
            val masks = res.confidenceMasks
            if (masks.isEmpty()) return src
            val idx = personIndex(seg)
            val mask = masks.getOrNull(idx) ?: masks[0]

            val w = src.width
            val h = src.height
            val mw = mask.width()
            val mh = mask.height()
            val fb = mask.floatBuffer()
            val probs = FloatArray(mw * mh)
            fb.get(probs)

            val px = IntArray(w * h)
            src.getPixels(px, 0, w, 0, 0, w, h)
            for (y in 0 until h) {
                val sy = y * mh / h
                for (x in 0 until w) {
                    val sx = x * mw / w
                    val a = (probs[sy * mw + sx].coerceIn(0f, 1f) * 255f).toInt()
                    px[y * w + x] = (a shl 24) or (px[y * w + x] and 0x00FFFFFF)
                }
            }
            val out = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
            out.setPixels(px, 0, w, 0, 0, w, h)
            out
        } catch (e: Exception) {
            src   // 分割不可用时退回原帧，避免黑屏
        }
    }

    /** confidenceMasks 顺序与 labels 一致；找不到 person 时退到索引 1（selfie 模型常见 person/hair 两类） */
    private fun personIndex(seg: ImageSegmenter): Int {
        return try {
            val i = seg.labels.indexOfFirst { it.equals("person", ignoreCase = true) }
            if (i >= 0) i else 1
        } catch (e: Exception) { 1 }
    }

    // ---------------- 渲染 ----------------

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val f = frame ?: return
        if (width == 0 || height == 0) return
        val scale = max(width / f.width.toFloat(), height / f.height.toFloat())
        val dw = f.width * scale
        val dh = f.height * scale
        val left = (width - dw) / 2f
        val top = (height - dh) / 2f
        canvas.drawBitmap(f, null, RectF(left, top, left + dw, top + dh), paint)
    }
}
