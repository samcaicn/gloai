package com.yunke.taskmanager;
 class TaskManager$2 implements com.yunke.taskmanager.iface.IPrinter {
    final synthetic com.yunke.taskmanager.TaskManager this$0;

    TaskManager$2(com.yunke.taskmanager.TaskManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public void print(String p3)
    {
        Object[] v0_1 = new Object[1];
        v0_1[0] = p3;
        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v0_1);
        return;
    }
}
