package com.yunke.enterprise.service.common.backup;
 class BackupTaskQueue$3 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.backup.BackupTaskQueue this$0;
    final synthetic java.util.concurrent.atomic.AtomicInteger val$res;

    public BackupTaskQueue$3(com.yunke.enterprise.service.common.backup.BackupTaskQueue p1, java.util.concurrent.atomic.AtomicInteger p2)
    {
        this.this$0 = p1;
        this.val$res = p2;
        return;
    }

    public void run()
    {
        try {
            com.yunke.enterprise.service.common.backup.BackupTaskQueue.c(this.this$0).clear();
            com.yunke.enterprise.service.common.backup.BackupTaskQueue.a(this.this$0).clear();
            com.yunke.enterprise.service.common.backup.BackupTaskQueue.d(this.this$0);
            com.yunke.enterprise.service.common.backup.BackupTaskQueue.b(this.this$0).removeCallbacksAndMessages(0);
        } catch (java.util.concurrent.atomic.AtomicInteger v2_3) {
            StringBuilder v3_2 = new StringBuilder("清除备份队列异常 > ");
            v3_2.append(v2_3);
            com.elvishew.xlog.XLog$Log.e("BackupTaskQueue", v3_2.toString(), v2_3);
        } catch (Throwable v0_1) {
            com.yunke.enterprise.service.common.backup.BackupTaskQueue.g(this.this$0, this.val$res);
            throw v0_1;
        }
        com.yunke.enterprise.service.common.backup.BackupTaskQueue.g(this.this$0, this.val$res);
        com.yunke.enterprise.service.common.backup.BackupTaskQueue v1_5 = new StringBuilder("清除备份队列结束: ");
        v1_5.append(com.yunke.enterprise.service.common.backup.BackupTaskQueue.c(this.this$0).size());
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue", v1_5.toString());
        return;
    }
}
