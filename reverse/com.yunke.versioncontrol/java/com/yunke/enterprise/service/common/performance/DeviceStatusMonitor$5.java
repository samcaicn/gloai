package com.yunke.enterprise.service.common.performance;
 class DeviceStatusMonitor$5 extends com.yunke.enterprise.service.common.telephoney.BatteryStateListener {
    final synthetic com.yunke.enterprise.service.common.performance.DeviceStatusMonitor this$0;

    public DeviceStatusMonitor$5(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor p1, android.content.Context p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void onStatusChanged(com.yunke.enterprise.service.common.performance.DeviceStatus p3)
    {
        super.onStatusChanged(p3);
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType v0_3 = new StringBuilder("BatteryStateListener-onStatusChanged: status=");
        v0_3.append(p3);
        v0_3.append(", level=");
        v0_3.append(p3.level);
        com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor", v0_3.toString());
        this.this$0.notifyCallback(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.BATTERY);
        return;
    }
}
