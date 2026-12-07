package com.yunke.capture;
public class e {
    public static final int p = 0;
    public static final int q = 2;
    public static final int r = 1;
    private static final String s = "ScreenCapturer";
    private final android.media.projection.MediaProjectionManager a;
    private android.media.ImageReader b;
    private android.media.projection.MediaProjection c;
    private android.hardware.display.VirtualDisplay d;
    private volatile android.os.Looper e;
    private volatile android.media.Image f;
    private volatile java.util.concurrent.atomic.AtomicReference g;
    private volatile Exception h;
    private final int i;
    private android.os.Handler j;
    private android.content.Intent k;
    private android.content.Context l;
    private int m;
    private int n;
    private android.view.OrientationEventListener o;

    public e(android.content.Context p2, android.content.Intent p3, int p4, int p5, android.os.Handler p6)
    {
        this.g = new java.util.concurrent.atomic.AtomicReference();
        this.m = -1;
        this.l = p2;
        this.k = p3;
        this.i = p5;
        this.j = p6;
        android.media.projection.MediaProjection v2_2 = ((android.media.projection.MediaProjectionManager) p2.getSystemService("media_projection"));
        this.a = v2_2;
        this.c = v2_2.getMediaProjection(-1, ((android.content.Intent) this.k.clone()));
        this.j = p6;
        this.p(p4);
        this.l();
        return;
    }

    public static synthetic void a(com.yunke.capture.e p2, android.media.ImageReader p3)
    {
        p2.getClass();
        java.util.concurrent.atomic.AtomicReference v0_3 = ((android.media.Image) p2.g.getAndSet(0));
        if (v0_3 != null) {
            v0_3.close();
        }
        p2.g.set(p3.acquireLatestImage());
        return;
    }

    public static synthetic void b(com.yunke.capture.e p1)
    {
        p1.getClass();
        android.os.Looper.prepare();
        p1.e = android.os.Looper.myLooper();
        p1.o(new android.os.Handler());
        android.os.Looper.loop();
        return;
    }

    static bridge synthetic android.content.Context c(com.yunke.capture.e p0)
    {
        return p0.l;
    }

    static bridge synthetic int d(com.yunke.capture.e p0)
    {
        return p0.n;
    }

    static bridge synthetic int e(com.yunke.capture.e p0)
    {
        return p0.m;
    }

    static bridge synthetic void f(com.yunke.capture.e p0, int p1)
    {
        p0.n = p1;
        return;
    }

    static bridge synthetic void g(com.yunke.capture.e p0, Exception p1)
    {
        p0.h = p1;
        return;
    }

    static bridge synthetic void h(com.yunke.capture.e p0, int p1)
    {
        p0.m(p1);
        return;
    }

    private void k(int p11, int p12, int p13)
    {
        android.media.ImageReader v0_1 = android.media.ImageReader.newInstance(p11, p12, 1, 3);
        this.b = v0_1;
        this.d = this.c.createVirtualDisplay("ScreenCapturer", p11, p12, p13, 16, v0_1.getSurface(), 0, 0);
        return;
    }

    private void l()
    {
        android.view.OrientationEventListener v0_1 = new com.yunke.capture.e$a(this, this.l);
        this.o = v0_1;
        if (v0_1.canDetectOrientation()) {
            this.o.enable();
        }
        return;
    }

    private void m(int p4)
    {
        if (this.e != null) {
            this.e.quit();
        }
        int v0_6 = this.b;
        if (v0_6 != 0) {
            v0_6.close();
        }
        int v0_7 = this.d;
        if (v0_7 != 0) {
            v0_7.release();
        }
        int v0_1 = this.c;
        if (v0_1 != 0) {
            v0_1.stop();
        }
        this.c = this.a.getMediaProjection(-1, ((android.content.Intent) this.k.clone()));
        this.k(com.yunke.util.g.e(p4), com.yunke.util.g.d(p4), this.i);
        this.q();
        return;
    }

    private void o(android.os.Handler p3)
    {
        this.b.setOnImageAvailableListener(new com.yunke.capture.c(this), p3);
        return;
    }

    private void q()
    {
        Thread v0_0 = this.j;
        if (v0_0 == null) {
            new Thread(new com.yunke.capture.d(this)).start();
            return;
        } else {
            this.o(v0_0);
            return;
        }
    }

    protected void finalize()
    {
        try {
            this.n();
            super.finalize();
            return;
        } catch (Throwable v0) {
            super.finalize();
            throw v0;
        }
    }

    public android.media.Image i()
    {
        return ((android.media.Image) this.g.getAndSet(0));
    }

    public int j()
    {
        return this.i;
    }

    public void n()
    {
        if (this.e != null) {
            this.e.quit();
        }
        android.view.OrientationEventListener v0_9 = this.c;
        if (v0_9 != null) {
            v0_9.stop();
            this.c = 0;
        }
        android.view.OrientationEventListener v0_10 = this.d;
        if (v0_10 != null) {
            v0_10.release();
        }
        android.view.OrientationEventListener v0_1 = this.b;
        if (v0_1 != null) {
            v0_1.close();
        }
        if (this.f != null) {
            this.f.close();
        }
        android.view.OrientationEventListener v0_7 = ((android.media.Image) this.g.getAndSet(0));
        if (v0_7 != null) {
            v0_7.close();
        }
        android.view.OrientationEventListener v0_8 = this.o;
        if (v0_8 != null) {
            v0_8.disable();
        }
        return;
    }

    public void p(int p2)
    {
        if (this.m != p2) {
            this.m = p2;
            int v2_1 = this.l.getResources().getConfiguration().orientation;
            this.n = v2_1;
            int v0_1 = this.m;
            if (v0_1 != 0) {
                v2_1 = v0_1;
            }
            this.m(v2_1);
            return;
        } else {
            return;
        }
    }
}
