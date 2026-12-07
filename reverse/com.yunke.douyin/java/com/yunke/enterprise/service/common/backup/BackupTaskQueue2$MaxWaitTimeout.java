package com.yunke.enterprise.service.common.backup;
 class BackupTaskQueue2$MaxWaitTimeout implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.backup.BackupTaskQueue2 this$0;

    private BackupTaskQueue2$MaxWaitTimeout(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic BackupTaskQueue2$MaxWaitTimeout(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p1, com.yunke.enterprise.service.common.backup.BackupTaskQueue2$MaxWaitTimeout-IA p2)
    {
        this(p1);
        return;
    }

    public void run()
    {
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", "消费所有任务...");
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$fputmConsumptionFlag(this.this$0, (android.os.SystemClock.elapsedRealtime() + com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$sfgetMAX_EXEC_TIME()));
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$mexecuteNextTaskInner(this.this$0);
        return;
    }
}
