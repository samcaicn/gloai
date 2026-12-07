package com.yunke.versioncontrol.activity;
public final synthetic class c implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback$1 b;

    public synthetic c(com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback$1 p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback$1.c(this.b);
                return;
            case 1:
                com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback$1.a(this.b);
                return;
            default:
                com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback$1.b(this.b);
                return;
        }
    }
}
