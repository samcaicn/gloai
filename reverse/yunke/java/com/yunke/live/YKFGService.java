package com.yunke.live;
public final class YKFGService extends android.app.Service {
    public static final com.yunke.live.YKFGService$Companion Companion;

    static YKFGService()
    {
        com.yunke.live.YKFGService.Companion = new com.yunke.live.YKFGService$Companion(0);
        return;
    }

    public YKFGService()
    {
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onCreate()
    {
        super.onCreate();
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.k("onCreate", v0_1);
        return;
    }

    public void onDestroy()
    {
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.k("onDestroy", v1_1);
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
