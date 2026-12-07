package com.yunke.enterprise.service.common.systemcall;
 class PhoneCallStateListener$4$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$4 this$1;
    final synthetic int val$state;

    PhoneCallStateListener$4$1(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$4 p1, int p2)
    {
        this.this$1 = p1;
        this.val$state = p2;
        return;
    }

    public void run()
    {
        com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener.-$$Nest$mupdateStatus(this.this$1.this$0, 0, this.val$state, 101);
        return;
    }
}
