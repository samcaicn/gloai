package com.yunke.taskmanager;
 class TaskRecorder$3 implements java.lang.Runnable {
    final synthetic int[] val$events;
    final synthetic int val$taskId;

    TaskRecorder$3(int p1, int[] p2)
    {
        this.val$taskId = p1;
        this.val$events = p2;
        return;
    }

    public void run()
    {
        com.yunke.taskmanager.TaskRecorder.access$100().put(Integer.valueOf(this.val$taskId), this.val$events);
        return;
    }
}
