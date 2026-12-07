package com.yunke.taskmanager;
 class TaskManager$1 implements java.lang.Runnable {
    final synthetic com.yunke.taskmanager.TaskManager this$0;

    TaskManager$1(com.yunke.taskmanager.TaskManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        com.yunke.taskmanager.pool.CleanUp.go();
        return;
    }
}
