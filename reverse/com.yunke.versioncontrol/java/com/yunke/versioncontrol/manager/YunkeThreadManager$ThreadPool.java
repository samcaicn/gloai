package com.yunke.versioncontrol.manager;
public class YunkeThreadManager$ThreadPool {
    private final int corePoolSize;
    private volatile boolean isShutdown;
    private final long keepAliveTime;
    private volatile java.util.concurrent.ThreadPoolExecutor mExecutor;
    private final int maximumPoolSize;

    private YunkeThreadManager$ThreadPool(int p2, int p3, long p4)
    {
        this.isShutdown = 0;
        this.corePoolSize = p2;
        this.maximumPoolSize = p3;
        this.keepAliveTime = p4;
        return;
    }

    public synthetic YunkeThreadManager$ThreadPool(int p1, int p2, long p3, com.yunke.versioncontrol.manager.YunkeThreadManager$1 p5)
    {
        this(p1, p2, p3);
        return;
    }

    public void cancel(Runnable p3)
    {
        try {
            if ((this.mExecutor != null) && ((!this.isShutdown) && (this.mExecutor.getQueue().remove(p3)))) {
                com.yunke.versioncontrol.manager.YunkeThreadManager.access$300().decrementAndGet();
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.manager.YunkeThreadManager.access$100(), "Task cancelled successfully");
                return;
            }
        } catch (String v3_1) {
            com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.manager.YunkeThreadManager.access$100(), "Failed to cancel task", v3_1);
        }
        return;
    }

    public boolean execute(Runnable p14)
    {
        if (p14 != null) {
            if (!this.isShutdown) {
                if (!com.yunke.versioncontrol.manager.YunkeThreadManager.access$200()) {
                    if (com.yunke.versioncontrol.manager.YunkeThreadManager.access$300().get() < 20) {
                        if (this.mExecutor == null) {
                            if ((this.mExecutor == null) && (!this.isShutdown)) {
                                java.util.concurrent.LinkedBlockingQueue v10_1 = new java.util.concurrent.LinkedBlockingQueue(100);
                                this.mExecutor = new java.util.concurrent.ThreadPoolExecutor(this.corePoolSize, this.maximumPoolSize, this.keepAliveTime, java.util.concurrent.TimeUnit.SECONDS, v10_1, new com.yunke.versioncontrol.manager.YunkeThreadManager$NamedThreadFactory("YunkeThread"), new com.yunke.versioncontrol.manager.YunkeThreadManager$RejectPolicy(0));
                                this.mExecutor.allowCoreThreadTimeOut(1);
                                String v2_9 = com.yunke.versioncontrol.manager.YunkeThreadManager.access$100();
                                StringBuilder v4_3 = new StringBuilder("ThreadPool created with core: ");
                                v4_3.append(this.corePoolSize);
                                v4_3.append(", max: ");
                                v4_3.append(this.maximumPoolSize);
                                v4_3.append(", queue: ");
                                v4_3.append(v10_1.size());
                                com.elvishew.xlog.XLog$Log.d(v2_9, v4_3.toString());
                            }
                        }
                        if ((this.mExecutor != null) && (!this.isShutdown)) {
                            try {
                                com.yunke.versioncontrol.manager.YunkeThreadManager.access$300().incrementAndGet();
                                this.mExecutor.execute(new com.yunke.versioncontrol.manager.YunkeThreadManager$TaskWrapper(p14));
                                return 1;
                            } catch (String v0_12) {
                                Exception v14_2 = v0_12;
                                com.yunke.versioncontrol.manager.YunkeThreadManager.access$300().decrementAndGet();
                                com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.manager.YunkeThreadManager.access$100(), "Failed to execute task", v14_2);
                            }
                        }
                        return 0;
                    } else {
                        com.elvishew.xlog.XLog$Log.w(com.yunke.versioncontrol.manager.YunkeThreadManager.access$100(), "Too many concurrent tasks, rejecting task");
                        return 0;
                    }
                } else {
                    com.elvishew.xlog.XLog$Log.w(com.yunke.versioncontrol.manager.YunkeThreadManager.access$100(), "Memory is low, rejecting task");
                    return 0;
                }
            } else {
                com.elvishew.xlog.XLog$Log.w(com.yunke.versioncontrol.manager.YunkeThreadManager.access$100(), "ThreadPool is shutdown, ignoring task");
                return 0;
            }
        } else {
            com.elvishew.xlog.XLog$Log.w(com.yunke.versioncontrol.manager.YunkeThreadManager.access$100(), "Runnable is null, ignoring");
            return 0;
        }
    }

    public String getStatus()
    {
        if (this.mExecutor != null) {
            return String.format("Active: %d, Completed: %d, Queue: %d, TaskCount: %d", new Object[] {Integer.valueOf(this.mExecutor.getActiveCount()), Long.valueOf(this.mExecutor.getCompletedTaskCount()), Integer.valueOf(this.mExecutor.getQueue().size()), Integer.valueOf(com.yunke.versioncontrol.manager.YunkeThreadManager.access$300().get())}));
        } else {
            return "ThreadPool not initialized";
        }
    }

    public void shutdown()
    {
        this.isShutdown = 1;
        if (this.mExecutor != null) {
            this.mExecutor.shutdown();
            if (!this.mExecutor.awaitTermination(5, java.util.concurrent.TimeUnit.SECONDS)) {
                this.mExecutor.shutdownNow();
            }
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.manager.YunkeThreadManager.access$100(), "ThreadPool shutdown completed");
            return;
        }
        return;
    }
}
