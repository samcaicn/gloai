package com.yunke.enterprise.service.common.backup;
 class BackupTaskQueue2$1 implements com.yunke.enterprise.service.common.backup.BackupPackageMonitor$Callback {
    final synthetic com.yunke.enterprise.service.common.backup.BackupTaskQueue2 this$0;

    BackupTaskQueue2$1(com.yunke.enterprise.service.common.backup.BackupTaskQueue2 p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onEnter()
    {
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", "onEnter!!!");
        return;
    }

    public void onLeave()
    {
        com.elvishew.xlog.XLog$Log.d("BackupTaskQueue2", "onLeave!!!");
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$fgetsThread(this.this$0).removeCallbacks(com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$fgetmMaxWaitTimeout(this.this$0));
        com.yunke.enterprise.service.common.backup.BackupTaskQueue2.-$$Nest$fgetsThread(this.this$0).post(new com.yunke.enterprise.service.common.backup.BackupTaskQueue2$1$1(this));
        return;
    }
}
