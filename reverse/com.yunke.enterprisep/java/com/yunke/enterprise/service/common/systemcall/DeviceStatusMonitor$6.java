package com.yunke.enterprise.service.common.systemcall;
 class DeviceStatusMonitor$6 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor this$0;

    public DeviceStatusMonitor$6(com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        Throwable v0_2 = com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor.a(this.this$0);
        try {
            java.util.Iterator v2_1 = com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor.b().iterator();
        } catch (Throwable v0_1) {
            throw v0_1;
        }
        while (v2_1.hasNext()) {
            ((com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$StatusCallback) v2_1.next()).onChange(v0_2);
        }
        return;
    }
}
