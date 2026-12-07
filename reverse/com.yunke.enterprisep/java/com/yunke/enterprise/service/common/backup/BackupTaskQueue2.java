package com.yunke.enterprise.service.common.backup;
public class BackupTaskQueue2 {
    private static final long MAX_EXEC_TIME = 0;
    public static final String TAG = "BackupTaskQueue2";
    private static volatile com.yunke.enterprise.service.common.backup.BackupTaskQueue2 sInstance;
    private static final Object sInstanceLock;
    private final long ACTION_TIMEOUT;
    private final android.content.Context context;
    private boolean isRunning;
    private final java.util.HashMap keyTracker;
    private final com.yunke.enterprise.service.common.backup.BackupPackageMonitor mBackupPackageMonitor;
    private long mConsumptionFlag;
    private final com.yunke.enterprise.service.common.backup.BackupTaskQueue2$MaxWaitTimeout mMaxWaitTimeout;
    private final com.yunke.enterprise.service.common.backup.BackupTaskQueue2$TimeoutTask mTimeoutTask;
    private final com.yunke.enterprise.service.common.scheduler.YkHandlerThread sThread;
    private final java.util.concurrent.BlockingQueue taskQueue;

    public static BackupTaskQueue2()
    {
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2.sInstanceLock = new Object();
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2.MAX_EXEC_TIME = java.util.concurrent.TimeUnit.MINUTES.toMillis(5);
        return;
    }

    private BackupTaskQueue2(android.content.Context p6)
    {
        this.taskQueue = new java.util.concurrent.LinkedBlockingQueue();
        this.keyTracker = new java.util.HashMap();
        this.isRunning = 0;
        this.sThread = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread("BackupTaskQueue2");
        this.mTimeoutTask = new com.yunke.enterprise.service.common.backup.BackupTaskQueue2$TimeoutTask(this, 0);
        this.mMaxWaitTimeout = new com.yunke.enterprise.service.common.backup.BackupTaskQueue2$MaxWaitTimeout(this, 0);
        this.ACTION_TIMEOUT = java.util.concurrent.TimeUnit.SECONDS.toMillis(10);
        this.context = p6;
        this.mBackupPackageMonitor = new com.yunke.enterprise.service.common.backup.BackupPackageMonitor(p6, new com.yunke.enterprise.service.common.backup.BackupTaskQueue2$1(this));
        String v6_2 = new StringBuilder("BackupTaskQueue2 init:");
        v6_2.append(com.yunke.enterprise.service.common.device.DeviceBuild.getMANUFACTURER());
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", v6_2.toString());
        return;
    }

    public static bridge synthetic java.util.HashMap a(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p0)
    {
        return p0.keyTracker;
    }

