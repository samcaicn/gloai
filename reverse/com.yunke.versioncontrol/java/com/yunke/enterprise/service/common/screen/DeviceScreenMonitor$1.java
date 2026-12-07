package com.yunke.enterprise.service.common.screen;
 class DeviceScreenMonitor$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.screen.DeviceScreenMonitor this$0;
    final synthetic android.content.Context val$context;
    final synthetic boolean val$sticky;

    public DeviceScreenMonitor$1(com.yunke.enterprise.service.common.screen.DeviceScreenMonitor p1, android.content.Context p2, boolean p3)
    {
        this.this$0 = p1;
        this.val$context = p2;
        this.val$sticky = p3;
        return;
    }

    public void run()
    {
        if (!com.yunke.enterprise.service.common.screen.DeviceScreenMonitor.a(this.this$0).get()) {
            com.yunke.enterprise.service.common.screen.DeviceScreenMonitor.a(this.this$0).set(1);
            try {
                com.yunke.enterprise.service.common.screen.DeviceScreenMonitor.b(this.this$0, this.val$context);
            } catch (com.yunke.enterprise.service.common.screen.DeviceScreenMonitor v0_3) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:DeviceScreenMonitor", "registerInner cause error ", v0_3);
            }
            if (this.val$sticky) {
                com.yunke.enterprise.service.common.screen.DeviceScreenMonitor.d(this.this$0);
                return;
            }
        }
        return;
    }
}
