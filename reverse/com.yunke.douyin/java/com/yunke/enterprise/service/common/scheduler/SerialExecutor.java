package com.yunke.enterprise.service.common.scheduler;
public class SerialExecutor {
    private static final int BACKUP_POOL_SIZE = 5;
    private static final int CORE_POOL_SIZE = 1;
    private static final int KEEP_ALIVE_SECONDS = 3;
    private static final int MAXIMUM_POOL_SIZE = 20;
    public static final String TAG = "SerialExecutor";
    public static final java.util.concurrent.Executor THREAD_POOL_EXECUTOR;
    private static java.util.concurrent.ThreadPoolExecutor sBackupExecutor;
    private static java.util.concurrent.LinkedBlockingQueue sBackupExecutorQueue;
    private static final java.util.concurrent.RejectedExecutionHandler sRunOnSerialPolicy;
    private static final java.util.concurrent.ThreadFactory sThreadFactory;
    Runnable mActive;
    final java.util.ArrayDeque mTasks;

    static bridge synthetic java.util.concurrent.ThreadPoolExecutor -$$Nest$sfgetsBackupExecutor()
    {
        return com.yunke.enterprise.service.common.scheduler.SerialExecutor.sBackupExecutor;
    }

    static bridge synthetic java.util.concurrent.LinkedBlockingQueue -$$Nest$sfgetsBackupExecutorQueue()
    {
        return com.yunke.enterprise.service.common.scheduler.SerialExecutor.sBackupExecutorQueue;
    }

    static bridge synthetic java.util.concurrent.ThreadFactory -$$Nest$sfgetsThreadFactory()
    {
        return com.yunke.enterprise.service.common.scheduler.SerialExecutor.sThreadFactory;
    }

    static bridge synthetic void -$$Nest$sfputsBackupExecutor(java.util.concurrent.ThreadPoolExecutor p0)
    {
        com.yunke.enterprise.service.common.scheduler.SerialExecutor.sBackupExecutor = p0;
        return;
    }

    static bridge synthetic void -$$Nest$sfputsBackupExecutorQueue(java.util.concurrent.LinkedBlockingQueue p0)
    {
        com.yunke.enterprise.service.common.scheduler.SerialExecutor.sBackupExecutorQueue = p0;
        return;
    }

    static SerialExecutor()
    {
        com.yunke.enterprise.service.common.scheduler.SerialExecutor$1 v7_1 = new com.yunke.enterprise.service.common.scheduler.SerialExecutor$1();
        com.yunke.enterprise.service.common.scheduler.SerialExecutor.sThreadFactory = v7_1;
        com.yunke.enterprise.service.common.scheduler.SerialExecutor$2 v8_1 = new com.yunke.enterprise.service.common.scheduler.SerialExecutor$2();
        com.yunke.enterprise.service.common.scheduler.SerialExecutor.sRunOnSerialPolicy = v8_1;
        java.util.concurrent.ThreadPoolExecutor v9 = new java.util.concurrent.ThreadPoolExecutor;
        v9(1, 20, 3, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.SynchronousQueue(), v7_1);
        v9.setRejectedExecutionHandler(v8_1);
        com.yunke.enterprise.service.common.scheduler.SerialExecutor.THREAD_POOL_EXECUTOR = v9;
        return;
    }

    public SerialExecutor()
    {
        this.mTasks = new java.util.ArrayDeque();
        return;
    }

    public declared_synchronized void execute(Runnable p3)
    {
        try {
            this.mTasks.offer(new com.yunke.enterprise.service.common.scheduler.SerialExecutor$3(this, p3));
        } catch (Throwable v3_2) {
            throw v3_2;
        }
        if (this.mActive == null) {
            this.scheduleNext();
        }
        return;
    }

    protected declared_synchronized void scheduleNext()
    {
        try {
            Throwable v0_2 = ((Runnable) this.mTasks.poll());
            this.mActive = v0_2;
        } catch (Throwable v0_3) {
            throw v0_3;
        }
        if (v0_2 != null) {
            com.yunke.enterprise.service.common.scheduler.SerialExecutor.THREAD_POOL_EXECUTOR.execute(v0_2);
        }
        return;
    }
}
