package com.yunke.taskmanager.iface;
public interface ITaskStateListener {
    public static final int ON_CANCELED = 3;
    public static final int ON_FINISHED = 2;
    public static final int ON_START = 1;

    public abstract void onTaskStateChange(com.yunke.taskmanager.Task p0, int p1);
}
