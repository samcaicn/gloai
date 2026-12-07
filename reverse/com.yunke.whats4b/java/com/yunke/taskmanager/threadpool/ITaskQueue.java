package com.yunke.taskmanager.threadpool;
public interface ITaskQueue {
    public static final int AVERAGE = 1;
    public static final int BUSY = 2;
    public static final int HEAVY = 3;
    public static final int IDLE;

    public abstract Runnable dequeue(int p0);

    public abstract int getQueueState();

    public abstract void offer(com.yunke.taskmanager.TaskWrapper p0, int p1);

    public abstract void printTasks();

    public abstract boolean removeTaskById(int p0);

    public abstract boolean removeTaskByToken(Object p0);

    public abstract int size();
}
