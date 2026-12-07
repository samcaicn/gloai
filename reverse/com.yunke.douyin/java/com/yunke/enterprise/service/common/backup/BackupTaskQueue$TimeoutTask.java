package com.yunke.enterprise.service.common.backup;
 class BackupTaskQueue$TimeoutTask implements java.lang.Runnable {
    public com.yunke.enterprise.service.common.backup.BackupTask task;
    final synthetic com.yunke.enterprise.service.common.backup.BackupTaskQueue this$0;

    private BackupTaskQueue$TimeoutTask(com.yunke.enterprise.service.common.backup.BackupTaskQueue p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic BackupTaskQueue$TimeoutTask(com.yunke.enterprise.service.common.backup.BackupTaskQueue p1, com.yunke.enterprise.service.common.backup.BackupTaskQueue$TimeoutTask-IA p2)
    {
        this(p1);
        return;
    }

    public void run()
    {
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", new StringBuilder("task timeout: ").append(this.task).toString());
        com.yunke.enterprise.service.common.backup.BackupTaskQueue.-$$Nest$mexecuteNextTaskInner(this.this$0);
        return;
    }
}
