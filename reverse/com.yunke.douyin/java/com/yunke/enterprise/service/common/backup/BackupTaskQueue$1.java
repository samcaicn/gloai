package com.yunke.enterprise.service.common.backup;
 class BackupTaskQueue$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.backup.BackupTaskQueue this$0;
    final synthetic com.yunke.enterprise.service.common.backup.BackupTask val$task;

    BackupTaskQueue$1(com.yunke.enterprise.service.common.backup.BackupTaskQueue p1, com.yunke.enterprise.service.common.backup.BackupTask p2)
    {
        this.this$0 = p1;
        this.val$task = p2;
        return;
    }

    public void run()
    {
        com.yunke.enterprise.service.common.backup.BackupTaskQueue.-$$Nest$maddTaskInner(this.this$0, this.val$task);
        return;
    }
}
