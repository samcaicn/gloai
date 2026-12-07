package com.yunke.taskmanager;
 class Task$2 implements java.lang.Runnable {
    final synthetic com.yunke.taskmanager.Task this$0;

    Task$2(com.yunke.taskmanager.Task p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        com.yunke.taskmanager.Task v1 = this.this$0;
        com.yunke.taskmanager.Task.access$100(this.this$0).onResultCallback(v1, com.yunke.taskmanager.Task.access$000(v1));
        return;
    }
}
