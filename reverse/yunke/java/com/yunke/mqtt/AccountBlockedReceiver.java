package com.yunke.mqtt;
public final class AccountBlockedReceiver extends android.content.BroadcastReceiver {

    public AccountBlockedReceiver()
    {
        return;
    }

    public final void onReceive(android.content.Context p7, android.content.Intent p8)
    {
        int v7_0;
        if (p8 == null) {
            v7_0 = 0;
        } else {
            v7_0 = p8.getBooleanExtra("token_invalid", 0);
        }
        timber.log.Timber$b v8_2 = timber.log.Timber.a.v("AccountBlockedReceiver");
        kotlinx.coroutines.m0 v0_1 = new StringBuilder();
        v0_1.append("收到账号拦截 tokenInvalid=");
        v0_1.append(v7_0);
        int v6_1 = new Object[0];
        v8_2.k(v0_1.toString(), v6_1);
        if (v7_0 != 0) {
            com.yunke.base.data.d.a.q();
        }
        com.yunke.mqtt.f.i.d();
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.mqtt.AccountBlockedReceiver$onReceive$1(0), 3, 0);
        return;
    }
}
