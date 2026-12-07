package com.yunke.rpa.capture;
public class k {
    private static final String l = "k";
    private static com.yunke.rpa.capture.k m;
    private android.content.Context a;
    private com.yunke.rpa.capture.ScreenCaptureIntent b;
    private android.media.projection.MediaProjectionManager c;
    private android.media.projection.MediaProjection d;
    private android.media.ImageReader e;
    private android.hardware.display.VirtualDisplay f;
    private volatile android.os.Looper g;
    private volatile android.media.Image h;
    private volatile java.util.concurrent.atomic.AtomicReference i;
    private Thread j;
    private boolean k;

    static k()
    {
        return;
    }

    private k(android.content.Context p2)
    {
        this.i = new java.util.concurrent.atomic.AtomicReference();
        this.k = 0;
        this.a = p2;
        return;
    }

    public static synthetic void a(com.yunke.rpa.capture.k p1)
    {
        p1.getClass();
        android.os.Looper.prepare();
        p1.g = android.os.Looper.myLooper();
        p1.u(new android.os.Handler());
        android.os.Looper.loop();
        return;
    }

    public static synthetic void b(com.yunke.rpa.capture.k p0, java.util.concurrent.atomic.AtomicReference p1, android.content.Context p2, java.io.File p3, java.util.concurrent.CountDownLatch p4)
    {
        p1.set(p0.q(p2, p3));
        p4.countDown();
        return;
    }

    public static synthetic void c(com.yunke.rpa.capture.k p0, java.util.concurrent.atomic.AtomicReference p1, android.content.Context p2, java.util.concurrent.CountDownLatch p3)
    {
        p1.set(p0.r(p2));
        p3.countDown();
        return;
    }

    public static synthetic void d(com.yunke.rpa.capture.k p2, android.media.ImageReader p3)
    {
        p2.getClass();
        try {
            android.media.Image v0_2 = ((android.media.Image) p2.i.getAndSet(0));
        } catch (java.util.concurrent.atomic.AtomicReference v2_2) {
            v2_2.toString();
            return;
        }
        if (v0_2 != null) {
            v0_2.close();
        }
        p2.i.set(p3.acquireLatestImage());
        return;
    }

    public static synthetic void e(com.yunke.rpa.capture.k p0, java.util.concurrent.atomic.AtomicReference p1, java.util.concurrent.CountDownLatch p2)
    {
        p1.set(p0.f());
        p2.countDown();
        return;
    }

    private android.media.Image k()
    {
        return 0;
    }

    public static com.yunke.rpa.capture.k p(android.content.Context p2)
    {
        if (com.yunke.rpa.capture.k.m == null) {
            if (com.yunke.rpa.capture.k.m == null) {
                com.yunke.rpa.capture.k.m = new com.yunke.rpa.capture.k(p2);
            }
        }
        return com.yunke.rpa.capture.k.m;
    }

    private void t()
    {
        android.hardware.display.VirtualDisplay v0_10 = ((android.media.projection.MediaProjectionManager) this.a.getSystemService("media_projection"));
        this.c = v0_10;
        if (this.d == null) {
            this.d = v0_10.getMediaProjection(-1, ((android.content.Intent) this.b.e().clone()));
        }
        if (this.g != null) {
            this.g.quit();
        }
        android.hardware.display.VirtualDisplay v0_4 = this.e;
        if (v0_4 != null) {
            v0_4.close();
        }
        android.hardware.display.VirtualDisplay v0_5 = this.f;
        if (v0_5 != null) {
            v0_5.release();
        }
        if (this.d == null) {
            this.d = this.c.getMediaProjection(-1, ((android.content.Intent) this.b.e().clone()));
        }
        this.e = android.media.ImageReader.newInstance(com.blankj.utilcode.util.g1.i(), com.blankj.utilcode.util.g1.g(), 1, 3);
        this.f = this.d.createVirtualDisplay(com.yunke.rpa.capture.k.l, com.blankj.utilcode.util.g1.i(), com.blankj.utilcode.util.g1.g(), com.blankj.utilcode.util.g1.f(), 16, this.e.getSurface(), 0, 0);
        this.v();
        return;
    }

    private void u(android.os.Handler p3)
    {
        this.e.setOnImageAvailableListener(new com.yunke.rpa.capture.d(this), p3);
        return;
    }

    private void v()
    {
        Thread v0_1 = new Thread(new com.yunke.rpa.capture.e(this));
        this.j = v0_1;
        v0_1.start();
        return;
    }

