package com.yunke.taskmanager;
public class TaskWrapper implements java.lang.Runnable, java.lang.Comparable, com.yunke.taskmanager.pool.RecycleObject {
    private static final String TAG = "TM_TaskWrapper";
    private long enqueueTime;
    private com.yunke.taskmanager.iface.ITaskExecutor executor;
    private com.yunke.taskmanager.Task mTaskRequest;
    private java.util.LinkedList pendingTasks;
    private int taskPriority;

    TaskWrapper()
    {
        return;
    }

    TaskWrapper(com.yunke.taskmanager.Task p1)
    {
        this.mTaskRequest = p1;
        this.pendingTasks = new java.util.LinkedList();
        return;
    }

    private declared_synchronized com.yunke.taskmanager.Task fetchPendingRequest()
    {
        try {
            Throwable v0_2 = ((com.yunke.taskmanager.Task) this.pendingTasks.poll());
        } catch (Throwable v0_3) {
            throw v0_3;
        }
        if (v0_2 != null) {
            this.onRequestChange();
        }
        return v0_2;
    }

    public static com.yunke.taskmanager.TaskWrapper obtain(com.yunke.taskmanager.Task p1)
    {
        com.yunke.taskmanager.TaskWrapper v0_2 = ((com.yunke.taskmanager.TaskWrapper) com.yunke.taskmanager.pool.ObjectPool.obtain(com.yunke.taskmanager.TaskWrapper));
        if (v0_2 != null) {
            v0_2.set(p1);
            return v0_2;
        } else {
            return new com.yunke.taskmanager.TaskWrapper(p1);
        }
    }

    declared_synchronized void addPendingTask(com.yunke.taskmanager.Task p2)
    {
        if (p2 != null) {
            try {
                this.pendingTasks.add(p2);
            } catch (Throwable v2_1) {
                throw v2_1;
            }
        }
        return;
    }

    declared_synchronized void addPendingTasks(java.util.LinkedList p2)
    {
        try {
            if ((p2 != null) && (!p2.isEmpty())) {
                this.pendingTasks.addAll(p2);
            }
        } catch (Throwable v2_1) {
            throw v2_1;
        }
        return;
    }

    public int compareTo(com.yunke.taskmanager.TaskWrapper p2)
    {
        return (p2.taskPriority - this.taskPriority);
    }

    public bridge synthetic int compareTo(Object p1)
    {
        return this.compareTo(((com.yunke.taskmanager.TaskWrapper) p1));
    }

    public void enqueueMark(int p3)
    {
        this.taskPriority = p3;
        this.enqueueTime = System.currentTimeMillis();
        return;
    }

    public long getTaskEnqueueTime()
    {
        return this.enqueueTime;
    }

    public int getTaskPriority()
    {
        return this.taskPriority;
    }

    public com.yunke.taskmanager.Task getTaskRequest()
    {
        return this.mTaskRequest;
    }

    public boolean isRunningOnMainThread(com.yunke.taskmanager.RunningThread p2)
    {
        if ((p2 != com.yunke.taskmanager.RunningThread.UI_THREAD) && (p2 != com.yunke.taskmanager.RunningThread.UI_THREAD_SYNC)) {
            int v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        return v2_1;
    }

    protected void onRequestChange()
    {
        return;
    }

    public void recycle()
    {
        this.mTaskRequest = 0;
        this.pendingTasks = 0;
        this.taskPriority = 0;
        this.enqueueTime = 0;
        this.executor = 0;
        return;
    }

    public void run()
    {
        com.yunke.taskmanager.iface.ITaskExecutor v0_0 = this.executor;
        if (v0_0 != null) {
            v0_0.onGainThread();
        }
        try {
            do {
                this.runTask();
                com.yunke.taskmanager.iface.ITaskExecutor v0_2 = this.fetchPendingRequest();
                this.mTaskRequest = v0_2;
            } while(v0_2 != null);
            com.yunke.taskmanager.iface.ITaskExecutor v0_1 = this.executor;
            if (v0_1 != null) {
                v0_1.dequeue(this.taskPriority);
            }
            com.yunke.taskmanager.pool.ObjectPool.recycle(this);
            return;
        } catch (com.yunke.taskmanager.iface.ITaskExecutor v0_3) {
            throw new RuntimeException(v0_3);
        }
        if (v0_2 == null) {
        }
    }

    protected void runTask()
    {
        Object[] v0_0 = this.mTaskRequest;
        if (v0_0 == null) {
            if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
                Object[] v0_5 = new Object[1];
                v0_5[0] = new StringBuilder().append(this).append(" task is null").toString();
                com.yunke.taskmanager.other.TMLog.e("TM_TaskWrapper", v0_5);
            }
        } else {
            if (v0_0.compareAndSetState(2) >= 0) {
                boolean v2_5 = new Object[1];
                v2_5[0] = new StringBuilder().append(v0_0.getName()).append("running state was changed , before run : task might be executed more than once").append(v0_0.getTaskId()).toString();
                com.yunke.taskmanager.other.TMLog.e("TM_TaskWrapper", v2_5);
            } else {
                v0_0.setWrapper(this);
                v0_0.doBeforeTask();
                try {
                    v0_0.doTask();
                } catch (Throwable v1_1) {
                    if (!v0_0.isSafeModeEnabled()) {
                        throw v1_1;
                    } else {
                        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.trackCritical(v1_1);
                    }
                }
                v0_0.doAfterTask();
            }
        }
        return;
    }

    public void set(com.yunke.taskmanager.Task p1)
    {
        this.mTaskRequest = p1;
        this.pendingTasks = new java.util.LinkedList();
        return;
    }

    public void setExecutor(com.yunke.taskmanager.iface.ITaskExecutor p4)
    {
        this.executor = p4;
        int v0_0 = this.mTaskRequest;
        if (v0_0 != 0) {
            int v0_2 = v0_0.mRunningThread;
            if (!this.isRunningOnMainThread(v0_2)) {
                p4.executeOnBackgroundThread(this, this.mTaskRequest.getThreadPriority(), this.mTaskRequest.getTaskPriority());
            } else {
                if ((android.os.Looper.getMainLooper() != android.os.Looper.myLooper()) || (v0_2 != com.yunke.taskmanager.RunningThread.UI_THREAD_SYNC)) {
                    p4.postToMainThread(this);
                } else {
                    this.run();
                }
            }
        }
        return;
    }

    public String toString()
    {
        if (this.mTaskRequest == null) {
            return super.toString();
        } else {
            return new StringBuilder().append(this.mTaskRequest.getName()).append(" ").append(this.mTaskRequest.getTaskId()).append(" ").append(super.toString()).toString();
        }
    }

    public void updateTaskPriority(int p1)
    {
        this.taskPriority = p1;
        return;
    }
}
