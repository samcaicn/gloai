package com.yunke.enterprise.service.common.performance;
 class DeviceStatusMonitor$9 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.performance.DeviceStatusMonitor this$0;

    public DeviceStatusMonitor$9(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        try {
            Throwable v1_2 = com.yunke.enterprise.service.common.performance.DeviceStatusMonitor.b(this.this$0);
            String v2_2 = com.yunke.enterprise.service.common.performance.DeviceStatusMonitor.a(this.this$0);
            java.util.ArrayList v3_0 = new java.util.ArrayList(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor.c());
            int v4_0 = v3_0.size();
            int v5 = 0;
        } catch (Throwable v1_1) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor", "runnable getStatus cause error ", v1_1);
            return;
        }
        while (v5 < v4_0) {
            Throwable v6_0 = v3_0.get(v5);
            v5++;
            try {
                ((com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$StatusCallback) v6_0).onChange(v1_2, v2_2);
            } catch (Throwable v6_2) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor", "callback.onChange cause error ", v6_2);
            }
        }
        return;
    }
}
