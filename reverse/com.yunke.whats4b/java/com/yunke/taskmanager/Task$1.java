package com.yunke.taskmanager;
 class Task$1 implements java.lang.Runnable {
    final synthetic com.yunke.taskmanager.Task this$0;
    final synthetic String val$log;

    Task$1(com.yunke.taskmanager.Task p1, String p2)
    {
        this.this$0 = p1;
        this.val$log = p2;
        return;
    }

    public void run()
    {
        String v1_0 = new Object[1];
        v1_0[0] = this.val$log;
        com.yunke.taskmanager.other.TMLog.d("TManager_Task", v1_0);
        int v0_2 = new Object[1];
        v0_2[0] = this.val$log;
        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.trackCritical(v0_2);
        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.deliver(2);
        return;
    }
}
