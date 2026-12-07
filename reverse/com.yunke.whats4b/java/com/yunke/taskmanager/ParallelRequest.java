package com.yunke.taskmanager;
 class ParallelRequest {
    protected static final int DEFAULT_PARALLEL_TIMEOUT = 3000;
    private static final String TAG = "TM_ParallelRequest";
    private int mSize;
    private com.yunke.taskmanager.Task[] mTasks;
    private int parallelTimeOut;
    private int requestId;
    private com.yunke.taskmanager.ParallelStateLatch stateLatch;
    private com.yunke.taskmanager.TaskWrapper syncTaskWrapper;
    private String taskName;

    public ParallelRequest(String p3, com.yunke.taskmanager.Task[] p4)
    {
        this.parallelTimeOut = 3000;
        this.mTasks = p4;
        com.yunke.taskmanager.Task v0_2 = this.getTaskSize();
        this.mSize = v0_2;
        if ((p3 != 0) || ((v0_2 <= null) || (p4[0] == null))) {
            this.taskName = p3;
        } else {
            this.taskName = p4[0].getName();
        }
        if (this.taskName == null) {
            this.taskName = "";
        }
        this.stateLatch = new com.yunke.taskmanager.ParallelStateLatch(p4);
        if (this.mSize > 0) {
            this.requestId = this.getTaskAt(0).taskId;
        }
        return;
    }

    public ParallelRequest(com.yunke.taskmanager.Task[] p2)
    {
        this(0, p2);
        return;
    }

    private void baseAppendRequestInfo(StringBuilder p2)
    {
        p2.append("state:").append("\ntaskName:").append(this.taskName).append("\nrequestId:").append(this.requestId);
        return;
    }

    private String getTaskName()
    {
        return this.taskName;
    }

    private com.yunke.taskmanager.ParallelTaskWrapper getTaskWrapper(int p1)
    {
        return ((com.yunke.taskmanager.ParallelTaskWrapper) this.getTaskAt(p1).getTaskWrapper());
    }

    protected void appendRequestInfo(StringBuilder p2)
    {
        this.baseAppendRequestInfo(p2);
        p2.append("\nsyncTaskWrapper:").append(this.syncTaskWrapper).append("\nstateLatch:").append(this.stateLatch).append("\nrequestId:").append(this.requestId);
        return;
    }

    public com.yunke.taskmanager.Task getTask()
    {
        if (this.mSize <= 0) {
            return 0;
        } else {
            return this.mTasks[0];
        }
    }

    public com.yunke.taskmanager.Task getTaskAt(int p2)
    {
        if (p2 >= this.getTaskSize()) {
            return 0;
        } else {
            return this.mTasks[p2];
        }
    }

    public int getTaskSize()
    {
        int v0_0 = this.mTasks;
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.length;
        }
    }

    void onTaskStateChange(int p9, int p10)
    {
        if (p10 == 4) {
            try {
                this.stateLatch.onTaskFinished(p9);
                String v3_15 = this.getTaskWrapper(p9);
            } catch (String v9_20) {
                if (com.yunke.taskmanager.other.TMLog.isDebug()) {
                    throw v9_20;
                } else {
                    Object[] v0_9 = v9_20.getStackTrace();
                    if (v0_9 != null) {
                        if (v0_9.length > 0) {
                            String v3_0 = new Object[2];
                            v3_0[0] = "crash stack[0] ";
                            v3_0[1] = v0_9[0].toString();
                            com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.trackCritical(v3_0);
                        }
                    }
                    Object[] v0_3 = this.getTask();
                    if (v0_3 == null) {
                        Object[] v10_1 = new Object[2];
                        v10_1[0] = "crashed ";
                        v10_1[1] = v9_20.toString();
                        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.trackCritical(v10_1);
                    } else {
                        String v4_2 = new Object[3];
                        v4_2[0] = "crashed ";
                        v4_2[1] = v0_3.getName();
                        v4_2[2] = v9_20.toString();
                        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.trackCritical(v4_2);
                    }
                }
            }
            if (v3_15 != null) {
                if (!this.requestNextIdle(v3_15)) {
                    String v9_4 = this.syncTaskWrapper;
                    if ((v3_15 == v9_4) || (v9_4 == null)) {
                        if (!this.stateLatch.isAllTaskFinished()) {
                            String v9_11 = new StringBuilder().append("wait task to finish time out: ").append(this.parallelTimeOut).toString();
                            String v3_4 = new Object[1];
                            v3_4[0] = v9_11;
                            com.yunke.taskmanager.other.TMLog.e("TM_ParallelRequest", v3_4);
                            String v3_5 = new Object[1];
                            v3_5[0] = v9_11;
                            com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.trackCritical(v3_5);
                            String v3_6 = System.currentTimeMillis();
                            this.stateLatch.waitForUnfinished(this.parallelTimeOut);
                            String v9_13 = new Object[1];
                            v9_13[0] = new StringBuilder().append("wait for : ").append((System.currentTimeMillis() - v3_6)).append(this.taskName).toString();
                            com.yunke.taskmanager.other.TMLog.e("TM_ParallelRequest", v9_13);
                        }
                        if (this.getTaskSize() > 1) {
                            String v9_15 = this.getTaskName();
                            Object[] v0_5 = new Object[2];
                            v0_5[0] = "Parallel task is done ";
                            v0_5[1] = v9_15;
                            com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.trackCritical(v0_5);
                        }
                    }
                } else {
                    String v9_16 = new Object[1];
                    v9_16[0] = "Parallel task one finish: call run next idle success";
                    com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.trackCritical(v9_16);
                    return;
                }
            } else {
                Object[] v0_7 = new Object[2];
                v0_7[0] = new StringBuilder().append("TaskWrapper of this task is null : ").append(p9).toString();
                v0_7[1] = this.getTaskName();
                com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.trackCritical(v0_7);
                return;
            }
        }
        return;
    }

    boolean requestNextIdle(com.yunke.taskmanager.ParallelTaskWrapper p2)
    {
        if (p2 != 0) {
            int v0_1 = this.stateLatch.getIdleTaskAndCancel();
            if (v0_1 > 0) {
                p2.changeTask(v0_1);
                return 1;
            }
        }
        return 0;
    }

    public void setExecutor(com.yunke.taskmanager.iface.ITaskExecutor p5)
    {
        int v0_0 = this.getTaskSize();
        if ((this.mTasks != null) && (v0_0 > 0)) {
            int v0_1 = (v0_0 - 1);
            while (v0_1 >= 0) {
                int v1_3 = this.mTasks[v0_1];
                if (v1_3 != 0) {
                    com.yunke.taskmanager.ParallelTaskWrapper v2 = com.yunke.taskmanager.ParallelTaskWrapper.obtain(this, v0_1);
                    v2.setExecutor(p5);
                    v1_3.setWrapper(v2);
                    if (v0_1 != 0) {
                        p5.executeOnBackgroundThread(v2, com.yunke.taskmanager.ThreadPriority.FLEXIBLE, v1_3.getTaskPriority());
                    } else {
                        this.syncTaskWrapper = v2;
                        v2.run();
                    }
                }
                v0_1--;
            }
        }
        return;
    }

    public void setParallelTimeOut(int p1)
    {
        this.parallelTimeOut = p1;
        return;
    }
}
