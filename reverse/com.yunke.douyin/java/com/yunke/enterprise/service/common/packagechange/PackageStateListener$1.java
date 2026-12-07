package com.yunke.enterprise.service.common.packagechange;
 class PackageStateListener$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.packagechange.PackageStateListener this$0;
    final synthetic android.content.Context val$context;

    PackageStateListener$1(com.yunke.enterprise.service.common.packagechange.PackageStateListener p1, android.content.Context p2)
    {
        this.this$0 = p1;
        this.val$context = p2;
        return;
    }

    public void run()
    {
        if (!com.yunke.enterprise.service.common.packagechange.PackageStateListener.-$$Nest$fgetsRegister(this.this$0).get()) {
            com.yunke.enterprise.service.common.packagechange.PackageStateListener.-$$Nest$fgetsRegister(this.this$0).set(1);
            try {
                com.yunke.enterprise.service.common.manager.ReceiverManager.get().register(this.val$context, com.yunke.enterprise.service.common.constant.ReceiverConst$Type.PackageChange, this.this$0);
            } catch (Throwable v0_2) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:PackageStateListener", "register cause error ", v0_2);
            }
            return;
        } else {
            return;
        }
    }
}
