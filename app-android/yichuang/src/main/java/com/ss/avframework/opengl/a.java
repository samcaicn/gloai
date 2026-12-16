package com.ss.avframework.opengl;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GLRenderVideoSink.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends VideoSink implements SurfaceHolder.Callback {
    private final boolean a;
    private com.ss.avframework.opengl.b b;
    private GLSurface c;

    /* renamed from: d, reason: collision with root package name */
    protected SurfaceView f893d;

    /* renamed from: e, reason: collision with root package name */
    protected b f894e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f895f;

    /* renamed from: g, reason: collision with root package name */
    private InterfaceC0039a f896g;
    private boolean i;
    private boolean j = false;
    private Surface k;
    private Handler l;

    /* compiled from: GLRenderVideoSink.java */
    /* renamed from: com.ss.avframework.opengl.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface InterfaceC0039a {
        void a(int i, int i2);

        void d();

        void e();
    }

    /* compiled from: GLRenderVideoSink.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface b {
        void a(int i, int i2, int i3);
    }

    public a(View view, Handler handler) {
        AVLog.f("GLRenderVideoSink", "Construct [" + this + "] with view " + view + ". Stack: " + Log.getStackTraceString(new Throwable()));
        this.l = handler;
        this.a = handler != null;
        if (ZeusTransformUtils.instanceOf(view, TextureView.class)) {
            a((TextureView) ZeusTransformUtils.preCheckCast(view, TextureView.class, "com.byted.broadcast.lite"));
        } else {
            if (ZeusTransformUtils.instanceOf(view, SurfaceView.class)) {
                a((SurfaceView) ZeusTransformUtils.preCheckCast(view, SurfaceView.class, "com.byted.broadcast.lite"));
                return;
            }
            throw new AndroidRuntimeException("Unsupported view " + view);
        }
    }

    public void b() {
        this.i = false;
        if (this.l == null) {
            com.ss.avframework.opengl.b b2 = g.b("GRK(" + this + ")");
            this.b = b2;
            b2.start();
            this.l = this.b.e();
        }
    }

    public void a(TextureView textureView) {
        b();
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.ss.avframework.opengl.a.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                a.this.k = new Surface(surfaceTexture);
                a.this.surfaceCreated(null);
                a.this.surfaceChanged(null, 3, i, i2);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                a.this.surfaceChanged(null, 3, i, i2);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                a.this.surfaceDestroyed(null);
                return true;
            }
        });
    }

    public void a(b bVar) {
        this.f894e = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
    }

    public void a(SurfaceView surfaceView) {
        b();
        this.f893d = surfaceView;
        surfaceView.getHolder().addCallback(this);
    }

    public void a(InterfaceC0039a interfaceC0039a) {
        this.f896g = (InterfaceC0039a) ZeusTransformUtils.wrapperContextForParams(interfaceC0039a, InterfaceC0039a.class, "com.byted.broadcast.lite");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        AVLog.e("GLRenderVideoSink", this + " surfaceCreated");
        this.i = true;
        Handler handler = this.l;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.opengl.a.2
                @Override // java.lang.Runnable
                public void run() {
                    a.this.d();
                }
            });
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, final int i2, final int i3) {
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, "com.byted.broadcast.lite");
        AVLog.e("GLRenderVideoSink", this + " surfaceChanged: format " + i + ", width " + i2 + ", height " + i3);
        final Surface surface = surfaceHolder2 != null ? surfaceHolder2.getSurface() : this.k;
        Handler handler = this.l;
        if (handler != null && handler.post(new Runnable() { // from class: com.ss.avframework.opengl.a.3
            @Override // java.lang.Runnable
            public void run() {
                a.this.a(i2, i3, surface);
            }
        })) {
            return;
        }
        AVLog.g("GLRenderVideoSink", this + " surfaceChanged exception! thread already exit.");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        AVLog.e("GLRenderVideoSink", this + " surfaceDestroyed");
        boolean z = false;
        this.i = false;
        this.j = false;
        final Object obj = new Object();
        synchronized (obj) {
            Handler handler = this.l;
            if (handler != null && handler.postAtFrontOfQueue(new Runnable() { // from class: com.ss.avframework.opengl.a.4
                @Override // java.lang.Runnable
                public void run() {
                    a.this.c();
                    synchronized (obj) {
                        obj.notify();
                    }
                }
            })) {
                z = true;
            }
            if (!z) {
                AVLog.c("GLRenderVideoSink", "already surfaceDestroy");
            }
            if (z) {
                try {
                    obj.wait(3000L);
                } catch (Throwable th) {
                    th.printStackTrace();
                    AVLog.a("GLRenderVideoSink", "Waited exception " + th.getMessage(), th);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        InterfaceC0039a interfaceC0039a;
        if (this.c == null) {
            return;
        }
        GLES20.glFinish();
        Surface surface = this.k;
        if (surface != null) {
            surface.release();
            this.k = null;
        }
        this.c.b();
        this.c.a();
        this.c = null;
        this.j = false;
        AVLog.e("GLRenderVideoSink", this + " mSurface is released");
        Handler f2 = f();
        if ((f2 != null && f2.post(new Runnable() { // from class: com.ss.avframework.opengl.a.5
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f896g != null) {
                    a.this.f896g.e();
                }
                b bVar = a.this.f894e;
                if (bVar != null) {
                    bVar.a(1, 0, 0);
                    AVLog.e("GLRenderVideoSink", "MSG_EGL_SURFACE_DESTROYED from GLRenderVideoSink");
                }
            }
        })) || (interfaceC0039a = this.f896g) == null) {
            return;
        }
        interfaceC0039a.e();
        AVLog.c("GLRenderVideoSink", "surfaceDestroy at release");
        b bVar = this.f894e;
        if (bVar != null) {
            bVar.a(1, 0, 0);
            AVLog.e("GLRenderVideoSink", "MSG_EGL_SURFACE_DESTROYED from GLRenderVideoSink");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, Surface surface) {
        GLSurface gLSurface;
        if (this.f896g != null) {
            if (this.c != null) {
                b bVar = this.f894e;
                if (bVar != null) {
                    bVar.a(2, 0, 0);
                    AVLog.e("GLRenderVideoSink", "MSG_EGL_SURFACE_WILL_BE_CREATED  from GLRenderVideoSink");
                }
                this.c.nativeSurfaceCreate(i, i2, surface);
                this.c.nativeMakeCurrent();
                this.j = true;
            }
            InterfaceC0039a interfaceC0039a = this.f896g;
            if (interfaceC0039a != null) {
                interfaceC0039a.d();
                this.f896g.a(i, i2);
            }
            if (this.i && (gLSurface = this.c) != null) {
                gLSurface.nativeSwapBuffers();
            }
        }
        AVLog.e("GLRenderVideoSink", this + " onSurfaceChanged: width " + i + ", height " + i2 + ", obj " + surface + ", mGLRenderer " + this.f896g + ", mSurface " + this.c + ", mCanDrawer " + this.j + ", mNeedSwapSurface " + this.i);
    }

    public Handler f() {
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.f895f = true;
        this.c = new GLSurface();
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        super.a();
        AVLog.e("GLRenderVideoSink", "begin release[" + this + "]");
        SurfaceView surfaceView = this.f893d;
        if (surfaceView != null && surfaceView.getHolder() != null) {
            this.f893d.getHolder().removeCallback(this);
        }
        Handler handler = this.l;
        if (handler != null && !handler.post(new Runnable() { // from class: com.ss.avframework.opengl.a.6
            @Override // java.lang.Runnable
            public void run() {
                a.this.c();
                g.a(a.this.b);
                a.this.l = null;
            }
        })) {
            AVLog.h("GLRenderVideoSink", Log.getStackTraceString(new Exception("Already release at")));
            return;
        }
        AVLog.e("GLRenderVideoSink", "end release[" + this + "]");
    }
}
