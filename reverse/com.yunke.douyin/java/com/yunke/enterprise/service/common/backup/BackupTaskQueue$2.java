package com.yunke.enterprise.service.common.backup;
 class BackupTaskQueue$2 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.backup.BackupTaskQueue this$0;

    BackupTaskQueue$2(com.yunke.enterprise.service.common.backup.BackupTaskQueue p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        com.yunke.enterprise.service.common.backup.BackupTaskQueue.-$$Nest$mexecuteNextTaskInner(this.this$0);
        return;
    }
}
