package com.yunke.enterprise.service.common.systemcall;
 class PhoneCallStateListener$3$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$3 this$1;
    final synthetic String val$incomingNumber;
    final synthetic int val$state;

    public PhoneCallStateListener$3$1(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$3 p1, String p2, int p3)
    {
        this.this$1 = p1;
        this.val$incomingNumber = p2;
        this.val$state = p3;
        return;
    }

    public void run()
    {
        try {
            com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener.e(this.this$1.this$0, this.val$incomingNumber, this.val$state);
            return;
        } catch (Throwable v0_2) {
            com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:PhoneCallStateListener", "onCallStateChanged cause error ", v0_2);
            return;
        }
    }
}
