package com.yunke.taskmanager;
 class ParallelTaskWrapper extends com.yunke.taskmanager.TaskWrapper {
    private final String TAG;
    private com.yunke.taskmanager.ParallelRequest mTaskRequest;
    private boolean takenRun;
    private volatile int taskIndex;

    public ParallelTaskWrapper(com.yunke.taskmanager.ParallelRequest p2, int p3)
    {
        super(0);
        super.TAG = "TM_ParallelTaskWrapper";
        super.taskIndex = p3;
        super.mTaskRequest = p2;
        return;
    }

    public static com.yunke.taskmanager.ParallelTaskWrapper obtain(com.yunke.taskmanager.ParallelRequest p1, int p2)
    {
        com.yunke.taskmanager.ParallelTaskWrapper v0_2 = ((com.yunke.taskmanager.ParallelTaskWrapper) com.yunke.taskmanager.pool.ObjectPool.obtain(com.yunke.taskmanager.ParallelTaskWrapper));
        if (v0_2 != null) {
            v0_2.set(p1, p2);
            return v0_2;
        } else {
            return new com.yunke.taskmanager.ParallelTaskWrapper(p1, p2);
        }
    }

    public void changeTask(int p5)
    {
        this.taskIndex = p5;
        this.takenRun = 1;
        if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
            Object[] v0_1 = new Object[1];
            v0_1[0] = new StringBuilder().append(" launchD task>>> index is changed ").append(p5).append(this).toString();
            com.yunke.taskmanager.other.TMLog.d("TM_ParallelTaskWrapper", v0_1);
        }
        return;
    }

    protected void onRequestChange()
    {
        this.taskIndex = 0;
        return;
    }

    public void recycle()
    {
        super.recycle();
        this.mTaskRequest = 0;
        this.taskIndex = 0;
        this.takenRun = 0;
        return;
    }

    protected void runTask()
    {
        do {
            Exception v0_0 = this.taskIndex;
            RuntimeException v1_1 = this.mTaskRequest.getTaskAt(this.taskIndex);
            int v3 = v1_1.compareAndSetState(2);
            if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
                boolean v4_0 = new Object[1];
                v4_0[0] = new StringBuilder().append(v1_1.getName()).append(" in wrapper ").append(v3).append(" ").append(this.takenRun).append(" ").append(this.mTaskRequest).toString();
                com.yunke.taskmanager.other.TMLog.d("TaskManager", v4_0);
            }
            if ((v3 >= 0) && ((!this.takenRun) || (v3 != 2))) {
                this.mTaskRequest.requestNextIdle(this);
                RuntimeException v1_3 = new Object[1];
                v1_3[0] = "running state was changed , before run : task might be executed more than once";
                com.yunke.taskmanager.other.TMLog.d("TM_ParallelTaskWrapper", v1_3);
            } else {
                this.takenRun = 0;
                v1_1.setWrapper(this);
                v1_1.doBeforeTask();
                v1_1.doTask();
                v1_1.doAfterTask();
                try {
                    this.mTaskRequest.onTaskStateChange(v0_0, 4);
                } catch (Exception v0_1) {
                    throw new RuntimeException(v0_1);
                }
            }
        } while(v0_0 != this.taskIndex);
        return;
    }

    public void set(com.yunke.taskmanager.ParallelRequest p2, int p3)
    {
        super.set(0);
        this.taskIndex = p3;
        this.mTaskRequest = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.mTaskRequest;
        if (v0_0 != null) {
            String v0_5 = v0_0.getTaskAt(this.taskIndex);
            if (v0_5 != null) {
                return new StringBuilder().append(v0_5.getName()).append(" ").append(v0_5.getTaskId()).append(super.toString()).toString();
            }
        }
        return super.toString();
    }
}
