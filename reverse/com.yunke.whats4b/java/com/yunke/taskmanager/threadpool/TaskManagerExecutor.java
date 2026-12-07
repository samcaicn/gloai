package com.yunke.taskmanager.threadpool;
 class TaskManagerExecutor implements com.yunke.taskmanager.iface.ITaskExecutor {
    private static final String TAG = "TM_TaskManagerExecutor";
    private final int HIGH_PRIORITY_THREAD_MAX_SIZE;
    private int NORMAL_PRIORITY_THREAD_MAX_SIZE;
    private int REJECT_QUEUE_BUSY_TASK_SIZE;
    private int aliveThreadCount;
    private int cupCores;
    private volatile boolean executeIdleHigh;
    private volatile boolean executeIdleNormal;
    private java.util.concurrent.ThreadPoolExecutor extensionExecutor;
    private Runnable hiRunnable;
    private com.yunke.taskmanager.threadpool.TaskBlockingQueue highPriorityRejectedQueue;
    private int[] lock;
    private java.util.concurrent.ThreadPoolExecutor mBackgroundExecutor;
    private java.util.concurrent.ThreadPoolExecutor mHighPriorityExecutor;
    private final android.os.Handler mMainThreadHandler;
    private int maxRunningAmount;
    private Runnable normalRunnable;
    private com.yunke.taskmanager.threadpool.TaskBlockingQueue rejectedQueue;
    private android.os.Handler workHandler;
    private volatile android.os.Handler workHandlerLowPriority;

    public TaskManagerExecutor()
    {
        this.mMainThreadHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.rejectedQueue = new com.yunke.taskmanager.threadpool.TaskBlockingQueue();
        this.highPriorityRejectedQueue = new com.yunke.taskmanager.threadpool.TaskBlockingQueue();
        this.HIGH_PRIORITY_THREAD_MAX_SIZE = 3;
        this.NORMAL_PRIORITY_THREAD_MAX_SIZE = 5;
        this.REJECT_QUEUE_BUSY_TASK_SIZE = 3;
        this.executeIdleHigh = 0;
        this.executeIdleNormal = 0;
        int v0_4 = new int[0];
        this.lock = v0_4;
        this.hiRunnable = new com.yunke.taskmanager.threadpool.TaskManagerExecutor$1(this);
        this.normalRunnable = new com.yunke.taskmanager.threadpool.TaskManagerExecutor$2(this);
        this.cupCores = com.yunke.taskmanager.threadpool.TaskManagerExecutor.getCpuCores();
        int v0_11 = new android.os.HandlerThread("TaskManager-back");
        v0_11.start();
        this.workHandler = new android.os.Handler(v0_11.getLooper());
        this.initThreadPool();
        this.initHightPriorityThreadPool();
        this.maxRunningAmount = 2147483647;
        return;
    }

    static synthetic void access$000(com.yunke.taskmanager.threadpool.TaskManagerExecutor p0, int p1)
    {
        p0.handleTaskDeque(p1);
        return;
    }

    private static int getCpuCores()
    {
        int v0 = 1;
        try {
            int v1_3 = new java.io.File("/sys/devices/system/cpu/").listFiles(new com.yunke.taskmanager.threadpool.TaskManagerExecutor$3()).length;
        } catch (Exception) {
            v1_3 = 1;
        }
        if (v1_3 >= 1) {
            v0 = v1_3;
        }
        return v0;
    }

    private void handleHighPriority(com.yunke.taskmanager.TaskWrapper p7, int p8, boolean p9)
    {
        if (p9 != 0) {
            try {
                if (this.aliveThreadCount <= this.maxRunningAmount) {
                } else {
                    String v3_0 = new Object[1];
                    v3_0[0] = new StringBuilder().append(p7).append(" normal task is rejected").toString();
                    com.yunke.taskmanager.other.TMLog.d("TM_TaskManagerExecutor", v3_0);
                    Object[] v2_2 = new Object[1];
                    v2_2[0] = new StringBuilder().append("task rejected as exceeded max count ").append(this.aliveThreadCount).append(" ").append(this.maxRunningAmount).toString();
                    com.yunke.taskmanager.other.TMLog.d("TM_TaskManagerExecutor", v2_2);
                    this.onRejectTask(p7, this.executeIdleHigh, p8);
                    return;
                }
            } catch (Throwable v7_1) {
                throw v7_1;
            }
            this.mHighPriorityExecutor.execute(p7);
            this.executeIdleHigh = 0;
            return;
        }
        try {
            this.mHighPriorityExecutor.execute(p7);
            this.executeIdleHigh = 0;
            return;
        } catch (Exception) {
            int vtmp1 = this.highPriorityRejectedQueue.size();
            if (p9 != 0) {
                if (vtmp1 > 3) {
                    if (this.rejectedQueue.size() < (this.NORMAL_PRIORITY_THREAD_MAX_SIZE / 2)) {
                        this.handleNormalPriority(p7, p8, 0);
                        return;
                    }
                }
            }
            this.onRejectTask(p7, this.executeIdleHigh, p8);
            return;
        }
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

    private void handleNormalPriority(com.yunke.taskmanager.TaskWrapper p7, int p8, boolean p9)
    {
        if (p9) {
            try {
                if (this.aliveThreadCount <= this.maxRunningAmount) {
                } else {
                    String v3_0 = new Object[1];
                    v3_0[0] = new StringBuilder().append(p7).append(" normal task is rejected").toString();
                    com.yunke.taskmanager.other.TMLog.d("TM_TaskManagerExecutor", v3_0);
                    Object[] v2_2 = new Object[1];
                    v2_2[0] = new StringBuilder().append("task rejected as exceeded max count ").append(this.aliveThreadCount).append(" ").append(this.maxRunningAmount).toString();
                    com.yunke.taskmanager.other.TMLog.d("TM_TaskManagerExecutor", v2_2);
                    this.onRejectTask(p7, this.executeIdleNormal, p8);
                    return;
                }
            } catch (Throwable v7_1) {
                throw v7_1;
            }
            this.mBackgroundExecutor.execute(p7);
            this.executeIdleNormal = 0;
            return;
        }
        try {
            this.mBackgroundExecutor.execute(p7);
            this.executeIdleNormal = 0;
            return;
        } catch (Exception) {
            if (p9) {
                boolean v9_1 = this.mHighPriorityExecutor;
                if (v9_1) {
                    if (this.isThreadPoolIdle(v9_1)) {
                        this.handleHighPriority(p7, p8, 0);
                        return;
                    }
                }
            }
            this.onRejectTask(p7, this.executeIdleNormal, p8);
            return;
        }
    }

    private void handleTaskDeque(int p4)
    {
        String v1_0;
        if (p4 != 10) {
            v1_0 = this.rejectedQueue.pollFirst();
            if (v1_0 == null) {
                v1_0 = this.highPriorityRejectedQueue.pollFirst();
            }
        } else {
            v1_0 = this.highPriorityRejectedQueue.pollFirst();
            if (v1_0 == null) {
                v1_0 = this.rejectedQueue.pollFirst();
            }
        }
        if (v1_0 == null) {
            if (p4 != 10) {
                this.executeIdleNormal = 1;
            } else {
                this.executeIdleHigh = 1;
            }
            if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
                int v4_2 = new Object[1];
                v4_2[0] = new StringBuilder().append("dequeue fail , nothing to run ").append(this.aliveThreadCount).toString();
                com.yunke.taskmanager.other.TMLog.e("TM_TaskManagerExecutor", v4_2);
            }
            if (this.aliveThreadCount < 2) {
                this.offerFromWaitingQueue();
            }
        } else {
            this.executeOnBackgroundThread(v1_0, p4, v1_0.getTaskPriority());
        }
        return;
    }

    private void initHightPriorityThreadPool()
    {
        if (this.mHighPriorityExecutor == null) {
            java.util.concurrent.ThreadPoolExecutor v0_1 = new java.util.concurrent.ThreadPoolExecutor;
            v0_1(0, 3, 60, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.SynchronousQueue(), new com.yunke.taskmanager.threadpool.TaskManagerExecutor$DefaultThreadFactory("TMh", 10));
            this.mHighPriorityExecutor = v0_1;
        }
        return;
    }

    private void initThreadPool()
    {
        if (this.mBackgroundExecutor == null) {
            java.util.concurrent.ThreadPoolExecutor v0_4 = (this.cupCores - 2);
            if (v0_4 < 3) {
                v0_4 = 3;
            }
            this.NORMAL_PRIORITY_THREAD_MAX_SIZE = v0_4;
            java.util.concurrent.ThreadPoolExecutor v0_5 = new java.util.concurrent.ThreadPoolExecutor;
            v0_5(2, this.NORMAL_PRIORITY_THREAD_MAX_SIZE, 60, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.SynchronousQueue(), new com.yunke.taskmanager.threadpool.TaskManagerExecutor$DefaultThreadFactory("TMn", 5));
            this.mBackgroundExecutor = v0_5;
        }
        if (this.extensionExecutor == null) {
            java.util.concurrent.ThreadPoolExecutor v0_2 = new java.util.concurrent.ThreadPoolExecutor;
            v0_2(0, this.cupCores, 10, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.SynchronousQueue(), new com.yunke.taskmanager.threadpool.TaskManagerExecutor$DefaultThreadFactory("TMr", 5));
            this.extensionExecutor = v0_2;
        }
        return;
    }

    private boolean isThreadPoolIdle(java.util.concurrent.ThreadPoolExecutor p4)
    {
        int v0 = 1;
        if (p4 != 0) {
            int v1 = p4.getPoolSize();
            if ((v1 >= p4.getMaximumPoolSize()) && (p4.getActiveCount() >= v1)) {
                v0 = 0;
            }
        }
        return v0;
    }

    private void notifyAdd(boolean p2, int p3)
    {
        if (p2 != null) {
            Runnable v2_2;
            if (p3 != 10) {
                this.executeIdleNormal = 0;
                v2_2 = this.normalRunnable;
            } else {
                v2_2 = this.hiRunnable;
                this.executeIdleHigh = 0;
            }
            this.workHandler.removeCallbacks(v2_2);
            this.workHandler.post(v2_2);
        }
        return;
    }

    private void offerFromWaitingQueue()
    {
        com.yunke.taskmanager.Task v0_1 = com.yunke.taskmanager.impl.model.TaskContainer.getInstance().offerTaskInIdleState(1);
        if (v0_1 != null) {
            if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
                com.yunke.taskmanager.TaskManager v1_2 = new Object[1];
                v1_2[0] = new StringBuilder().append("!!! idle task is to run ").append(v0_1).toString();
                com.yunke.taskmanager.other.TMLog.d("TM_TaskManagerExecutor", v1_2);
            }
            v0_1.disableIdleRun();
            com.yunke.taskmanager.TaskManager.getInstance().enqueue(v0_1);
        }
        return;
    }

    private void onRejectTask(com.yunke.taskmanager.TaskWrapper p4, boolean p5, int p6)
    {
        if (p6 == 2147483647) {
            try {
                this.extensionExecutor.execute(p4);
                com.yunke.taskmanager.threadpool.TaskBlockingQueue v2_1 = 1;
            } catch (Exception) {
                v2_1 = 0;
            }
            if (v2_1 != null) {
                Object[] v4_1 = new Object[1];
                v4_1[0] = "task is handled by extension executor.";
                com.yunke.taskmanager.other.TMLog.d("TM_TaskManagerExecutor", v4_1);
                return;
            }
        }
        if (p6 != 10) {
            this.rejectedQueue.addLast(p4, p6);
        } else {
            this.highPriorityRejectedQueue.addLast(p4, p6);
        }
        this.notifyAdd(p5, p6);
        return;
    }

    public void bringToFront(int p2)
    {
        this.rejectedQueue.bringToFront(p2);
        return;
    }

    public void dequeue(int p3)
    {
        this.aliveThreadCount = (this.aliveThreadCount - 1);
        if (p3 != 10) {
            this.workHandler.post(this.normalRunnable);
        } else {
            this.workHandler.post(this.hiRunnable);
        }
        return;
    }

    public void dumpData()
    {
        com.yunke.taskmanager.threadpool.TaskBlockingQueue v0_1 = new StringBuilder();
        v0_1.append("EXE：rejected queue size is ");
        v0_1.append(this.rejectedQueue.size());
        com.yunke.taskmanager.threadpool.TaskBlockingQueue v3_0 = new Object[1];
        v3_0[0] = v0_1.toString();
        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v3_0);
        this.rejectedQueue.printTasks();
        try {
            if (!this.highPriorityRejectedQueue.isEmpty()) {
                v0_1.append(this.highPriorityRejectedQueue.size());
                Object[] v1_5 = new Object[1];
                v1_5[0] = v0_1.toString();
                com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v1_5);
                this.highPriorityRejectedQueue.printTasks();
            }
        } catch (com.yunke.taskmanager.threadpool.TaskBlockingQueue v0_5) {
            throw v0_5;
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

    public void executeOnBackgroundThread(com.yunke.taskmanager.TaskWrapper p3, int p4, int p5)
    {
        p3.enqueueMark(p5);
        if ((p4) && (p4 != com.yunke.taskmanager.ThreadPriority.NORMAL)) {
            if (p4 != com.yunke.taskmanager.ThreadPriority.MAX) {
                if (p4 != com.yunke.taskmanager.ThreadPriority.MIN) {
                    boolean v4_8 = this.mHighPriorityExecutor;
                    if ((!v4_8) || ((v4_8.getPoolSize() <= 0) || (!this.highPriorityRejectedQueue.isEmpty()))) {
                        if ((this.rejectedQueue.size() >= this.REJECT_QUEUE_BUSY_TASK_SIZE) && (!this.isThreadPoolIdle(this.mBackgroundExecutor))) {
                            this.handleNormalPriority(p3, p5, 1);
                        } else {
                            this.handleNormalPriority(p3, p5, 1);
                        }
                    } else {
                        this.handleHighPriority(p3, p5, 1);
                    }
                } else {
                    this.handleLowPriority(p3);
                }
            } else {
                this.handleHighPriority(p3, p5, 1);
            }
        } else {
            this.handleNormalPriority(p3, p5, 1);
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
        try {
            this.aliveThreadCount = (this.aliveThreadCount + 1);
            return;
        } catch (Throwable v1_2) {
            throw v1_2;
        }
    }

    public void postToMainThread(com.yunke.taskmanager.TaskWrapper p2)
    {
        this.mMainThreadHandler.post(p2);
        return;
    }

    public boolean removeTask(int p2)
    {
        if ((!this.rejectedQueue.removeTaskById(p2)) && (!this.highPriorityRejectedQueue.removeTaskById(p2))) {
            int v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        return v2_2;
    }

    public boolean removeTaskByToken(Object p2)
    {
        if ((!this.rejectedQueue.removeTaskByToken(p2)) && (!this.highPriorityRejectedQueue.removeTaskByToken(p2))) {
            int v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        return v2_2;
    }

    public void setMaxRunningThreadCount(int p2)
    {
        if (p2 < 0) {
            this.maxRunningAmount = 2147483647;
        }
        this.maxRunningAmount = p2;
        return;
    }

    public void trigger()
    {
        this.workHandler.post(this.hiRunnable);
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
