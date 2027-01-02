package com.lvmu.livematting.gl

import android.content.Context
import android.graphics.Bitmap
import android.graphics.SurfaceTexture
import android.opengl.GLES11Ext
import android.opengl.GLES20
import android.opengl.GLSurfaceView
import android.util.Log
import com.lvmu.livematting.CompositeMode
import com.lvmu.livematting.MattingParams
import java.nio.ByteBuffer
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10

/**
 * GPU 合成渲染器：相机 OES 纹理 + 人像 mask + 时域重建背景板，全部在片元着色器里完成。
 *
 * 合成语义（对照 videocut 的反向操作）：
 *  - alpha = 人像概率（人 = 保留区，原样输出当前帧）；
 *  - 背景 = 时域重建的干净背景板（非人区域的「真实内容拼合」，而非生成模型臆造）；
 *  - uMode 决定背景被去除后露出什么：棋盘格(校验 alpha) / 纯色 / 模糊背景。
 *
 * 画面方向策略与 version2 相同：SurfaceTexture 的 transform matrix 已包含传感器旋转，
 * 直接采样即正向；宽高比用 glViewport 信箱式适配。
 */
class LiveMattingRenderer(private val context: Context) : GLSurfaceView.Renderer {

    companion object {
        private const val TAG = "LiveMatting"
        private const val MASK_SIZE = 256

        /** 顶点：全屏四边形 + 纹理坐标（矩阵含旋转/镜像）。 */
        private const val VS = """
            attribute vec2 aPos;
            varying vec2 vUV;
            uniform mat4 uTexMatrix;
            uniform float uMirrorX;
            void main() {
                gl_Position = vec4(aPos, 0.0, 1.0);
                vec2 t = (uTexMatrix * vec4(aPos * 0.5 + 0.5, 0.0, 1.0)).xy;
                if (uMirrorX > 0.5) t.x = 1.0 - t.x;
                vUV = t;
            }
        """

        /**
         * 片元：uMode 0=原景直通 1=透明棋盘 2=纯色 3=虚化背景。
         * alpha 来自人像 mask（经 uFeather 调整过渡带），背景来自时域重建背景板或其模糊版。
         */
        private const val FS = """
            #extension GL_OES_EGL_image_external : require
            precision highp float;
            varying vec2 vUV;
            uniform samplerExternalOES uCam;
            uniform sampler2D uMask;
            uniform sampler2D uBg;
            uniform sampler2D uBlur;
            uniform int uMode;
            uniform vec3 uBgColor;
            uniform float uFeather;

            void main() {
                vec3 fg = texture2D(uCam, vUV).rgb;
                if (uMode == 0) { gl_FragColor = vec4(fg, 1.0); return; }

                float a = texture2D(uMask, vUV).r;
                // 以 0.5 为判决面的过渡带展宽（uFeather 越大边缘越柔）
                a = clamp((a - 0.5) / max(uFeather, 1.0e-3) + 0.5, 0.0, 1.0);

                vec3 bg;
                if (uMode == 1) {
                    // 棋盘格：软件行业表示 alpha 的标准视图（物理像素，高密度屏上偏小可接受）
                    vec2 g = floor(gl_FragCoord.xy / 16.0);
                    float c = mod(g.x + g.y, 2.0);
                    bg = mix(vec3(0.78), vec3(0.50), c);
                } else if (uMode == 2) {
                    bg = uBgColor;
                } else {
                    bg = texture2D(uBlur, vUV).rgb;
                }
                gl_FragColor = vec4(mix(bg, fg, a), 1.0);
            }
        """

        /** 背景板负载（分析线程产出 → GL 线程消费，避免跨线程持有可变数组）。 */
        data class BgPayload(val bg: IntArray, val blur: IntArray, val w: Int, val h: Int)
    }

    // ---- GL 对象 ----
    private var prog = 0
    private var vbo = 0
    private var oesTex = 0
    private var maskTex = 0
    private var bgTex = 0
    private var blurTex = 0

    /** mask 上传缓冲（复用，避免每帧分配 64KB）。 */
    private val maskBytes = ByteArray(MASK_SIZE * MASK_SIZE)

    /** SurfaceTexture 就绪监听：GL context 每次重建都会换新的 SurfaceTexture。 */
    private val surfaceTextureReadyListeners =
        java.util.concurrent.CopyOnWriteArrayList<(SurfaceTexture) -> Unit>()

    private var aPos = 0
    private var uTexMatrix = 0
    private var uMirrorX = 0
    private var uCam = 0
    private var uMask = 0
    private var uBg = 0
    private var uBlur = 0
    private var uMode = 0
    private var uBgColor = 0
    private var uFeather = 0

