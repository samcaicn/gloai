package com.yunke.taskmanager.impl.model;
public interface Container {

    public abstract void add(java.util.List p0);

    public abstract boolean add(com.yunke.taskmanager.Task p0);

    public abstract void clear();

    public abstract boolean contains(com.yunke.taskmanager.Task p0);

    public abstract com.yunke.taskmanager.Task offerTaskInIdleState(boolean p0);

    public abstract boolean remove(com.yunke.taskmanager.Task p0);

    public abstract int size();
}