    public static android.graphics.Bitmap w(android.media.Image p6)
    {
        int v0_4 = p6.getPlanes()[0];
        java.nio.ByteBuffer v2 = v0_4.getBuffer();
        v2.position(0);
        android.graphics.Bitmap v3_3 = v0_4.getPixelStride();
        int v0_2 = (v0_4.getRowStride() - (p6.getWidth() * v3_3));
        android.graphics.Bitmap v3_2 = android.graphics.Bitmap.createBitmap((p6.getWidth() + (v0_2 / v3_3)), p6.getHeight(), android.graphics.Bitmap$Config.ARGB_8888);
        v3_2.copyPixelsFromBuffer(v2);
        if (v0_2 != 0) {
            return android.graphics.Bitmap.createBitmap(v3_2, 0, 0, p6.getWidth(), p6.getHeight());
        } else {
            return v3_2;
        }
    }

    public declared_synchronized android.media.Image f()
    {
        if (this.c == null) {
            this.t();
        }
        this.j.isInterrupted();
        while (!this.j.isInterrupted()) {
            if (!this.k) {
                android.media.Image v0_4 = ((android.media.Image) this.i.getAndSet(0));
                if (v0_4 != null) {
                    if (this.h != null) {
                        this.h.close();
                    }
                    this.h = v0_4;
                    return v0_4;
                }
            } else {
                break;
            }
        }
        return 0;
    }

    public void finalize()
    {
        try {
            this.s();
            try {
                super.finalize();
                return;
            } catch (Throwable v0_1) {
                throw new RuntimeException(v0_1);
            }
        } catch (Throwable v0_0) {
            try {
                super.finalize();
                throw v0_0;
            } catch (Throwable v0_2) {
                throw new RuntimeException(v0_2);
            }
        }
        super.finalize();
        return;
    }

    public android.graphics.Bitmap g(android.content.Context p7)
    {
        this.k = 0;
        java.util.concurrent.ExecutorService v0_1 = java.util.concurrent.Executors.newSingleThreadExecutor();
        java.util.concurrent.CountDownLatch v1_1 = new java.util.concurrent.CountDownLatch(1);
        java.util.concurrent.atomic.AtomicReference v3_1 = new java.util.concurrent.atomic.AtomicReference(0);
        v0_1.submit(new com.yunke.rpa.capture.f(this, v3_1, p7, v1_1));
        try {
            v1_1.await(5, java.util.concurrent.TimeUnit.SECONDS);
        } catch (android.graphics.Bitmap v7_2) {
            v0_1.shutdown();
            this.k = 1;
            throw v7_2;
        }
        v0_1.shutdown();
        this.k = 1;
        return ((android.graphics.Bitmap) v3_1.get());
    }

    public android.media.Image h(boolean p6, android.content.Context p7)
    {
        this.k = 0;
        android.media.Image v6_2 = java.util.concurrent.Executors.newSingleThreadExecutor();
        android.media.Image v7_4 = new java.util.concurrent.CountDownLatch(1);
        java.util.concurrent.atomic.AtomicReference v1_1 = new java.util.concurrent.atomic.AtomicReference(0);
        v6_2.submit(new com.yunke.rpa.capture.g(this, v1_1, v7_4));
        try {
            if (!v7_4.await(5, java.util.concurrent.TimeUnit.SECONDS)) {
                v1_1.set(this.k());
            }
        } catch (android.media.Image v7_1) {
            v6_2.shutdown();
            this.k = 1;
            throw v7_1;
        }
        v6_2.shutdown();
        this.k = 1;
        return ((android.media.Image) v1_1.get());
    }

    public android.graphics.Bitmap i(android.content.Context p9, java.io.File p10)
    {
        java.util.concurrent.ExecutorService v1 = java.util.concurrent.Executors.newSingleThreadExecutor();
        java.util.concurrent.CountDownLatch v7_1 = new java.util.concurrent.CountDownLatch(1);
        java.util.concurrent.atomic.AtomicReference v4_1 = new java.util.concurrent.atomic.AtomicReference(0);
        v1.submit(new com.yunke.rpa.capture.c(this, v4_1, p9, p10, v7_1));
        try {
            v7_1.await(5, java.util.concurrent.TimeUnit.SECONDS);
        } catch (Exception) {
        } catch (Throwable v0_0) {
            android.graphics.Bitmap v9_2 = v0_0;
            v1.shutdown();
            throw v9_2;
        }
        v1.shutdown();
        return ((android.graphics.Bitmap) v4_1.get());
    }

    public boolean j()
    {
        int v0_0 = this.b;
        if ((v0_0 != 0) && ((v0_0.f() == -1) && (this.b.e() != null))) {
            return 1;
        } else {
            return 0;
        }
    }

