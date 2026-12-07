package com.yunke.mqtt;
public final class AccountLogoutReceiver extends android.content.BroadcastReceiver {

    public AccountLogoutReceiver()
    {
        return;
    }

    public final void onReceive(android.content.Context p7, android.content.Intent p8)
    {
        Object[] v7_2 = new Object[0];
        timber.log.Timber.a.v("AccountLogoutReceiver").k("收到退出登录，停止 MQTT", v7_2);
        com.yunke.mqtt.f.i.d();
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.mqtt.AccountLogoutReceiver$onReceive$1(0), 3, 0);
        return;
    }
}
