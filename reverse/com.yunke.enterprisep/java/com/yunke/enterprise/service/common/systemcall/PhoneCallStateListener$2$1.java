package com.yunke.enterprise.service.common.systemcall;
 class PhoneCallStateListener$2$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$2 this$1;
    final synthetic String val$incomingNumber;
    final synthetic int val$state;

    public PhoneCallStateListener$2$1(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$2 p1, String p2, int p3)
    {
        this.this$1 = p1;
        this.val$incomingNumber = p2;
        this.val$state = p3;
        return;
    }

    public void run()
    {
        com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener.b(this.this$1.this$0, this.val$incomingNumber, this.val$state);
        return;
    }
}
