package com.yunke.enterprise.service.common.performance;
 class DeviceStatusMonitor$3 extends com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener {
    final synthetic com.yunke.enterprise.service.common.performance.DeviceStatusMonitor this$0;

    public DeviceStatusMonitor$3(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor p1, android.content.Context p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void onCall()
    {
        super.onCall();
        com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor", "onCall");
        this.this$0.notifyCallback(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.CALL);
        return;
    }

    public void onIdleCall()
    {
        super.onIdleCall();
        com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor", "onIdleCall");
        this.this$0.notifyCallback(com.yunke.enterprise.service.common.performance.DeviceStatusMonitor$TriggerType.CALL);
        return;
    }
}
