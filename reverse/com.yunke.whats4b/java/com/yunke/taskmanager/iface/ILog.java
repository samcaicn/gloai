package com.yunke.taskmanager.iface;
public interface ILog {

    public abstract varargs void d(String p0, Object[] p1);

    public abstract varargs void e(String p0, Object[] p1);

    public abstract boolean isDebug();

    public abstract boolean isLaunchTestMode();

    public abstract void log(String p0, Object p1);

    public abstract void throwException(RuntimeException p0);
}
