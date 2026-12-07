package com.yunke.enterprise.service.common.performance;
 class DeviceStatusMonitor$9 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.performance.DeviceStatusMonitor this$0;

    DeviceStatusMonitor$9(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        try {
            Throwable v1_2 = com.yunke.enterprise.service.common.performance.DeviceStatusMonitor.-$$Nest$mgetStatus(this.this$0);
            String v2_2 = com.yunke.enterprise.service.common.performance.DeviceStatusMonitor.-$$Nest$fgetsLastTriggerType(this.this$0);
            java.util.Iterator v3_1 = new java.util.ArrayList(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor.-$$Nest$sfgetmStatusCallbackList()).iterator();
        } catch (Throwable v1_1) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor", "runnable getStatus cause error ", v1_1);
            return;
        }
        while (v3_1.hasNext()) {
            try {
                ((com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$StatusCallback) v3_1.next()).onChange(v1_2, v2_2);
            } catch (Throwable v4_3) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor", "callback.onChange cause error ", v4_3);
            }
        }
        return;
    }
}
