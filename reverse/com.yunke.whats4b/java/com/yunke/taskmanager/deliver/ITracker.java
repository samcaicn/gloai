package com.yunke.taskmanager.deliver;
public interface ITracker {

    public abstract void deliver(int p0);

    public abstract boolean isDebug();

    public abstract void printDump();

    public abstract varargs void track(int p0, String p1, Object[] p2);

    public abstract varargs void track(Object[] p0);

    public abstract varargs void trackCritical(Object[] p0);
}
