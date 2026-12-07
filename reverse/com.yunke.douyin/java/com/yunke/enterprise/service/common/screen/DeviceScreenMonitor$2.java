package com.yunke.enterprise.service.common.screen;
 class DeviceScreenMonitor$2 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.screen.DeviceScreenMonitor this$0;
    final synthetic android.content.Context val$context;

    DeviceScreenMonitor$2(com.yunke.enterprise.service.common.screen.DeviceScreenMonitor p1, android.content.Context p2)
    {
        this.this$0 = p1;
        this.val$context = p2;
        return;
    }

    public void run()
    {
        if (com.yunke.enterprise.service.common.screen.DeviceScreenMonitor.-$$Nest$fgetsRegister(this.this$0).get()) {
            com.yunke.enterprise.service.common.screen.DeviceScreenMonitor.-$$Nest$fgetsRegister(this.this$0).set(0);
            try {
                com.yunke.enterprise.service.common.screen.DeviceScreenMonitor.-$$Nest$munregisterInner(this.this$0, this.val$context);
            } catch (Throwable v0_2) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:DeviceScreenMonitor", "registerInner cause error ", v0_2);
            }
            return;
        } else {
            return;
        }
    }
}
