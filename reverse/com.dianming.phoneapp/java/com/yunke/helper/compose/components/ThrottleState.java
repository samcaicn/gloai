package com.yunke.helper.compose.components;
public final class ThrottleState {
    public static final int b = 8;
    private long a;

    static ThrottleState()
    {
        return;
    }

    public ThrottleState()
    {
        return;
    }

    public static synthetic boolean d(com.yunke.helper.compose.components.ThrottleState p0, long p1, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 500;
        }
        return p0.c(p1);
    }

    public final long a()
    {
        return this.a;
    }

    public final void b(long p1)
    {
        this.a = p1;
        return;
    }

    public final boolean c(long p5)
    {
        long v0 = System.currentTimeMillis();
        if ((v0 - this.a) < p5) {
            return 0;
        } else {
            this.a = v0;
            return 1;
        }
    }
}
