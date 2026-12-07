package com.yunke.taskmanager;
public abstract class TickTask implements java.lang.Runnable, com.yunke.taskmanager.iface.ITask {
    private int delayTime;
    private int interval;
    private boolean intervalModeBefore;
    private boolean isOnUIThread;
    private volatile boolean isStopped;
    private int loopTimes;
    private int maxLoop;
    private long netPostTime;
    private String taskName;
    private android.os.Handler timerHandler;

    public TickTask()
    {
        return;
    }

    public TickTask(String p1)
    {
        this.taskName = p1;
        return;
    }

    static synthetic void access$000(com.yunke.taskmanager.TickTask p0)
    {
        p0.runTask();
        return;
    }

    private void prepare()
    {
        if (!this.isOnUIThread) {
            this.timerHandler = com.yunke.taskmanager.TM.getWorkHandler();
        } else {
            this.timerHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        }
        android.os.Handler v0_1 = this.interval;
        if (v0_1 == null) {
            throw new IllegalStateException("interval mast be given");
        } else {
            android.os.Handler v0_4 = this.figureInterval(0, v0_1);
            if (this.delayTime != 0) {
                int v3_0 = this.delayTime;
                this.netPostTime = ((android.os.SystemClock.uptimeMillis() + ((long) v3_0)) + ((long) v0_4));
                this.timerHandler.postDelayed(this, ((long) v3_0));
            } else {
                this.netPostTime = (android.os.SystemClock.uptimeMillis() + ((long) v0_4));
                this.run();
            }
            return;
        }
    }

    private void runTask()
    {
        int v0_0 = this.timerHandler;
        if (v0_0 != 0) {
            v0_0.removeCallbacks(this);
        }
        this.loopTimes = (this.loopTimes + 1);
        this.timerGo(1);
        this.doTask();
        this.timerGo(0);
        return;
    }

    private void timerGo(boolean p6)
    {
        if (this.intervalModeBefore == p6) {
            long v0_2 = this.maxLoop;
            if ((v0_2 == 0) || (this.loopTimes < v0_2)) {
                long v0_4 = this.figureInterval(this.loopTimes, this.interval);
                if ((this.timerHandler != null) && ((!this.isStopped) && (v0_4 > 0))) {
                    if ((p6 == null) || (!this.isOnUIThread)) {
                        this.timerHandler.postDelayed(this, ((long) v0_4));
                    } else {
                        long v3_0 = this.netPostTime;
                        if (v3_0 <= android.os.SystemClock.uptimeMillis()) {
                            this.timerHandler.post(this);
                        } else {
                            this.timerHandler.postAtTime(this, v3_0);
                        }
                        this.netPostTime = (this.netPostTime + ((long) v0_4));
                    }
                }
            }
        }
        return;
    }

    public void doTask()
    {
        this.onTick((this.getCurrentLoopTimes() - 1));
        return;
    }

    protected int figureInterval(int p1, int p2)
    {
        return p2;
    }

    public int getCurrentLoopTimes()
    {
        return this.loopTimes;
    }

    public abstract void onTick(int p0);

    public void post()
    {
        int v0_1;
        if (android.os.Looper.myLooper() != android.os.Looper.getMainLooper()) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        this.isOnUIThread = v0_1;
        this.prepare();
        return;
    }

    public void postAsync()
    {
        this.isOnUIThread = 0;
        this.prepare();
        return;
    }

    public void postAsyncDelay(int p2)
    {
        this.isOnUIThread = 0;
        this.delayTime = p2;
        this.prepare();
        return;
    }

    public void postUI()
    {
        this.isOnUIThread = 1;
        this.prepare();
        return;
    }

    public void postUIDelay(int p2)
    {
        this.isOnUIThread = 1;
        this.delayTime = p2;
        this.prepare();
        return;
    }

    public void run()
    {
        if (!this.isOnUIThread) {
            new com.yunke.taskmanager.TickTask$1(this, this.taskName).postAsync();
        } else {
            this.runTask();
        }
        return;
    }

    public com.yunke.taskmanager.TickTask setIntervalWithFixedDelay(int p1)
    {
        this.interval = p1;
        this.intervalModeBefore = 0;
        return this;
    }

    public com.yunke.taskmanager.TickTask setIntervalWithFixedRate(int p1)
    {
        this.interval = p1;
        this.intervalModeBefore = 1;
        return this;
    }

    public com.yunke.taskmanager.TickTask setMaxLoopTime(int p1)
    {
        this.maxLoop = p1;
        return this;
    }

    public void stop()
    {
        this.isStopped = 1;
        android.os.Handler v0_1 = this.timerHandler;
        if (v0_1 != null) {
            v0_1.removeCallbacks(this);
        }
        return;
    }
}
