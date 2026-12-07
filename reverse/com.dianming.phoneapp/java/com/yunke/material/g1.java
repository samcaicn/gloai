package com.yunke.material;
public class g1 {
    private static final com.yunke.common.thread.c a;
    private static final android.os.Handler b;

    static g1()
    {
        com.yunke.material.g1.a = new com.yunke.common.thread.c();
        com.yunke.material.g1.b = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public g1()
    {
        return;
    }

    public static com.yunke.common.thread.c a()
    {
        return com.yunke.material.g1.a;
    }

    public static int b(android.content.Context p1, int p2)
    {
        return ((int) android.util.TypedValue.applyDimension(1, ((float) p2), p1.getResources().getDisplayMetrics()));
    }

    public static void c(Runnable p1)
    {
        com.yunke.material.g1.b.post(p1);
        return;
    }

    public static void d(long p1, Runnable p3)
    {
        com.yunke.material.g1.b.postDelayed(p3, p1);
        return;
    }

    public static void e(long p0)
    {
        try {
            Thread.sleep(p0);
        } catch (InterruptedException) {
        }
        return;
    }
}
