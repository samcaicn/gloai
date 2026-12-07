package com.yunke.enterprise.service.common.systemcall;
 class DeviceStatusMonitor$4 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor this$0;
    final synthetic com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$StatusCallback val$callback;

    public DeviceStatusMonitor$4(com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor p1, com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$StatusCallback p2)
    {
        this.this$0 = p1;
        this.val$callback = p2;
        return;
    }

    public void run()
    {
        try {
            if (!com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor.b().contains(this.val$callback)) {
                com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor.b().add(this.val$callback);
                com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$4$1(this));
                return;
            } else {
                return;
            }
        } catch (com.yunke.enterprise.service.common.systemcall.DeviceStatusMonitor$4$1 v1_2) {
            throw v1_2;
        }
    }
}
