package com.yunke.taskmanager.iface;
public interface ITaskExecutor {

    public abstract void bringToFront(int p0);

    public abstract void dequeue(int p0);

    public abstract void dumpData();

    public abstract void executeDirect(com.yunke.taskmanager.Task p0);

    public abstract void executeOnBackgroundThread(com.yunke.taskmanager.TaskWrapper p0, int p1, int p2);

    public abstract int getCpuCount();

    public abstract android.os.Handler getMainHandler();

    public abstract android.os.Handler getWorkHandler();

    public abstract void onGainThread();

    public abstract void postToMainThread(com.yunke.taskmanager.TaskWrapper p0);

    public abstract boolean removeTask(int p0);

    public abstract boolean removeTaskByToken(Object p0);

    public abstract void setMaxRunningThreadCount(int p0);

    public abstract void trigger();

    public abstract void workPostDelay(Runnable p0, int p1);
}
