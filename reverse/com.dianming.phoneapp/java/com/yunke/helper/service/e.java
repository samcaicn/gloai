package com.yunke.helper.service;
public final synthetic class e implements java.util.concurrent.ThreadFactory {

    public synthetic e()
    {
        return;
    }

    public final Thread newThread(Runnable p1)
    {
        return com.yunke.helper.service.ScriptLibrarySyncService.a(p1);
    }
}
