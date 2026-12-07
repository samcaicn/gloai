package com.yunke.taskmanager;
 class SchedulerManager$3 implements java.lang.Runnable {
    final synthetic com.yunke.taskmanager.SchedulerManager this$0;
    final synthetic com.yunke.taskmanager.Task val$taskVar;

    SchedulerManager$3(com.yunke.taskmanager.SchedulerManager p1, com.yunke.taskmanager.Task p2)
    {
        this.this$0 = p1;
        this.val$taskVar = p2;
        return;
    }

    public void run()
    {
        com.yunke.taskmanager.SchedulerManager.access$300(this.this$0, this.val$taskVar);
        return;
    }
}
