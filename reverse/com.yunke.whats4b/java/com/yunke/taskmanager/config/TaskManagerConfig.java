package com.yunke.taskmanager.config;
public class TaskManagerConfig implements com.yunke.taskmanager.iface.ITaskManagerConfig {
    private int defaultTimeOut;
    private boolean enableDebugCrash;
    private boolean enableFullLog;
    private com.yunke.taskmanager.iface.IException exceptionHandler;
    private int gradePerRate;
    private int idleTaskOffset;
    private com.yunke.taskmanager.deliver.ITracker logger;
    private boolean memoryCleanUpEnabled;
    private int threadPoolStrategy;
    private long waitTimeCollectThreshold;

    public TaskManagerConfig()
    {
        this.defaultTimeOut = 3000;
        this.gradePerRate = 10;
        this.idleTaskOffset = 50;
        this.threadPoolStrategy = 0;
        return;
    }

    public com.yunke.taskmanager.config.TaskManagerConfig enableFullLog(boolean p1)
    {
        this.enableFullLog = p1;
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.iface.ITaskManagerConfig enableFullLog(boolean p1)
    {
        return this.enableFullLog(p1);
    }

    public com.yunke.taskmanager.config.TaskManagerConfig enableMemoryCleanUp(boolean p1)
    {
        this.memoryCleanUpEnabled = p1;
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.iface.ITaskManagerConfig enableMemoryCleanUp(boolean p1)
    {
        return this.enableMemoryCleanUp(p1);
    }

    public com.yunke.taskmanager.config.TaskManagerConfig enableObjectReuse(boolean p1)
    {
        com.yunke.taskmanager.pool.ObjectPool.enableDataPool(p1);
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.iface.ITaskManagerConfig enableObjectReuse(boolean p1)
    {
        return this.enableObjectReuse(p1);
    }

    public com.yunke.taskmanager.config.TaskManagerConfig enableStrictModeCrash(boolean p1)
    {
        this.enableDebugCrash = p1;
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.iface.ITaskManagerConfig enableStrictModeCrash(boolean p1)
    {
        return this.enableStrictModeCrash(p1);
    }

    public int getDefaultTimeout()
    {
        return this.defaultTimeOut;
    }

    public com.yunke.taskmanager.iface.IException getExceptionHandler()
    {
        return this.exceptionHandler;
    }

    public int getIdleTaskOffset()
    {
        return this.idleTaskOffset;
    }

    public com.yunke.taskmanager.deliver.ITracker getLogger()
    {
        return this.logger;
    }

    public int getTaskPriorityGradePerTime()
    {
        return this.gradePerRate;
    }

    public int getThreadPoolStrategy()
    {
        return this.threadPoolStrategy;
    }

    public long getWaitTimeCollectThreshold()
    {
        return this.waitTimeCollectThreshold;
    }

    public void initTaskManager(android.app.Application p1)
    {
        com.yunke.taskmanager.TaskManager.setConfig(p1, this);
        return;
    }

    public boolean isDebugCrashEnabled()
    {
        return this.enableDebugCrash;
    }

    public boolean isFullLogEnabled()
    {
        return this.enableFullLog;
    }

    public boolean isMemoryCleanUpEnabled()
    {
        return this.memoryCleanUpEnabled;
    }

    public com.yunke.taskmanager.config.TaskManagerConfig setDefaultTimeOut(int p1)
    {
        this.defaultTimeOut = p1;
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.iface.ITaskManagerConfig setDefaultTimeOut(int p1)
    {
        return this.setDefaultTimeOut(p1);
    }

    public com.yunke.taskmanager.config.TaskManagerConfig setExceptionHandler(com.yunke.taskmanager.iface.IException p1)
    {
        this.exceptionHandler = p1;
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.iface.ITaskManagerConfig setExceptionHandler(com.yunke.taskmanager.iface.IException p1)
    {
        return this.setExceptionHandler(p1);
    }

    public com.yunke.taskmanager.config.TaskManagerConfig setIdleTaskOffset(int p1)
    {
        this.idleTaskOffset = p1;
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.iface.ITaskManagerConfig setIdleTaskOffset(int p1)
    {
        return this.setIdleTaskOffset(p1);
    }

    public com.yunke.taskmanager.config.TaskManagerConfig setLogTracker(com.yunke.taskmanager.deliver.ITracker p1)
    {
        this.logger = p1;
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.iface.ITaskManagerConfig setLogTracker(com.yunke.taskmanager.deliver.ITracker p1)
    {
        return this.setLogTracker(p1);
    }

    public com.yunke.taskmanager.config.TaskManagerConfig setLowTaskPriorityTaskMaxWaitTime(int p1)
    {
        this.gradePerRate = (p1 / 200);
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.iface.ITaskManagerConfig setLowTaskPriorityTaskMaxWaitTime(int p1)
    {
        return this.setLowTaskPriorityTaskMaxWaitTime(p1);
    }

    public com.yunke.taskmanager.config.TaskManagerConfig setThreadPoolStrategy(int p1)
    {
        this.threadPoolStrategy = p1;
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.iface.ITaskManagerConfig setThreadPoolStrategy(int p1)
    {
        return this.setThreadPoolStrategy(p1);
    }

    public com.yunke.taskmanager.config.TaskManagerConfig setWaitTimeCollectThreshold(long p1)
    {
        this.waitTimeCollectThreshold = p1;
        return this;
    }

    public bridge synthetic com.yunke.taskmanager.iface.ITaskManagerConfig setWaitTimeCollectThreshold(long p1)
    {
        return this.setWaitTimeCollectThreshold(p1);
    }
}
