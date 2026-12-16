package f.a.c;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.view.Surface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m6 {
    public l6 a;
    public EGLSurface b = EGL14.EGL_NO_SURFACE;

    public m6(l6 l6Var) {
        this.a = l6Var;
    }

    public final void a() {
        l6 l6Var = this.a;
        EGL14.eglDestroySurface(l6Var.a, this.b);
        this.b = EGL14.EGL_NO_SURFACE;
    }

    public final void b(int i, int i2) {
        if (this.b != EGL14.EGL_NO_SURFACE) {
            s.d("surface already created, create off screen surface error!");
        }
        l6 l6Var = this.a;
        EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(l6Var.a, l6Var.f492c, new int[]{12375, i, 12374, i2, 12344}, 0);
        l6.b("eglCreatePbufferSurface");
        if (eglCreatePbufferSurface == null) {
            s.d("surface was null");
        }
        this.b = eglCreatePbufferSurface;
    }

    public final void c(long j) {
        l6 l6Var = this.a;
        EGLExt.eglPresentationTimeANDROID(l6Var.a, this.b, j);
    }

    public final boolean d(Object obj) {
        if (this.b != EGL14.EGL_NO_SURFACE) {
            s.d("surface already created");
        }
        l6 l6Var = this.a;
        EGLSurface eGLSurface = null;
        if (obj instanceof Surface) {
            EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(l6Var.a, l6Var.f492c, obj, new int[]{12344}, 0);
            if (eglCreateWindowSurface == null) {
                s.d("surface was null");
            }
            if (l6.b("eglCreateWindowSurface")) {
                eGLSurface = eglCreateWindowSurface;
            }
        } else {
            s.d("invalid surface: ".concat(String.valueOf(obj)));
        }
        this.b = eGLSurface;
        return eGLSurface != null;
    }

    public final void e() {
        l6 l6Var = this.a;
        EGLSurface eGLSurface = this.b;
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        if (!EGL14.eglMakeCurrent(l6Var.a, eGLSurface, eGLSurface, l6Var.b)) {
            s.d("OpenGL cannot makeCurrent context.");
        }
        GLES20.glDisable(2929);
    }

    public final boolean f() {
        l6 l6Var = this.a;
        return EGL14.eglSwapBuffers(l6Var.a, this.b);
    }
}
