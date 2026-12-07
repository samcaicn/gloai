package com.yunke.enterprise.service.common.screen;
 class DeviceScreenMonitor$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.screen.DeviceScreenMonitor this$0;
    final synthetic android.content.Context val$context;
    final synthetic boolean val$sticky;

    DeviceScreenMonitor$1(com.yunke.enterprise.service.common.screen.DeviceScreenMonitor p1, android.content.Context p2, boolean p3)
    {
        this.this$0 = p1;
        this.val$context = p2;
        this.val$sticky = p3;
        return;
    }

    public void run()
    {
        if (!com.yunke.enterprise.service.common.screen.DeviceScreenMonitor.-$$Nest$fgetsRegister(this.this$0).get()) {
            com.yunke.enterprise.service.common.screen.DeviceScreenMonitor.-$$Nest$fgetsRegister(this.this$0).set(1);
            try {
                com.yunke.enterprise.service.common.screen.DeviceScreenMonitor.-$$Nest$mregisterInner(this.this$0, this.val$context);
            } catch (com.yunke.enterprise.service.common.screen.DeviceScreenMonitor v0_3) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:DeviceScreenMonitor", "registerInner cause error ", v0_3);
                return;
            }
            if (!this.val$sticky) {
                return;
            } else {
                com.yunke.enterprise.service.common.screen.DeviceScreenMonitor.-$$Nest$mupdateStatus(this.this$0);
                return;
            }
        } else {
            return;
        }
    }
}
