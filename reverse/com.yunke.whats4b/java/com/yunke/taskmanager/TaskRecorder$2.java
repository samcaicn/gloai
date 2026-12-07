package com.yunke.taskmanager;
 class TaskRecorder$2 implements java.lang.Runnable {
    final synthetic int val$taskId;
    final synthetic String val$taskName;

    TaskRecorder$2(int p1, String p2)
    {
        this.val$taskId = p1;
        this.val$taskName = p2;
        return;
    }

    public void run()
    {
        com.yunke.taskmanager.TaskRecorder.access$000().put(this.val$taskId, this.val$taskName);
        return;
    }
}
