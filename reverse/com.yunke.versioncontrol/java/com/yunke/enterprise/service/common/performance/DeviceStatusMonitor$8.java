package com.yunke.enterprise.service.common.performance;
 class DeviceStatusMonitor$8 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.performance.DeviceStatusMonitor this$0;
    final synthetic com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$StatusCallback val$callback;

    public DeviceStatusMonitor$8(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor p1, com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$StatusCallback p2)
    {
        this.this$0 = p1;
        this.val$callback = p2;
        return;
    }

    public void run()
    {
        try {
            com.yunke.enterprise.service.common.performance.DeviceStatusMonitor.c().remove(this.val$callback);
            return;
        } catch (Throwable v0_1) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor", "unregister cause error ", v0_1);
            return;
        }
    }
}
