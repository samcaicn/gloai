package com.ss.avframework.opengl;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLES10;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class GLThreadManager {
    private static GLThreadManager a = null;

    /* renamed from: e, reason: collision with root package name */
    private static String f882e = "";

    /* renamed from: f, reason: collision with root package name */
    private static String f883f = "";

    /* renamed from: g, reason: collision with root package name */
    private static String f884g = "";
    private static boolean h = false;
    private static boolean i = true;
    private static int j = 2;
    private Handler b;
    private EGLContext c;
    private ArrayList<String> k;

    /* renamed from: d, reason: collision with root package name */
    private int[] f885d = {0, 0};
    private AtomicInteger l = new AtomicInteger(1);

    private static native boolean nativeIsEnableGlobalGlContextMutex();

    private static native void nativeLockGlShareContext();

    private static native void nativeSetEnableGlobalGlContextMutex(boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeSetupOpenGlRecycler();

    private static native void nativeUnLockGlShareContext();

    public static void a() {
        nativeLockGlShareContext();
    }

    public static void b() {
        nativeUnLockGlShareContext();
    }

    public static String c() {
        return f882e;
    }

    public static int d() {
        return j;
    }

    public static void a(int i2) {
        j = i2;
    }

    public static boolean e() {
        return i || h;
    }

    public static void a(boolean z) {
        i = z;
    }

    public static void b(boolean z) {
        nativeSetEnableGlobalGlContextMutex(z);
        AVLog.f("GLThreadManager", "Using global mutex " + f());
    }

    public static boolean f() {
        return nativeIsEnableGlobalGlContextMutex();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class a extends HandlerThread {
        public a(String str) {
            super(str);
            c.a(this);
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public void run() {
            AVLog.e("GLThreadManager", "thread " + getName() + " is runing...");
            super.run();
            GlUtil.nativeDetachThreadToOpenGl();
            AVLog.e("GLThreadManager", "thread " + getName() + " is exit.");
            c.b();
        }

        public Handler a() {
            Looper looper = getLooper();
            if (GLThreadManager.this.b == null && looper != null) {
                GLThreadManager.this.b = new Handler(looper);
            }
            return GLThreadManager.this.b;
        }
    }

    private GLThreadManager(EGLContext eGLContext, int i2) {
        MediaEngineFactory.b();
        r();
        b(eGLContext, i2);
    }

    public void g() {
        AVLog.g("GLThreadManager", "addRef " + this.l.incrementAndGet());
    }

    public void h() {
        int decrementAndGet = this.l.decrementAndGet();
        if (decrementAndGet < 1) {
            AVLog.g("GLThreadManager", "Release GLManager ...");
            Handler handler = this.b;
            Looper looper = handler != null ? handler.getLooper() : null;
            if (looper != null) {
                a = null;
                if (Build.VERSION.SDK_INT >= 18) {
                    looper.quitSafely();
                } else {
                    looper.quit();
                }
            }
        }
        AVLog.g("GLThreadManager", "decrementRef " + decrementAndGet);
    }

    private void r() {
        ArrayList<String> arrayList = new ArrayList<>();
        this.k = arrayList;
        arrayList.add("Adreno (TM) 506");
        this.k.add("Mali-T860");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(String str) {
        ArrayList<String> arrayList = this.k;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator<String> it = this.k.iterator();
        while (it.hasNext()) {
            if (((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")).equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static GLThreadManager a(EGLContext eGLContext, int i2) {
        if (a == null) {
            synchronized (GLThreadManager.class) {
                long currentTimeMillis = System.currentTimeMillis();
                if (a == null) {
                    a = new GLThreadManager(eGLContext, i2);
                } else if (eGLContext != null) {
                    AVLog.g("GLThreadManager", "OpenGl env already init and ignore shared context");
                }
                AVLog.e("GLThreadManager", "Create GLThreadManager cost time " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
            }
        }
        return a;
    }

    public static GLThreadManager i() {
        return a((EGLContext) null, d());
    }

    private void b(EGLContext eGLContext, final int i2) {
        final int[] iArr = {0};
        a aVar = new a("OpenGlMgrThread");
        aVar.start();
        Handler a2 = aVar.a();
        this.b = a2;
        if (a2 == null) {
            AndroidRuntimeException androidRuntimeException = new AndroidRuntimeException("BUG! not found handler");
            AVLog.a("GLThreadManager", androidRuntimeException.getMessage(), androidRuntimeException);
            throw androidRuntimeException;
        }
        final long a3 = a(eGLContext);
        h.a(this.b, new Runnable() { // from class: com.ss.avframework.opengl.GLThreadManager.1
            @Override // java.lang.Runnable
            public void run() {
                AVLog.e("GLThreadManager", "Init GLThreadManager with context " + a3 + " version " + i2);
                iArr[0] = GlUtil.nativeAttachThreadToOpenGl(a3, i2, 0L);
                if (Build.VERSION.SDK_INT >= 17) {
                    GLThreadManager.this.c = EGL14.eglGetCurrentContext();
                    int[] iArr2 = {0, 0};
                    if (GLThreadManager.this.c != null) {
                        EGL14.eglQueryContext(EGL14.eglGetCurrentDisplay(), GLThreadManager.this.c, 12440, iArr2, 0);
                        GLThreadManager.this.f885d = iArr2;
                        GLThreadManager.nativeSetupOpenGlRecycler();
                        GLThreadManager.this.s();
                    }
                }
            }
        });
        AVLog.e("GLThreadManager", "EGLClient version " + (this.f885d[0] + "." + this.f885d[1]) + " result:" + iArr[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        this.b.post(new Runnable() { // from class: com.ss.avframework.opengl.GLThreadManager.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String unused = GLThreadManager.f884g = GLES10.glGetString(7938);
                    String unused2 = GLThreadManager.f882e = GLES10.glGetString(7937);
                    String unused3 = GLThreadManager.f883f = GLES10.glGetString(7936);
                    boolean unused4 = GLThreadManager.h = GLThreadManager.this.d(GLThreadManager.f882e);
                } catch (Throwable th) {
                    AVLog.a("GLThreadManager", th.getMessage(), th);
                }
                AVLog.e("GLThreadManager", "GPU version: " + GLThreadManager.f884g);
                AVLog.e("GLThreadManager", "GPU Render: " + GLThreadManager.f882e);
                AVLog.e("GLThreadManager", "GPU Vendor: " + GLThreadManager.f883f);
                AVLog.e("GLThreadManager", "GPU render with finish: " + GLThreadManager.e());
                AVLog.e("GLThreadManager", "GPU render with global mutex: " + GLThreadManager.f());
            }
        });
    }

    public static EGLContext j() {
        return i().c;
    }

    public static long a(EGLContext eGLContext) {
        if (eGLContext != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                return eGLContext.getNativeHandle();
            }
            if (Build.VERSION.SDK_INT >= 17) {
                return eGLContext.getHandle();
            }
        }
        return 0L;
    }

    public static long k() {
        return a(j());
    }

    public static synchronized void l() {
        synchronized (GLThreadManager.class) {
            AVLog.g("GLThreadManager", "GLThreadManager dispose");
            GLThreadManager gLThreadManager = a;
            if (gLThreadManager != null) {
                gLThreadManager.h();
            }
        }
    }

    public static synchronized void c(boolean z) {
        synchronized (GLThreadManager.class) {
            AVLog.g("GLThreadManager", "GLThreadManager start by livecoreImpl initialization");
            GLThreadManager gLThreadManager = a;
            if (gLThreadManager != null) {
                gLThreadManager.g();
            }
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    public static Handler m() {
        return i().b;
    }
}
