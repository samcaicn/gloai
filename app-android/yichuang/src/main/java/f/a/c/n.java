package f.a.c;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class n implements Runnable {

    /* renamed from: c, reason: collision with root package name */
    public static boolean f500c;
    public a2 a;
    public Thread b = null;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a2 a2Var = new a2();
            this.a = a2Var;
            EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
            a2Var.a = eglGetDisplay;
            if (eglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                int[] iArr = new int[2];
                if (EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1)) {
                    EGLConfig[] eGLConfigArr = new EGLConfig[1];
                    if (EGL14.eglChooseConfig(a2Var.a, new int[]{12352, 4, 12339, 1, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 8, 12326, 8, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                        EGLContext eglCreateContext = EGL14.eglCreateContext(a2Var.a, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                        a2Var.b = eglCreateContext;
                        if (eglCreateContext != null) {
                            a2Var.f397c = EGL14.eglCreatePbufferSurface(a2Var.a, eGLConfigArr[0], new int[]{12375, 640, 12374, 320, 12344}, 0);
                        }
                    }
                } else {
                    a2Var.a = null;
                }
            }
            a2 a2Var2 = this.a;
            EGLDisplay eGLDisplay = a2Var2.a;
            EGLSurface eGLSurface = a2Var2.f397c;
            if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, a2Var2.b)) {
                throw new RuntimeException("eglMakeCurrent failed");
            }
            LSONativeShaderLib.gxo2(640, 320);
            LSONativeShaderLib.gxo1();
            String glGetString = GLES20.glGetString(7937);
            s.f("GL_RENDERER = ".concat(String.valueOf(glGetString)));
            s.f("GL_VENDOR = " + GLES20.glGetString(7936));
            s.f("GL_VERSION = " + GLES20.glGetString(7938));
            f500c = LSONativeShaderLib.setGpuInfo(glGetString);
            a2 a2Var3 = this.a;
            EGLDisplay eGLDisplay2 = a2Var3.a;
            if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                EGL14.eglDestroySurface(eGLDisplay2, a2Var3.f397c);
                EGL14.eglDestroyContext(a2Var3.a, a2Var3.b);
                EGL14.eglReleaseThread();
                EGL14.eglTerminate(a2Var3.a);
            }
            a2Var3.a = EGL14.EGL_NO_DISPLAY;
            a2Var3.b = EGL14.EGL_NO_CONTEXT;
            a2Var3.f397c = EGL14.EGL_NO_SURFACE;
            this.a = null;
        } catch (Exception e2) {
            e2.printStackTrace();
            s.e("BitmapGetFilters run is error!!!", e2);
        }
    }
}
