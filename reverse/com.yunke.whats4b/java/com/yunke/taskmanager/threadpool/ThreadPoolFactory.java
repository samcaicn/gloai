package com.yunke.taskmanager.threadpool;
public class ThreadPoolFactory {

    public ThreadPoolFactory()
    {
        return;
    }

    public static com.yunke.taskmanager.iface.ITaskExecutor createExecutor(int p1)
    {
        if (p1 != 1) {
            return new com.yunke.taskmanager.threadpool.GroupedThreadPool();
        } else {
            return new com.yunke.taskmanager.threadpool.TaskManagerExecutor();
        }
    }
}
