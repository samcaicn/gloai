package com.yunke.taskmanager.threadpool;
public final class ThreadGroupStrategy implements com.yunke.taskmanager.threadpool.IThreadStrategy, com.yunke.taskmanager.threadpool.IThreadIdleCallback {
    private static final String TAG = "TM_ThreadGroupStrategy";
    private final int IDLE_TASK_MIN_THREAD_COUNT;
    private com.yunke.taskmanager.threadpool.ITaskQueue highQueue;
    private com.yunke.taskmanager.threadpool.TMThreadGroup highThreadGroup;
    private int maxRunningAmount;
    private com.yunke.taskmanager.threadpool.ITaskQueue normalQueue;
    private com.yunke.taskmanager.threadpool.TMThreadGroup normalThreadGroup;
    private java.util.concurrent.atomic.AtomicInteger threadCount;

    public ThreadGroupStrategy(com.yunke.taskmanager.threadpool.ITaskQueue p10, com.yunke.taskmanager.threadpool.ITaskQueue p11, int p12)
    {
        int v8;
        this.IDLE_TASK_MIN_THREAD_COUNT = 2;
        com.yunke.taskmanager.threadpool.TMThreadGroup v0_4 = (p12 / 2);
        if (v0_4 >= 3) {
            v8 = v0_4;
        } else {
            v8 = 3;
        }
        this.maxRunningAmount = 2147483647;
        this.threadCount = new java.util.concurrent.atomic.AtomicInteger();
        com.yunke.taskmanager.threadpool.TMThreadGroup v0_3 = new com.yunke.taskmanager.threadpool.TMThreadGroup;
        v0_3(p11, this, "tmn-", 5, 3, p12);
        this.normalThreadGroup = v0_3;
        com.yunke.taskmanager.threadpool.TMThreadGroup v12_1 = new com.yunke.taskmanager.threadpool.TMThreadGroup;
        v12_1(p10, this, "tmh-", 10, 0, v8);
        this.highThreadGroup = v12_1;
        this.normalQueue = p11;
        this.highQueue = p10;
        return;
    }

    public void executeOnBackgroundThread(com.yunke.taskmanager.TaskWrapper p2, int p3, int p4)
    {
        p2.enqueueMark(p4);
        if ((p3 != 5) && (p3 != null)) {
            if (p3 != 10) {
                if (!this.normalThreadGroup.tryExecute(p2, p4)) {
                    this.highThreadGroup.execute(p2, p4);
                }
            } else {
                this.highThreadGroup.execute(p2, p4);
            }
        } else {
            this.normalThreadGroup.execute(p2, p4);
        }
        return;
    }

    public void onGainThread()
    {
        this.threadCount.incrementAndGet();
        return;
    }

    public void onIdle(boolean p5)
    {
        if ((p5 != null) && (this.threadCount.get() < 2)) {
            com.yunke.taskmanager.Task v5_2 = com.yunke.taskmanager.impl.model.TaskContainer.getInstance().offerTaskInIdleState(1);
            if (v5_2 != null) {
                if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
                    com.yunke.taskmanager.TaskManager v0_0 = new Object[1];
                    v0_0[0] = new StringBuilder().append("!!! idle task is to run ").append(v5_2).toString();
                    com.yunke.taskmanager.other.TMLog.d("TM_ThreadGroupStrategy", v0_0);
                }
                v5_2.disableIdleRun();
                com.yunke.taskmanager.TaskManager.getInstance().enqueue(v5_2);
            }
        }
        return;
    }

    public void onLoseThread(int p1)
    {
        this.threadCount.decrementAndGet();
        return;
    }

    public void setMaxRunningThreadCount(int p2)
    {
        if (p2 < 0) {
            this.maxRunningAmount = 2147483647;
        }
        this.maxRunningAmount = p2;
        return;
    }

    public void trigger()
    {
        this.normalQueue.notify();
        try {
            this.highQueue.notify();
            return;
        } catch (Throwable v0_1) {
            throw v0_1;
        }
    }
}
