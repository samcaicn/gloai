package org.webrtc;

import com.ss.texturerender.TextureRenderKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.webrtc.EglBase;

/* compiled from: EglBase10.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class b implements EglBase {
    private EGLContext h;
    private EGLConfig i;
    private EGLDisplay j;
    private EGLSurface k = EGL10.EGL_NO_SURFACE;

    /* renamed from: g, reason: collision with root package name */
    private final EGL10 f1812g = (EGL10) ZeusTransformUtils.preCheckCast(EGLContext.getEGL(), EGL10.class, "com.byted.broadcast.lite");

    /* compiled from: EglBase10.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a implements EglBase.Context {
        private final EGLContext a;

        public a(EGLContext eGLContext) {
            this.a = eGLContext;
        }
    }

    public b(a aVar, int[] iArr) {
        EGLDisplay m = m();
        this.j = m;
        EGLConfig a2 = a(m, iArr);
        this.i = a2;
        this.h = a(aVar, this.j, a2);
    }

    @Override // org.webrtc.EglBase
    public void d() {
        a(1, 1);
    }

    public void a(int i, int i2) {
        j();
        if (this.k != EGL10.EGL_NO_SURFACE) {
            throw new RuntimeException("Already has an EGLSurface");
        }
        EGLSurface eglCreatePbufferSurface = this.f1812g.eglCreatePbufferSurface(this.j, this.i, new int[]{12375, i, 12374, i2, 12344});
        this.k = eglCreatePbufferSurface;
        if (eglCreatePbufferSurface != EGL10.EGL_NO_SURFACE) {
            return;
        }
        throw new RuntimeException("Failed to create pixel buffer surface with size " + i + TextureRenderKeys.KEY_IS_X + i2 + ": 0x" + Integer.toHexString(this.f1812g.eglGetError()));
    }

    @Override // org.webrtc.EglBase
    public EglBase.Context e() {
        return new a(this.h);
    }

    public void i() {
        if (this.k != EGL10.EGL_NO_SURFACE) {
            this.f1812g.eglDestroySurface(this.j, this.k);
            this.k = EGL10.EGL_NO_SURFACE;
        }
    }

    private void j() {
        if (this.j == EGL10.EGL_NO_DISPLAY || this.h == EGL10.EGL_NO_CONTEXT || this.i == null) {
            throw new RuntimeException("This object has been released");
        }
    }

    @Override // org.webrtc.EglBase
    public void f() {
        j();
        i();
        h();
        EglBase.CC.b();
        this.f1812g.eglDestroyContext(this.j, this.h);
        EglBase.CC.c();
        this.f1812g.eglTerminate(this.j);
        this.h = EGL10.EGL_NO_CONTEXT;
        this.j = EGL10.EGL_NO_DISPLAY;
        this.i = null;
    }

    private void k() {
        EGL10 egl10 = this.f1812g;
        EGLDisplay eGLDisplay = this.j;
        EGLSurface eGLSurface = this.k;
        if (egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.h)) {
            return;
        }
        throw new RuntimeException("eglMakeCurrent failed: 0x" + Integer.toHexString(this.f1812g.eglGetError()));
    }

    @Override // org.webrtc.EglBase
    public void g() {
        j();
        if (this.k == EGL10.EGL_NO_SURFACE) {
            throw new RuntimeException("No EGLSurface - can't make current");
        }
        if (EglBase.b.a) {
            synchronized (EglBase.a) {
                k();
            }
            return;
        }
        k();
    }

    private void l() {
        if (this.f1812g.eglMakeCurrent(this.j, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT)) {
            return;
        }
        throw new RuntimeException("eglDetachCurrent failed: 0x" + Integer.toHexString(this.f1812g.eglGetError()));
    }

    @Override // org.webrtc.EglBase
    public void h() {
        if (EglBase.b.a) {
            synchronized (EglBase.a) {
                l();
            }
            return;
        }
        l();
    }

    private EGLDisplay m() {
        EGLDisplay eglGetDisplay = this.f1812g.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        if (eglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            throw new RuntimeException("Unable to get EGL10 display: 0x" + Integer.toHexString(this.f1812g.eglGetError()));
        }
        if (this.f1812g.eglInitialize(eglGetDisplay, new int[2])) {
            return eglGetDisplay;
        }
        throw new RuntimeException("Unable to initialize EGL10: 0x" + Integer.toHexString(this.f1812g.eglGetError()));
    }

    private EGLConfig a(EGLDisplay eGLDisplay, int[] iArr) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (!this.f1812g.eglChooseConfig(eGLDisplay, iArr, eGLConfigArr, 1, iArr2)) {
            throw new RuntimeException("eglChooseConfig failed: 0x" + Integer.toHexString(this.f1812g.eglGetError()));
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

    private EGLContext a(a aVar, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        EGLContext eGLContext;
        EGLContext eglCreateContext;
        if (aVar != null && aVar.a == EGL10.EGL_NO_CONTEXT) {
            throw new RuntimeException("Invalid sharedContext");
        }
        int[] iArr = {12440, 2, 12344};
        if (aVar != null) {
            eGLContext = aVar.a;
        } else {
            eGLContext = EGL10.EGL_NO_CONTEXT;
        }
        synchronized (EglBase.a) {
            eglCreateContext = this.f1812g.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        }
        if (eglCreateContext != EGL10.EGL_NO_CONTEXT) {
            return eglCreateContext;
        }
        throw new RuntimeException("Failed to create EGL context: 0x" + Integer.toHexString(this.f1812g.eglGetError()));
    }
}
