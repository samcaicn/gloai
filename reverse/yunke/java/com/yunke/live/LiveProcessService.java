package com.yunke.live;
public final class LiveProcessService extends android.app.Service {

    public LiveProcessService()
    {
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        this = new com.yunke.live.LiveProcessService$a;
        this();
        return this;
    }

    public void onCreate()
    {
        super.onCreate();
        String v1_2 = new Object[0];
        timber.log.Timber.a.a("onCreate", v1_2);
        com.yunke.live.YKLiveService v0_2 = com.yunke.live.YKLiveService.Companion.getInstance();
        android.app.Application v3_1 = this.getApplication();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getApplication(...)");
        v0_2.init(v3_1);
        return;
    }

    public void onDestroy()
    {
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a("onDestroy", v1_1);
        super.onDestroy();
        return;
    }

    public int onStartCommand(android.content.Intent p1, int p2, int p3)
    {
        Object[] v2_1 = new Object[0];
        timber.log.Timber.a.k("onStartCommand", v2_1);
        m3.c.c(this);
        return 1;
    }
}
