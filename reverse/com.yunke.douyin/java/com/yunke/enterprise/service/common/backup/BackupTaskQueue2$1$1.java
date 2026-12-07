package com.yunke.enterprise.service.common.backup;
 class BackupTaskQueue2$1$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.backup.BackupTaskQueue2$1 this$1;

    BackupTaskQueue2$1$1(com.yunke.enterprise.service.common.backup.BackupTaskQueue2$1 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void run()
    {
        if (!com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$misTaskFinished(this.this$1.this$0)) {
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$mdoBackUp(this.this$1.this$0);
        }
        return;
    }
}
