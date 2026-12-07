package com.yunke.live;
public final class LiveServiceBridge$mConnection$1 implements android.content.ServiceConnection {
    public final synthetic com.yunke.live.LiveServiceBridge a;

    public LiveServiceBridge$mConnection$1(com.yunke.live.LiveServiceBridge p1)
    {
        this.a = p1;
        return;
    }

    public void onBindingDied(android.content.ComponentName p3)
    {
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a("onBindingDied", v0_1);
        com.yunke.live.LiveServiceBridge.a(this.a);
        return;
    }

    public void onServiceConnected(android.content.ComponentName p2, android.os.IBinder p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "service");
        this.a.f(k3.b$a.M(p3));
        Object[] v3_3 = new Object[0];
        timber.log.Timber.a.a("onServiceConnected", v3_3);
        k3.b v1_2 = this.a.c();
        if (v1_2 != null) {
            v1_2.z(new com.yunke.live.LiveServiceBridge$mConnection$1$onServiceConnected$1());
        }
        return;
    }

    public void onServiceDisconnected(android.content.ComponentName p2)
    {
        this.a.f(0);
        Object[] v2_2 = new Object[0];
        timber.log.Timber.a.a("onServiceDisconnected", v2_2);
        return;
    }
}
