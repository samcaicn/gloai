package com.yunke.taskmanager.iface;
public interface ITaskManagerConfig {
    public static final int STRATEGY_POOL_EXECUTOR = 1;
    public static final int STRATEGY_THREAD_GROUP = 2;

    public abstract com.yunke.taskmanager.iface.ITaskManagerConfig enableFullLog(boolean p0);

    public abstract com.yunke.taskmanager.iface.ITaskManagerConfig enableMemoryCleanUp(boolean p0);

    public abstract com.yunke.taskmanager.iface.ITaskManagerConfig enableObjectReuse(boolean p0);

    public abstract com.yunke.taskmanager.iface.ITaskManagerConfig enableStrictModeCrash(boolean p0);

    public abstract void initTaskManager(android.app.Application p0);

    public abstract com.yunke.taskmanager.iface.ITaskManagerConfig setDefaultTimeOut(int p0);

    public abstract com.yunke.taskmanager.iface.ITaskManagerConfig setExceptionHandler(com.yunke.taskmanager.iface.IException p0);

    public abstract com.yunke.taskmanager.iface.ITaskManagerConfig setIdleTaskOffset(int p0);

    public abstract com.yunke.taskmanager.iface.ITaskManagerConfig setLogTracker(com.yunke.taskmanager.deliver.ITracker p0);

    public abstract com.yunke.taskmanager.iface.ITaskManagerConfig setLowTaskPriorityTaskMaxWaitTime(int p0);

    public abstract com.yunke.taskmanager.iface.ITaskManagerConfig setThreadPoolStrategy(int p0);

    public abstract com.yunke.taskmanager.iface.ITaskManagerConfig setWaitTimeCollectThreshold(long p0);
}
