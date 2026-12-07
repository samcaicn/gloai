package com.yunke.taskmanager.threadpool;
 class PendingTaskQueue$1 implements java.lang.Runnable {
    final synthetic com.yunke.taskmanager.threadpool.PendingTaskQueue this$0;

    PendingTaskQueue$1(com.yunke.taskmanager.threadpool.PendingTaskQueue p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        try {
            this.this$0.notify();
            return;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }
}
