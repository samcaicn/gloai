package com.yunke.enterprise.service.common.performance;
 class DeviceStatusMonitor$2 extends com.yunke.enterprise.service.common.screen.DeviceScreenMonitor {
    final synthetic com.yunke.enterprise.service.common.performance.DeviceStatusMonitor this$0;

    public DeviceStatusMonitor$2(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor p1, android.content.Context p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void onStatusChanged(com.yunke.enterprise.service.common.performance.DeviceStatus p3)
    {
        super.onStatusChanged(p3);
        com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType v0_2 = new StringBuilder("DeviceScreenMonitor-onStatusChanged: ");
        v0_2.append(p3);
        com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor", v0_2.toString());
        this.this$0.notifyCallback(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.SCREEN);
        return;
    }
}
