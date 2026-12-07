package com.yunke.enterprise.service.common.performance;
 class DeviceStatusMonitor$5 extends com.yunke.enterprise.service.common.telephoney.BatteryStateListener {
    final synthetic com.yunke.enterprise.service.common.performance.DeviceStatusMonitor this$0;

    DeviceStatusMonitor$5(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor p1, android.content.Context p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void onStatusChanged(com.yunke.enterprise.service.common.performance.DeviceStatus p3)
    {
        super.onStatusChanged(p3);
        com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor", new StringBuilder("BatteryStateListener-onStatusChanged: status=").append(p3).append(", level=").append(p3.level).toString());
        this.this$0.notifyCallback(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.BATTERY);
        return;
    }
}
