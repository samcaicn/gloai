package com.tencent.liteav.videobase.b;

import android.opengl.GLES20;
import android.view.Surface;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class a implements h<EGLContext> {
    private static final int[] i = {12339, 1, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12352, 4, 12344};
    private static final int[] j = {12339, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12352, 4, 12610, 1, 12344};
    private final int b;
    private final int c;
    private EGL10 g;
    private EGLConfig h;
    private EGLDisplay d = EGL10.EGL_NO_DISPLAY;
    private EGLContext e = EGL10.EGL_NO_CONTEXT;
    private EGLSurface f = EGL10.EGL_NO_SURFACE;
    private final String a = "EGL10Helper@" + hashCode();

    private a(int i2, int i3) {
        this.b = i2;
        this.c = i3;
    }

    public static a a(EGLContext eGLContext, Surface surface, int i2, int i3) {
        int i4;
        a aVar = new a(i2, i3);
        try {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            aVar.g = egl10;
            EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            aVar.d = eglGetDisplay;
            aVar.g.eglInitialize(eglGetDisplay, new int[2]);
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            aVar.g.eglChooseConfig(aVar.d, surface == null ? i : j, eGLConfigArr, 1, new int[1]);
            aVar.h = eGLConfigArr[0];
            if (LiteavSystemInfo.getSystemOSVersionInt() >= 18) {
                try {
                    aVar.e = aVar.a(aVar.d, aVar.h, 2, eGLContext);
                } catch (g unused) {
                    LiteavLog.i(aVar.a, "failed to create EGLContext of OpenGL ES 2.0, try 3.0");
                    aVar.e = aVar.a(aVar.d, aVar.h, 3, eGLContext);
                    i4 = 3;
                }
            } else {
                aVar.e = aVar.a(aVar.d, aVar.h, 2, eGLContext);
            }
            i4 = 2;
            LiteavLog.i(aVar.a, "create eglContext " + aVar.e + " sharedContext: " + eGLContext + " version:" + i4);
            if (surface == null) {
                aVar.f = aVar.g.eglCreatePbufferSurface(aVar.d, aVar.h, new int[]{12375, aVar.b, 12374, aVar.c, 12344});
            } else {
                try {
                    aVar.f = aVar.g.eglCreateWindowSurface(aVar.d, aVar.h, surface, null);
                } catch (Exception e) {
                    throw new g(aVar.g.eglGetError(), "", e);
                }
            }
            if (aVar.f == EGL10.EGL_NO_SURFACE) {
                aVar.g();
            }
            EGL10 egl102 = aVar.g;
            EGLDisplay eGLDisplay = aVar.d;
            EGLSurface eGLSurface = aVar.f;
            if (!egl102.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, aVar.e)) {
                aVar.g();
            }
            return aVar;
        } catch (g e2) {
            aVar.c();
            throw e2;
        }
    }

    private void f() {
        if (this.f != EGL10.EGL_NO_SURFACE) {
            d();
            if (!this.g.eglDestroySurface(this.d, this.f)) {
                g();
            }
            this.f = EGL10.EGL_NO_SURFACE;
        }
    }

    private void g() {
        int eglGetError = this.g.eglGetError();
        if (eglGetError != 12288) {
            throw new g(eglGetError);
        }
    }

    @Override // com.tencent.liteav.videobase.b.h
    public final void b() {
        EGL10 egl10 = this.g;
        EGLDisplay eGLDisplay = this.d;
        EGLSurface eGLSurface = this.f;
        if (egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.e)) {
            return;
        }
        g();
    }

    @Override // com.tencent.liteav.videobase.b.h
    public final void c() {
        if (this.d != EGL10.EGL_NO_DISPLAY) {
            d();
            f();
            if (this.e != EGL10.EGL_NO_CONTEXT) {
                LiteavLog.i(this.a, "destroy eglContext " + this.e);
                this.g.eglDestroyContext(this.d, this.e);
                this.e = EGL10.EGL_NO_CONTEXT;
            }
            this.g.eglTerminate(this.d);
        }
        this.d = EGL10.EGL_NO_DISPLAY;
    }

    @Override // com.tencent.liteav.videobase.b.h
    public final void d() {
        EGLDisplay eGLDisplay = this.d;
        if (eGLDisplay != EGL10.EGL_NO_DISPLAY) {
            EGL10 egl10 = this.g;
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        }
    }

    @Override // com.tencent.liteav.videobase.b.h
    public final /* bridge */ /* synthetic */ EGLContext e() {
        return this.e;
    }

    @Override // com.tencent.liteav.videobase.b.h
    public final void a() {
        GLES20.glFinish();
        if (this.g.eglSwapBuffers(this.d, this.f)) {
            return;
        }
        g();
    }

    private EGLContext a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i2, EGLContext eGLContext) {
        int[] iArr = {12440, i2, 12344};
        if (eGLContext == null) {
            eGLContext = EGL10.EGL_NO_CONTEXT;
        }
        EGLContext eglCreateContext = this.g.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        g();
        return eglCreateContext;
    }
}
