package com.yunke.enterprise.service.common.systemcall;
 class PhoneCallStateListener$2 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener this$0;
    final synthetic android.content.Context val$context;

    PhoneCallStateListener$2(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener p1, android.content.Context p2)
    {
        this.this$0 = p1;
        this.val$context = p2;
        return;
    }

    public void run()
    {
        if (com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener.-$$Nest$fgetsRegister(this.this$0).get()) {
            com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener.-$$Nest$fgetsRegister(this.this$0).set(0);
            try {
                com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener.-$$Nest$munregisterInner(this.this$0, this.val$context);
            } catch (Throwable v0_2) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:PhoneCallStateListener", "unregisterInner cause error ", v0_2);
            }
            return;
        } else {
            return;
        }
    }
}
