package com.ss.avframework.capture.a;

import android.content.Context;
import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.view.Surface;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.a.d;
import com.ss.avframework.opengl.e;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.h;
import com.ttnet.org.chromium.net.NetError;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ScreenVideoCapturer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c extends d implements SurfaceTextureHelper.a {
    protected int a;
    protected int b;
    protected SurfaceTextureHelper c;

    /* renamed from: d, reason: collision with root package name */
    protected MediaProjection f473d;

    /* renamed from: e, reason: collision with root package name */
    private final Intent f474e;

    /* renamed from: f, reason: collision with root package name */
    private final MediaProjection.Callback f475f;

    /* renamed from: g, reason: collision with root package name */
    private final d.a f476g;
    private VirtualDisplay i;
    private long j;
    private boolean k;
    private MediaProjectionManager l;
    private int m;
    private final Runnable n;
    private int o;
    private int p;
    private long q;
    private Context r;

    static /* synthetic */ Context a(c cVar, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        cVar.r = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        return context2;
    }

    public c(Intent intent, d.a aVar) {
        d.a aVar2 = (d.a) ZeusTransformUtils.wrapperContextForParams(aVar, d.a.class, "com.byted.broadcast.lite");
        this.j = 0L;
        this.k = false;
        this.q = 0L;
        this.f474e = intent;
        this.f475f = new MediaProjection.Callback() { // from class: com.ss.avframework.capture.a.c.1
            @Override // android.media.projection.MediaProjection.Callback
            public void onStop() {
                if (c.this.f476g != null) {
                    try {
                        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.this.r, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                            MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.this.r, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("media_projection"), MediaProjectionManager.class, "com.byted.broadcast.lite");
                            AVLog.b(6, "ScreenVideoCapturer", "rMediaProjectionManager:" + mediaProjectionManager, null);
                            if (mediaProjectionManager != null) {
                                AVLog.b(6, "ScreenVideoCapturer", "rMediaProjectionManager's MediaProjection:" + mediaProjectionManager.getMediaProjection(-1, c.this.f474e), null);
                            }
                        }
                        if (c.this.l != null) {
                            AVLog.b(6, "ScreenVideoCapturer", "MediaProjectionManager's MediaProjection:" + c.this.l.getMediaProjection(-1, c.this.f474e), null);
                        }
                    } catch (Exception e2) {
                        AVLog.b(6, "ScreenVideoCapturer", e2.toString(), e2);
                    }
                    c.this.f476g.a(NetError.ERR_CERT_DATE_INVALID, new Exception("mediaProjection session is no longer valid"));
                }
                super.onStop();
            }
        };
        this.n = new Runnable() { // from class: com.ss.avframework.capture.a.c.2
            @Override // java.lang.Runnable
            public void run() {
                if (c.this.c == null || c.this.m != 1) {
                    return;
                }
                c.this.c.insertTextureFrameIfNeed();
            }
        };
        this.f476g = aVar2;
        this.m = 2;
    }

    private void d() {
        if (this.k) {
            throw new RuntimeException("capturer is disposed.");
        }
    }

    public synchronized void a(SurfaceTextureHelper surfaceTextureHelper, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        d();
        this.r = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        if (surfaceTextureHelper == null) {
            throw new RuntimeException("surfaceTextureHelper not set.");
        }
        this.c = surfaceTextureHelper;
        this.l = (MediaProjectionManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("media_projection"), MediaProjectionManager.class, "com.byted.broadcast.lite");
        this.m = 0;
    }

    public synchronized void b(int i, int i2, int i3) {
        d();
        this.a = i;
        this.b = i2;
        this.o = i3;
        this.p = 1000 / i3;
        try {
            this.f473d = this.l.getMediaProjection(-1, this.f474e);
            AVLog.e("ScreenVideoCapturer", "MediaProjectionManager getMediaProjection " + this.f473d);
            MediaProjection mediaProjection = this.f473d;
            if (mediaProjection == null) {
                this.f476g.a(NetError.ERR_CERT_CONTAINS_ERRORS, new Exception("mediaProjection is null, please check permission"));
                return;
            }
            mediaProjection.registerCallback(this.f475f, this.c.getHandler());
            g();
            this.c.startListening(this);
            this.m = 1;
            d.a aVar = this.f476g;
            if (aVar != null) {
                aVar.V_();
            }
        } catch (Exception e2) {
            AVLog.h("ScreenVideoCapturer", "MediaProjectionManager getMediaProjection fail: " + e2.getMessage());
            this.f476g.a(NetError.ERR_CERT_AUTHORITY_INVALID, e2);
        }
    }

    public synchronized void b() {
        d();
        h.a(this.c.getHandler(), new Runnable() { // from class: com.ss.avframework.capture.a.c.3
            @Override // java.lang.Runnable
            public void run() {
                c.this.c.getHandler().removeCallbacks(c.this.n);
                c.this.c.stopListening();
                if (c.this.i != null) {
                    c.this.i.release();
                    c.this.i = null;
                }
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.this.r, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                }
                if (c.this.f473d != null) {
                    c.this.f473d.unregisterCallback(c.this.f475f);
                    try {
                        AVLog.e("ScreenVideoCapturer", "MediaProjection stop " + c.this.f473d);
                        c.this.f473d.stop();
                    } catch (Exception e2) {
                        AVLog.h("ScreenVideoCapturer", "MediaProjection stop exception: " + e2.getMessage());
                    }
                    c.this.f473d = null;
                }
                c.this.m = 0;
            }
        });
    }

    private synchronized void f() {
        this.k = true;
    }

    private void g() {
        this.c.getSurfaceTexture().setDefaultBufferSize(this.a, this.b);
        this.i = this.f473d.createVirtualDisplay("WebRTC_ScreenCapture", this.a, this.b, 400, 3, new Surface(this.c.getSurfaceTexture()), null, null);
    }

    private boolean b(long j) {
        long j2 = this.q;
        if (j2 > 0) {
            long j3 = j2 - j;
            long abs = Math.abs(j3);
            int i = this.p;
            if (abs < i * 2) {
                if (j3 > 0) {
                    return false;
                }
                this.q += i;
                return true;
            }
        }
        this.q = j + (this.p / 2);
        return true;
    }

    @Override // com.ss.avframework.buffer.SurfaceTextureHelper.a
    public void a(int i, float[] fArr, long j) {
        this.c.getHandler().removeCallbacks(this.n);
        this.c.getHandler().postDelayed(this.n, this.p);
        this.j++;
        long j2 = j / 1000;
        if (!b(j2 / 1000)) {
            this.c.returnTextureFrame(true);
            return;
        }
        VideoFrame.b createTextureBuffer = this.c.createTextureBuffer(this.a, this.b, e.a(fArr));
        a(createTextureBuffer, this.a, this.b, 0, j2);
        createTextureBuffer.f();
    }

    @Override // com.ss.avframework.capture.a.d
    public void a(int i, int i2, int i3) {
        b(i, i2, i3);
    }

    @Override // com.ss.avframework.capture.a.d
    public void c() {
        b();
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public void a() {
        f();
        super.a();
        this.m = 2;
    }

    @Override // com.ss.avframework.engine.a
    public int i() {
        return this.m;
    }
}
