package com.yunke.versioncontrol;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.versioncontrol.MainActivity$CenterAppStringCallback$1 b;

    public synthetic e(com.yunke.versioncontrol.MainActivity$CenterAppStringCallback$1 p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.versioncontrol.MainActivity$CenterAppStringCallback$1.b(this.b);
                return;
            case 1:
                com.yunke.versioncontrol.MainActivity$CenterAppStringCallback$1.e(this.b);
                return;
            case 2:
                com.yunke.versioncontrol.MainActivity$CenterAppStringCallback$1.c(this.b);
                return;
            case 3:
                com.yunke.versioncontrol.MainActivity$CenterAppStringCallback$1.a(this.b);
                return;
            default:
                com.yunke.versioncontrol.MainActivity$CenterAppStringCallback$1.d(this.b);
                return;
        }
    }
}
