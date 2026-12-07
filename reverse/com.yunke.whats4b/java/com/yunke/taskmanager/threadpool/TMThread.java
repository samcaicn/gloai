package com.yunke.taskmanager.threadpool;
public class TMThread extends java.lang.Thread {
    private static final String TAG = "TM_Thread";
    private boolean autoQuit;
    private com.yunke.taskmanager.threadpool.IThreadIdleCallback idleCallback;
    private int liveTime;
    private com.yunke.taskmanager.threadpool.TMThreadGroup mGroup;
    private int mPriority;
    private com.yunke.taskmanager.threadpool.ITaskQueue mQueue;
    private boolean started;

    public TMThread(com.yunke.taskmanager.threadpool.TMThreadGroup p2, com.yunke.taskmanager.threadpool.IThreadIdleCallback p3, com.yunke.taskmanager.threadpool.ITaskQueue p4, String p5, int p6, int p7, int p8, boolean p9)
    {
        super(new StringBuilder().append(p5).append(p6).append("-").append(p7).toString());
        super.setPriority(p6);
        super.liveTime = p8;
        super.mQueue = p4;
        super.mPriority = p6;
        super.mGroup = p2;
        super.autoQuit = p9;
        super.idleCallback = p3;
        if (!p9) {
            super.liveTime = 0;
        }
        return;
    }

    public void quit()
    {
        this.started = 0;
        this.mQueue.notifyAll();
        return;
    }

    public void run()
    {
        long v0_0 = this.idleCallback;
        if (v0_0 != 0) {
            v0_0.onIdle(0);
        }
        while (this.started) {
            long v0_2 = this.mQueue.dequeue(this.mPriority);
            if (v0_2 != 0) {
                v0_2.run();
            } else {
                long v0_3 = this.idleCallback;
                if (v0_3 != 0) {
                    v0_3.onIdle(1);
                }
                if (!com.yunke.taskmanager.TM.isFullLogEnabled()) {
                    long v5_1 = System.currentTimeMillis();
                    this.mQueue.wait(((long) this.liveTime));
                    if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
                        long v7_5 = new Object[1];
                        v7_5[0] = new StringBuilder().append(" on wake up").append(this.getName()).append("  ").append(this.getId()).toString();
                        com.yunke.taskmanager.other.TMLog.d("TM_Thread", v7_5);
                    }
                    if ((this.autoQuit) && ((System.currentTimeMillis() - v5_1) > ((long) this.liveTime))) {
                        this.started = 0;
                        break;
                    }
                } else {
                    long v5_0 = new Object[2];
                    v5_0[0] = " on waiting...";
                    v5_0[1] = new StringBuilder().append(this.getName()).append("  ").append(this.getId()).toString();
                    com.yunke.taskmanager.other.TMLog.d("TM_Thread", v5_0);
                }
                long v0_15 = this.idleCallback;
                if (v0_15 != 0) {
                    v0_15.onIdle(0);
                }
            }
        }
        Object[] v2_1 = new Object[2];
        v2_1[0] = this.getName();
        v2_1[1] = new StringBuilder().append(" on quit").append(this.getId()).toString();
        com.yunke.taskmanager.other.TMLog.d("TM_Thread", v2_1);
        this.mGroup.remove(this);
        return;
    }

    public void start()
    {
        this.started = 1;
        super.start();
        return;
    }
}
