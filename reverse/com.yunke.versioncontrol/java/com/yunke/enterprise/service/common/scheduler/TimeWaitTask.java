package com.yunke.enterprise.service.common.scheduler;
public class TimeWaitTask {
    private static final String TAG = "TimeWaitTask";
    private static java.util.concurrent.ThreadPoolExecutor mExecutor;
    private final android.content.Context context;
    private com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor mDeadlockMonitor;
    private final Runnable runnable;
    private final java.util.concurrent.atomic.AtomicBoolean sStatus;
    private final long timeMills;

    public TimeWaitTask(android.content.Context p3, long p4, Runnable p6)
    {
        this.sStatus = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.context = p3;
        this.timeMills = p4;
        this.runnable = p6;
        return;
    }

    public static bridge synthetic Runnable a(com.yunke.enterprise.service.common.scheduler.TimeWaitTask p0)
    {
        return p0.runnable;
    }

    private android.os.PowerManager$WakeLock acquireWakeLock(long p7)
    {
        try {
            android.os.PowerManager$WakeLock v3_1 = this.context;
        } catch (String v7_3) {
            StringBuilder v8_1 = new StringBuilder("acquireWakeLock failed: ");
            v8_1.append(v7_3.getMessage());
            com.elvishew.xlog.XLog$Log.w("TimeWaitTask", v8_1.toString());
            return 0;
        }
        if (v3_1 != null) {
            android.os.PowerManager$WakeLock v3_3 = ((android.os.PowerManager) v3_1.getSystemService("power"));
            if (v3_3 != null) {
                android.os.PowerManager$WakeLock v3_0 = v3_3.newWakeLock(1, "enterprise:TimeWaitTask");
                v3_0.setReferenceCounted(0);
                v3_0.acquire((1000 + p7));
                StringBuilder v4_5 = new StringBuilder("WakeLock acquired, timeout=");
                v4_5.append(p7);
                v4_5.append("ms");
                com.elvishew.xlog.XLog$Log.d("TimeWaitTask", v4_5.toString());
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
        try {
            if (p5.await(p7, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                if (p6.get() != 1) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                int v5_2 = new StringBuilder("awaitResult timeout, task not completed within ");
                v5_2.append(p7);
                v5_2.append("ms");
                com.elvishew.xlog.XLog$Log.w("TimeWaitTask", v5_2.toString());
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
            java.util.concurrent.ThreadPoolExecutor v0_7 = Runtime.getRuntime().availableProcessors();
            int v3 = ((v0_7 * 2) + 1);
            String v1_1 = new StringBuilder("cpu num:");
            v1_1.append(v0_7);
            com.elvishew.xlog.XLog$Log.d("TimeWaitTask", v1_1.toString());
            java.util.concurrent.TimeUnit v7 = java.util.concurrent.TimeUnit.MINUTES;
            java.util.concurrent.ThreadPoolExecutor v2_2 = new java.util.concurrent.ThreadPoolExecutor(v3, v3, 1, v7, new java.util.concurrent.LinkedBlockingDeque(), java.util.concurrent.Executors.defaultThreadFactory(), new java.util.concurrent.ThreadPoolExecutor$CallerRunsPolicy());
            com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor = v2_2;
            com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor v4_2 = new com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor(v2_2, v7.toMillis(5), v7.toMillis(10));
            this.mDeadlockMonitor = v4_2;
            v4_2.startMonitoring();
        }
        return com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor;
    }

    public static String getThreadInfo()
    {
        if (com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor == null) {
            return "";
        } else {
            String v0_4 = new StringBuilder("\n[线程池状态]   CPU:");
            v0_4.append(Runtime.getRuntime().availableProcessors());
            v0_4.append("    线程数目：");
            v0_4.append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getPoolSize());
            v0_4.append("\n正在执行：");
            v0_4.append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getActiveCount());
            v0_4.append("              等待执行：");
            v0_4.append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getQueue().size());
            v0_4.append("\n已提交：");
            v0_4.append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getTaskCount());
            v0_4.append("                已完成：");
            v0_4.append(com.yunke.enterprise.service.common.scheduler.TimeWaitTask.mExecutor.getCompletedTaskCount());
            return v0_4.toString();
        }
    }

    private void releaseWakeLock(android.os.PowerManager$WakeLock p4)
    {
        try {
            if ((p4 != null) && (p4.isHeld())) {
                p4.release();
                com.elvishew.xlog.XLog$Log.d("TimeWaitTask", "WakeLock released");
                return;
            }
        } catch (String v4_4) {
            StringBuilder v1_2 = new StringBuilder("releaseWakeLock failed: ");
            v1_2.append(v4_4.getMessage());
            com.elvishew.xlog.XLog$Log.w("TimeWaitTask", v1_2.toString());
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
