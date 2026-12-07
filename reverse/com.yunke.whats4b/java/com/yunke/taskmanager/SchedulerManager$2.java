package com.yunke.taskmanager;
 class SchedulerManager$2 implements java.lang.Runnable {
    final synthetic com.yunke.taskmanager.SchedulerManager this$0;
    final synthetic int val$taskID;

    SchedulerManager$2(com.yunke.taskmanager.SchedulerManager p1, int p2)
    {
        this.this$0 = p1;
        this.val$taskID = p2;
        return;
    }

    public void run()
    {
        if (!com.yunke.taskmanager.TaskRecorder.isTaskFinishedNoSync(this.val$taskID)) {
            if (com.yunke.taskmanager.TM.isFullLogEnabled()) {
                java.util.LinkedList v0_6 = new Object[1];
                v0_6[0] = new StringBuilder().append(this.val$taskID).append(" need TaskAsync called ").append(this.val$taskID).toString();
                com.yunke.taskmanager.other.TMLog.d("TAG", v0_6);
            }
            java.util.LinkedList v0_3 = new java.util.LinkedList();
            com.yunke.taskmanager.SchedulerManager.access$200(this.this$0, v0_3, this.val$taskID, 0);
            while (!v0_3.isEmpty()) {
                com.yunke.taskmanager.Task v1_2 = ((com.yunke.taskmanager.Task) v0_3.pollFirst());
                if ((com.yunke.taskmanager.SchedulerManager.access$000(this.this$0).remove(v1_2)) && (v1_2 != null)) {
                    this.this$0.schedule(v1_2);
                }
            }
            return;
        } else {
            return;
        }
    }
}
