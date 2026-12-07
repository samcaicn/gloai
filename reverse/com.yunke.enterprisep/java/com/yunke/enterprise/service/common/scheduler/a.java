package com.yunke.enterprise.service.common.scheduler;
public final synthetic class a implements com.yunke.enterprise.service.common.phone.PhoneStateListenerManager$PhoneStateListener {
    public final synthetic android.content.Context a;

    public synthetic a(android.content.Context p1)
    {
        this.a = p1;
        return;
    }

    public final void onPhoneStateChanged(String p2)
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.e(this.a, p2);
        return;
    }
}
