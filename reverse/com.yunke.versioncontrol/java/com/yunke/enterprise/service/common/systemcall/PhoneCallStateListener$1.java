package com.yunke.enterprise.service.common.systemcall;
 class PhoneCallStateListener$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener this$0;
    final synthetic android.content.Context val$context;
    final synthetic boolean val$sticky;

    public PhoneCallStateListener$1(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener p1, android.content.Context p2, boolean p3)
    {
        this.this$0 = p1;
        this.val$context = p2;
        this.val$sticky = p3;
        return;
    }

    public void run()
    {
        if (!com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener.a(this.this$0).get()) {
            com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener.a(this.this$0).set(1);
            try {
                com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener.c(this.this$0, this.val$context);
            } catch (com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener v0_3) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:PhoneCallStateListener", "registerInner cause error ", v0_3);
            }
            if (this.val$sticky) {
                com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener v0_5 = this.this$0;
                com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener.e(v0_5, 0, com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener.b(v0_5));
                return;
            }
        }
        return;
    }
}
