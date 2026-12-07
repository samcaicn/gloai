package com.yunke.taskmanager;
public class TaskManager {
    static boolean enableDebugCheckCrash = True;
    private static com.yunke.taskmanager.config.TaskManagerConfig mConfig;
    private int defaultTimeOut;
    private boolean isFullLogEnabled;
    private android.app.Application mApplication;
    private com.yunke.taskmanager.SchedulerManager mSchedulerManager;
    private com.yunke.taskmanager.iface.ITaskExecutor mTaskExecutor;
    private android.os.Handler mainHandler;
    private int taskPriorityTimePerGrade;
    private com.yunke.taskmanager.iface.ITaskStateListener taskStateListener;

    static TaskManager()
    {
        return;
    }

    private TaskManager()
    {
        this.defaultTimeOut = 2000;
        this.taskPriorityTimePerGrade = 10;
        com.yunke.taskmanager.TaskManager.getTaskManagerConfig();
        this.defaultTimeOut = com.yunke.taskmanager.TaskManager.mConfig.getDefaultTimeout();
        this.taskPriorityTimePerGrade = com.yunke.taskmanager.TaskManager.mConfig.getTaskPriorityGradePerTime();
        com.yunke.taskmanager.SchedulerManager v0_5 = com.yunke.taskmanager.threadpool.ThreadPoolFactory.createExecutor(com.yunke.taskmanager.TaskManager.mConfig.getThreadPoolStrategy());
        this.mTaskExecutor = v0_5;
        this.mainHandler = v0_5.getMainHandler();
        if (com.yunke.taskmanager.TaskManager.mConfig.isMemoryCleanUpEnabled()) {
            this.mainHandler.postDelayed(new com.yunke.taskmanager.TaskManager$1(this), 5000);
        }
        this.mSchedulerManager = new com.yunke.taskmanager.SchedulerManager(this);
        return;
    }

    synthetic TaskManager(com.yunke.taskmanager.TaskManager$1 p1)
    {
        return;
    }

    private void assertBackgroundThread(String p3)
    {
        if ((android.os.Looper.getMainLooper().getThread() == Thread.currentThread()) && (com.yunke.taskmanager.TaskManager.enableDebugCheckCrash)) {
            throw new IllegalStateException(p3);
        } else {
            return;
        }
    }

    public static com.yunke.taskmanager.iface.ITaskManagerConfig config()
    {
        return new com.yunke.taskmanager.config.TaskManagerConfig();
    }

    public static void enableDebugCrash(boolean p0)
    {
        com.yunke.taskmanager.TaskManager.enableDebugCheckCrash = p0;
        return;
    }

    public static com.yunke.taskmanager.TaskManager getInstance()
    {
        return com.yunke.taskmanager.TaskManager$InstanceHolder.holder;
    }

    public static com.yunke.taskmanager.config.TaskManagerConfig getTaskManagerConfig()
    {
        if (com.yunke.taskmanager.TaskManager.mConfig == null) {
            com.yunke.taskmanager.TaskManager.mConfig = new com.yunke.taskmanager.config.TaskManagerConfig();
        }
        return com.yunke.taskmanager.TaskManager.mConfig;
    }

    public static com.yunke.taskmanager.config.TaskManagerConfig init(android.app.Application p1)
    {
        com.yunke.taskmanager.TaskManager.getInstance().setApplication(p1);
        return new com.yunke.taskmanager.config.TaskManagerConfig();
    }

    public static com.yunke.taskmanager.config.TaskManagerConfig init(android.app.Application p0, com.yunke.taskmanager.deliver.ITracker p1)
    {
        if (p1 != null) {
            com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.init(p1);
        }
        com.yunke.taskmanager.TaskManager.getInstance().setApplication(p0);
        return new com.yunke.taskmanager.config.TaskManagerConfig();
    }

    public static boolean isDebugCrashEnabled()
    {
        return com.yunke.taskmanager.TaskManager.enableDebugCheckCrash;
    }

    public static void setConfig(android.app.Application p1, com.yunke.taskmanager.config.TaskManagerConfig p2)
    {
        com.yunke.taskmanager.TaskManager.mConfig = p2;
        com.yunke.taskmanager.TaskManager.enableDebugCheckCrash = p2.isDebugCrashEnabled();
        com.yunke.taskmanager.TaskManager v0_3 = p2.getLogger();
        if (v0_3 != null) {
            com.yunke.taskmanager.other.TMLog.setLogger(v0_3);
            com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.init(v0_3);
        }
        com.yunke.taskmanager.other.ExceptionUtils.setExceptionHandler(p2.getExceptionHandler());
        com.yunke.taskmanager.TaskManager v0_1 = com.yunke.taskmanager.TaskManager.getInstance();
        v0_1.setApplication(p1);
        v0_1.defaultTimeOut = p2.getDefaultTimeout();
        v0_1.isFullLogEnabled = p2.isFullLogEnabled();
        return;
    }

