package com.yunke.versioncontrol.activity;
public final synthetic class p implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$4 b;
    public final synthetic java.io.File c;

    public synthetic p(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$4 p1, java.io.File p2, int p3)
    {
        this.a = p3;
        this.b = p1;
        this.c = p2;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$4.c(this.b, this.c);
                return;
            default:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$4.a(this.b, this.c);
                return;
        }
    }
}
