package com.yunke.helper;
public class CaptureScreenService extends android.app.Service {
    private static final String l = "CaptureScreenService";
    public static int m;
    public static android.content.Intent n;
    public static android.media.projection.MediaProjectionManager o;
    private java.text.SimpleDateFormat a;
    private String b;
    private String c;
    private String d;
    private android.media.projection.MediaProjection e;
    private android.hardware.display.VirtualDisplay f;
    private android.view.WindowManager g;
    private int h;
    private int i;
    private android.media.ImageReader j;
    private int k;

    static CaptureScreenService()
    {
        return;
    }

    public CaptureScreenService()
    {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        return;
    }

    static bridge synthetic void a(com.yunke.helper.CaptureScreenService p0)
    {
        p0.h();
        return;
    }

    static bridge synthetic void b(com.yunke.helper.CaptureScreenService p0)
    {
        p0.j();
        return;
    }

    private void c()
    {
        android.media.ImageReader v0_3 = new java.text.SimpleDateFormat("yyyy_MM_dd_hh_mm_ss");
        this.a = v0_3;
        this.b = v0_3.format(new java.util.Date());
        android.media.ImageReader v0_1 = new StringBuilder();
        v0_1.append(android.os.Environment.getExternalStorageDirectory().getPath());
        v0_1.append("/Pictures/");
        this.c = v0_1.toString();
        android.media.ImageReader v0_5 = new StringBuilder();
        v0_5.append(this.c);
        v0_5.append(this.b);
        v0_5.append(".png");
        this.d = v0_5.toString();
        com.yunke.helper.CaptureScreenService.o = ((android.media.projection.MediaProjectionManager) this.getApplication().getSystemService("media_projection"));
        this.g = ((android.view.WindowManager) this.getApplication().getSystemService("window"));
        android.media.ImageReader v0_14 = new android.util.DisplayMetrics();
        this.g.getDefaultDisplay().getRealMetrics(v0_14);
        int v1_13 = v0_14.widthPixels;
        this.h = v1_13;
        int v2 = v0_14.heightPixels;
        this.i = v2;
        this.k = v0_14.densityDpi;
        this.j = android.media.ImageReader.newInstance(v1_13, v2, 1, 2);
        return;
    }

    private void d(android.graphics.Bitmap p15, String p16)
    {
        java.util.List v0_1 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_SEND_KEYS_NEWS);
        int v2 = 0;
        while (v2 < v0_1.size()) {
            android.graphics.Bitmap v3_0 = new android.graphics.Rect();
            boolean v4_1 = ((android.view.accessibility.AccessibilityNodeInfo) v0_1.get(v2));
            v4_1.getBoundsInScreen(v3_0);
            String v6_0 = "send";
            if ((v4_1.getParent() != null) && ((v4_1.getParent().getChildCount() > 0) && (v4_1.getParent().getChild(0).getClassName().equals(android.widget.ImageView.getName())))) {
                v6_0 = "receive";
            }
            int v8 = v3_0.left;
            int v9 = v3_0.top;
            this.e(android.graphics.Bitmap.createBitmap(p15, v8, v9, (v3_0.right - v8), (v3_0.bottom - v9), 0, 0), String.format("%s%s_%s.png", new Object[] {p16, Integer.valueOf(v2), v6_0})));
            v2++;
        }
        return;
    }

    private void e(android.graphics.Bitmap p4, String p5)
    {
        try {
            if (p4 != null) {
                android.graphics.Bitmap$CompressFormat v0_1 = new java.io.File(p5);
                if (!v0_1.exists()) {
                    v0_1.createNewFile();
                }
                java.io.FileOutputStream v1_2 = new java.io.FileOutputStream(v0_1);
                p4.compress(android.graphics.Bitmap$CompressFormat.PNG, 100, v1_2);
                v1_2.flush();
                v1_2.close();
                com.yunke.common.utils.m.D(this, p5);
            }
        } catch (java.io.IOException) {
        }
        return;
    }

    public static void g(android.content.Context p2)
    {
        if (p2 != null) {
            p2.startService(new android.content.Intent(p2, com.yunke.helper.CaptureScreenService));
        }
        return;
    }

    private void h()
    {
        this.b = this.a.format(new java.util.Date());
        android.media.Image v0_3 = this.j.acquireLatestImage();
        android.graphics.Bitmap v1_1 = v0_3.getWidth();
        String v2_0 = v0_3.getHeight();
        String v3_0 = v0_3.getPlanes();
        Object[] v5_1 = v3_0[0].getBuffer();
        String v6_1 = v3_0[0].getPixelStride();
        String v3_6 = android.graphics.Bitmap.createBitmap((((v3_0[0].getRowStride() - (v6_1 * v1_1)) / v6_1) + v1_1), v2_0, android.graphics.Bitmap$Config.ARGB_8888);
        v3_6.copyPixelsFromBuffer(v5_1);
        String.format("%s ,%s", new Object[] {Integer.valueOf(v3_6.getWidth()), Integer.valueOf(v3_6.getHeight())}));
        android.graphics.Bitmap v1_3 = android.graphics.Bitmap.createBitmap(v3_6, 0, 0, v1_1, v2_0);
        String.format("%s ,%s", new Object[] {Integer.valueOf(v1_3.getWidth()), Integer.valueOf(v1_3.getHeight())}));
        String v2_5 = new StringBuilder();
        v2_5.append(this.c);
        v2_5.append(this.b);
        this.d(v1_3, v2_5.toString());
        v0_3.close();
        return;
    }

    private void j()
    {
        int v0_0 = this.f;
        if (v0_0 != 0) {
            v0_0.release();
            this.f = 0;
            return;
        } else {
            return;
        }
    }

    private void k()
    {
        int v0_0 = this.e;
        if (v0_0 != 0) {
            v0_0.stop();
            this.e = 0;
        }
        return;
    }

    private void l()
    {
        this.f = this.e.createVirtualDisplay("screen-mirror", this.h, this.i, this.k, 16, this.j.getSurface(), 0, 0);
        return;
    }

    public void f()
    {
        com.yunke.helper.CaptureScreenService.n = com.yunke.helper.d.a().b();
        com.yunke.helper.CaptureScreenService.m = com.yunke.helper.d.a().d();
        android.media.projection.MediaProjection v0_2 = com.yunke.helper.d.a().c();
        com.yunke.helper.CaptureScreenService.o = v0_2;
        this.e = v0_2.getMediaProjection(com.yunke.helper.CaptureScreenService.m, com.yunke.helper.CaptureScreenService.n);
        return;
    }

    public void i()
    {
        if (this.e == null) {
            this.f();
            this.l();
            return;
        } else {
            this.l();
            return;
        }
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onCreate()
    {
        super.onCreate();
        this.c();
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        this.k();
        return;
    }

    public int onStartCommand(android.content.Intent p5, int p6, int p7)
    {
        if (com.yunke.helper.d.a().b() != null) {
            this.i();
            new android.os.Handler().postDelayed(new com.yunke.helper.CaptureScreenService$a(this), 500);
        }
        return super.onStartCommand(p5, p6, p7);
    }
}
