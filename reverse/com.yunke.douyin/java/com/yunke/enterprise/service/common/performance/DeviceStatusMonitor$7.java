package com.yunke.enterprise.service.common.performance;
 class DeviceStatusMonitor$7 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.performance.DeviceStatusMonitor this$0;
    final synthetic com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$StatusCallback val$callback;

    DeviceStatusMonitor$7(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor p1, com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$StatusCallback p2)
    {
        this.this$0 = p1;
        this.val$callback = p2;
        return;
    }

    public void run()
    {
        try {
            if (!com.yunke.enterprise.service.common.performance.DeviceStatusMonitor.-$$Nest$sfgetmStatusCallbackList().contains(this.val$callback)) {
                com.yunke.enterprise.service.common.performance.DeviceStatusMonitor.-$$Nest$sfgetmStatusCallbackList().add(this.val$callback);
                try {
                    this.val$callback.onChange(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor.-$$Nest$mgetStatus(this.this$0), com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.INIT);
                } catch (Throwable v1_1) {
                    com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor", "register init callback cause error ", v1_1);
                }
            } else {
                return;
            }
        } catch (Throwable v1_3) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor", "register cause error ", v1_3);
        }
        return;
    }
}
