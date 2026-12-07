package com.yunke.common.utils;
public final class s {
    public static final int a = 2;
    public static final int b = 3;
    public static final int c = 4;
    public static final int d = 5;
    public static final int e = 6;
    public static final int f = 7;
    public static final int g = 8;
    private static int h = 4;

    static s()
    {
        return;
    }

    private s()
    {
        return;
    }

    public static int a(String p2, String p3)
    {
        if (com.yunke.common.utils.s.h > 3) {
            return 0;
        } else {
            return android.util.Log.d(p2, p3);
        }
    }

    public static int b(String p2, String p3, Throwable p4)
    {
        if (com.yunke.common.utils.s.h > 3) {
            return 0;
        } else {
            return android.util.Log.d(p2, p3, p4);
        }
    }

    public static int c(String p2, String p3)
    {
        if (com.yunke.common.utils.s.h > 6) {
            return 0;
        } else {
            return android.util.Log.e(p2, p3);
        }
    }

    public static int d(String p2, String p3, Throwable p4)
    {
        if (com.yunke.common.utils.s.h > 6) {
            return 0;
        } else {
            return android.util.Log.e(p2, p3, p4);
        }
    }

    public static String e(Throwable p0)
    {
        return android.util.Log.getStackTraceString(p0);
    }

    public static int f(String p2, String p3)
    {
        if (com.yunke.common.utils.s.h > 4) {
            return 0;
        } else {
            return android.util.Log.i(p2, p3);
        }
    }

    public static int g(String p2, String p3, Throwable p4)
    {
        if (com.yunke.common.utils.s.h > 4) {
            return 0;
        } else {
            return android.util.Log.w(p2, p3, p4);
        }
    }

    public static boolean h(String p0, int p1)
    {
        return android.util.Log.isLoggable(p0, p1);
    }

    public static int i(int p0, String p1, String p2)
    {
        return android.util.Log.println(p0, p1, p2);
    }

    public static void j(int p0)
    {
        com.yunke.common.utils.s.h = p0;
        return;
    }

    public static int k(String p2, String p3)
    {
        if (com.yunke.common.utils.s.h > 2) {
            return 0;
        } else {
            return android.util.Log.v(p2, p3);
        }
    }

    public static int l(String p2, String p3, Throwable p4)
    {
        if (com.yunke.common.utils.s.h > 2) {
            return 0;
        } else {
            return android.util.Log.v(p2, p3, p4);
        }
    }

    public static int m(String p2, String p3)
    {
        if (com.yunke.common.utils.s.h > 5) {
            return 0;
        } else {
            return android.util.Log.w(p2, p3);
        }
    }

    public static int n(String p2, String p3, Throwable p4)
    {
        if (com.yunke.common.utils.s.h > 5) {
            return 0;
        } else {
            return android.util.Log.w(p2, p3, p4);
        }
    }

    public static int o(String p2, Throwable p3)
    {
        if (com.yunke.common.utils.s.h > 5) {
            return 0;
        } else {
            return android.util.Log.w(p2, p3);
        }
    }
}
