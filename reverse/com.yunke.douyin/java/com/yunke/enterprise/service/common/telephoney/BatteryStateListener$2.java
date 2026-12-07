package com.yunke.enterprise.service.common.telephoney;
 class BatteryStateListener$2 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.telephoney.BatteryStateListener this$0;
    final synthetic android.content.Context val$context;

    BatteryStateListener$2(com.yunke.enterprise.service.common.telephoney.BatteryStateListener p1, android.content.Context p2)
    {
        this.this$0 = p1;
        this.val$context = p2;
        return;
    }

    public void run()
    {
        if (com.yunke.enterprise.service.common.telephoney.BatteryStateListener.-$$Nest$fgetsRegister(this.this$0).get()) {
            com.yunke.enterprise.service.common.telephoney.BatteryStateListener.-$$Nest$fgetsRegister(this.this$0).set(0);
            try {
                com.yunke.enterprise.service.common.telephoney.BatteryStateListener.-$$Nest$munregisterInner(this.this$0, this.val$context);
            } catch (Throwable v0_2) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:BatteryStateListener", "unregisterInner cause error ", v0_2);
            }
            return;
        } else {
            return;
        }
    }
}
