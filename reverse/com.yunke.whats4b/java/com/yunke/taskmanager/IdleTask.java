package com.yunke.taskmanager;
public abstract class IdleTask extends com.yunke.taskmanager.Task {
    private static final String TAG = "TM_IdleTask";
    long idleRunLimit;

    public IdleTask()
    {
        this.idleRunLimit = 9223372036854775807;
        this.enableIdleRun();
        return;
    }

    public IdleTask(int p3)
    {
        super(p3);
        super.idleRunLimit = 9223372036854775807;
        super.enableIdleRun();
        return;
    }

    public IdleTask(String p3)
    {
        super(p3);
        super.idleRunLimit = 9223372036854775807;
        super.enableIdleRun();
        return;
    }

    public IdleTask(String p1, int p2)
    {
        super(p1, p2);
        super.idleRunLimit = 9223372036854775807;
        super.enableIdleRun();
        return;
    }

    public void doAfterTask()
    {
        super.doAfterTask();
        com.yunke.taskmanager.TaskWrapper v0 = this.getTaskWrapper();
        if ((v0 != null) && ((android.os.Looper.myLooper() == android.os.Looper.getMainLooper()) && (this.runIfIdle()))) {
            com.yunke.taskmanager.Task v1_2 = com.yunke.taskmanager.impl.model.TaskContainer.getInstance().offerTaskInIdleState(0);
            if (v1_2 != null) {
                v0.addPendingTask(v1_2);
            }
        }
        return;
    }

    public void postPending()
    {
        if (this.taskState == 0) {
            this.setDelay(2147483647);
            com.yunke.taskmanager.TaskManager.getInstance().enqueue(this);
        }
        return;
    }

    public boolean runIfIdle()
    {
        int v0_2;
        if (this.idleRunLimit <= System.currentTimeMillis()) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
            Object[] v1_0 = new Object[1];
            v1_0[0] = new StringBuilder().append(this.getName()).append("run if idle ? ").append(v0_2).toString();
            com.yunke.taskmanager.other.TMLog.d("TM_IdleTask", v1_0);
        }
        return v0_2;
    }

    public void updateIdleOffset(int p5)
    {
        if (p5 != null) {
            this.idleRunLimit = (System.currentTimeMillis() + ((long) p5));
        } else {
            this.idleRunLimit = 9223372036854775807;
        }
        Object[] v5_2 = new Object[1];
        v5_2[0] = new StringBuilder().append("set idleTask offset ").append(this.idleRunLimit).toString();
        com.yunke.taskmanager.other.TMLog.d("TM_IdleTask", v5_2);
        return;
    }
}
