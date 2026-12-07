package com.yunke.taskmanager.threadpool;
 class TaskManagerExecutor$DefaultThreadFactory implements java.util.concurrent.ThreadFactory {
    private static final java.util.concurrent.atomic.AtomicInteger poolNumber;
    private final ThreadGroup group;
    private final String namePrefix;
    private int priority;
    private final java.util.concurrent.atomic.AtomicInteger threadNumber;

    static TaskManagerExecutor$DefaultThreadFactory()
    {
        com.yunke.taskmanager.threadpool.TaskManagerExecutor$DefaultThreadFactory.poolNumber = new java.util.concurrent.atomic.AtomicInteger(1);
        return;
    }

    TaskManagerExecutor$DefaultThreadFactory(String p3, int p4)
    {
        int v0_1;
        this.threadNumber = new java.util.concurrent.atomic.AtomicInteger(1);
        int v0_8 = System.getSecurityManager();
        if (v0_8 == 0) {
            v0_1 = Thread.currentThread().getThreadGroup();
        } else {
            v0_1 = v0_8.getThreadGroup();
        }
        this.group = v0_1;
        this.namePrefix = new StringBuilder().append(p3).append("-").append(p4).append("-").append(com.yunke.taskmanager.threadpool.TaskManagerExecutor$DefaultThreadFactory.poolNumber.getAndIncrement()).toString();
        this.priority = p4;
        return;
    }

    public Thread newThread(Runnable p8)
    {
        Thread v6 = new Thread;
        v6(this.group, p8, new StringBuilder().append(this.namePrefix).append(this.threadNumber.getAndIncrement()).toString(), 0);
        if (v6.isDaemon()) {
            v6.setDaemon(0);
        }
        v6.setPriority(this.priority);
        return v6;
    }
}
