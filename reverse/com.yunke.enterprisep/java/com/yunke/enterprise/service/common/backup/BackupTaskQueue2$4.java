package com.yunke.enterprise.service.common.backup;
 class BackupTaskQueue2$4 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.backup.BackupTaskQueue2 this$0;
    final synthetic java.util.concurrent.atomic.AtomicInteger val$res;

    public BackupTaskQueue2$4(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p1, java.util.concurrent.atomic.AtomicInteger p2)
    {
        this.this$0 = p1;
        this.val$res = p2;
        return;
    }

    public void run()
    {
        try {
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2.d(this.this$0).clear();
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2.a(this.this$0).clear();
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2.e(this.this$0);
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2.f(this.this$0, 0);
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2.c(this.this$0).removeCallbacksAndMessages(0);
        } catch (java.util.concurrent.atomic.AtomicInteger v2_5) {
            StringBuilder v3_3 = new StringBuilder("清除备份队列异常 > ");
            v3_3.append(v2_5);
            com.elvishew.xlog.XLog$Log.e("BackupTaskQueue2", v3_3.toString(), v2_5);
        } catch (Throwable v0_1) {
            com.yunke.enterprise.service.common.backup.BackupTaskQueue2.k(this.this$0, this.val$res);
            throw v0_1;
        }
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2.k(this.this$0, this.val$res);
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2 v1_5 = new StringBuilder("清除备份队列结束: ");
        v1_5.append(com.yunke.enterprise.service.common.backup.BackupTaskQueue2.d(this.this$0).size());
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", v1_5.toString());
        return;
    }
}