    public static void setConfig(com.yunke.taskmanager.config.TaskManagerConfig p1)
    {
        com.yunke.taskmanager.TaskManager.mConfig = p1;
        com.yunke.taskmanager.TaskManager.enableDebugCheckCrash = p1.isDebugCrashEnabled();
        com.yunke.taskmanager.other.ExceptionUtils.setExceptionHandler(p1.getExceptionHandler());
        com.yunke.taskmanager.TaskManager.getInstance().defaultTimeOut = p1.getDefaultTimeout();
        return;
    }

    public void cancelTask(int p2)
    {
        this.mSchedulerManager.cancelTask(p2);
        return;
    }

    public void cancelTaskByToken(Object p2)
    {
        if (p2 != null) {
            this.mSchedulerManager.cancelTaskByToken(p2);
        }
        return;
    }

    public void dumpInfo()
    {
        com.yunke.taskmanager.impl.model.TaskContainer.getInstance().dump2Track();
        this.mTaskExecutor.dumpData();
        com.yunke.taskmanager.TaskRecorder.dump(new com.yunke.taskmanager.TaskManager$2(this));
        return;
    }

    public void enableFullLog(boolean p1)
    {
        this.isFullLogEnabled = p1;
        return;
    }

    public void enqueue(com.yunke.taskmanager.Task p2)
    {
        this.mSchedulerManager.schedule(p2);
        return;
    }

    public final varargs void enqueue(com.yunke.taskmanager.Task[] p5)
    {
        if ((p5 != null) && (p5.length > 0)) {
            int v0_1 = p5.length;
            int v1 = 0;
            while (v1 < v0_1) {
                this.mSchedulerManager.schedule(p5[v1]);
                v1++;
            }
        }
        return;
    }

    public void executeDirect(com.yunke.taskmanager.Task p2)
    {
        if (p2 != null) {
            this.mTaskExecutor.executeDirect(p2);
            return;
        } else {
            return;
        }
    }

    public void executeDirect(java.util.List p2)
    {
        if (p2.size() > 0) {
            java.util.Iterator v2_1 = p2.iterator();
            while (v2_1.hasNext()) {
                this.executeDirect(((com.yunke.taskmanager.Task) v2_1.next()));
            }
        }
        return;
    }

    varargs void executeParallel(int p2, com.yunke.taskmanager.Task[] p3)
    {
        if ((p3 != null) && (p3.length > 0)) {
            com.yunke.taskmanager.ParallelRequest v0_2 = new com.yunke.taskmanager.ParallelRequest(p3);
            v0_2.setParallelTimeOut(p2);
            v0_2.setExecutor(this.mTaskExecutor);
        }
        return;
    }

    varargs void executeParallel(com.yunke.taskmanager.Task[] p2)
    {
        if ((p2 != null) && (p2.length > 0)) {
            new com.yunke.taskmanager.ParallelRequest(p2).setExecutor(this.mTaskExecutor);
        }
        return;
    }

    public android.app.Application getApplication()
    {
        return this.mApplication;
    }

    public int getCpuCount()
    {
        return this.mTaskExecutor.getCpuCount();
    }

    public android.os.Handler getMainHandler()
    {
        return this.mainHandler;
    }

    public com.yunke.taskmanager.iface.ITaskExecutor getTaskExecutor()
    {
        return this.mTaskExecutor;
    }

    public int getTaskPriorityTimePerGrade()
    {
        return this.taskPriorityTimePerGrade;
    }

    public android.os.Handler getWorkHandler()
    {
        return this.mTaskExecutor.getWorkHandler();
    }

    public boolean isFullLogEnabled()
    {
        return this.isFullLogEnabled;
    }

    public boolean isTaskRegistered(int p2)
    {
        return this.mSchedulerManager.isTaskRegistered(p2);
    }

    public void needTaskAsync(int p2)
    {
        this.mSchedulerManager.needTaskAsync(p2);
        return;
    }

    public void needTaskSync(int p4)
    {
        this.mSchedulerManager.needTaskSync(p4, this.defaultTimeOut, 1);
        return;
    }

