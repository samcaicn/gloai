package com.yunke.versioncontrol.activity;
public final synthetic class h implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic Object b;
    public final synthetic java.io.Serializable c;

    public synthetic h(Object p1, java.io.Serializable p2, int p3)
    {
        this.a = p3;
        this.b = p1;
        this.c = p2;
        return;
    }

    public synthetic h(java.util.ArrayList p2, java.util.ArrayList p3)
    {
        this.a = 2;
        this.c = p2;
        this.b = p3;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.versioncontrol.activity.ShareLogActivity$2.b(((com.yunke.versioncontrol.activity.ShareLogActivity$2) this.b), ((java.util.ArrayList) this.c));
                return;
            case 1:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$3.a(((com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$3) this.b), ((java.io.File) this.c));
                return;
            case 2:
                com.yunke.versioncontrol.activity.AutoUpdateActivity.f(((java.util.ArrayList) this.c), ((java.util.ArrayList) this.b));
                return;
            case 3:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.E(((com.yunke.versioncontrol.activity.SystemCheckUpdateActivity) this.b), ((String) this.c));
                return;
            default:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.B(((com.yunke.versioncontrol.activity.SystemCheckUpdateActivity) this.b), ((java.io.File) this.c));
                return;
        }
    }
}
