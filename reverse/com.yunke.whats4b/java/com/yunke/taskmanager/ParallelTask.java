package com.yunke.taskmanager;
public class ParallelTask {
    private boolean callBackOnUIThread;
    private com.yunke.taskmanager.ParallelTask$TaskResultCallback resultCallback;
    private java.util.LinkedList tasks;
    private int timeOut;

    public ParallelTask()
    {
        this.tasks = new java.util.LinkedList();
        return;
    }

    static synthetic int access$000(com.yunke.taskmanager.ParallelTask p0, com.yunke.taskmanager.Task p1)
    {
        return p0.getIndexByTask(p1);
    }

    static synthetic com.yunke.taskmanager.ParallelTask$TaskResultCallback access$100(com.yunke.taskmanager.ParallelTask p0)
    {
        return p0.resultCallback;
    }

    private int getIndexByTask(com.yunke.taskmanager.Task p2)
    {
        java.util.LinkedList v0_0 = this.tasks;
        if ((v0_0 == null) || (v0_0.isEmpty())) {
            return -1;
        } else {
            return this.tasks.indexOf(p2);
        }
    }

    public com.yunke.taskmanager.ParallelTask addSubTask(com.yunke.taskmanager.Task p2)
    {
        this.tasks.add(p2);
        return this;
    }

    public com.yunke.taskmanager.ParallelTask addSubTask(Runnable p3)
    {
        this.tasks.add(new com.yunke.taskmanager.RunnableTask(p3));
        return this;
    }

    public com.yunke.taskmanager.ParallelTask addSubTask(Runnable p3, String p4)
    {
        this.tasks.add(new com.yunke.taskmanager.RunnableTask(p3, p4));
        return this;
    }

    public com.yunke.taskmanager.ParallelTask addSubTasks(java.util.LinkedList p2)
    {
        if ((p2 != null) && (!p2.isEmpty())) {
            this.tasks.addAll(p2);
        }
        return this;
    }

    public com.yunke.taskmanager.ParallelTask addSubTasks(com.yunke.taskmanager.Task[] p5)
    {
        if (p5 != null) {
            int v0 = p5.length;
            int v1 = 0;
            while (v1 < v0) {
                this.tasks.add(p5[v1]);
                v1++;
            }
        }
        return this;
    }

    public void execute()
    {
        if (!this.tasks.isEmpty()) {
            com.yunke.taskmanager.Task[] v0_4 = new com.yunke.taskmanager.Task[this.tasks.size()];
            com.yunke.taskmanager.TaskManager v1_3 = 0;
            int v2_1 = 0;
            if (this.resultCallback != null) {
                v2_1 = new com.yunke.taskmanager.ParallelTask$1(this);
            }
            java.util.Iterator v3_2 = this.tasks.iterator();
            while (v3_2.hasNext()) {
                com.yunke.taskmanager.Task v4_2 = ((com.yunke.taskmanager.Task) v3_2.next());
                v4_2.setCallBackOnFinished(v2_1, this.callBackOnUIThread);
                int v5_1 = (v1_3 + 1);
                v0_4[v1_3] = v4_2;
                v1_3 = v5_1;
            }
            if (this.timeOut == 0) {
                com.yunke.taskmanager.TaskManager.getInstance().executeParallel(v0_4);
            } else {
                com.yunke.taskmanager.TaskManager.getInstance().executeParallel(this.timeOut, v0_4);
            }
        }
        return;
    }

    public int getSubTaskCount()
    {
        int v0_1;
        int v0_0 = this.tasks;
        if (v0_0 != 0) {
            v0_1 = v0_0.size();
        } else {
            v0_1 = 0;
        }
        return v0_1;
    }

    public com.yunke.taskmanager.ParallelTask setCallBackOnSubTaskFinished(com.yunke.taskmanager.ParallelTask$TaskResultCallback p1)
    {
        this.resultCallback = p1;
        return this;
    }

    public com.yunke.taskmanager.ParallelTask setCallBackOnSubTaskFinished(com.yunke.taskmanager.ParallelTask$TaskResultCallback p1, boolean p2)
    {
        this.resultCallback = p1;
        this.callBackOnUIThread = p2;
        return this;
    }

    public com.yunke.taskmanager.ParallelTask setTimeOut(int p1)
    {
        this.timeOut = p1;
        return this;
    }
}
