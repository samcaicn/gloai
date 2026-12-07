package com.yunke.enterprise.service.common.backup;
 class BackupTaskQueue2$TimeoutTask implements java.lang.Runnable {
    public com.yunke.enterprise.service.common.backup.BackupTask task;
    final synthetic com.yunke.enterprise.service.common.backup.BackupTaskQueue2 this$0;

    private BackupTaskQueue2$TimeoutTask(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic BackupTaskQueue2$TimeoutTask(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p1, com.yunke.enterprise.service.common.backup.BackupTaskQueue2$TimeoutTask-IA p2)
    {
        this(p1);
        return;
    }

    public void run()
    {
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", new StringBuilder("task timeout: ").append(this.task).toString());
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$mexecuteNextTaskInner(this.this$0);
        return;
    }
}
