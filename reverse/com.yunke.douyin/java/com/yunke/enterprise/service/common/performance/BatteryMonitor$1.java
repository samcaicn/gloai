package com.yunke.enterprise.service.common.performance;
 class BatteryMonitor$1 extends android.content.BroadcastReceiver {
    final synthetic com.yunke.enterprise.service.common.performance.BatteryMonitor this$0;

    BatteryMonitor$1(com.yunke.enterprise.service.common.performance.BatteryMonitor p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        float v4_4 = p5.getIntExtra("level", -1);
        int v1_1 = p5.getIntExtra("scale", -1);
        boolean vtmp3 = com.yunke.enterprise.service.common.performance.BatteryMonitor.-$$Nest$misCharging(this.this$0, p5);
        if ((v4_4 != -1) && (v1_1 != -1)) {
            com.yunke.enterprise.service.common.performance.BatteryMonitor.-$$Nest$monBatteryChanged(this.this$0, ((((float) v4_4) / ((float) v1_1)) * 1120403456), vtmp3);
        }
        return;
    }
}