    // ---- 外部状态（volatile，GL 线程消费）----
    @Volatile var params: MattingParams = MattingParams()
    @Volatile var mirrorFront: Boolean = true
    @Volatile private var pendingMask: FloatArray? = null
    @Volatile private var pendingBg: BgPayload? = null
    @Volatile private var pendingCapture: ((Bitmap) -> Unit)? = null

    @Volatile private var sourceW = 0
    @Volatile private var sourceH = 0
    @Volatile private var rotationDeg = 0
    @Volatile private var usingFront = false

    private val texMatrix = FloatArray(16)
    private var _surfaceTexture: SurfaceTexture? = null

    /** 供 CameraX 绑定预览的相机纹理。 */
    val surfaceTexture: SurfaceTexture? get() = _surfaceTexture

    /** SurfaceTexture 就绪监听（GL context 重建后需重新绑定相机）。 */
    fun addOnSurfaceTextureReady(listener: (SurfaceTexture) -> Unit) {
        surfaceTextureReadyListeners.add(listener)
    }

    /** 一次性监听：触发后自动移除，避免重复注册导致重复重绑。 */
    fun onSurfaceTextureReadyOnce(listener: (SurfaceTexture) -> Unit) {
        lateinit var wrapper: (SurfaceTexture) -> Unit
        wrapper = { st ->
            surfaceTextureReadyListeners.remove(wrapper)
            listener(st)
        }
        surfaceTextureReadyListeners.add(wrapper)
    }

    /** 由宿主 GLSurfaceView 注入，用于新帧到达时触发重绘。 */
    var requestRenderCallback: (() -> Unit)? = null

    private var viewW = 1
    private var viewH = 1

    /** 最近一次信箱视口（截图 readback 用，避免截到黑边）。 */
    private var vpX = 0
    private var vpY = 0
    private var vpW = 1
    private var vpH = 1

    /** 帧率回调（每满 1 秒触发一次），供 UI 显示。 */
    @Volatile var onFps: ((Int) -> Unit)? = null
    private var fpsFrames = 0
    private var fpsWindowStart = 0L

    // ---------------- GLSurfaceView.Renderer ----------------

    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        // GL context 会因切后台/多窗口而重建：先清掉上一轮的 GL 对象，旧相机纹理句柄作废
        releaseGlObjects()
        _surfaceTexture?.let {
            Log.w(TAG, "GL context 重建：旧 SurfaceTexture 作废，等待重新绑定相机")
            it.release()
            _surfaceTexture = null
        }
        prog = GlKit.makeProgram(VS, FS)
        vbo = GlKit.createQuad()
        oesTex = GlKit.createOesTexture()
        maskTex = GlKit.createLuminanceTexture(MASK_SIZE, MASK_SIZE)

        aPos = GLES20.glGetAttribLocation(prog, "aPos")
        uTexMatrix = GLES20.glGetUniformLocation(prog, "uTexMatrix")
        uMirrorX = GLES20.glGetUniformLocation(prog, "uMirrorX")
        uCam = GLES20.glGetUniformLocation(prog, "uCam")
        uMask = GLES20.glGetUniformLocation(prog, "uMask")
        uBg = GLES20.glGetUniformLocation(prog, "uBg")
        uBlur = GLES20.glGetUniformLocation(prog, "uBlur")
        uMode = GLES20.glGetUniformLocation(prog, "uMode")
        uBgColor = GLES20.glGetUniformLocation(prog, "uBgColor")
        uFeather = GLES20.glGetUniformLocation(prog, "uFeather")

