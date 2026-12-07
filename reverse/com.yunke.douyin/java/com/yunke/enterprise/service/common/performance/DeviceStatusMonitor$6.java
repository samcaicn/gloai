package com.yunke.enterprise.service.common.performance;
 class DeviceStatusMonitor$6 extends com.yunke.enterprise.service.common.packagechange.PackageStateListener {
    final synthetic com.yunke.enterprise.service.common.performance.DeviceStatusMonitor this$0;

    DeviceStatusMonitor$6(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onStatusChanged(com.yunke.enterprise.service.common.performance.DeviceStatus p3)
    {
        super.onStatusChanged(p3);
        com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor", new StringBuilder("PackageStateListener-onStatusChanged: ").append(p3).toString());
        this.this$0.notifyCallback(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.PACKAGE);
        return;
    }
}