    public java.io.File l(android.content.Context p5)
    {
        java.io.File v0 = 0;
        java.io.File v2_3 = new StringBuilder();
        v2_3.append("/storage/emulated/0/Android/yunke/");
        v2_3.append(p5.getPackageName());
        v2_3.append("/captureScreen/");
        java.io.File v1_1 = new java.io.File(v2_3.toString());
        if (!v1_1.exists()) {
            v1_1.mkdirs();
        }
        java.io.File v2_2 = new java.io.File(v1_1, "wxzYourFileName.webp");
        try {
            v2_2.toString();
            return v2_2;
        } catch (Exception v5_4) {
            v0 = v2_2;
            v5_4.toString();
            return v0;
        }
    }

    public java.io.File m(android.content.Context p5, String p6)
    {
        java.io.File v0 = 0;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("/storage/emulated/0/Android/yunke/");
        v2_1.append(p5.getPackageName());
        v2_1.append("/captureScreen/");
        java.io.File v1_1 = new java.io.File(v2_1.toString());
        if (!v1_1.exists()) {
            v1_1.mkdirs();
        }
        Exception v5_4 = new java.io.File(v1_1, p6);
        try {
            v5_4.toString();
            return v5_4;
        } catch (Exception v6_1) {
            v0 = v5_4;
            Exception v5_5 = v6_1;
            v5_5.toString();
            return v0;
        }
    }

    public void n(java.io.File p4)
    {
        try {
            if (android.os.Build$VERSION.SDK_INT >= 30) {
                com.yunke.util.j.a("ImageUtils", "AccessibilityService====0000");
                java.util.concurrent.Executor v1_5 = com.dianming.phoneapp.MyAccessibilityService.Companion;
                if (v1_5.b() != null) {
                    com.yunke.util.j.a("ImageUtils", "AccessibilityService====111");
                    com.yunke.rpa.capture.b.a(v1_5.b(), 0, com.yunke.rpa.capture.a.a(v1_5.b().getApplicationContext()), new com.yunke.rpa.capture.k$a(this, p4));
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public String o(android.content.Context p6)
    {
        android.net.Uri v2_4 = new StringBuilder();
        v2_4.append("/storage/emulated/0/Android/yunke/");
        v2_4.append(p6.getPackageName());
        v2_4.append("/.captureScreen/");
        android.os.Bundle v1_1 = new java.io.File(v2_4.toString());
        if (!v1_1.exists()) {
            v1_1.mkdirs();
        }
        String v3_1 = new StringBuilder();
        v3_1.append(v1_1.getAbsolutePath());
        v3_1.append(java.io.File.separator);
        v3_1.append("yourFileName.jpg");
        String v0_1 = v3_1.toString();
        android.os.Bundle v1_5 = new android.os.Bundle();
        v1_5.putString("path", v0_1);
        p6.getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider"), "captureScreen", 0, v1_5);
        return v0_1;
    }

    public android.graphics.Bitmap q(android.content.Context p3, java.io.File p4)
    {
        p3 = 0;
        if (p4 != null) {
            try {
                Thread.sleep(3000);
            } catch (Exception) {
                return p3;
            }
            if (!p4.exists()) {
                p4.toString();
                return p3;
            } else {
                p3 = android.graphics.BitmapFactory.decodeFile(p4.getAbsolutePath());
                return p3;
            }
        } else {
            return 0;
        }
    }

    public android.graphics.Bitmap r(android.content.Context p4)
    {
        try {
            android.graphics.Bitmap v4_4 = this.o(p4);
        } catch (Exception) {
            return 0;
        }
        if (!android.text.TextUtils.isEmpty(v4_4)) {
            Thread.sleep(3000);
            java.io.File v1_3 = new java.io.File(v4_4);
            if (!v1_3.exists()) {
                return 0;
            } else {
                return android.graphics.BitmapFactory.decodeFile(v1_3.getAbsolutePath());
            }
        } else {
            return 0;
        }
    }

    public void s()
    {
        if (this.g != null) {
            this.g.quit();
        }
        android.media.Image v0_8 = this.d;
        if (v0_8 != null) {
            v0_8.stop();
        }
        android.media.Image v0_9 = this.f;
        if (v0_9 != null) {
            v0_9.release();
        }
        android.media.Image v0_1 = this.e;
        if (v0_1 != null) {
            v0_1.close();
        }
        if (this.h != null) {
            this.h.close();
        }
        android.media.Image v0_7 = ((android.media.Image) this.i.getAndSet(0));
        if (v0_7 != null) {
            v0_7.close();
        }
        return;
    }

    public void x(com.yunke.rpa.capture.ScreenCaptureIntent p1)
    {
        this.b = p1;
        return;
    }
}
