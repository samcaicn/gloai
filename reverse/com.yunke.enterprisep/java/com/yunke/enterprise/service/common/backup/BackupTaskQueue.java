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

    public static BackupTaskQueue()
    {
        com.yunke.enterprise.service.common.backup.BackupTaskQueue.sInstanceLock = new Object();
        return;
    }

    private BackupTaskQueue(android.content.Context p6)
    {
        this.taskQueue = new java.util.concurrent.LinkedBlockingQueue();
        this.keyTracker = new java.util.HashMap();
        this.isRunning = 0;
        this.sThread = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread("BackupTaskQueue");
        this.mTimeoutTask = new com.yunke.enterprise.service.common.backup.BackupTaskQueue$TimeoutTask(this, 0);
        this.ACTION_TIMEOUT = java.util.concurrent.TimeUnit.SECONDS.toMillis(10);
        this.context = p6;
        String v6_2 = new StringBuilder("BackupTaskQueue init:");
        v6_2.append(com.yunke.enterprise.service.common.device.DeviceBuild.getMANUFACTURER());
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", v6_2.toString());
        return;
    }

    public static bridge synthetic java.util.HashMap a(com.yunke.enterprise.service.common.backup.BackupTaskQueue p0)
    {
        return p0.keyTracker;
    }

    private void addTaskInner(com.yunke.enterprise.service.common.backup.BackupTask p8)
    {
        String v4 = p8.md5();
        try {
            com.yunke.enterprise.service.common.backup.BackupTaskQueue$Task v5_0;
            if (this.keyTracker.putIfAbsent(v4, Boolean.TRUE) == null) {
                v5_0 = 0;
                if (v5_0 == null) {
                    this.taskQueue.put(new com.yunke.enterprise.service.common.backup.BackupTaskQueue$Task(v4, p8));
                    boolean v8_2 = new StringBuilder(" 成功添加任务 任务个数: ");
                    v8_2.append(this.taskQueue.size());
                    com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", v8_2.toString());
                    if (!this.isRunning) {
                        this.executeNextTaskInner();
                    }
                } else {
                    int v1_8 = new StringBuilder(" 任务已存在: ");
                    v1_8.append(p8);
                    com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", v1_8.toString());
                    if (!this.isRunning) {
                        this.executeNextTaskInner();
                    }
                    return;
                }
            } else {
                v5_0 = 1;
            }
        } catch (boolean v8_5) {
            this.keyTracker.remove(v4);
            int v1_5 = new StringBuilder("添加队列失败: ");
            v1_5.append(v8_5);
            com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", v1_5.toString(), v8_5);
            if (!this.isRunning) {
            }
        } catch (boolean v8_7) {
            if (!this.isRunning) {
                this.executeNextTaskInner();
            }
            throw v8_7;
        }
        return;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.scheduler.YkHandlerThread b(com.yunke.enterprise.service.common.backup.BackupTaskQueue p0)
    {
        return p0.sThread;
    }

    public static bridge synthetic java.util.concurrent.BlockingQueue c(com.yunke.enterprise.service.common.backup.BackupTaskQueue p0)
    {
        return p0.taskQueue;
    }

    public static bridge synthetic void d(com.yunke.enterprise.service.common.backup.BackupTaskQueue p1)
    {
        p1.isRunning = 0;
        return;
    }

    public static bridge synthetic void e(com.yunke.enterprise.service.common.backup.BackupTaskQueue p0, com.yunke.enterprise.service.common.backup.BackupTask p1)
    {
        p0.addTaskInner(p1);
        return;
    }

    private void executeNextTaskInner()
    {
        Object v2_8 = new StringBuilder("Executing task. Queue size: ");
        v2_8.append(this.taskQueue.size());
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", v2_8.toString());
        if (!this.taskQueue.isEmpty()) {
            this.isRunning = 1;
            try {
                Object v2_7 = ((com.yunke.enterprise.service.common.backup.BackupTaskQueue$Task) this.taskQueue.take());
            } catch (java.util.HashMap v0_5) {
                Object v1_15 = new StringBuilder("任务执行异常 > ");
                v1_15.append(v0_5.toString());
                com.elvishew.xlog.XLog$Log.e("BackupTaskQueue", v1_15.toString(), v0_5);
                return;
            }
            if (v2_7 != null) {
                android.content.Context v4_1 = new StringBuilder("执行备份任务. 队列数量: ");
                v4_1.append(this.taskQueue.size());
                v4_1.append(" ");
                v4_1.append(v2_7.value);
                com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", v4_1.toString());
                this.sThread.removeCallbacks(this.mTimeoutTask);
                Object v1_7 = this.mTimeoutTask;
                android.content.Context v4_3 = v2_7.value;
                v1_7.task = ((com.yunke.enterprise.service.common.backup.BackupTask) v4_3);
                this.sThread.postDelayed(v1_7, ((com.yunke.enterprise.service.common.backup.BackupTask) v4_3).getDelayTime());
                ((com.yunke.enterprise.service.common.backup.BackupTask) v2_7.value).backUp(this.context);
                Object v1_11 = new StringBuilder("执行备份: ");
                v1_11.append(v2_7.value);
                com.elvishew.xlog.XLog$Log.i("BackupTaskQueue", v1_11.toString());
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

    public static bridge synthetic void f(com.yunke.enterprise.service.common.backup.BackupTaskQueue p0)
    {
        p0.executeNextTaskInner();
        return;
    }

    public static bridge synthetic void g(com.yunke.enterprise.service.common.backup.BackupTaskQueue p1, java.util.concurrent.atomic.AtomicInteger p2)
    {
        p1.notifyLock(p2, 1);
        return;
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
        java.util.concurrent.atomic.AtomicInteger v0_3 = new StringBuilder("clearBackupDataTask start: ");
        v0_3.append(this.taskQueue.size());
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", v0_3.toString());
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
        android.os.Bundle v1_3 = new StringBuilder("queryBackupDataTaskInfo start: ");
        v1_3.append(v0_1);
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", v1_3.toString());
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putInt("size", v0_1);
        return v1_1;
    }
}
