package com.yunke.taskmanager;
 class TaskRecorder$5 implements java.lang.Runnable {
    final synthetic int val$hash;

    TaskRecorder$5(int p1)
    {
        this.val$hash = p1;
        return;
    }

    public void run()
    {
        com.yunke.taskmanager.TaskRecorder$ActivityTask v0_2 = ((com.yunke.taskmanager.TaskRecorder$ActivityTask) com.yunke.taskmanager.TaskRecorder.access$200().remove(Integer.valueOf(this.val$hash)));
        if (v0_2 != null) {
            v0_2.removeAll();
        }
        return;
    }
}
