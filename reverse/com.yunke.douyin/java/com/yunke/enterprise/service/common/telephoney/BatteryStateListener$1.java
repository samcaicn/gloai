package com.yunke.enterprise.service.common.telephoney;
 class BatteryStateListener$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.telephoney.BatteryStateListener this$0;
    final synthetic android.content.Context val$context;
    final synthetic boolean val$sticky;

    BatteryStateListener$1(com.yunke.enterprise.service.common.telephoney.BatteryStateListener p1, android.content.Context p2, boolean p3)
    {
        this.this$0 = p1;
        this.val$context = p2;
        this.val$sticky = p3;
        return;
    }

    public void run()
    {
        if (!com.yunke.enterprise.service.common.telephoney.BatteryStateListener.-$$Nest$fgetsRegister(this.this$0).get()) {
            com.yunke.enterprise.service.common.telephoney.BatteryStateListener.-$$Nest$fgetsRegister(this.this$0).set(1);
            try {
                com.yunke.enterprise.service.common.telephoney.BatteryStateListener.-$$Nest$mregisterInner(this.this$0, this.val$context);
            } catch (android.content.Intent v0_3) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:BatteryStateListener", "registerInner cause error ", v0_3);
                return;
            }
            if (!this.val$sticky) {
                return;
            } else {
                com.yunke.enterprise.service.common.telephoney.BatteryStateListener.-$$Nest$mupdateStatus(this.this$0, this.val$context.registerReceiver(0, new android.content.IntentFilter("android.intent.action.BATTERY_CHANGED")));
                return;
            }
        } else {
            return;
        }
    }
}
