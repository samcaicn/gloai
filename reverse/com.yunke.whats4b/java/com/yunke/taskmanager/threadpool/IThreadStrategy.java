package com.yunke.taskmanager.threadpool;
public interface IThreadStrategy {

    public abstract void executeOnBackgroundThread(com.yunke.taskmanager.TaskWrapper p0, int p1, int p2);

    public abstract void onGainThread();

    public abstract void onLoseThread(int p0);

    public abstract void setMaxRunningThreadCount(int p0);

    public abstract void trigger();
}
