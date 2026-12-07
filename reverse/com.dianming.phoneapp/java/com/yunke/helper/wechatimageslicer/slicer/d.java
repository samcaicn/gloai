package com.yunke.helper.wechatimageslicer.slicer;
public abstract class d {
    private static final int e = 667;
    private static final int f = 24;
    private android.graphics.Bitmap a;
    private com.yunke.helper.wechatimageslicer.slicer.d$a b;
    private int c;
    private int d;

    protected d()
    {
        int v0_2 = this.j();
        int v1_2 = this.k();
        this.c = ((v0_2 * 667) + ((v0_2 - 1) * 24));
        this.d = ((v1_2 * 667) + ((v1_2 - 1) * 24));
        return;
    }

    public static synthetic void a(com.yunke.helper.wechatimageslicer.slicer.d p1, java.util.List p2)
    {
        com.yunke.helper.wechatimageslicer.slicer.d$a v0 = p1.b;
        if (v0 != null) {
            if (p2 == null) {
                v0.a();
            } else {
                v0.b(p1.a, p2);
                return;
            }
        }
        return;
    }

    public static synthetic java.util.List b(com.yunke.helper.wechatimageslicer.slicer.d p0, android.graphics.Bitmap p1)
    {
        return p0.g(p1);
    }

    public static synthetic void c(com.yunke.helper.wechatimageslicer.slicer.d p0, Throwable p1)
    {
        p0.getClass();
        p1.getClass();
        com.yunke.helper.wechatimageslicer.slicer.d$a v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.a();
        }
        return;
    }

    private int f(int p7, int p8)
    {
        double v0_3 = ((((double) this.h()) * 4607182418800017408) / ((double) this.i()));
        double v4_1 = ((((double) p7) * 4607182418800017408) / ((double) p8));
        if (v0_3 >= v4_1) {
            if (v0_3 <= v4_1) {
                return 0;
            } else {
                return -1;
            }
        } else {
            return 1;
        }
    }

    private java.util.List g(android.graphics.Bitmap p13)
    {
        int v0_0 = p13.getWidth();
        int v1_2 = p13.getHeight();
        int v2 = this.j();
        int v3 = this.k();
        java.util.ArrayList v5_2 = this.c;
        int v4_0 = ((v0_0 * 667) / v5_2);
        int v7_0 = this.d;
        int v6_1 = ((v1_2 * 667) / v7_0);
        int v0_2 = ((v0_0 * 24) / v5_2);
        int v1_1 = ((v1_2 * 24) / v7_0);
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        int v8 = 0;
        while (v8 < v3) {
            int v9 = 0;
            while (v9 < v2) {
                v5_1.add(android.graphics.Bitmap.createBitmap(p13, ((v4_0 + v0_2) * v9), ((v6_1 + v1_1) * v8), v4_0, v6_1));
                v9++;
            }
            v8++;
        }
        return v5_1;
    }

    public final int d(int p3, int p4)
    {
        int v0 = this.f(p3, p4);
        if ((v0 == -1) || (v0 == 0)) {
            return p3;
        } else {
            if (v0 == 1) {
                return ((p4 * this.h()) / this.i());
            } else {
                return 0;
            }
        }
    }

    public final int e(int p3, int p4)
    {
        int v0 = this.f(p3, p4);
        if (v0 == -1) {
            return ((p3 * this.i()) / this.h());
        } else {
            if ((v0 == 0) || (v0 == 1)) {
                return p4;
            } else {
                return 0;
            }
        }
    }

    public final int h()
    {
        return this.c;
    }

    public final int i()
    {
        return this.d;
    }

    protected abstract int j();

    protected abstract int k();

    public final com.yunke.helper.wechatimageslicer.slicer.d l(com.yunke.helper.wechatimageslicer.slicer.d$a p1)
    {
        this.b = p1;
        return this;
    }

    public final com.yunke.helper.wechatimageslicer.slicer.d m(android.graphics.Bitmap p1)
    {
        this.a = p1;
        return this;
    }

    public final void n()
    {
        io.reactivex.rxjava3.core.i0.H3(this.a).X3(new com.yunke.helper.wechatimageslicer.slicer.a(this)).o6(io.reactivex.rxjava3.schedulers.b.a()).z4(io.reactivex.rxjava3.android.schedulers.b.d()).l6(new com.yunke.helper.wechatimageslicer.slicer.b(this), new com.yunke.helper.wechatimageslicer.slicer.c(this));
        return;
    }
}
