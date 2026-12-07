package com.yunke.enterprise.service.common.systemcall;
 class DeviceStatusMonitor$2 extends com.yunke.enterprise.service.common.systemcall.DeviceScreenMonitor {
    final synthetic com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor this$0;

    public DeviceStatusMonitor$2(com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor p1, android.content.Context p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void onStatusChanged(int p3)
    {
        super.onStatusChanged(p3);
        String v0_1 = new StringBuilder("DeviceScreenMonitor-onStatusChanged: ");
        v0_1.append(p3);
        com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor", v0_1.toString());
        this.this$0.notifyCallback();
        return;
    }
}