        val st = SurfaceTexture(oesTex)
        st.setOnFrameAvailableListener { requestRenderCallback?.invoke() }
        _surfaceTexture = st
        Log.i(TAG, "renderer ready: prog=$prog oesTex=$oesTex")
        surfaceTextureReadyListeners.forEach { it(st) }
    }

    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) {
        viewW = width.coerceAtLeast(1)
        viewH = height.coerceAtLeast(1)
        GLES20.glClearColor(0f, 0f, 0f, 1f)
    }

    override fun onDrawFrame(gl: GL10?) {
        val st = _surfaceTexture ?: return
        st.updateTexImage()
        st.getTransformMatrix(texMatrix)

        // mask 上传（仅在有新结果时）
        pendingMask?.let { mask ->
            uploadMask(mask)
            pendingMask = null
        }
        // 背景板 / 模糊板上传（仅在重建器刷新后）
        pendingBg?.let { payload ->
            ensureBgTextures(payload.w, payload.h)
            uploadArgb(payload.bg, bgTex, payload.w, payload.h)
            uploadArgb(payload.blur, blurTex, payload.w, payload.h)
            pendingBg = null
            Log.i(TAG, "背景板已上传 ${payload.w}x${payload.h}")
        }

        val p = params
        val modeInt = when (p.mode) {
            CompositeMode.ORIGINAL -> 0
            CompositeMode.TRANSPARENT -> 1
            CompositeMode.SOLID -> 2
            CompositeMode.BLUR -> 3
        }

        GLES20.glUseProgram(prog)
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0)
        GLES20.glBindTexture(GLES11Ext.GL_TEXTURE_EXTERNAL_OES, oesTex)
        GLES20.glUniform1i(uCam, 0)
        GLES20.glActiveTexture(GLES20.GL_TEXTURE1)
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, maskTex)
        GLES20.glUniform1i(uMask, 1)
        GLES20.glActiveTexture(GLES20.GL_TEXTURE2)
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, bgTex)
        GLES20.glUniform1i(uBg, 2)
        GLES20.glActiveTexture(GLES20.GL_TEXTURE3)
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, blurTex)
        GLES20.glUniform1i(uBlur, 3)

        GLES20.glUniformMatrix4fv(uTexMatrix, 1, false, texMatrix, 0)
        // 前置摄像头按自拍惯例水平镜像（后摄不镜像）
        GLES20.glUniform1f(uMirrorX, if (usingFront && mirrorFront) 1f else 0f)
        GLES20.glUniform1i(uMode, modeInt)
        val bg = p.bgRgb
        GLES20.glUniform3f(uBgColor, bg[0], bg[1], bg[2])
        GLES20.glUniform1f(uFeather, p.feather)

        // 信箱式视口：保证画面比例不拉伸
        applyViewport()

        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, vbo)
        GLES20.glEnableVertexAttribArray(aPos)
        GLES20.glVertexAttribPointer(aPos, 2, GLES20.GL_FLOAT, false, 0, 0)
        GLES20.glDrawArrays(GLES20.GL_TRIANGLE_STRIP, 0, 4)
        GLES20.glDisableVertexAttribArray(aPos)
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0)
        GlKit.checkGl("draw")

        pendingCapture?.let { cb -> runCapture(cb); pendingCapture = null }

        val now = android.os.SystemClock.elapsedRealtime()
        fpsFrames++
        if (fpsWindowStart == 0L) {
            fpsWindowStart = now
        } else if (now - fpsWindowStart >= 1000L) {
            onFps?.invoke((fpsFrames * 1000f / (now - fpsWindowStart)).toInt())
            fpsFrames = 0
            fpsWindowStart = now
        }
    }

    /** 依据源分辨率与旋转角计算信箱视口，保证比例不失真。 */
    private fun applyViewport() {
        if (sourceW <= 0 || sourceH <= 0) {
            vpX = 0; vpY = 0; vpW = viewW; vpH = viewH
            GLES20.glViewport(vpX, vpY, vpW, vpH)
            return
        }
        val rotated = (rotationDeg % 180) != 0
        val contentAspect = if (rotated) sourceH.toFloat() / sourceW else sourceW.toFloat() / sourceH
        val viewAspect = viewW.toFloat() / viewH
        var w = viewW
        var h = viewH
        if (viewAspect > contentAspect) w = (viewH * contentAspect).toInt().coerceAtLeast(1)
        else h = (viewW / contentAspect).toInt().coerceAtLeast(1)
        val x = (viewW - w) / 2
        val y = (viewH - h) / 2
        vpX = x; vpY = y; vpW = w; vpH = h
        GLES20.glViewport(x, y, w, h)
    }

    private fun uploadMask(mask: FloatArray) {
        val n = mask.size.coerceAtMost(MASK_SIZE * MASK_SIZE)
        val bytes = maskBytes
        for (i in 0 until n) {
            bytes[i] = (mask[i].coerceIn(0f, 1f) * 255f).toInt().toByte()
        }
        if (n < bytes.size) java.util.Arrays.fill(bytes, n, bytes.size, 0.toByte())
        GLES20.glActiveTexture(GLES20.GL_TEXTURE1)
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, maskTex)
        GLES20.glTexSubImage2D(
            GLES20.GL_TEXTURE_2D, 0, 0, 0, MASK_SIZE, MASK_SIZE,
            GLES20.GL_LUMINANCE, GLES20.GL_UNSIGNED_BYTE, ByteBuffer.wrap(bytes),
        )
    }

    /** 首次拿到背景板尺寸时创建两张 RGBA 纹理（尺寸随重建器配置，切换窗口档位时会重建）。 */
    private fun ensureBgTextures(w: Int, h: Int) {
        if (bgTex != 0 && bgTexW == w && bgTexH == h) return
        if (bgTex != 0) GLES20.glDeleteTextures(1, intArrayOf(bgTex), 0)
        if (blurTex != 0) GLES20.glDeleteTextures(1, intArrayOf(blurTex), 0)
        bgTex = GlKit.createRgbaTexture(w, h)
        blurTex = GlKit.createRgbaTexture(w, h)
        bgTexW = w; bgTexH = h
    }

    private var bgTexW = -1
    private var bgTexH = -1

    /** ARGB packed IntArray → RGBA 字节 → texSubImage2D。 */
    private fun uploadArgb(src: IntArray, tex: Int, w: Int, h: Int) {
        val n = w * h
        val out = ByteArray(n * 4)
        var o = 0
        for (i in 0 until n) {
            val v = src[i]
            out[o++] = ((v shr 16) and 0xFF).toByte()
            out[o++] = ((v shr 8) and 0xFF).toByte()
            out[o++] = (v and 0xFF).toByte()
            out[o++] = ((v ushr 24) and 0xFF).toByte()
        }
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex)
        GLES20.glTexSubImage2D(
            GLES20.GL_TEXTURE_2D, 0, 0, 0, w, h,
            GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, ByteBuffer.wrap(out),
        )
    }

    // ---------------- 对外 API ----------------

    fun setSourceInfo(width: Int, height: Int, rotationDeg: Int, front: Boolean) {
        sourceW = width; sourceH = height; this.rotationDeg = rotationDeg; this.usingFront = front
    }

    fun submitMask(mask: FloatArray) { pendingMask = mask }

    fun submitBackground(bg: IntArray, blur: IntArray, w: Int, h: Int) {
        pendingBg = BgPayload(bg, blur, w, h)
    }

    /**
     * 在下一帧绘制完成后截取信箱视口区域（不含黑边），回调主线程。
     * 必须在有渲染发生时被调用才有内容（RENDERMODE_WHEN_DIRTY 下相机帧驱动重绘）。
     */
    fun capture(callback: (Bitmap) -> Unit) {
        pendingCapture = callback
        requestRenderCallback?.invoke()
    }

    /** GL 线程内执行：readback → 垂直翻转 → Bitmap。 */
    private fun captureToBitmap(): Bitmap {
        val w = vpW
        val h = vpH
        val buf = ByteBuffer.allocateDirect(w * h * 4)
        GLES20.glReadPixels(vpX, vpY, w, h, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, buf)
        GlKit.checkGl("readPixels")
        buf.rewind()
        val px = IntArray(w * h)
        var o = 0
        // 逐行读取并垂直翻转（GL 原点在左下）
        val row = ByteArray(w * 4)
        for (y in 0 until h) {
            buf.position((h - 1 - y) * w * 4)
            buf.get(row)
            for (x in 0 until w) {
                val r = row[o].toInt() and 0xFF
                val g = row[o + 1].toInt() and 0xFF
                val b = row[o + 2].toInt() and 0xFF
                val a = row[o + 3].toInt() and 0xFF
                px[y * w + x] = (a shl 24) or (r shl 16) or (g shl 8) or b
                o += 4
            }
            o = 0
        }
        return Bitmap.createBitmap(px, w, h, Bitmap.Config.ARGB_8888)
    }

    /** GL 线程内执行：readback → 主线程回调。 */
    private fun runCapture(callback: (Bitmap) -> Unit) {
        try {
            val bmp = captureToBitmap()
            android.os.Handler(android.os.Looper.getMainLooper()).post { callback(bmp) }
        } catch (t: Throwable) {
            Log.e(TAG, "capture failed: ${t.message}", t)
        }
    }

    /** Activity 销毁 / 视图分离时彻底释放（相机应已先解绑）。 */
    fun release() {
        _surfaceTexture?.release()
        _surfaceTexture = null
        releaseGlObjects()
    }

    /** 释放本 context 持有的 GL 对象（onSurfaceCreated 重入前也要清一遍）。 */
    private fun releaseGlObjects() {
        if (prog != 0) { GLES20.glDeleteProgram(prog); prog = 0 }
        if (vbo != 0) { GLES20.glDeleteBuffers(1, intArrayOf(vbo), 0); vbo = 0 }
        if (oesTex != 0) { GLES20.glDeleteTextures(1, intArrayOf(oesTex), 0); oesTex = 0 }
        if (maskTex != 0) { GLES20.glDeleteTextures(1, intArrayOf(maskTex), 0); maskTex = 0 }
        if (bgTex != 0) { GLES20.glDeleteTextures(1, intArrayOf(bgTex), 0); bgTex = 0 }
        if (blurTex != 0) { GLES20.glDeleteTextures(1, intArrayOf(blurTex), 0); blurTex = 0 }
        bgTexW = -1; bgTexH = -1
    }
}
