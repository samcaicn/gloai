package com.yunke.base.probe;
public final class k {
    public static final com.yunke.base.probe.k a;
    public static volatile boolean b;
    public static volatile long c;
    public static volatile long d;
    public static volatile long e;

    static k()
    {
        com.yunke.base.probe.k.a = new com.yunke.base.probe.k();
        com.yunke.base.probe.k.c = 5000;
        com.yunke.base.probe.k.d = 60000;
        return;
    }

    private k()
    {
        return;
    }

    public static synthetic void e(com.yunke.base.probe.k p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.d(p1);
        return;
    }

    public final long a()
    {
        return com.yunke.base.probe.k.c;
    }

    public final long b()
    {
        return com.yunke.base.probe.k.d;
    }

    public final boolean c()
    {
        return com.yunke.base.probe.k.b;
    }

    public final void d(boolean p5)
    {
        long v0_0 = System.currentTimeMillis();
        if ((p5 != 0) || ((v0_0 - com.yunke.base.probe.k.e) >= 1000)) {
            com.yunke.base.probe.k.e = v0_0;
            try {
                int v5_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
                com.yunke.base.probe.k.b = v5_4.getBoolean("app_enable_live_probe", 0);
                com.yunke.base.probe.k.c = kotlin.ranges.a.e(((long) v5_4.getInt("app_live_probe_pixel_interval", 5000)), 1000);
                com.yunke.base.probe.k.d = kotlin.ranges.a.e(((long) v5_4.getInt("app_live_probe_shot_interval", 60000)), 5000);
                return;
            } catch (Throwable) {
                com.yunke.base.probe.k.b = 0;
                return;
            }
        } else {
            return;
        }
    }

    public final void f(boolean p2)
    {
        try {
            com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().putBoolean("app_enable_live_probe", p2);
            com.yunke.base.probe.k.b = p2;
            com.yunke.base.probe.k.e = System.currentTimeMillis();
        } catch (Throwable) {
        }
        return;
    }

    public final void g(long p3, long p5)
    {
        try {
            long v2_6 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
            v2_6.putInt("app_live_probe_pixel_interval", ((int) p3));
            v2_6.putInt("app_live_probe_shot_interval", ((int) p5));
            com.yunke.base.probe.k.c = kotlin.ranges.a.e(p3, 1000);
            com.yunke.base.probe.k.d = kotlin.ranges.a.e(p5, 5000);
        } catch (Throwable) {
        }
        return;
    }
}
