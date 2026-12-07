package com.yunke.versioncontrol;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.versioncontrol.MainActivity b;

    public synthetic a(com.yunke.versioncontrol.MainActivity p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.versioncontrol.MainActivity.d(this.b);
                return;
            case 1:
                com.yunke.versioncontrol.MainActivity.h(this.b);
                return;
            case 2:
                com.yunke.versioncontrol.MainActivity.e(this.b);
                return;
            default:
                com.yunke.versioncontrol.MainActivity.f(this.b);
                return;
        }
    }
}
