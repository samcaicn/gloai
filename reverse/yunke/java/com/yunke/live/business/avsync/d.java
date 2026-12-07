package com.yunke.live.business.avsync;
public final synthetic class d implements java.util.concurrent.ThreadFactory {

    public synthetic d()
    {
        return;
    }

    public final Thread newThread(Runnable p1)
    {
        return com.yunke.live.business.avsync.AvSyncLog.c(p1);
    }
}
