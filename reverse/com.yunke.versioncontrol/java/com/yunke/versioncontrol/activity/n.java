package com.yunke.versioncontrol.activity;
public final synthetic class n implements java.lang.Runnable {
    public final synthetic com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$1 a;
    public final synthetic long b;

    public synthetic n(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$1 p1, long p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$1.a(this.a, this.b);
        return;
    }
}
