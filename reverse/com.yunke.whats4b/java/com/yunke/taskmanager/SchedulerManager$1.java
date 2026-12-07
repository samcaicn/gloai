package com.yunke.taskmanager;
 class SchedulerManager$1 implements java.lang.Runnable {
    final synthetic com.yunke.taskmanager.SchedulerManager this$0;
    final synthetic com.yunke.taskmanager.Task val$taskRequest;

    SchedulerManager$1(com.yunke.taskmanager.SchedulerManager p1, com.yunke.taskmanager.Task p2)
    {
        this.this$0 = p1;
        this.val$taskRequest = p2;
        return;
    }

    public void run()
    {
        this.val$taskRequest.setDisableDependencyRun(0);
        if (com.yunke.taskmanager.SchedulerManager.access$000(this.this$0).remove(this.val$taskRequest)) {
            if (this.val$taskRequest.isOrDelay()) {
                this.val$taskRequest.clearDependants();
            }
            com.yunke.taskmanager.SchedulerManager.access$100(this.this$0, this.val$taskRequest, 0);
        }
        return;
    }
}
