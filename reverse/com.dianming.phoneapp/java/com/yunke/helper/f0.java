package com.yunke.helper;
public class f0 {
    private static final int a = 1000;
    private static long b;

    public f0()
    {
        return;
    }

    public static boolean a()
    {
        int v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.f0.b) < 1000) {
            return 0;
        } else {
            com.yunke.helper.f0.b = v0_0;
            return 1;
        }
    }

    public static boolean b(int p6)
    {
        long v0 = System.currentTimeMillis();
        if ((v0 - com.yunke.helper.f0.b) < ((long) p6)) {
            return 0;
        } else {
            com.yunke.helper.f0.b = v0;
            return 1;
        }
    }
}
