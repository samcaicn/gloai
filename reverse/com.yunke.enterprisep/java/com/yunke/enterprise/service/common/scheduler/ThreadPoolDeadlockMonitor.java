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

    public ThreadPoolDeadlockMonitor(java.util.concurrent.ThreadPoolExecutor p2, long p3, long p5)
    {
        this.blockedThreads = new java.util.concurrent.ConcurrentHashMap();
        this.executor = p2;
        this.maxStuckTime = p5;
        this.checkInterval = p3;
        this.monitorExecutor = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new cn.hutool.core.date.b(2));
        return;
    }

    public static synthetic Thread a(Runnable p0)
    {
        return com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor.lambda$new$0(p0);
    }

    public static synthetic boolean b(com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor p0, Thread p1)
    {
        return p0.lambda$checkForDeadlockInner$3(p1);
    }

    public static synthetic boolean c(Thread p0)
    {
        return com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor.lambda$checkForDeadlockInner$1(p0);
    }

    private void checkForDeadlockInner()
    {
        String v0_4 = ((java.util.Set) Thread.getAllStackTraces().keySet().stream().filter(new com.github.victools.jsonschema.generator.impl.module.b(9)).filter(new com.github.victools.jsonschema.generator.l(this, 7)).collect(java.util.stream.Collectors.toSet()));
        StringBuilder v1_3 = v0_4.iterator();
        while (v1_3.hasNext()) {
            String v2_3 = ((Thread) v1_3.next());
            if (!this.isBlockedStatus(v2_3)) {
                this.blockedThreads.remove(v2_3);
            } else {
                java.util.Map v3_3 = new StringBuilder("存在线程阻塞情况 线程名: ");
                v3_3.append(v2_3.getName());
                com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", v3_3.toString());
                java.util.Map v3_7 = ((Long) this.blockedThreads.get(v2_3));
                if (v3_7 != null) {
                    if (((System.currentTimeMillis() - v3_7.longValue()) >= this.maxStuckTime) && (this.isAllThreadsBlocked(v0_4))) {
                        StringBuilder v1_6 = new StringBuilder("检测到线程池死锁！所有线程均已阻塞超过");
                        v1_6.append(this.maxStuckTime);
                        v1_6.append("ms 线程个数: ");
                        v1_6.append(v0_4.size());
                        com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", v1_6.toString());
                        this.handleDeadlock();
                        return;
                    }
                } else {
                    this.blockedThreads.put(v2_3, Long.valueOf(System.currentTimeMillis()));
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
                    String v0_8 = new StringBuilder("检测到线程池死锁！所有线程均已阻塞超过");
                    v0_8.append(this.maxStuckTime);
                    v0_8.append("ms");
                    com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", v0_8.toString());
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

    public static synthetic void d()
    {
        com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor.lambda$checkForDeadlockInner$2();
        return;
    }

    private void dumpThreadStacks()
    {
        com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", "===== 死锁线程堆栈信息 =====");
        String v0_4 = Thread.getAllStackTraces().entrySet().iterator();
        while (v0_4.hasNext()) {
            StackTraceElement[] v2_2 = ((java.util.Map$Entry) v0_4.next());
            int v3_1 = ((Thread) v2_2.getKey());
            int v4_1 = new StringBuilder("线程 ");
            v4_1.append(v3_1.getName());
            v4_1.append(" (ID: ");
            v4_1.append(v3_1.getId());
            v4_1.append(") 状态: ");
            v4_1.append(v3_1.getState());
            com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", v4_1.toString());
            StackTraceElement[] v2_4 = ((StackTraceElement[]) v2_2.getValue());
            int v3_4 = v2_4.length;
            int v4_2 = 0;
            while (v4_2 < v3_4) {
                String v5_5 = v2_4[v4_2];
                StringBuilder v6_1 = new StringBuilder("\tat ");
                v6_1.append(v5_5);
                com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", v6_1.toString());
                v4_2++;
            }
        }
        com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", "===========================");
        return;
    }

    public static bridge synthetic void e(com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor p0)
    {
        p0.checkForDeadlockInner2();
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
                String v0_6 = p6.iterator();
                int v2 = 0;
                int v3_0 = 0;
                while (v0_6.hasNext()) {
                    if (!this.isBlockedStatus(((Thread) v0_6.next()))) {
                        v3_0++;
                    } else {
                        v2++;
                    }
                }
                String v0_2 = new StringBuilder("检查阻塞情况 blockCount: ");
                v0_2.append(v2);
                v0_2.append("normalCount: ");
                v0_2.append(v3_0);
                com.elvishew.xlog.XLog$Log.i("ThreadPoolDeadlockMonitor", v0_2.toString());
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

    private static synthetic boolean lambda$checkForDeadlockInner$1(Thread p2)
    {
        if ((!p2.getName().startsWith("yk-pool-")) || (!p2.getName().contains("-thread-"))) {
            int v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        return v2_2;
    }

    private static synthetic void lambda$checkForDeadlockInner$2()
    {
        return;
    }

    private synthetic boolean lambda$checkForDeadlockInner$3(Thread p4)
    {
        int v4_2;
        if (p4.getThreadGroup() != this.executor.getThreadFactory().newThread(new i.a(3)).getThreadGroup()) {
            v4_2 = 0;
        } else {
            v4_2 = 1;
        }
        return v4_2;
    }

    private static synthetic Thread lambda$new$0(Runnable p2)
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
