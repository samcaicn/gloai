package com.yunke.enterprise.service.common.scheduler;
public class Scheduler {
    private static final String TAG = "Scheduler";
    private static final android.os.Handler sMainThread;

    static Scheduler()
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.sMainThread = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public Scheduler()
    {
        return;
    }

    public static void removeCallbacks(Runnable p1)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.sMainThread.removeCallbacks(p1);
        return;
    }

    public static void runOnUI(Runnable p2)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(p2, 0);
        return;
    }

    public static void runOnUI(Runnable p2, long p3)
    {
        if ((android.os.Looper.myLooper() == android.os.Looper.getMainLooper()) && (p3 < 0)) {
            p2.run();
            return;
        } else {
            com.yunke.enterprise.service.common.scheduler.Scheduler.sMainThread.postDelayed(p2, p3);
            return;
        }
    }
}
