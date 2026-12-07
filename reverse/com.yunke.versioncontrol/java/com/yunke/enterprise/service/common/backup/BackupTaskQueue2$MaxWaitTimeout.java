package com.yunke.enterprise.service.common.backup;
 class BackupTaskQueue2$MaxWaitTimeout implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.backup.BackupTaskQueue2 this$0;

    private BackupTaskQueue2$MaxWaitTimeout(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p1)
    {
        this.this$0 = p1;
        return;
    }

    public synthetic BackupTaskQueue2$MaxWaitTimeout(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p1, int p2)
    {
        this(p1);
        return;
    }

    public void run()
    {
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", "消费所有任务...");
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2.f(this.this$0, (com.yunke.enterprise.service.common.backup.BackupTaskQueue2.l() + android.os.SystemClock.elapsedRealtime()));
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2.i(this.this$0);
        return;
    }
}
