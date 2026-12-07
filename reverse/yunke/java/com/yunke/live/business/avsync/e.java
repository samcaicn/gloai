package com.yunke.live.business.avsync;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic java.io.BufferedWriter a;
    public final synthetic String b;

    public synthetic e(java.io.BufferedWriter p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.live.business.avsync.AvSyncLog.d(this.a, this.b);
        return;
    }
}
