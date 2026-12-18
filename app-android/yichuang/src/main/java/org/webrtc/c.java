package org.webrtc;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Build;
import android.util.Log;
import com.ss.texturerender.TextureRenderKeys;
import org.webrtc.EglBase;

/* compiled from: EglBase14.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class c implements EglBase {

    /* renamed from: g, reason: collision with root package name */
    private static final int f1813g = Build.VERSION.SDK_INT;
    private EGLContext h;
    private EGLConfig i;
    private EGLDisplay j;
    private EGLSurface k = EGL14.EGL_NO_SURFACE;

    public static boolean i() {
        StringBuilder sb = new StringBuilder();
        sb.append("SDK version: ");
        int i = f1813g;
        sb.append(i);
        sb.append(". isEGL14Supported: ");
        sb.append(i >= 18);
        Log.d("EglBase14", sb.toString());
        return i >= 18;
    }

    /* compiled from: EglBase14.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a implements EglBase.Context {
        private final EGLContext a;

        public a(EGLContext eGLContext) {
            this.a = eGLContext;
        }
    }

    public c(a aVar, int[] iArr) {
        EGLDisplay o = o();
        this.j = o;
        EGLConfig a2 = a(o, iArr);
        this.i = a2;
        this.h = a(aVar, this.j, a2);
    }

    @Override // org.webrtc.EglBase
    public void d() {
        a(1, 1);
    }

    public void a(int i, int i2) {
        l();
        if (this.k != EGL14.EGL_NO_SURFACE) {
            Log.e("EglBase14", "Already has an EGLSurface");
            throw new RuntimeException("Already has an EGLSurface");
        }
        EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.j, this.i, new int[]{12375, i, 12374, i2, 12344}, 0);
        this.k = eglCreatePbufferSurface;
        if (eglCreatePbufferSurface != EGL14.EGL_NO_SURFACE) {
            return;
        }
        Log.e("EglBase14", "Failed to create pixel buffer surface with size " + i + TextureRenderKeys.KEY_IS_X + i2 + ": 0x" + Integer.toHexString(EGL14.eglGetError()));
        throw new RuntimeException("Failed to create pixel buffer surface with size " + i + TextureRenderKeys.KEY_IS_X + i2 + ": 0x" + Integer.toHexString(EGL14.eglGetError()));
    }

    @Override // org.webrtc.EglBase
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public a e() {
        return new a(this.h);
    }

    public void k() {
        if (this.k != EGL14.EGL_NO_SURFACE) {
            EGL14.eglDestroySurface(this.j, this.k);
            this.k = EGL14.EGL_NO_SURFACE;
        }
    }

    private void l() {
        if (this.j == EGL14.EGL_NO_DISPLAY || this.h == EGL14.EGL_NO_CONTEXT || this.i == null) {
            Log.e("EglBase14", "This object has been released");
            throw new RuntimeException("This object has been released");
        }
    }

    @Override // org.webrtc.EglBase
    public void f() {
        l();
        k();
        h();
        EglBase.CC.b();
        EGL14.eglDestroyContext(this.j, this.h);
        EglBase.CC.c();
        if (!glide.a()) {
            EGL14.eglReleaseThread();
        }
        EGL14.eglTerminate(this.j);
        this.h = EGL14.EGL_NO_CONTEXT;
        this.j = EGL14.EGL_NO_DISPLAY;
        this.i = null;
    }

    private void m() {
        EGLDisplay eGLDisplay = this.j;
        EGLSurface eGLSurface = this.k;
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.h)) {
            return;
        }
        Log.e("EglBase14", "eglMakeCurrent failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
        throw new RuntimeException("eglMakeCurrent failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
    }

    @Override // org.webrtc.EglBase
    public void g() {
        l();
        if (this.k == EGL14.EGL_NO_SURFACE) {
            Log.e("EglBase14", "No EGLSurface - can't make current");
            throw new RuntimeException("No EGLSurface - can't make current");
        }
        if (EglBase.b.a) {
            synchronized (EglBase.a) {
                m();
            }
            return;
        }
        m();
    }

    private void n() {
        if (EGL14.eglMakeCurrent(this.j, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT)) {
            return;
        }
        Log.e("EglBase14", "eglDetachCurrent failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
        throw new RuntimeException("eglDetachCurrent failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
    }

    @Override // org.webrtc.EglBase
    public void h() {
        if (EglBase.b.a) {
            synchronized (EglBase.a) {
                n();
            }
            return;
        }
        n();
    }

    private static EGLDisplay o() {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        if (eglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
        }
        int[] iArr = new int[2];
        if (EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
            return eglGetDisplay;
        }
        throw new RuntimeException("Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
    }

    private static EGLConfig a(EGLDisplay eGLDisplay, int[] iArr) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (!EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, iArr2, 0)) {
            throw new RuntimeException("eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
        }
        if (iArr2[0] <= 0) {
            throw new RuntimeException("Unable to find any matching EGL config");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        if (eGLConfig != null) {
            return eGLConfig;
        }
        throw new RuntimeException("eglChooseConfig returned null");
    }

    private static EGLContext a(a aVar, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        EGLContext eGLContext;
        EGLContext eglCreateContext;
        if (aVar != null && aVar.a == EGL14.EGL_NO_CONTEXT) {
            Log.e("EglBase14", "Invalid sharedContext");
            throw new RuntimeException("Invalid sharedContext");
        }
        int[] iArr = {12440, 2, 12344};
        if (aVar != null) {
            eGLContext = aVar.a;
        } else {
            eGLContext = EGL14.EGL_NO_CONTEXT;
        }
        synchronized (EglBase.a) {
            eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr, 0);
        }
        if (eglCreateContext != EGL14.EGL_NO_CONTEXT) {
            return eglCreateContext;
        }
        Log.e("EglBase14", "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
        throw new RuntimeException("Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
    }
}
