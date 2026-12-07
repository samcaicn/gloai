package com.yunke.helper;
public class w0 {
    private static final com.yunke.common.thread.c a;
    private static final android.os.Handler b;
    private static int c;

    static w0()
    {
        com.yunke.helper.w0.a = new com.yunke.common.thread.c();
        com.yunke.helper.w0.b = new android.os.Handler(android.os.Looper.getMainLooper());
        com.yunke.helper.w0.c = com.yunke.common.utils.b0.e("key_uikit_base_sleep_duration", 200);
        return;
    }

    public w0()
    {
        return;
    }

    public static com.yunke.common.thread.c a()
    {
        return com.yunke.helper.w0.a;
    }

    public static int b(android.content.Context p1, int p2)
    {
        return ((int) android.util.TypedValue.applyDimension(1, ((float) p2), p1.getResources().getDisplayMetrics()));
    }

    public static int c()
    {
        return com.yunke.helper.w0.c;
    }

    public static void d(Runnable p1)
    {
        com.yunke.helper.w0.b.post(p1);
        return;
    }

    public static void e(long p1, Runnable p3)
    {
        com.yunke.helper.w0.b.postDelayed(p3, p1);
        return;
    }

    public static void f(int p1)
    {
        com.yunke.helper.w0.c = p1;
        com.yunke.common.utils.b0.q("key_uikit_base_sleep_duration", p1);
        return;
    }

    public static void g()
    {
        try {
            com.yunke.helper.action.H.getInstance().updateOpreateTimeForward(((long) com.yunke.helper.w0.c));
            Thread.sleep(((long) com.yunke.helper.w0.c));
        } catch (InterruptedException) {
        }
        return;
    }

    public static void h(long p1)
    {
        try {
            com.yunke.helper.action.H.getInstance().updateOpreateTimeForward(p1);
            Thread.sleep(p1);
        } catch (InterruptedException) {
        }
        return;
    }

    public static void i()
    {
        try {
            com.yunke.helper.action.H.getInstance().updateOpreateTimeForward((((long) com.yunke.helper.w0.c) * 2));
            Thread.sleep((((long) com.yunke.helper.w0.c) * 2));
        } catch (InterruptedException) {
        }
        return;
    }

    public static void j()
    {
        try {
            com.yunke.helper.action.H.getInstance().updateOpreateTimeForward((((long) com.yunke.helper.w0.c) * 5));
            Thread.sleep((((long) com.yunke.helper.w0.c) * 5));
        } catch (InterruptedException) {
        }
        return;
    }
}
