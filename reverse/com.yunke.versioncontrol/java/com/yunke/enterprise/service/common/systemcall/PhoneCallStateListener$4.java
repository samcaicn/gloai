package com.yunke.enterprise.service.common.systemcall;
 class PhoneCallStateListener$4 implements android.telephony.TelephonyCallback$CallStateListener {
    final synthetic com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener this$0;

    public PhoneCallStateListener$4(com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onCallStateChanged(int p2)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.systemcall.PhoneCallStateListener$4$1(this, p2));
        return;
    }
}
