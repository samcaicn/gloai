package com.yunke.helper.utils;
public final class ClickDebouncer {
    public static final com.yunke.helper.utils.ClickDebouncer a;
    private static long b;
    public static final int c;

    static ClickDebouncer()
    {
        com.yunke.helper.utils.ClickDebouncer.a = new com.yunke.helper.utils.ClickDebouncer();
        com.yunke.helper.utils.ClickDebouncer.c = 8;
        return;
    }

    private ClickDebouncer()
    {
        return;
    }

    public final boolean a()
    {
        int v0_0 = android.os.SystemClock.elapsedRealtime();
        if ((v0_0 - com.yunke.helper.utils.ClickDebouncer.b) <= 800) {
            return 0;
        } else {
            com.yunke.helper.utils.ClickDebouncer.b = v0_0;
            return 1;
        }
    }
}
