package com.yunke.common.utils;
public class h0 {
    private static final com.yunke.common.utils.h0 b;
    private java.util.HashMap a;

    static h0()
    {
        com.yunke.common.utils.h0.b = new com.yunke.common.utils.h0();
        return;
    }

    private h0()
    {
        this.a = new java.util.HashMap();
        return;
    }

    public static com.yunke.common.utils.h0 b()
    {
        return com.yunke.common.utils.h0.b;
    }

    public boolean a(com.yunke.common.utils.i0 p8)
    {
        long v5_0;
        Long v0_0 = System.currentTimeMillis();
        java.util.HashMap v2_4 = ((Long) this.a.get(p8));
        long v3 = p8.b();
        if (v2_4 != null) {
            v5_0 = v2_4.longValue();
        } else {
            v5_0 = 0;
        }
        if ((v0_0 - v5_0) <= v3) {
            return 0;
        } else {
            this.a.put(p8, Long.valueOf(v0_0));
            return 1;
        }
    }

    public long c(com.yunke.common.utils.i0 p8)
    {
        long v5_0;
        Long v2_2 = ((Long) this.a.get(p8));
        long v3_3 = (p8.b() - System.currentTimeMillis());
        if (v2_2 != null) {
            v5_0 = v2_2.longValue();
        } else {
            v5_0 = 0;
        }
        long v3_1 = ((v3_3 + v5_0) / 1000);
        if (v3_1 >= 0) {
            return v3_1;
        } else {
            return 0;
        }
    }
}
