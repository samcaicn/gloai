package com.yunke.taskmanager.pool;
public class CleanUp extends com.yunke.taskmanager.TickTask {
    private static final int TEN_MINUTE = 600000;
    private static boolean isRunning;
    private long gap;
    private int lastInterval;
    private boolean removed;

    public CleanUp()
    {
        this.lastInterval = 0;
        return;
    }

    public static void go()
    {
        if (!com.yunke.taskmanager.pool.CleanUp.isRunning) {
            com.yunke.taskmanager.pool.CleanUp.isRunning = 1;
            new com.yunke.taskmanager.pool.CleanUp().setIntervalWithFixedDelay(120000).postAsyncDelay(1000);
            return;
        } else {
            return;
        }
    }

    public int figureInterval(int p6, int p7)
    {
        long v0 = 600000;
        if (!this.removed) {
            v0 = 0;
        } else {
            if (this.lastInterval == 0) {
                this.lastInterval = p7;
            }
            long v6_5 = (this.lastInterval << 1);
            if (v6_5 <= 600000) {
                v0 = v6_5;
            }
        }
        long v1 = this.gap;
        if (v1 >= 10) {
            int v7_1;
            if (v1 >= 50) {
                v7_1 = (p7 * 3);
            } else {
                v7_1 = (p7 * 2);
            }
            return (v7_1 + v0);
        } else {
            return (p7 + v0);
        }
    }

    public void onTick(int p5)
    {
        long v0 = System.currentTimeMillis();
        int v5_1 = (this.removed | com.yunke.taskmanager.TaskRecorder.cleanUp());
        this.removed = v5_1;
        this.removed = (v5_1 | com.yunke.taskmanager.pool.ObjectPool.cleanUp());
        this.gap = (System.currentTimeMillis() - v0);
        return;
    }
}
