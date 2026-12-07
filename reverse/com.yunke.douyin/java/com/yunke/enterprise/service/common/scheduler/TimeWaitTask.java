package com.yunke.enterprise.service.common.scheduler;
public class TimeWaitTask {
    private static final String TAG = "TimeWaitTask";
    private static java.util.concurrent.ThreadPoolExecutor mExecutor;
    private final android.content.Context context;
    private com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor mDeadlockMonitor;
    private final Runnable runnable;
    private final java.util.concurrent.atomic.AtomicBoolean sStatus;
    private final long timeMills;

    static bridge synthetic Runnable -$$Nest$fgetrunnable(com.yunke.enterprise.service.common.scheduler.TimeWaitTask p0)
    {
        return p0.runnable;
    }

    public TimeWaitTask(android.content.Context p3, long p4, Runnable p6)
    {
        this.sStatus = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.context = p3;
        this.timeMills = p4;
        this.runnable = p6;
        return;
    }

    private android.os.PowerManager$WakeLock acquireWakeLock(long p7)
    {
        try {
            android.os.PowerManager$WakeLock v3_1 = this.context;
        } catch (String v7_4) {
            com.elvishew.xlog.XLog$Log.w("TimeWaitTask", new StringBuilder("acquireWakeLock failed: ").append(v7_4.getMessage()).toString());
            return 0;
        }
        if (v3_1 != null) {
            android.os.PowerManager$WakeLock v3_3 = ((android.os.PowerManager) v3_1.getSystemService("power"));
            if (v3_3 != null) {
                android.os.PowerManager$WakeLock v3_0 = v3_3.newWakeLock(1, "enterprise:TimeWaitTask");
                v3_0.setReferenceCounted(0);
                v3_0.acquire((1000 + p7));
                com.elvishew.xlog.XLog$Log.d("TimeWaitTask", new StringBuilder("WakeLock acquired, timeout=").append(p7).append("ms").toString());
                return v3_0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private boolean awaitResult(java.util.concurrent.CountDownLatch p5, java.util.concurrent.atomic.AtomicInteger p6, long p7)
    {
        int v2 = 0;
        try {
            if (p5.await(p7, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                if (p6.get() == 1) {
                    v2 = 1;
                }
                return v2;
            } else {
                com.elvishew.xlog.XLog$Log.w("TimeWaitTask", new StringBuilder("awaitResult timeout, task not completed within ").append(p7).append("ms").toString());
                return 0;
            }
        } catch (InterruptedException) {
            com.elvishew.xlog.XLog$Log.w("TimeWaitTask", "awaitResult interrupted");
            Thread.currentThread().interrupt();
            return 0;
        }
    }

    private java.util.concurrent.ThreadPoolExecutor getExecutor()
    {
        java.util.concurrent.ThreadPoolExecutor v0_0 = com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor;
        if ((v0_0 == null) || (v0_0.isShutdown())) {
            java.util.concurrent.ThreadPoolExecutor v0_8 = Runtime.getRuntime().availableProcessors();
            int v4 = ((v0_8 * 2) + 1);
            com.elvishew.xlog.XLog$Log.d("TimeWaitTask", new StringBuilder("cpu num:").append(v0_8).toString());
            java.util.concurrent.ThreadPoolExecutor v0_3 = new java.util.concurrent.ThreadPoolExecutor;
            v0_3(v4, v4, 1, java.util.concurrent.TimeUnit.MINUTES, new java.util.concurrent.LinkedBlockingDeque(), java.util.concurrent.Executors.defaultThreadFactory(), new java.util.concurrent.ThreadPoolExecutor$CallerRunsPolicy());
            com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor = v0_3;
            java.util.concurrent.ThreadPoolExecutor v0_5 = new com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor;
            v0_5(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor, java.util.concurrent.TimeUnit.MINUTES.toMillis(5), java.util.concurrent.TimeUnit.MINUTES.toMillis(10));
            this.mDeadlockMonitor = v0_5;
            v0_5.startMonitoring();
        }
        return com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor;
    }

    public static String getThreadInfo()
    {
        String v0_4;
        if (com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor == null) {
            v0_4 = "";
        } else {
            v0_4 = new StringBuilder("\n[线程池状态]   CPU:").append(Runtime.getRuntime().availableProcessors()).append("    线程数目：").append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getPoolSize()).append("\n正在执行：").append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getActiveCount()).append("              等待执行：").append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getQueue().size()).append("\n已提交：").append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getTaskCount()).append("                已完成：").append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getCompletedTaskCount()).toString();
        }
        return v0_4;
    }

    private void releaseWakeLock(android.os.PowerManager$WakeLock p4)
    {
        try {
            if ((p4 != null) && (p4.isHeld())) {
                p4.release();
                com.elvishew.xlog.XLog$Log.d("TimeWaitTask", "WakeLock released");
            }
        } catch (String v4_5) {
            com.elvishew.xlog.XLog$Log.w("TimeWaitTask", new StringBuilder("releaseWakeLock failed: ").append(v4_5.getMessage()).toString());
        }
        return;
    }

    public boolean start()
    {
        if ((this.timeMills > 0) && (!this.sStatus.get())) {
            this.sStatus.set(1);
            Throwable v0_2 = new java.util.concurrent.atomic.AtomicInteger(0);
            java.util.concurrent.CountDownLatch v2_3 = new java.util.concurrent.CountDownLatch(1);
            android.os.PowerManager$WakeLock v1_0 = this.acquireWakeLock(this.timeMills);
            this.getExecutor().execute(new com.yunke.enterprise.service.common.scheduler.TimeWaitTask$1(this, v0_2, v2_3));
            try {
                Throwable v0_4 = this.awaitResult(v2_3, v0_2, this.timeMills);
                this.releaseWakeLock(v1_0);
                return v0_4;
            } catch (Throwable v0_5) {
                this.releaseWakeLock(v1_0);
                throw v0_5;
            }
        } else {
            return 1;
        }
    }
}
