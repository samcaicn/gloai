package com.yunke.taskmanager.other;
 class IdleScheduler$IdleHandler implements android.os.MessageQueue$IdleHandler {
    boolean started;
    final synthetic com.yunke.taskmanager.other.IdleScheduler this$0;

    public IdleScheduler$IdleHandler(com.yunke.taskmanager.other.IdleScheduler p1)
    {
        this.this$0 = p1;
        this.started = 1;
        return;
    }

    public boolean queueIdle()
    {
        com.yunke.taskmanager.TaskManager.getInstance().triggerIdleRun();
        return this.started;
    }

    public void stop()
    {
        this.started = 0;
        return;
    }
}
