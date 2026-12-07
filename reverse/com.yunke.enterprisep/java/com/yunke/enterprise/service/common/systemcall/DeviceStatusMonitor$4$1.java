package com.yunke.enterprise.service.common.systemcall;
 class DeviceStatusMonitor$4$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$4 this$1;

    public DeviceStatusMonitor$4$1(com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$4 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void run()
    {
        com.yunke.enterprise.service.common.systemcall.DeviceStatusInfo v0_0 = this.this$1;
        v0_0.val$callback.onChange(com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor.a(v0_0.this$0));
        return;
    }
}
