package com.motion.core.video.transcoder.internal.processor.video.gl;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.util.Log;
import android.view.Surface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class GLContext {
    private static final int[] EGLCONFIG_1010102 = {12352, 64, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12344};
    private static final int[] EGLCONFIG_8888 = {12352, 64, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344};
    private static final int EGL_RECORDABLE_ANDROID = 12610;
    private static final String TAG = "GLContext";
    private EGLConfig[] mEGLConfigs;
    private EGLDisplay mEGLDisplay = EGL14.EGL_NO_DISPLAY;
    private EGLContext mEGLContext = EGL14.EGL_NO_CONTEXT;

    public void setup(boolean hdr) {
        Log.i(TAG, "setup: hdr " + hdr);
        this.mEGLDisplay = EGL14.eglGetDisplay(0);
        if (this.mEGLDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("unable to get EGL14 display");
        }
        int[] major = new int[1];
        int[] minor = new int[1];
        if (EGL14.eglInitialize(this.mEGLDisplay, major, 0, minor, 0)) {
            Log.d(TAG, "egl version: " + major[0] + "." + minor[0]);
            this.mEGLConfigs = new EGLConfig[1];
            int[] numConfigs = new int[1];
            if (!EGL14.eglChooseConfig(this.mEGLDisplay, hdr ? EGLCONFIG_1010102 : EGLCONFIG_8888, 0, this.mEGLConfigs, 0, this.mEGLConfigs.length, numConfigs, 0)) {
                throw new RuntimeException("unable to find RGBA ES3 EGL config");
            }
            GlUtils.checkEglError("eglChooseConfig");
            int[] egl14ContextAttributes = {12440, 3, 12344};
            this.mEGLContext = EGL14.eglCreateContext(this.mEGLDisplay, this.mEGLConfigs[0], EGL14.EGL_NO_CONTEXT, egl14ContextAttributes, 0);
            GlUtils.checkEglError("eglCreateContext");
            if (this.mEGLContext == null) {
                throw new RuntimeException("null context");
            }
            makeCurrent(EGL14.EGL_NO_SURFACE);
            return;
        }
        this.mEGLDisplay = null;
        throw new RuntimeException("unable to initialize EGL14");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EGLSurface createWindowSurface(Surface surface) {
        EGLSurface eglSurface = EGL14.eglCreateWindowSurface(this.mEGLDisplay, this.mEGLConfigs[0], surface, new int[]{12344}, 0);
        GlUtils.checkEglError("eglCreateWindowSurface");
        if (eglSurface == null) {
            throw new RuntimeException("surface was null");
        }
        return eglSurface;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean swapBuffers(EGLSurface eglSurface) {
        return EGL14.eglSwapBuffers(this.mEGLDisplay, eglSurface);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setPresentationTime(EGLSurface eglSurface, long nanoseconds) {
        EGLExt.eglPresentationTimeANDROID(this.mEGLDisplay, eglSurface, nanoseconds);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void destroySurface(EGLSurface eglSurface) {
        EGL14.eglDestroySurface(this.mEGLDisplay, eglSurface);
    }

    public boolean makeCurrent(EGLSurface eglSurface) {
        if (!EGL14.eglMakeCurrent(this.mEGLDisplay, eglSurface, eglSurface, this.mEGLContext)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
        return true;
    }

    public void release() {
        if (this.mEGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGL14.eglDestroyContext(this.mEGLDisplay, this.mEGLContext);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.mEGLDisplay);
            this.mEGLDisplay = EGL14.EGL_NO_DISPLAY;
            this.mEGLContext = EGL14.EGL_NO_CONTEXT;
        }
    }
}
