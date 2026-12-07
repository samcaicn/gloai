package com.yunke.enterprise.service.common.backup;
 class BackupTaskQueue2$2 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.backup.BackupTaskQueue2 this$0;
    final synthetic com.yunke.enterprise.service.common.backup.BackupTask val$task;

    BackupTaskQueue2$2(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p1, com.yunke.enterprise.service.common.backup.BackupTask p2)
    {
        this.this$0 = p1;
        this.val$task = p2;
        return;
    }

    public void run()
    {
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$maddTaskInner(this.this$0, this.val$task);
        return;
    }
}
