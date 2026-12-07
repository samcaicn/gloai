package com.yunke.live.business.hook.image;
public final class e {
    public static final com.yunke.live.business.hook.image.e a;
    public static volatile byte[] b;
    public static volatile int c;
    public static volatile int d;

    static e()
    {
        com.yunke.live.business.hook.image.e.a = new com.yunke.live.business.hook.image.e();
        return;
    }

    private e()
    {
        return;
    }

    public final void a(byte[] p1, int p2, int p3)
    {
        com.yunke.live.business.hook.image.e.b = p1;
        com.yunke.live.business.hook.image.e.c = p2;
        com.yunke.live.business.hook.image.e.d = p3;
        return;
    }
}
