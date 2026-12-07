package com.yunke.enterprise.service.common.systemcall;
 class PhoneCallStateListener$3 extends android.telephony.PhoneStateListener {
    final synthetic com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener this$0;

    public PhoneCallStateListener$3(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onCallStateChanged(int p2, String p3)
    {
        super.onCallStateChanged(p2, p3);
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$3$1(this, p3, p2));
        return;
    }
}
