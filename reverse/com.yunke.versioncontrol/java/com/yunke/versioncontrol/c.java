package com.yunke.versioncontrol;
public final synthetic class c implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic Object b;

    public synthetic c(Object p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.versioncontrol.MainActivity$3$1.a(((com.yunke.versioncontrol.MainActivity$3$1) this.b));
                return;
            case 1:
                com.yunke.versioncontrol.MainActivity$AllAppStringCallback.a(((com.yunke.versioncontrol.MainActivity$AllAppStringCallback) this.b));
                return;
            default:
                com.yunke.versioncontrol.VersionApp.b(((com.yunke.versioncontrol.VersionApp) this.b));
                return;
        }
    }
}
