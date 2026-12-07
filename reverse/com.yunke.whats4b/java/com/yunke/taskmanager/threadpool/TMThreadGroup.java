package com.yunke.taskmanager.threadpool;
public class TMThreadGroup implements com.yunke.taskmanager.threadpool.IThreadIdleCallback {
    private static final String TAG = "TM_ThreadGroup";
    private final int TEMP_THREAD_MAX;
    private java.util.concurrent.atomic.AtomicInteger activeCount;
    private com.yunke.taskmanager.threadpool.IThreadIdleCallback idleCallback;
    private int mCoreSize;
    private int mMaxSize;
    private String mName;
    private int mPriority;
    private int mSize;
    private com.yunke.taskmanager.threadpool.ITaskQueue mTaskQueue;
    private int tempThreadCount;
    private com.yunke.taskmanager.threadpool.TMThread[] threads;

    public TMThreadGroup(com.yunke.taskmanager.threadpool.ITaskQueue p2, com.yunke.taskmanager.threadpool.IThreadIdleCallback p3, String p4, int p5, int p6, int p7)
    {
        this.TEMP_THREAD_MAX = 10;
        this.mPriority = p5;
        this.mCoreSize = p6;
        this.mMaxSize = p7;
        com.yunke.taskmanager.threadpool.TMThread[] v5_1 = new com.yunke.taskmanager.threadpool.TMThread[(p7 + 10)];
        this.threads = v5_1;
        this.mName = p4;
        this.mTaskQueue = p2;
        this.idleCallback = p3;
        this.activeCount = new java.util.concurrent.atomic.AtomicInteger();
        return;
    }

    private void addWorker(int p12, boolean p13)
    {
        if (this.mSize < p12) {
            com.yunke.taskmanager.threadpool.TMThread v0_1 = 0;
            if (this.mSize < p12) {
                v0_1 = new com.yunke.taskmanager.threadpool.TMThread;
                int v8 = this.mSize;
                v0_1(this, this, this.mTaskQueue, this.mName, this.mPriority, v8, (v8 * 10000), p13);
                int v13_1 = this.mSize;
                this.threads[v13_1] = v0_1;
                this.mSize = (v13_1 + 1);
            }
            if (v0_1 != null) {
                v0_1.start();
            }
        }
        return;
    }

    public void execute(com.yunke.taskmanager.TaskWrapper p7, int p8)
    {
        this.mTaskQueue.offer(p7, p8);
        int v7_7 = this.mTaskQueue.getQueueState();
        if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
            int v0_1 = new Object[1];
            v0_1[0] = new StringBuilder().append("execute called ").append(v7_7).toString();
            com.yunke.taskmanager.other.TMLog.d("TM_ThreadGroup", v0_1);
        }
        if (v7_7 == 1) {
            this.addWorker(this.mCoreSize, 0);
        } else {
            if (v7_7 == 2) {
                if (this.mSize > this.activeCount.get()) {
                    if (p8 == 100) {
                        int v7_5 = this.tempThreadCount;
                        if (v7_5 < 10) {
                            this.tempThreadCount = (v7_5 + 1);
                        }
                        this.addWorker((this.mMaxSize + this.tempThreadCount), 1);
                    }
                } else {
                    this.addWorker(this.mMaxSize, 1);
                }
            } else {
                if (v7_7 == 3) {
                    int v7_11 = new Object[3];
                    v7_11[0] = "too much task to run !";
                    v7_11[1] = Integer.valueOf(this.mTaskQueue.size());
                    v7_11[2] = this.mName;
                    com.yunke.taskmanager.other.TMLog.e("TM_ThreadGroup", v7_11);
                    int v7_12 = this.tempThreadCount;
                    if (v7_12 < 10) {
                        this.tempThreadCount = (v7_12 + 1);
                    }
                    this.addWorker((this.mMaxSize + this.tempThreadCount), 1);
                }
            }
        }
        return;
    }

    public void onIdle(boolean p2)
    {
        if (!p2) {
            this.activeCount.incrementAndGet();
        } else {
            this.activeCount.decrementAndGet();
        }
        com.yunke.taskmanager.threadpool.IThreadIdleCallback v0_2 = this.idleCallback;
        if (v0_2 != null) {
            v0_2.onIdle(p2);
        }
        return;
    }

    declared_synchronized void remove(Thread p6)
    {
        com.yunke.taskmanager.threadpool.TMThread[] v1_0 = 0;
        int v2 = 0;
        try {
            while (v1_0 < this.mMaxSize) {
                int v3_1 = this.threads;
                if (v3_1[v1_0] != p6) {
                    if (v3_1[v1_0] != 0) {
                        if (v2 != v1_0) {
                            v3_1[v2] = v3_1[v1_0];
                        }
                        v2++;
                    } else {
                    }
                }
                v1_0++;
            }
        } catch (int v6_3) {
            throw v6_3;
        }
        int v6_2 = v2;
        while (v6_2 < this.mMaxSize) {
            this.threads[v6_2] = 0;
            v6_2++;
        }
        this.mSize = v2;
        int v6_1 = (this.tempThreadCount - 1);
        this.tempThreadCount = v6_1;
        if (v6_1 < 0) {
            this.tempThreadCount = 0;
        }
        return;
    }

    public boolean tryExecute(com.yunke.taskmanager.TaskWrapper p3, int p4)
    {
        if ((this.mSize <= 0) || (this.mTaskQueue.getQueueState() > 1)) {
            return 0;
        } else {
            this.execute(p3, p4);
            return 1;
        }
    }
}
