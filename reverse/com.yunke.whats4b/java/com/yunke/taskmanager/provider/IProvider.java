package com.yunke.taskmanager.provider;
public interface IProvider {

    public abstract varargs void dispatch(int p0, Object[] p1);

    public abstract varargs void observe(com.yunke.taskmanager.provider.DataProvider$DataNotifier p0, Object p1, int[] p2);

    public abstract varargs Object query(int p0, Class p1, Object[] p2);

    public abstract varargs void unObserve(Object p0, int[] p1);
}
