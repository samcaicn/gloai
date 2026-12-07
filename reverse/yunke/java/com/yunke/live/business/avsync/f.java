package com.yunke.live.business.avsync;
public final synthetic class f implements java.lang.Runnable {
    public final synthetic java.io.BufferedWriter a;

    public synthetic f(java.io.BufferedWriter p1)
    {
        this.a = p1;
        return;
    }

    public final void run()
    {
        com.yunke.live.business.avsync.AvSyncLog.b(this.a);
        return;
    }
}
