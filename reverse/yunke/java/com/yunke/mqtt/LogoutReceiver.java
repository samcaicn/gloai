package com.yunke.mqtt;
public final class LogoutReceiver extends android.content.BroadcastReceiver {

    public LogoutReceiver()
    {
        return;
    }

    public final void onReceive(android.content.Context p7, android.content.Intent p8)
    {
        if (!com.yunke.base.data.d.a.t()) {
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.mqtt.LogoutReceiver$onReceive$1(0), 3, 0);
            return;
        } else {
            return;
        }
    }
}
