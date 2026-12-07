package com.yunke.taskmanager.other;
public class IdleScheduler {
    private int count;
    private com.yunke.taskmanager.other.IdleScheduler$IdleHandler handler;
    private android.os.Handler mainHandler;
    private Runnable pingUIRunnable;

    public IdleScheduler()
    {
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.pingUIRunnable = new com.yunke.taskmanager.other.IdleScheduler$1(this);
        return;
    }

    public void decrease()
    {
        int v0_1 = (this.count - 1);
        this.count = v0_1;
        if (v0_1 == 0) {
            int v0_5 = this.handler;
            if (v0_5 != 0) {
                v0_5.stop();
            }
            new com.yunke.taskmanager.other.IdleScheduler$3(this, v0_5).postUI();
            this.handler = 0;
        }
        this.mainHandler.post(this.pingUIRunnable);
        return;
    }

    public void increase()
    {
        try {
            this.count = (this.count + 1);
        } catch (com.yunke.taskmanager.other.IdleScheduler$IdleHandler v0_2) {
            throw v0_2;
        }
        if (this.handler == null) {
            com.yunke.taskmanager.other.IdleScheduler$IdleHandler v0_5 = new com.yunke.taskmanager.other.IdleScheduler$IdleHandler(this);
            this.handler = v0_5;
            new com.yunke.taskmanager.other.IdleScheduler$2(this, v0_5).postUI();
        }
        return;
    }
}
