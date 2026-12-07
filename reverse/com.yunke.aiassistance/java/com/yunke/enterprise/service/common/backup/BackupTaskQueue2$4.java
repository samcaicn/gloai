package com.yunke.enterprise.service.common.backup;
 class BackupTaskQueue2$4 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.backup.BackupTaskQueue2 this$0;
    final synthetic java.util.concurrent.atomic.AtomicInteger val$res;

    BackupTaskQueue2$4(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p1, java.util.concurrent.atomic.AtomicInteger p2)
    {
        this.this$0 = p1;
        this.val$res = p2;
        return;
    }

    public void run()
    {
        try {
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$fgettaskQueue(this.this$0).clear();
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$fgetkeyTracker(this.this$0).clear();
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$fputisRunning(this.this$0, 0);
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$fputmConsumptionFlag(this.this$0, 0);
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$fgetsThread(this.this$0).removeCallbacksAndMessages(0);
        } catch (java.util.concurrent.atomic.AtomicInteger v3_4) {
            com.elvishew.xlog.XLog$Log.e("BackupTaskQueue2", new StringBuilder("清除备份队列异常 > ").append(v3_4).toString(), v3_4);
        } catch (Throwable v0_1) {
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$mnotifyLock(this.this$0, this.val$res, 1);
            throw v0_1;
        }
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$mnotifyLock(this.this$0, this.val$res, 1);
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", new StringBuilder("清除备份队列结束: ").append(com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$fgettaskQueue(this.this$0).size()).toString());
        return;
    }
}
