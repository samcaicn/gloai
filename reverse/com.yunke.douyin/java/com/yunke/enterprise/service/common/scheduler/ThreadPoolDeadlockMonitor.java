package com.yunke.enterprise.service.common.scheduler;
public class ThreadPoolDeadlockMonitor {
    private static final String TAG = "ThreadPoolDeadlockMonitor";
    private long blockTime;
    private final java.util.Map blockedThreads;
    private final long checkInterval;
    private final java.util.concurrent.ThreadPoolExecutor executor;
    private final long maxStuckTime;
    private final java.util.concurrent.ScheduledExecutorService monitorExecutor;
    private java.util.concurrent.ScheduledFuture monitorFuture;

    static bridge synthetic void -$$Nest$mcheckForDeadlockInner2(com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor p0)
    {
        p0.checkForDeadlockInner2();
        return;
    }

    public ThreadPoolDeadlockMonitor(java.util.concurrent.ThreadPoolExecutor p2, long p3, long p5)
    {
        this.blockedThreads = new java.util.concurrent.ConcurrentHashMap();
        this.executor = p2;
        this.maxStuckTime = p5;
        this.checkInterval = p3;
        this.monitorExecutor = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor$$ExternalSyntheticLambda3());
        return;
    }

    private void checkForDeadlockInner()
    {
        String v0_3 = ((java.util.Set) Thread.getAllStackTraces().keySet().stream().filter(new com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor$$ExternalSyntheticLambda1()).filter(new com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor$$ExternalSyntheticLambda2(this)).collect(java.util.stream.Collectors.toSet()));
        StringBuilder v1_3 = v0_3.iterator();
        while (v1_3.hasNext()) {
            String v2_2 = ((Thread) v1_3.next());
            if (!this.isBlockedStatus(v2_2)) {
                this.blockedThreads.remove(v2_2);
            } else {
                com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", new StringBuilder("存在线程阻塞情况 线程名: ").append(v2_2.getName()).toString());
                java.util.Map v3_8 = ((Long) this.blockedThreads.get(v2_2));
                if (v3_8 != null) {
                    if (((System.currentTimeMillis() - v3_8.longValue()) >= this.maxStuckTime) && (this.isAllThreadsBlocked(v0_3))) {
                        com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", new StringBuilder("检测到线程池死锁！所有线程均已阻塞超过").append(this.maxStuckTime).append("ms 线程个数: ").append(v0_3.size()).toString());
                        this.handleDeadlock();
                        return;
                    }
                } else {
                    this.blockedThreads.put(v2_2, Long.valueOf(System.currentTimeMillis()));
                }
            }
        }
        return;
    }

    private void checkForDeadlockInner2()
    {
        if (this.executor.getActiveCount() >= this.executor.getPoolSize()) {
            if (this.blockTime <= 0) {
                this.blockTime = System.currentTimeMillis();
            } else {
                if (Math.abs((System.currentTimeMillis() - this.blockTime)) > this.maxStuckTime) {
                    com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", new StringBuilder("检测到线程池死锁！所有线程均已阻塞超过").append(this.maxStuckTime).append("ms").toString());
                    this.dumpThreadStacks();
                    this.blockTime = 0;
                }
            }
            return;
        } else {
            this.blockTime = 0;
            return;
        }
    }

    private void dumpThreadStacks()
    {
        com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", "===== 死锁线程堆栈信息 =====");
        String v0_4 = Thread.getAllStackTraces().entrySet().iterator();
        while (v0_4.hasNext()) {
            StackTraceElement[] v2_2 = ((java.util.Map$Entry) v0_4.next());
            int v3_1 = ((Thread) v2_2.getKey());
            com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", new StringBuilder("线程 ").append(v3_1.getName()).append(" (ID: ").append(v3_1.getId()).append(") 状态: ").append(v3_1.getState()).toString());
            StackTraceElement[] v2_4 = ((StackTraceElement[]) v2_2.getValue());
            int v3_5 = v2_4.length;
            int v4_6 = 0;
            while (v4_6 < v3_5) {
                com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", new StringBuilder("\tat ").append(v2_4[v4_6]).toString());
                v4_6++;
            }
        }
        com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", "===========================");
        return;
    }

    private void handleDeadlock()
    {
        com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", "开始处理死锁，尝试关闭线程池...");
        this.stopMonitoring();
        this.dumpThreadStacks();
        this.shutdown();
        this.blockedThreads.clear();
        return;
    }

    private boolean isAllThreadsBlocked(java.util.Set p6)
    {
        int v1 = 0;
        if (!p6.isEmpty()) {
            if (this.executor.getActiveCount() != 0) {
                String v0_9 = p6.iterator();
                int v2 = 0;
                int v3_0 = 0;
                while (v0_9.hasNext()) {
                    if (!this.isBlockedStatus(((Thread) v0_9.next()))) {
                        v3_0++;
                    } else {
                        v2++;
                    }
                }
                com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", new StringBuilder("检查阻塞情况 blockCount: ").append(v2).append("normalCount: ").append(v3_0).toString());
                if (v2 == p6.size()) {
                    v1 = 1;
                }
                return v1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private boolean isBlockedStatus(Thread p3)
    {
        if ((p3.getState() != Thread$State.BLOCKED) && ((p3.getState() != Thread$State.WAITING) && (p3.getState() != Thread$State.TIMED_WAITING))) {
            int v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        return v3_1;
    }

    static synthetic boolean lambda$checkForDeadlockInner$1(Thread p2)
    {
        if ((!p2.getName().startsWith("yk-pool-")) || (!p2.getName().contains("-thread-"))) {
            int v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        return v2_2;
    }

    static synthetic void lambda$checkForDeadlockInner$2()
    {
        return;
    }

    static synthetic Thread lambda$new$0(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "ThreadPool-Deadlock-Monitor");
        v0_1.setDaemon(1);
        return v0_1;
    }

    private void shutdown()
    {
        try {
            this.executor.shutdown();
        } catch (Throwable v0_1) {
            com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", "shutdown 出现异常: ", v0_1);
        }
        return;
    }

    synthetic boolean lambda$checkForDeadlockInner$3$com-yunke-enterprise-service-common-scheduler-ThreadPoolDeadlockMonitor(Thread p3)
    {
        int v3_2;
        if (p3.getThreadGroup() != this.executor.getThreadFactory().newThread(new com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor$$ExternalSyntheticLambda0()).getThreadGroup()) {
            v3_2 = 0;
        } else {
            v3_2 = 1;
        }
        return v3_2;
    }

    public void startMonitoring()
    {
        java.util.concurrent.ScheduledFuture v0_0 = this.monitorFuture;
        if ((v0_0 == null) || (v0_0.isDone())) {
            this.monitorFuture = this.monitorExecutor.scheduleWithFixedDelay(new com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor$1(this), 0, this.checkInterval, java.util.concurrent.TimeUnit.MILLISECONDS);
            return;
        } else {
            return;
        }
    }

    public void stopMonitoring()
    {
        java.util.concurrent.ScheduledExecutorService v0_0 = this.monitorFuture;
        if (v0_0 != null) {
            v0_0.cancel(0);
        }
        this.monitorExecutor.shutdown();
        return;
    }
}
