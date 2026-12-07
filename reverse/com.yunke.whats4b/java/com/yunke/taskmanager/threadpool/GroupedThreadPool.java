package com.yunke.taskmanager.threadpool;
public class GroupedThreadPool implements com.yunke.taskmanager.iface.ITaskExecutor {
    private static final String TAG = "TM_GroupedThreadPool";
    private int cupCores;
    private com.yunke.taskmanager.threadpool.ITaskQueue highQueue;
    private final android.os.Handler mMainThreadHandler;
    private com.yunke.taskmanager.threadpool.ITaskQueue normalQueue;
    private com.yunke.taskmanager.threadpool.IThreadStrategy strategy;
    private android.os.Handler workHandler;
    private volatile android.os.Handler workHandlerLowPriority;

    public GroupedThreadPool()
    {
        this.mMainThreadHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.createWorkHandler();
        this.cupCores = com.yunke.taskmanager.threadpool.GroupedThreadPool.getCpuCores();
        this.highQueue = new com.yunke.taskmanager.threadpool.PendingTaskQueue(this.workHandler);
        this.normalQueue = new com.yunke.taskmanager.threadpool.PendingTaskQueue(this.workHandler);
        this.strategy = new com.yunke.taskmanager.threadpool.ThreadGroupStrategy(this.highQueue, this.normalQueue, this.cupCores);
        return;
    }

    private void createWorkHandler()
    {
        android.os.Looper v0_1 = new android.os.HandlerThread("TaskManager-back");
        v0_1.start();
        this.workHandler = new android.os.Handler(v0_1.getLooper());
        return;
    }

    private static int getCpuCores()
    {
        int v0 = 1;
        try {
            int v1_3 = new java.io.File("/sys/devices/system/cpu/").listFiles(new com.yunke.taskmanager.threadpool.GroupedThreadPool$1()).length;
        } catch (Exception) {
            v1_3 = 1;
        }
        if (v1_3 >= 1) {
            v0 = v1_3;
        }
        return v0;
    }

    private void handleLowPriority(Runnable p3)
    {
        if (this.workHandlerLowPriority == null) {
            try {
                if (this.workHandlerLowPriority == null) {
                    android.os.Looper v0_5 = new android.os.HandlerThread("TaskManager-back-low");
                    v0_5.start();
                    this.workHandlerLowPriority = new android.os.Handler(v0_5.getLooper());
                }
            } catch (Throwable v3_1) {
                throw v3_1;
            }
        }
        this.workHandlerLowPriority.post(p3);
        return;
    }

    public void bringToFront(int p1)
    {
        return;
    }

    public void dequeue(int p2)
    {
        this.strategy.onLoseThread(p2);
        return;
    }

    public void dumpData()
    {
        Throwable v0_1 = new StringBuilder();
        v0_1.append("EXE：pending queue size is ");
        v0_1.append(this.normalQueue.size());
        int v3_0 = new Object[1];
        v3_0[0] = v0_1.toString();
        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v3_0);
        this.normalQueue.printTasks();
        v0_1.setLength(0);
        if (this.highQueue.size() > 0) {
            v0_1.append("high: ");
            try {
                v0_1.append(this.highQueue.size());
                Object[] v2_0 = new Object[1];
                v2_0[0] = v0_1.toString();
                com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v2_0);
                this.highQueue.printTasks();
            } catch (Throwable v0_5) {
                throw v0_5;
            }
        }
        return;
    }

    public void executeDirect(com.yunke.taskmanager.Task p4)
    {
        com.yunke.taskmanager.TaskWrapper v0 = com.yunke.taskmanager.TaskWrapper.obtain(p4);
        boolean v4_2 = p4.getRunningThread();
        if (v4_2 != com.yunke.taskmanager.RunningThread.BACKGROUND_THREAD) {
            if ((android.os.Looper.myLooper() == android.os.Looper.getMainLooper()) || (!v4_2.isRunningInUIThread())) {
                v0.run();
            } else {
                this.postToMainThread(v0);
            }
        } else {
            v0.run();
        }
        return;
    }

    public void executeOnBackgroundThread(com.yunke.taskmanager.TaskWrapper p2, int p3, int p4)
    {
        p2.enqueueMark(p4);
        if (p3 != 1) {
            this.strategy.executeOnBackgroundThread(p2, p3, p4);
        } else {
            this.handleLowPriority(p2);
        }
        return;
    }

    public int getCpuCount()
    {
        return this.cupCores;
    }

    public android.os.Handler getMainHandler()
    {
        return this.mMainThreadHandler;
    }

    public android.os.Handler getWorkHandler()
    {
        return this.workHandler;
    }

    public void onGainThread()
    {
        this.strategy.onGainThread();
        return;
    }

    public void postToMainThread(com.yunke.taskmanager.TaskWrapper p2)
    {
        this.mMainThreadHandler.post(p2);
        return;
    }

    public boolean removeTask(int p3)
    {
        if ((!this.normalQueue.removeTaskByToken(Integer.valueOf(p3))) && (!this.highQueue.removeTaskByToken(Integer.valueOf(p3)))) {
            int v3_2 = 0;
        } else {
            v3_2 = 1;
        }
        return v3_2;
    }

    public boolean removeTaskByToken(Object p2)
    {
        if ((!this.normalQueue.removeTaskByToken(p2)) && (!this.highQueue.removeTaskByToken(p2))) {
            int v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        return v2_2;
    }

    public void setMaxRunningThreadCount(int p2)
    {
        this.strategy.setMaxRunningThreadCount(p2);
        return;
    }

    public void trigger()
    {
        this.strategy.trigger();
        return;
    }

    public void workPostDelay(Runnable p4, int p5)
    {
        if (p5 == null) {
            this.workHandler.post(p4);
        } else {
            this.workHandler.postDelayed(p4, ((long) p5));
        }
        return;
    }
}
