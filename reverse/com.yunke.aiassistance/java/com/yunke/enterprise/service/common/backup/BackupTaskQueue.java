package com.yunke.enterprise.service.common.backup;
public class BackupTaskQueue {
    private static final String TAG = "BackupTaskQueue";
    private static volatile com.yunke.enterprise.service.common.backup.BackupTaskQueue sInstance;
    private static final Object sInstanceLock;
    private final long ACTION_TIMEOUT;
    private final android.content.Context context;
    private boolean isRunning;
    private final java.util.HashMap keyTracker;
    private final com.yunke.enterprise.service.common.backup.BackupTaskQueue$TimeoutTask mTimeoutTask;
    private final com.yunke.enterprise.service.common.scheduler.YkHandlerThread sThread;
    private final java.util.concurrent.BlockingQueue taskQueue;

    static bridge synthetic java.util.HashMap -$$Nest$fgetkeyTracker(com.yunke.enterprise.service.common.backup.BackupTaskQueue p0)
    {
        return p0.keyTracker;
    }

    static bridge synthetic com.yunke.enterprise.service.common.scheduler.YkHandlerThread -$$Nest$fgetsThread(com.yunke.enterprise.service.common.backup.BackupTaskQueue p0)
    {
        return p0.sThread;
    }

    static bridge synthetic java.util.concurrent.BlockingQueue -$$Nest$fgettaskQueue(com.yunke.enterprise.service.common.backup.BackupTaskQueue p0)
    {
        return p0.taskQueue;
    }

    static bridge synthetic void -$$Nest$fputisRunning(com.yunke.enterprise.service.common.backup.BackupTaskQueue p0, boolean p1)
    {
        p0.isRunning = p1;
        return;
    }

    static bridge synthetic void -$$Nest$maddTaskInner(com.yunke.enterprise.service.common.backup.BackupTaskQueue p0, com.yunke.enterprise.service.common.backup.BackupTask p1)
    {
        p0.addTaskInner(p1);
        return;
    }

    static bridge synthetic void -$$Nest$mexecuteNextTaskInner(com.yunke.enterprise.service.common.backup.BackupTaskQueue p0)
    {
        p0.executeNextTaskInner();
        return;
    }

    static bridge synthetic void -$$Nest$mnotifyLock(com.yunke.enterprise.service.common.backup.BackupTaskQueue p0, java.util.concurrent.atomic.AtomicInteger p1, int p2)
    {
        p0.notifyLock(p1, p2);
        return;
    }

    static BackupTaskQueue()
    {
        com.yunke.enterprise.service.common.backup.BackupTaskQueue.sInstanceLock = new Object();
        return;
    }

    private BackupTaskQueue(android.content.Context p5)
    {
        this.taskQueue = new java.util.concurrent.LinkedBlockingQueue();
        this.keyTracker = new java.util.HashMap();
        this.isRunning = 0;
        this.sThread = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread("BackupTaskQueue");
        this.mTimeoutTask = new com.yunke.enterprise.service.common.backup.BackupTaskQueue$TimeoutTask(this, 0);
        this.ACTION_TIMEOUT = java.util.concurrent.TimeUnit.SECONDS.toMillis(10);
        this.context = p5;
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", new StringBuilder("BackupTaskQueue init:").append(com.yunke.enterprise.service.common.device.DeviceBuild.getMANUFACTURER()).toString());
        return;
    }

    private void addTaskInner(com.yunke.enterprise.service.common.backup.BackupTask p8)
    {
        String v4 = p8.md5();
        try {
            if (this.keyTracker.putIfAbsent(v4, Boolean.TRUE) == null) {
                this.taskQueue.put(new com.yunke.enterprise.service.common.backup.BackupTaskQueue$Task(v4, p8));
                com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", new StringBuilder(" 成功添加任务 任务个数: ").append(this.taskQueue.size()).toString());
                if (!this.isRunning) {
                    this.executeNextTaskInner();
                    return;
                }
            } else {
                com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", new StringBuilder(" 任务已存在: ").append(p8).toString());
                if (!this.isRunning) {
                    this.executeNextTaskInner();
                    return;
                }
            }
        } catch (boolean v8_6) {
            this.keyTracker.remove(v4);
            com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", new StringBuilder("添加队列失败: ").append(v8_6).toString(), v8_6);
            if (!this.isRunning) {
                this.executeNextTaskInner();
            }
        } catch (boolean v8_8) {
            if (!this.isRunning) {
                this.executeNextTaskInner();
            }
            throw v8_8;
        }
        return;
    }

