package f.a.c;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class l6 {
    public EGLDisplay a;
    public EGLContext b;

    /* renamed from: c, reason: collision with root package name */
    public EGLConfig f492c;

    public l6(int i) {
        String str;
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        this.a = eGLDisplay;
        this.b = EGL14.EGL_NO_CONTEXT;
        EGLConfig eGLConfig = null;
        this.f492c = null;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            s.d("EGL already set up");
            return;
        }
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        this.a = eglGetDisplay;
        if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            s.d("unable to get EGL14 display");
            return;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
            this.a = null;
            throw new RuntimeException("unable to initialize EGL14");
        }
        int[] iArr2 = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12352, 4, 12344, 0, 12344};
        if ((i & 1) != 0) {
            iArr2[14] = 12610;
            iArr2[15] = 1;
            str = "opengles core use length  recordable android. 0.";
        } else {
            str = "opengles core use msaa.  recordable android. 1";
        }
        s.f(str);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (EGL14.eglChooseConfig(this.a, iArr2, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            eGLConfig = eGLConfigArr[0];
        } else {
            s.k("unable to find RGB8888 / 2 EGLConfig");
        }
        if (eGLConfig == null) {
            throw new RuntimeException("Unable to find a suitable EGLConfig");
        }
        EGLContext eglCreateContext = EGL14.eglCreateContext(this.a, eGLConfig, eGLContext, new int[]{12440, 2, 12344}, 0);
        b("eglCreateContext");
        this.f492c = eGLConfig;
        this.b = eglCreateContext;
        EGL14.eglQueryContext(this.a, eglCreateContext, 12440, new int[1], 0);
    }

    public static boolean b(String str) {
        String str2;
        int eglGetError = EGL14.eglGetError();
        if (eglGetError == 12288) {
            return true;
        }
        if (eglGetError == 12291) {
            str2 = "OpenGL operation: error, 0x3003 alloc memeory is bad, maybe you not cancel drawpad, before startPreview other drawpad.";
        } else {
            str2 = "OpenGL operation:" + str + "error,  OpenGL error code is: 0x" + Integer.toHexString(eglGetError);
        }
        s.d(str2);
        return false;
    }

    public final void a() {
        EGLDisplay eGLDisplay = this.a;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroyContext(this.a, this.b);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.a);
        }
        this.a = EGL14.EGL_NO_DISPLAY;
        this.b = EGL14.EGL_NO_CONTEXT;
        this.f492c = null;
    }

    public final void finalize() {
        try {
            if (this.a != EGL14.EGL_NO_DISPLAY) {
                a();
            }
        } finally {
            super.finalize();
        }
    }
}
