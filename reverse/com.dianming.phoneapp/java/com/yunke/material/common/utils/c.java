package com.yunke.material.common.utils;
public class c {
    private static final com.yunke.material.common.utils.c b;
    private java.util.HashMap a;

    static c()
    {
        com.yunke.material.common.utils.c.b = new com.yunke.material.common.utils.c();
        return;
    }

    private c()
    {
        this.a = new java.util.HashMap();
        return;
    }

    public static com.yunke.material.common.utils.c b()
    {
        return com.yunke.material.common.utils.c.b;
    }

    public boolean a(com.yunke.material.common.utils.d p8)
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
}
