package com.yunke.enterprise.service.common.backup;
 class BackupTaskQueue2$TimeoutTask implements java.lang.Runnable {
    public com.yunke.enterprise.service.common.backup.BackupTask task;
    final synthetic com.yunke.enterprise.service.common.backup.BackupTaskQueue2 this$0;

    private BackupTaskQueue2$TimeoutTask(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p1)
    {
        this.this$0 = p1;
        return;
    }

    public synthetic BackupTaskQueue2$TimeoutTask(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p1, int p2)
    {
        this(p1);
        return;
    }

    public void run()
    {
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2 v0_1 = new StringBuilder("task timeout: ");
        v0_1.append(this.task);
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", v0_1.toString());
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2.i(this.this$0);
        return;
    }
}
