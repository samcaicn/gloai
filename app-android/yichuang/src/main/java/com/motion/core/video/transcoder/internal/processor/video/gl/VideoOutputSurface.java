package com.motion.core.video.transcoder.internal.processor.video.gl;

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class VideoOutputSurface {
    private EGLSurface mEGLSurface;
    private GLContext mGLContext;
    private Surface mSurface;

    public VideoOutputSurface(Surface surface, GLContext glContext) {
        this.mEGLSurface = EGL14.EGL_NO_SURFACE;
        this.mSurface = surface;
        this.mGLContext = glContext;
        this.mEGLSurface = this.mGLContext.createWindowSurface(surface);
    }

    public boolean swapBuffers() {
        return this.mGLContext.swapBuffers(this.mEGLSurface);
    }

    public void setPresentationTime(long nanoseconds) {
        this.mGLContext.setPresentationTime(this.mEGLSurface, nanoseconds);
    }

    public void release() {
        this.mGLContext.destroySurface(this.mEGLSurface);
        this.mEGLSurface = EGL14.EGL_NO_SURFACE;
        if (this.mSurface != null) {
            this.mSurface.release();
            this.mSurface = null;
        }
    }

    public void makeCurrent() {
        if (!this.mGLContext.makeCurrent(this.mEGLSurface)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }
}
