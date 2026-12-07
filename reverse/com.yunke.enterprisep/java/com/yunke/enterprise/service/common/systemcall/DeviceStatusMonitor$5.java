package com.yunke.enterprise.service.common.systemcall;
 class DeviceStatusMonitor$5 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor this$0;
    final synthetic com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$StatusCallback val$callback;

    public DeviceStatusMonitor$5(com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor p1, com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$StatusCallback p2)
    {
        this.this$0 = p1;
        this.val$callback = p2;
        return;
    }

    public void run()
    {
        try {
            com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor.b().remove(this.val$callback);
            return;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }
}
