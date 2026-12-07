package com.yunke.taskmanager;
 class TaskRecorder$6 implements java.lang.Runnable {
    final synthetic int val$hash;
    final synthetic int val$taskId;

    TaskRecorder$6(int p1, int p2)
    {
        this.val$hash = p1;
        this.val$taskId = p2;
        return;
    }

    public void run()
    {
        com.yunke.taskmanager.TaskRecorder$ActivityTask v0_1 = ((com.yunke.taskmanager.TaskRecorder$ActivityTask) com.yunke.taskmanager.TaskRecorder.access$200().get(Integer.valueOf(this.val$hash)));
        if (v0_1 == null) {
            v0_1 = new com.yunke.taskmanager.TaskRecorder$ActivityTask();
            com.yunke.taskmanager.TaskRecorder.access$200().put(Integer.valueOf(this.val$hash), v0_1);
        }
        v0_1.addTaskId(this.val$taskId);
        return;
    }
}
