package com.yunke.enterprise.service.common.systemcall;
 class PhoneCallStateListener$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener this$0;
    final synthetic android.content.Context val$context;

    public PhoneCallStateListener$1(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener p1, android.content.Context p2)
    {
        this.this$0 = p1;
        this.val$context = p2;
        return;
    }

    public void run()
    {
        if (!com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener.a(this.this$0).get()) {
            com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener.a(this.this$0).set(1);
            try {
                com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener.c(this.this$0, this.val$context);
            } catch (Throwable v0_2) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:PhoneCallStateListener", "registerInner cause error ", v0_2);
            }
            return;
        } else {
            return;
        }
    }
}
