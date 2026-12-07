package com.yunke.enterprise.service.common.scheduler;
public class TimeWaitTask {
    private static final String TAG = "TimeWaitTask";
    private static java.util.concurrent.ThreadPoolExecutor mExecutor;
    private com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor mDeadlockMonitor;
    private final Runnable runnable;
    private final java.util.concurrent.atomic.AtomicBoolean sStatus;
    private final long timeMills;

    public TimeWaitTask(long p3, Runnable p5)
    {
        this.sStatus = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.timeMills = p3;
        this.runnable = p5;
        return;
    }

    public static bridge synthetic Runnable a(com.yunke.enterprise.service.common.scheduler.TimeWaitTask p0)
    {
        return p0.runnable;
    }

    public static bridge synthetic void b(com.yunke.enterprise.service.common.scheduler.TimeWaitTask p0, java.util.concurrent.atomic.AtomicInteger p1, int p2)
    {
        p0.notifyLock(p1, p2);
        return;
    }

    private java.util.concurrent.ThreadPoolExecutor getExecutor()
    {
        java.util.concurrent.ThreadPoolExecutor v0_0 = com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor;
        if ((v0_0 == null) || (v0_0.isShutdown())) {
            java.util.concurrent.ThreadPoolExecutor v0_6 = Runtime.getRuntime().availableProcessors();
            int v4 = ((v0_6 * 2) + 1);
            java.util.concurrent.TimeUnit v1_1 = new StringBuilder("cpu num:");
            v1_1.append(v0_6);
            com.elvishew.xlog.XLog$Log.d("TimeWaitTask", v1_1.toString());
            java.util.concurrent.ThreadPoolExecutor v0_2 = new java.util.concurrent.ThreadPoolExecutor;
            java.util.concurrent.TimeUnit v1_3 = java.util.concurrent.TimeUnit.MINUTES;
            v0_2(v4, v4, 1, v1_3, new java.util.concurrent.LinkedBlockingDeque(), java.util.concurrent.Executors.defaultThreadFactory(), new java.util.concurrent.ThreadPoolExecutor$CallerRunsPolicy());
            com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor = v0_2;
            com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor v2_2 = new com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor;
            v2_2(v0_2, v1_3.toMillis(5), v1_3.toMillis(10));
            this.mDeadlockMonitor = v2_2;
            v2_2.startMonitoring();
        }
        return com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor;
    }

    public static String getThreadInfo()
    {
        String v0_1;
        if (com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor == null) {
            v0_1 = "";
        } else {
            String v0_3 = new StringBuilder("\n[线程池状态]   CPU:");
            v0_3.append(Runtime.getRuntime().availableProcessors());
            v0_3.append("    线程数目：");
            v0_3.append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getPoolSize());
            v0_3.append("\n正在执行：");
            v0_3.append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getActiveCount());
            v0_3.append("              等待执行：");
            v0_3.append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getQueue().size());
            v0_3.append("\n已提交：");
            v0_3.append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getTaskCount());
            v0_3.append("                已完成：");
            v0_3.append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getCompletedTaskCount());
            v0_1 = v0_3.toString();
        }
        return v0_1;
    }

    private void notifyLock(java.util.concurrent.atomic.AtomicInteger p1, int p2)
    {
        try {
            p1.set(p2);
            p1.notify();
            return;
        } catch (Throwable v2_1) {
            throw v2_1;
        }
    }

    private boolean waitLock(java.util.concurrent.atomic.AtomicInteger p7, long p8)
    {
        int v0_1 = (android.os.SystemClock.uptimeMillis() + p8);
        try {
            while(true) {
                int v9 = 0;
                InterruptedException v8_2.printStackTrace();
            }
            return 0;
        } catch (InterruptedException v8_3) {
            throw v8_3;
        }
        if (p7.get() != 0) {
            if (p7.get() == 1) {
                v9 = 1;
            }
            return v9;
        } else {
            try {
                long v2_1 = (v0_1 - android.os.SystemClock.uptimeMillis());
            } catch (InterruptedException v8_2) {
            }
            if (v2_1 > 0) {
                p7.wait(v2_1);
            }
        }
        return 0;
    }

    public boolean start()
    {
        if ((this.timeMills > 0) && (!this.sStatus.get())) {
            this.sStatus.set(1);
            boolean v0_2 = new java.util.concurrent.atomic.AtomicInteger(0);
            this.getExecutor().execute(new com.yunke.enterprise.service.common.scheduler.TimeWaitTask$1(this, v0_2));
            return this.waitLock(v0_2, this.timeMills);
        } else {
            return 1;
        }
    }
}
