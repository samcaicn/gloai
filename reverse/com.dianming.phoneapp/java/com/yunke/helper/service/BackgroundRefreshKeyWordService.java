package com.yunke.helper.service;
public final class BackgroundRefreshKeyWordService extends android.app.IntentService {
    public static final int a;

    static BackgroundRefreshKeyWordService()
    {
        return;
    }

    public BackgroundRefreshKeyWordService()
    {
        super(com.yunke.helper.service.BackgroundRefreshKeyWordService.getName());
        return;
    }

    public final void a()
    {
        com.yunke.common.net.d.witchNewWxz().w2().enqueue(new com.yunke.helper.service.BackgroundRefreshKeyWordService$getKeyWord$1());
        return;
    }

    protected void onHandleIntent(android.content.Intent p1)
    {
        this.a();
        return;
    }
}
