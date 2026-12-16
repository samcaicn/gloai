package com.ss.android.ugc.aweme.live.alphaplayer;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: GLTextureView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d extends TextureView implements TextureView.SurfaceTextureListener, View.OnLayoutChangeListener {
    private static final j b = new j();
    private com.ss.android.ugc.aweme.live.alphaplayer.a.b a;
    private final WeakReference<d> c;

    /* renamed from: d, reason: collision with root package name */
    private i f271d;

    /* renamed from: e, reason: collision with root package name */
    private m f272e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f273f;

    /* renamed from: g, reason: collision with root package name */
    private e f274g;
    private f h;
    private g i;
    private k j;
    private int k;
    private int l;
    private boolean m;

    /* compiled from: GLTextureView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface e {
        EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    /* compiled from: GLTextureView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface f {
        EGLContext a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);

        void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);
    }

    /* compiled from: GLTextureView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface g {
        EGLSurface a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);

        void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);
    }

    /* compiled from: GLTextureView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface k {
        GL a(GL gl);
    }

    /* compiled from: GLTextureView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface m {
        void onDrawFrame(GL10 gl10);

        void onSurfaceChanged(GL10 gl10, int i, int i2);

        void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public d(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.c = new WeakReference<>(this);
        a();
    }

    public void finalize() throws Throwable {
        try {
            i iVar = this.f271d;
            if (iVar != null) {
                iVar.g();
            }
        } finally {
            super.finalize();
        }
    }

    private void a() {
        setSurfaceTextureListener(this);
    }

    public void setMonitor(com.ss.android.ugc.aweme.live.alphaplayer.a.b bVar) {
        this.a = (com.ss.android.ugc.aweme.live.alphaplayer.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.android.ugc.aweme.live.alphaplayer.a.b.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, String str) {
        com.ss.android.ugc.aweme.live.alphaplayer.a.b bVar = this.a;
        if (bVar != null) {
            bVar.a(z, "unknown", 0, 0, str);
        }
    }

    public void setGLWrapper(k kVar) {
        this.j = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, "com.byted.broadcast.lite");
    }

    public void setDebugFlags(int i2) {
        this.k = i2;
    }

    public int getDebugFlags() {
        return this.k;
    }

    public void setPreserveEGLContextOnPause(boolean z) {
        this.m = z;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.m;
    }

    public void setRenderer(m mVar) {
        m mVar2 = (m) ZeusTransformUtils.wrapperContextForParams(mVar, m.class, "com.byted.broadcast.lite");
        b();
        if (this.f274g == null) {
            this.f274g = new n(true);
        }
        if (this.h == null) {
            this.h = new c();
        }
        if (this.i == null) {
            this.i = new C0013d();
        }
        this.f272e = mVar2;
        i iVar = new i(this.c);
        this.f271d = iVar;
        iVar.start();
    }

    public void setEGLContextFactory(f fVar) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, "com.byted.broadcast.lite");
        b();
        this.h = fVar2;
    }

    public void setEGLWindowSurfaceFactory(g gVar) {
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, "com.byted.broadcast.lite");
        b();
        this.i = gVar2;
    }

    public void setEGLConfigChooser(e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        b();
        this.f274g = eVar2;
    }

    public void setEGLConfigChooser(boolean z) {
        setEGLConfigChooser(new n(z));
    }

    public void a(int i2, int i3, int i4, int i5, int i6, int i7) {
        setEGLConfigChooser(new b(i2, i3, i4, i5, i6, i7));
    }

    public void setEGLContextClientVersion(int i2) {
        b();
        this.l = i2;
    }

    public void setRenderMode(int i2) {
        this.f271d.a(i2);
    }

    public int getRenderMode() {
        return this.f271d.b();
    }

    public void requestRender() {
        this.f271d.c();
    }

    public void a(SurfaceTexture surfaceTexture) {
        this.f271d.d();
    }

    public void b(SurfaceTexture surfaceTexture) {
        this.f271d.e();
    }

    public void a(SurfaceTexture surfaceTexture, int i2, int i3, int i4) {
        this.f271d.a(i3, i4);
    }

    public void onPause() {
        this.f271d.f();
    }

    public void a(Runnable runnable) {
        this.f271d.a((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f273f && this.f272e != null) {
            i iVar = this.f271d;
            int b2 = iVar != null ? iVar.b() : 1;
            i iVar2 = new i(this.c);
            this.f271d = iVar2;
            if (b2 != 1) {
                iVar2.a(b2);
            }
            this.f271d.start();
        }
        this.f273f = false;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        i iVar = this.f271d;
        if (iVar != null) {
            iVar.g();
        }
        this.f273f = true;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        a(getSurfaceTexture(), 0, i4 - i2, i5 - i3);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        a(surfaceTexture);
        a(surfaceTexture, 0, i2, i3);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        a(surfaceTexture, 0, i2, i3);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        b(surfaceTexture);
        return true;
    }

    /* compiled from: GLTextureView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private class c implements f {
        private int b;

        private c() {
            this.b = 12440;
        }

        @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.f
        public EGLContext a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            EGL10 egl102 = (EGL10) ZeusTransformUtils.wrapperContextForParams(egl10, EGL10.class, "com.byted.broadcast.lite");
            int[] iArr = {this.b, d.this.l, 12344};
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            if (d.this.l == 0) {
                iArr = null;
            }
            return egl102.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        }

        @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.f
        public void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            EGL10 egl102 = (EGL10) ZeusTransformUtils.wrapperContextForParams(egl10, EGL10.class, "com.byted.broadcast.lite");
            if (egl102.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            Log.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
            h.a("eglDestroyContex", egl102.eglGetError());
        }
    }

    /* compiled from: GLTextureView.java */
    /* renamed from: com.ss.android.ugc.aweme.live.alphaplayer.d$d, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class C0013d implements g {
        private C0013d() {
        }

        @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.g
        public EGLSurface a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return ((EGL10) ZeusTransformUtils.wrapperContextForParams(egl10, EGL10.class, "com.byted.broadcast.lite")).eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e2) {
                Log.e("GLTextureView", "eglCreateWindowSurface", e2);
                return null;
            }
        }

        @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.g
        public void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            ((EGL10) ZeusTransformUtils.wrapperContextForParams(egl10, EGL10.class, "com.byted.broadcast.lite")).eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    /* compiled from: GLTextureView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private abstract class a implements e {
        protected int[] a;

        abstract EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        public a(int[] iArr) {
            this.a = a(iArr);
        }

        @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.e
        public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay) {
            EGL10 egl102 = (EGL10) ZeusTransformUtils.wrapperContextForParams(egl10, EGL10.class, "com.byted.broadcast.lite");
            int[] iArr = new int[1];
            if (!egl102.eglChooseConfig(eGLDisplay, this.a, null, 0, iArr)) {
                d.this.a(false, Log.getStackTraceString(new IllegalArgumentException("eglChooseConfig failed")));
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int i = iArr[0];
            if (i <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i];
            if (!egl102.eglChooseConfig(eGLDisplay, this.a, eGLConfigArr, i, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            EGLConfig a = a(egl102, eGLDisplay, eGLConfigArr);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException("No config chosen");
        }

        private int[] a(int[] iArr) {
            if (d.this.l != 2) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i);
            iArr2[i] = 12352;
            iArr2[length] = 4;
            iArr2[length + 1] = 12344;
            return iArr2;
        }
    }

    /* compiled from: GLTextureView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private class b extends a {
        protected int c;

        /* renamed from: d, reason: collision with root package name */
        protected int f279d;

        /* renamed from: e, reason: collision with root package name */
        protected int f280e;

        /* renamed from: f, reason: collision with root package name */
        protected int f281f;

        /* renamed from: g, reason: collision with root package name */
        protected int f282g;
        protected int h;
        private int[] j;

        public b(int i, int i2, int i3, int i4, int i5, int i6) {
            super(new int[]{12324, i, 12323, i2, 12322, i3, 12321, i4, 12325, i5, 12326, i6, 12344});
            this.j = new int[1];
            this.c = i;
            this.f279d = i2;
            this.f280e = i3;
            this.f281f = i4;
            this.f282g = i5;
            this.h = i6;
        }

        @Override // com.ss.android.ugc.aweme.live.alphaplayer.d.a
        public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            EGL10 egl102 = (EGL10) ZeusTransformUtils.wrapperContextForParams(egl10, EGL10.class, "com.byted.broadcast.lite");
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int a = a(egl102, eGLDisplay, eGLConfig, 12325, 0);
                int a2 = a(egl102, eGLDisplay, eGLConfig, 12326, 0);
                if (a >= this.f282g && a2 >= this.h) {
                    int a3 = a(egl102, eGLDisplay, eGLConfig, 12324, 0);
                    int a4 = a(egl102, eGLDisplay, eGLConfig, 12323, 0);
                    int a5 = a(egl102, eGLDisplay, eGLConfig, 12322, 0);
                    int a6 = a(egl102, eGLDisplay, eGLConfig, 12321, 0);
                    if (a3 == this.c && a4 == this.f279d && a5 == this.f280e && a6 == this.f281f) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }

        private int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
            return ((EGL10) ZeusTransformUtils.wrapperContextForParams(egl10, EGL10.class, "com.byted.broadcast.lite")).eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.j) ? this.j[0] : i2;
        }
    }

    /* compiled from: GLTextureView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private class n extends b {
        public n(boolean z) {
            super(8, 8, 8, 0, z ? 16 : 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GLTextureView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class h {
        EGL10 a;
        EGLDisplay b;
        EGLSurface c;

        /* renamed from: d, reason: collision with root package name */
        EGLConfig f287d;

        /* renamed from: e, reason: collision with root package name */
        EGLContext f288e;

        /* renamed from: f, reason: collision with root package name */
        private WeakReference<d> f289f;

        public h(WeakReference<d> weakReference) {
            this.f289f = weakReference;
        }

        public void a() {
            EGL10 egl10 = (EGL10) ZeusTransformUtils.preCheckCast(EGLContext.getEGL(), EGL10.class, "com.byted.broadcast.lite");
            this.a = egl10;
            EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.b = eglGetDisplay;
            if (eglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                throw new RuntimeException("eglGetDisplay failed");
            }
            if (!this.a.eglInitialize(this.b, new int[2])) {
                throw new RuntimeException("eglInitialize failed");
            }
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.f289f.get(), d.class, "com.byted.broadcast.lite");
            if (dVar != null) {
                this.f287d = dVar.f274g.a(this.a, this.b);
                this.f288e = dVar.h.a(this.a, this.b, this.f287d);
            } else {
                this.f287d = null;
                this.f288e = null;
            }
            EGLContext eGLContext = this.f288e;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f288e = null;
                a("createContext");
            }
            this.c = null;
        }

        public boolean b() {
            if (this.a == null) {
                throw new RuntimeException("egl not initialized");
            }
            if (this.b == null) {
                throw new RuntimeException("eglDisplay not initialized");
            }
            if (this.f287d == null) {
                throw new RuntimeException("mEglConfig not initialized");
            }
            g();
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.f289f.get(), d.class, "com.byted.broadcast.lite");
            if (dVar != null) {
                this.c = dVar.i.a(this.a, this.b, this.f287d, dVar.getSurfaceTexture());
            } else {
                this.c = null;
            }
            EGLSurface eGLSurface = this.c;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.a.eglGetError() == 12299) {
                    Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            EGL10 egl10 = this.a;
            EGLDisplay eGLDisplay = this.b;
            EGLSurface eGLSurface2 = this.c;
            if (egl10.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, this.f288e)) {
                return true;
            }
            a("EGLHelper", "eglMakeCurrent", this.a.eglGetError());
            return false;
        }

        GL c() {
            GL gl = this.f288e.getGL();
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.f289f.get(), d.class, "com.byted.broadcast.lite");
            if (dVar == null) {
                return gl;
            }
            if (dVar.j != null) {
                gl = dVar.j.a(gl);
            }
            if ((dVar.k & 3) != 0) {
                return GLDebugHelper.wrap(gl, (dVar.k & 1) != 0 ? 1 : 0, (dVar.k & 2) != 0 ? new l() : null);
            }
            return gl;
        }

        public int d() {
            if (this.a.eglSwapBuffers(this.b, this.c)) {
                return 12288;
            }
            return this.a.eglGetError();
        }

        public void e() {
            g();
        }

        private void g() {
            EGLSurface eGLSurface = this.c;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                return;
            }
            this.a.eglMakeCurrent(this.b, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.f289f.get(), d.class, "com.byted.broadcast.lite");
            if (dVar != null) {
                dVar.i.a(this.a, this.b, this.c);
            }
            this.c = null;
        }

        public void f() {
            if (this.f288e != null) {
                d dVar = (d) ZeusTransformUtils.preCheckCast(this.f289f.get(), d.class, "com.byted.broadcast.lite");
                if (dVar != null) {
                    dVar.h.a(this.a, this.b, this.f288e);
                }
                this.f288e = null;
            }
            EGLDisplay eGLDisplay = this.b;
            if (eGLDisplay != null) {
                this.a.eglTerminate(eGLDisplay);
                this.b = null;
            }
        }

        private void a(String str) {
            a(str, this.a.eglGetError());
        }

        public static void a(String str, int i) {
            throw new RuntimeException(b(str, i));
        }

        public static void a(String str, String str2, int i) {
            Log.w(str, b(str2, i));
        }

        public static String b(String str, int i) {
            return str + " failed: " + i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GLTextureView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class i extends Thread {
        private boolean a;
        private boolean b;
        private boolean c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f290d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f291e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f292f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f293g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean o;
        private h r;
        private WeakReference<d> s;
        private ArrayList<Runnable> p = new ArrayList<>();
        private boolean q = true;
        private int k = 0;
        private int l = 0;
        private boolean n = true;
        private int m = 1;

        i(WeakReference<d> weakReference) {
            this.s = weakReference;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                k();
            } catch (InterruptedException unused) {
            } catch (Throwable th) {
                d.b.a(this);
                throw th;
            }
            d.b.a(this);
        }

        private void i() {
            if (this.i) {
                this.i = false;
                this.r.e();
            }
        }

        private void j() {
            if (this.h) {
                this.r.f();
                this.h = false;
                d.b.c(this);
            }
        }

        private void k() throws InterruptedException {
            boolean z;
            GL10 gl10;
            boolean z2;
            this.r = new h(this.s);
            this.h = false;
            this.i = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            GL10 gl102 = null;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            int i = 0;
            int i2 = 0;
            Runnable runnable = null;
            boolean z10 = false;
            while (true) {
                try {
                    synchronized (d.b) {
                        while (!this.a) {
                            if (!this.p.isEmpty()) {
                                runnable = (Runnable) ZeusTransformUtils.preCheckCast(this.p.remove(0), Runnable.class, "com.byted.broadcast.lite");
                                z = z3;
                                gl10 = gl102;
                            } else {
                                boolean z11 = this.f290d;
                                boolean z12 = this.c;
                                if (z11 != z12) {
                                    this.f290d = z12;
                                    d.b.notifyAll();
                                } else {
                                    z12 = false;
                                }
                                if (this.j) {
                                    i();
                                    j();
                                    this.j = false;
                                    z5 = true;
                                }
                                if (z3) {
                                    i();
                                    j();
                                    z3 = false;
                                }
                                if (z12 && this.i) {
                                    i();
                                }
                                if (z12 && this.h) {
                                    z = z3;
                                    gl10 = gl102;
                                    d dVar = (d) ZeusTransformUtils.preCheckCast(this.s.get(), d.class, "com.byted.broadcast.lite");
                                    if (!(dVar == null ? false : dVar.m) || d.b.a()) {
                                        j();
                                    }
                                } else {
                                    z = z3;
                                    gl10 = gl102;
                                }
                                if (z12 && d.b.b()) {
                                    this.r.f();
                                }
                                if (!this.f291e && !this.f293g) {
                                    if (this.i) {
                                        i();
                                    }
                                    this.f293g = true;
                                    this.f292f = false;
                                    d.b.notifyAll();
                                }
                                if (this.f291e && this.f293g) {
                                    this.f293g = false;
                                    d.b.notifyAll();
                                }
                                if (z4) {
                                    this.o = true;
                                    d.b.notifyAll();
                                    z4 = false;
                                    z10 = false;
                                }
                                if (l()) {
                                    if (!this.h) {
                                        if (z5) {
                                            z5 = false;
                                        } else if (d.b.b(this)) {
                                            try {
                                                this.r.a();
                                                this.h = true;
                                                d.b.notifyAll();
                                                z6 = true;
                                            } catch (RuntimeException e2) {
                                                d.b.c(this);
                                                throw e2;
                                            }
                                        }
                                    }
                                    if (this.h && !this.i) {
                                        this.i = true;
                                        z7 = true;
                                        z8 = true;
                                        z9 = true;
                                    }
                                    if (this.i) {
                                        if (this.q) {
                                            int i3 = this.k;
                                            int i4 = this.l;
                                            z2 = false;
                                            this.q = false;
                                            i = i3;
                                            i2 = i4;
                                            z7 = true;
                                            z9 = true;
                                            z10 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        this.n = z2;
                                        d.b.notifyAll();
                                    }
                                }
                                d.b.wait();
                                z3 = z;
                                gl102 = gl10;
                            }
                        }
                        synchronized (d.b) {
                            i();
                            j();
                        }
                        return;
                    }
                    if (runnable != null) {
                        runnable.run();
                        z3 = z;
                        gl102 = gl10;
                        runnable = null;
                    } else {
                        if (z7) {
                            if (this.r.b()) {
                                z7 = false;
                            } else {
                                synchronized (d.b) {
                                    this.f292f = true;
                                    d.b.notifyAll();
                                }
                                z3 = z;
                                gl102 = gl10;
                            }
                        }
                        if (z8) {
                            gl102 = (GL10) ZeusTransformUtils.preCheckCast(this.r.c(), GL10.class, "com.byted.broadcast.lite");
                            d.b.a(gl102);
                            z8 = false;
                        } else {
                            gl102 = gl10;
                        }
                        if (z6) {
                            d dVar2 = (d) ZeusTransformUtils.preCheckCast(this.s.get(), d.class, "com.byted.broadcast.lite");
                            if (dVar2 != null) {
                                dVar2.f272e.onSurfaceCreated(gl102, this.r.f287d);
                            }
                            z6 = false;
                        }
                        if (z9) {
                            d dVar3 = (d) ZeusTransformUtils.preCheckCast(this.s.get(), d.class, "com.byted.broadcast.lite");
                            if (dVar3 != null) {
                                dVar3.f272e.onSurfaceChanged(gl102, i, i2);
                            }
                            z9 = false;
                        }
                        d dVar4 = (d) ZeusTransformUtils.preCheckCast(this.s.get(), d.class, "com.byted.broadcast.lite");
                        if (dVar4 != null) {
                            dVar4.f272e.onDrawFrame(gl102);
                        }
                        int d2 = this.r.d();
                        if (d2 != 12288) {
                            if (d2 != 12302) {
                                h.a("GLThread", "eglSwapBuffers", d2);
                                synchronized (d.b) {
                                    this.f292f = true;
                                    d.b.notifyAll();
                                }
                            } else {
                                z = true;
                            }
                        }
                        if (z10) {
                            z4 = true;
                        }
                        z3 = z;
                    }
                } catch (Throwable th) {
                    synchronized (d.b) {
                        i();
                        j();
                        throw th;
                    }
                }
            }
        }

        public boolean a() {
            return this.h && this.i && l();
        }

        private boolean l() {
            return !this.f290d && this.f291e && !this.f292f && this.k > 0 && this.l > 0 && (this.n || this.m == 1);
        }

        public void a(int i) {
            if (i >= 0 && i <= 1) {
                synchronized (d.b) {
                    this.m = i;
                    d.b.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("renderMode");
        }

        public int b() {
            int i;
            synchronized (d.b) {
                i = this.m;
            }
            return i;
        }

        public void c() {
            synchronized (d.b) {
                this.n = true;
                d.b.notifyAll();
            }
        }

        public void d() {
            synchronized (d.b) {
                this.f291e = true;
                d.b.notifyAll();
                while (this.f293g && !this.b) {
                    try {
                        d.b.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void e() {
            synchronized (d.b) {
                this.f291e = false;
                d.b.notifyAll();
                while (!this.f293g && !this.b) {
                    try {
                        d.b.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void f() {
            synchronized (d.b) {
                this.c = true;
                d.b.notifyAll();
                while (!this.b && !this.f290d) {
                    try {
                        d.b.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void a(int i, int i2) {
            synchronized (d.b) {
                this.k = i;
                this.l = i2;
                this.q = true;
                this.n = true;
                this.o = false;
                d.b.notifyAll();
                while (!this.b && !this.f290d && !this.o && a()) {
                    try {
                        d.b.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void g() {
            synchronized (d.b) {
                this.a = true;
                d.b.notifyAll();
                while (!this.b) {
                    try {
                        d.b.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void h() {
            this.j = true;
            d.b.notifyAll();
        }

        public void a(Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            if (runnable2 != null) {
                synchronized (d.b) {
                    this.p.add(runnable2);
                    d.b.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GLTextureView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class l extends Writer {
        private StringBuilder a = new StringBuilder();

        l() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                char c = cArr[i + i3];
                if (c == '\n') {
                    a();
                } else {
                    this.a.append(c);
                }
            }
        }

        private void a() {
            if (this.a.length() > 0) {
                Log.v("GLTextureView", this.a.toString());
                StringBuilder sb = this.a;
                sb.delete(0, sb.length());
            }
        }
    }

    private void b() {
        if (this.f271d != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GLTextureView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class j {
        private static String a = "GLThreadManager";
        private boolean b;
        private int c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f294d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f295e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f296f;

        /* renamed from: g, reason: collision with root package name */
        private i f297g;

        private j() {
        }

        public synchronized void a(i iVar) {
            iVar.b = true;
            if (this.f297g == iVar) {
                this.f297g = null;
            }
            notifyAll();
        }

        public boolean b(i iVar) {
            i iVar2 = this.f297g;
            if (iVar2 == iVar || iVar2 == null) {
                this.f297g = iVar;
                notifyAll();
                return true;
            }
            c();
            if (this.f295e) {
                return true;
            }
            i iVar3 = this.f297g;
            if (iVar3 == null) {
                return false;
            }
            iVar3.h();
            return false;
        }

        public void c(i iVar) {
            if (this.f297g == iVar) {
                this.f297g = null;
            }
            notifyAll();
        }

        public synchronized boolean a() {
            return this.f296f;
        }

        public synchronized boolean b() {
            c();
            return !this.f295e;
        }

        public synchronized void a(GL10 gl10) {
            GL10 gl102 = (GL10) ZeusTransformUtils.wrapperContextForParams(gl10, GL10.class, "com.byted.broadcast.lite");
            if (!this.f294d) {
                c();
                String glGetString = gl102.glGetString(7937);
                if (this.c < 131072) {
                    this.f295e = !glGetString.startsWith("Q3Dimension MSM7500 ");
                    notifyAll();
                }
                this.f296f = this.f295e ? false : true;
                this.f294d = true;
            }
        }

        private void c() {
            if (this.b) {
                return;
            }
            this.b = true;
        }
    }
}