    private void executeNextTaskInner()
    {
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", new StringBuilder("Executing task. Queue size: ").append(this.taskQueue.size()).toString());
        if (!this.taskQueue.isEmpty()) {
            this.isRunning = 1;
            try {
                Object v2_7 = ((com.yunke.enterprise.service.common.backup.BackupTaskQueue$Task) this.taskQueue.take());
            } catch (java.util.HashMap v0_6) {
                com.elvishew.xlog.XLog$Log.e("BackupTaskQueue", new StringBuilder("任务执行异常 > ").append(v0_6.toString()).toString(), v0_6);
                return;
            }
            if (v2_7 != null) {
                com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", new StringBuilder("执行备份任务. 队列数量: ").append(this.taskQueue.size()).append(" ").append(v2_7.value).toString());
                this.sThread.removeCallbacks(this.mTimeoutTask);
                this.mTimeoutTask.task = ((com.yunke.enterprise.service.common.backup.BackupTask) v2_7.value);
                this.sThread.postDelayed(this.mTimeoutTask, ((com.yunke.enterprise.service.common.backup.BackupTask) v2_7.value).getDelayTime());
                ((com.yunke.enterprise.service.common.backup.BackupTask) v2_7.value).backUp(this.context);
                com.elvishew.xlog.XLog$Log.i("BackupTaskQueue", new StringBuilder("执行备份: ").append(v2_7.value).toString());
                this.keyTracker.remove(v2_7.key);
                return;
            } else {
                return;
            }
        } else {
            this.isRunning = 0;
            com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", "任务执行完毕.");
            return;
        }
    }

    public static com.yunke.enterprise.service.common.backup.BackupTaskQueue getInstance(android.content.Context p2)
    {
        if (com.yunke.enterprise.service.common.backup.BackupTaskQueue.sInstance == null) {
            try {
                if (com.yunke.enterprise.service.common.backup.BackupTaskQueue.sInstance == null) {
                    com.yunke.enterprise.service.common.backup.BackupTaskQueue.sInstance = new com.yunke.enterprise.service.common.backup.BackupTaskQueue(p2);
                }
            } catch (Throwable v2_2) {
                throw v2_2;
            }
        }
        return com.yunke.enterprise.service.common.backup.BackupTaskQueue.sInstance;
    }

    private void notifyLock(java.util.concurrent.atomic.AtomicInteger p1, int p2)
    {
        try {
            p1.set(p2);
            p1.notify();
            return;
        } catch (Throwable v2_1) {
            throw v2_1;
        }
    }

    private boolean waitLock(java.util.concurrent.atomic.AtomicInteger p9)
    {
        int v0_2 = (android.os.SystemClock.uptimeMillis() + this.ACTION_TIMEOUT);
        try {
            while(true) {
                int v3 = 0;
                InterruptedException v2_2.printStackTrace();
            }
            return 0;
        } catch (int v0_1) {
            throw v0_1;
        }
        if (p9.get() != 0) {
            if (p9.get() == 1) {
                v3 = 1;
            }
            return v3;
        } else {
            try {
                long v4_1 = (v0_2 - android.os.SystemClock.uptimeMillis());
            } catch (InterruptedException v2_2) {
            }
            if (v4_1 > 0) {
                p9.wait(v4_1);
            }
        }
        return 0;
    }

    public void addTask(com.yunke.enterprise.service.common.backup.BackupTask p3)
    {
        this.sThread.post(new com.yunke.enterprise.service.common.backup.BackupTaskQueue$1(this, p3));
        return;
    }

    public void clearBackupDataTask()
    {
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", new StringBuilder("clearBackupDataTask start: ").append(this.taskQueue.size()).toString());
        java.util.concurrent.atomic.AtomicInteger v0_2 = new java.util.concurrent.atomic.AtomicInteger(0);
        this.sThread.removeCallbacksAndMessages(0);
        this.sThread.post(new com.yunke.enterprise.service.common.backup.BackupTaskQueue$3(this, v0_2));
        this.waitLock(v0_2);
        return;
    }

    public void executeNextTask()
    {
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", "executeNextTask");
        this.sThread.removeCallbacks(this.mTimeoutTask);
        this.sThread.post(new com.yunke.enterprise.service.common.backup.BackupTaskQueue$2(this));
        return;
    }

    public android.os.Bundle queryBackupDataTaskInfo()
    {
        int v0_1 = this.taskQueue.size();
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", new StringBuilder("queryBackupDataTaskInfo start: ").append(v0_1).toString());
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putInt("size", v0_1);
        return v1_1;
    }
}