    private void addTaskInner(com.yunke.enterprise.service.common.backup.BackupTask p8)
    {
        String v4 = p8.md5();
        try {
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2$Task v5_0;
            if (this.keyTracker.putIfAbsent(v4, Boolean.TRUE) == null) {
                v5_0 = 0;
                if (v5_0 == null) {
                    this.taskQueue.put(new com.yunke.enterprise.service.common.backup.BackupTaskQueue2$Task(v4, p8));
                    boolean v8_2 = new StringBuilder(" 成功添加任务 任务个数: ");
                    v8_2.append(this.taskQueue.size());
                    com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", v8_2.toString());
                    if (!this.isRunning) {
                        this.executeNextTaskInner();
                    }
                } else {
                    int v1_8 = new StringBuilder(" 任务已存在: ");
                    v1_8.append(p8);
                    com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", v1_8.toString());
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
            com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", v1_5.toString(), v8_5);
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

    public static bridge synthetic com.yunke.enterprise.service.common.backup.BackupTaskQueue2$MaxWaitTimeout b(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p0)
    {
        return p0.mMaxWaitTimeout;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.scheduler.YkHandlerThread c(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p0)
    {
        return p0.sThread;
    }

    public static bridge synthetic java.util.concurrent.BlockingQueue d(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p0)
    {
        return p0.taskQueue;
    }

    private void doBackUp()
    {
        java.util.HashMap v0_0 = "BackupTaskQueue2";
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2$Task v4_6 = 0;
        try {
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2$Task v5_2 = ((com.yunke.enterprise.service.common.backup.BackupTaskQueue2$Task) this.taskQueue.take());
        } catch (java.util.HashMap v1_1) {
            try {
                Object v2_13 = new StringBuilder("任务执行异常 > ");
                v2_13.append(v1_1.toString());
                com.elvishew.xlog.XLog$Log.e(v0_0, v2_13.toString(), v1_1);
            } catch (java.util.HashMap v0_1) {
                if (v4_6 != null) {
                    this.keyTracker.remove(v4_6.key);
                }
                throw v0_1;
            }
            if (v4_6 == null) {
                return;
            } else {
                v0_0 = this.keyTracker;
                java.util.HashMap v1_4 = v4_6.key;
                v0_0.remove(v1_4);
                return;
            }
        }
        if (v5_2 != null) {
            try {
                com.yunke.enterprise.service.common.backup.BackupTaskQueue2$Task v4_1 = new StringBuilder("执行备份任务. 队列数量: ");
                v4_1.append(this.taskQueue.size());
                v4_1.append(" ");
                v4_1.append(v5_2.value);
                com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", v4_1.toString());
                this.sThread.removeCallbacks(this.mTimeoutTask);
                Object v2_7 = this.mTimeoutTask;
                com.yunke.enterprise.service.common.backup.BackupTaskQueue2$Task v4_3 = v5_2.value;
                v2_7.task = ((com.yunke.enterprise.service.common.backup.BackupTask) v4_3);
                this.sThread.postDelayed(v2_7, ((com.yunke.enterprise.service.common.backup.BackupTask) v4_3).getDelayTime());
                ((com.yunke.enterprise.service.common.backup.BackupTask) v5_2.value).backUp(this.context);
                Object v2_11 = new StringBuilder("执行备份: ");
                v2_11.append(v5_2.value);
                com.elvishew.xlog.XLog$Log.i("BackupTaskQueue2", v2_11.toString());
                v0_0 = this.keyTracker;
                v1_4 = v5_2.key;
            } catch (java.util.HashMap v1_1) {
                v4_6 = v5_2;
            }
        } else {
            if (v5_2 != null) {
                this.keyTracker.remove(v5_2.key);
            }
            return;
        }
    }

    public static bridge synthetic void e(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p1)
    {
        p1.isRunning = 0;
        return;
    }

    private void executeNextTask()
    {
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", "executeNextTask");
        this.sThread.removeCallbacks(this.mTimeoutTask);
        this.sThread.post(new com.yunke.enterprise.service.common.backup.BackupTaskQueue2$3(this));
        return;
    }

    private void executeNextTaskInner()
    {
        if (!this.isTaskFinished()) {
            try {
                String v0_7 = ((com.yunke.enterprise.service.common.backup.BackupTaskQueue2$Task) this.taskQueue.peek());
            } catch (String v0_6) {
                com.yunke.enterprise.service.common.backup.BackupPackageMonitor v1_15 = new StringBuilder("任务执行异常 > ");
                v1_15.append(v0_6.toString());
                com.elvishew.xlog.XLog$Log.e("BackupTaskQueue2", v1_15.toString(), v0_6);
                return;
            }
            if (v0_7 != null) {
                this.isRunning = 1;
                if (this.mConsumptionFlag > 0) {
                    if ((android.os.SystemClock.elapsedRealtime() - this.mConsumptionFlag) <= com.yunke.enterprise.service.common.backup.BackupTaskQueue2.MAX_EXEC_TIME) {
                        this.doBackUp();
                        return;
                    } else {
                        this.mConsumptionFlag = 0;
                    }
                }
                if ((!this.isTopCheckEnable()) || (android.text.TextUtils.isEmpty(((com.yunke.enterprise.service.common.backup.BackupTask) v0_7.value).pkgName))) {
                    this.doBackUp();
                    return;
                } else {
                    this.sThread.removeCallbacks(this.mMaxWaitTimeout);
                    this.sThread.postDelayed(this.mMaxWaitTimeout, java.util.concurrent.TimeUnit.HOURS.toMillis(1));
                    this.mBackupPackageMonitor.stop();
                    this.mBackupPackageMonitor.start(((com.yunke.enterprise.service.common.backup.BackupTask) v0_7.value).pkgName);
                    return;
                }
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public static bridge synthetic void f(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p0, long p1)
    {
        p0.mConsumptionFlag = p1;
        return;
    }

    public static bridge synthetic void g(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p0, com.yunke.enterprise.service.common.backup.BackupTask p1)
    {
        p0.addTaskInner(p1);
        return;
    }

    public static com.yunke.enterprise.service.common.backup.BackupTaskQueue2 getInstance(android.content.Context p2)
    {
        if (com.yunke.enterprise.service.common.backup.BackupTaskQueue2.sInstance == null) {
            try {
                if (com.yunke.enterprise.service.common.backup.BackupTaskQueue2.sInstance == null) {
                    com.yunke.enterprise.service.common.backup.BackupTaskQueue2.sInstance = new com.yunke.enterprise.service.common.backup.BackupTaskQueue2(p2);
                }
            } catch (Throwable v2_2) {
                throw v2_2;
            }
        }
        return com.yunke.enterprise.service.common.backup.BackupTaskQueue2.sInstance;
    }

    public static bridge synthetic void h(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p0)
    {
        p0.doBackUp();
        return;
    }

    public static bridge synthetic void i(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p0)
    {
        p0.executeNextTaskInner();
        return;
    }

    private boolean isTaskFinished()
    {
        int v0_3 = new StringBuilder("Executing task. Queue size: ");
        v0_3.append(this.taskQueue.size());
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", v0_3.toString());
        if (!this.taskQueue.isEmpty()) {
            return 0;
        } else {
            this.isRunning = 0;
            this.mConsumptionFlag = 0;
            com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", "任务执行完毕.");
            return 1;
        }
    }

    private boolean isTopCheckEnable()
    {
        if ((!com.yunke.enterprise.service.common.RomUtils.isOppo()) && ((!com.yunke.enterprise.service.common.RomUtils.isRealme()) && ((!com.yunke.enterprise.service.common.RomUtils.isHuawei()) && (!com.yunke.enterprise.service.common.RomUtils.isHonor())))) {
            int v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public static bridge synthetic boolean j(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p0)
    {
        return p0.isTaskFinished();
    }

    public static bridge synthetic void k(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p1, java.util.concurrent.atomic.AtomicInteger p2)
    {
        p1.notifyLock(p2, 1);
        return;
    }

    public static bridge synthetic long l()
    {
        return com.yunke.enterprise.service.common.backup.BackupTaskQueue2.MAX_EXEC_TIME;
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
        this.sThread.post(new com.yunke.enterprise.service.common.backup.BackupTaskQueue2$2(this, p3));
        return;
    }

    public void clearBackupDataTask()
    {
        java.util.concurrent.atomic.AtomicInteger v0_3 = new StringBuilder("clearBackupDataTask start: ");
        v0_3.append(this.taskQueue.size());
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", v0_3.toString());
        java.util.concurrent.atomic.AtomicInteger v0_2 = new java.util.concurrent.atomic.AtomicInteger(0);
        this.sThread.removeCallbacksAndMessages(0);
        this.sThread.post(new com.yunke.enterprise.service.common.backup.BackupTaskQueue2$4(this, v0_2));
        this.waitLock(v0_2);
        return;
    }

    public android.os.Bundle queryBackupDataTaskInfo()
    {
        int v0_1 = this.taskQueue.size();
        android.os.Bundle v1_3 = new StringBuilder("queryBackupDataTaskInfo start: ");
        v1_3.append(v0_1);
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", v1_3.toString());
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putInt("size", v0_1);
        return v1_1;
    }
}