    public void needTaskSyncWithTimeout(int p3, int p4)
    {
        this.mSchedulerManager.needTaskSync(p3, p4, 1);
        return;
    }

    public void notifyTaskStateChange(com.yunke.taskmanager.Task p2, int p3)
    {
        com.yunke.taskmanager.iface.ITaskStateListener v0 = this.taskStateListener;
        if (v0 != null) {
            v0.onTaskStateChange(p2, p3);
        }
        return;
    }

    void quickRun(com.yunke.taskmanager.Task p2)
    {
        if (((com.yunke.taskmanager.other.TMLog.isDebug()) && (p2.hasDependantTasks())) || (p2.getDelayTime() != 0)) {
            throw new IllegalStateException("call <enqueue> instead as u have dependant task or time delay");
        } else {
            com.yunke.taskmanager.TaskRecorder.enqueue(p2);
            com.yunke.taskmanager.TaskWrapper.obtain(p2).setExecutor(this.mTaskExecutor);
            return;
        }
    }

    public void registerTaskStateListener(com.yunke.taskmanager.iface.ITaskStateListener p1)
    {
        this.taskStateListener = p1;
        return;
    }

    void setApplication(android.app.Application p1)
    {
        this.mApplication = p1;
        return;
    }

    public void setMaxRunningThreadCount(int p2)
    {
        this.mTaskExecutor.setMaxRunningThreadCount(p2);
        return;
    }

    public void triggerEvent(int p3)
    {
        if (com.yunke.taskmanager.other.TMLog.isDebug()) {
            int v0_2;
            if (p3 >= 65535) {
                v0_2 = 0;
            } else {
                v0_2 = 1;
            }
            com.yunke.taskmanager.TM.crashIf(v0_2, "trigger self defined event should call triggerEvent");
        }
        com.yunke.taskmanager.TaskRecorder.onTaskFinished(p3, 0);
        return;
    }

    public void triggerEvent(int p2, int p3, Object p4)
    {
        if (p3 < 65535) {
            p3 = com.yunke.taskmanager.TM.genEventIdbyGroup(p2, p3);
        }
        com.yunke.taskmanager.TaskRecorder.onTaskFinished(p3, p4);
        return;
    }

    public void triggerEvent(int p3, Object p4)
    {
        if (com.yunke.taskmanager.other.TMLog.isDebug()) {
            int v0_2;
            if (p3 >= 65535) {
                v0_2 = 0;
            } else {
                v0_2 = 1;
            }
            com.yunke.taskmanager.TM.crashIf(v0_2, "trigger self defined event should call triggerEvent(IILjava/lang/Object;) or triggerEvent(Ljava/lang/Object;ILjava/lang/Object;) ");
        }
        com.yunke.taskmanager.TaskRecorder.onTaskFinished(p3, p4);
        return;
    }

    public void triggerEvent(Object p1, int p2, Object p3)
    {
        this.triggerEvent(com.yunke.taskmanager.TaskRecorder.generateGroupId(p1), p2, p3);
        return;
    }

    public void triggerEventTaskFinished(int p2)
    {
        this.needTaskSync(p2);
        com.yunke.taskmanager.TaskRecorder.onTaskFinished(0, p2);
        return;
    }

    public void triggerEventTaskFinished(int p1, Object p2)
    {
        this.needTaskSync(p1);
        com.yunke.taskmanager.TaskRecorder.onTaskFinished(p1, p2);
        return;
    }

    public void triggerIdleRun()
    {
        com.yunke.taskmanager.iface.ITaskExecutor v0_1 = com.yunke.taskmanager.impl.model.TaskContainer.getInstance().offerTaskInIdleState(0);
        if (v0_1 == null) {
            this.mTaskExecutor.trigger();
        } else {
            if ((v0_1 instanceof com.yunke.taskmanager.IdleTask)) {
                ((com.yunke.taskmanager.IdleTask) v0_1).updateIdleOffset(com.yunke.taskmanager.TaskManager.mConfig.getIdleTaskOffset());
            }
            v0_1.updateDelay(0);
            if (android.os.Looper.myLooper() != android.os.Looper.getMainLooper()) {
                this.enqueue(v0_1);
            } else {
                this.executeDirect(v0_1);
            }
        }
        return;
    }

    public void waitForTaskWithTimeout(int p3, int p4)
    {
        this.mSchedulerManager.needTaskSync(p3, p4, 0);
        return;
    }

    public void workPostDelay(Runnable p2, int p3)
    {
        this.mTaskExecutor.workPostDelay(p2, p3);
        return;
    }
}
