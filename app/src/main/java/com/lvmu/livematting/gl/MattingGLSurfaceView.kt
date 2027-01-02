package com.lvmu.livematting.gl

import android.content.Context
import android.opengl.GLSurfaceView

/**
 * 承载 GL 渲染的 SurfaceView（ES2，按需重绘）。
 *
 * 暂停/恢复刻意不碰 renderer（与 version2 一致）：切后台时 CameraX 自动停流；
 * GL context 若被销毁重建，renderer.onSurfaceCreated 会生成新 SurfaceTexture 并通知
 * CameraController 重绑，避免「回来时相机仍引用已释放纹理」的黑屏。
 */
class MattingGLSurfaceView(context: Context) : GLSurfaceView(context) {

    val renderer: LiveMattingRenderer = LiveMattingRenderer(context.applicationContext)

    init {
        setEGLContextClientVersion(2)
        setRenderer(renderer)
        renderMode = RENDERMODE_WHEN_DIRTY
        renderer.requestRenderCallback = { requestRender() }
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        renderer.release()
    }
}
