package com.yunke.enterprise.service.common.scheduler;
public final synthetic class c implements com.yunke.enterprise.service.common.phone.PhoneStateListenerManager$PhoneStateListener {
    public final synthetic android.content.Context a;

    public synthetic c(android.content.Context p1)
    {
        this.a = p1;
        return;
    }

    public final void onPhoneStateChanged(String p2)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.b(this.a, p2);
        return;
    }
}
