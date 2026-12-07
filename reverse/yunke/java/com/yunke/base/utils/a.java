package com.yunke.base.utils;
public final class a {
    public static final com.yunke.base.utils.a a;
    public static volatile boolean b;
    public static float c;
    public static float d;
    public static float e;
    public static float f;
    public static long g;

    static a()
    {
        com.yunke.base.utils.a.a = new com.yunke.base.utils.a();
        return;
    }

    private a()
    {
        return;
    }

    public final void a()
    {
        this.g(k4.b.b(com.yunke.base.utils.a.c), k4.b.b(com.yunke.base.utils.a.d), k4.b.b(com.yunke.base.utils.a.e), k4.b.b(com.yunke.base.utils.a.f), kotlin.ranges.a.e((android.os.SystemClock.uptimeMillis() - com.yunke.base.utils.a.g), 50));
        return;
    }

    public final boolean b(String p1)
    {
        if (com.yunke.base.utils.DeviceBrandUtil.a.k()) {
            com.yunke.base.utils.RootUtils.i(p1);
            return 1;
        } else {
            return 0;
        }
    }

    public final void c()
    {
        com.yunke.base.utils.a.b = 0;
        com.yunke.base.utils.a.c = 0;
        com.yunke.base.utils.a.d = 0;
        com.yunke.base.utils.a.e = 0;
        com.yunke.base.utils.a.f = 0;
        com.yunke.base.utils.a.g = 0;
        return;
    }

    public final declared_synchronized void d(float p2, float p3)
    {
        com.yunke.base.utils.a.b = 1;
        com.yunke.base.utils.a.c = p2;
        com.yunke.base.utils.a.d = p3;
        com.yunke.base.utils.a.e = p2;
        com.yunke.base.utils.a.f = p3;
        com.yunke.base.utils.a.g = android.os.SystemClock.uptimeMillis();
        return;
    }

    public final declared_synchronized void e()
    {
        if (com.yunke.base.utils.a.b) {
            this.a();
            this.c();
            return;
        } else {
            return;
        }
    }

    public final declared_synchronized void f(float p2, float p3)
    {
        if (com.yunke.base.utils.a.b) {
            com.yunke.base.utils.a.e = p2;
            com.yunke.base.utils.a.f = p3;
            this.a();
            this.c();
            return;
        } else {
            return;
        }
    }

    public final void g(int p3, int p4, int p5, int p6, long p7)
    {
        long v7_1 = kotlin.ranges.a.e(p7, 50);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("input swipe ");
        v0_2.append(p3);
        v0_2.append(" ");
        v0_2.append(p4);
        v0_2.append(" ");
        v0_2.append(p5);
        v0_2.append(" ");
        v0_2.append(p6);
        v0_2.append(" ");
        v0_2.append(v7_1);
        this.b(v0_2.toString());
        return;
    }

    public final declared_synchronized void h(float p2, float p3)
    {
        if (com.yunke.base.utils.a.b) {
            com.yunke.base.utils.a.e = p2;
            com.yunke.base.utils.a.f = p3;
            return;
        } else {
            return;
        }
    }
}
