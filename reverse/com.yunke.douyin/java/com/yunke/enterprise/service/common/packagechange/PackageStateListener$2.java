package com.yunke.enterprise.service.common.packagechange;
 class PackageStateListener$2 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.packagechange.PackageStateListener this$0;

    PackageStateListener$2(com.yunke.enterprise.service.common.packagechange.PackageStateListener p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        if (com.yunke.enterprise.service.common.packagechange.PackageStateListener.-$$Nest$fgetsRegister(this.this$0).get()) {
            com.yunke.enterprise.service.common.packagechange.PackageStateListener.-$$Nest$fgetsRegister(this.this$0).set(0);
            try {
                com.yunke.enterprise.service.common.manager.ReceiverManager.get().unregister(this.this$0);
            } catch (Throwable v0_2) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:PackageStateListener", "unregister cause error ", v0_2);
            }
            return;
        } else {
            return;
        }
    }
}
