package com.yunke.versioncontrol.activity;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.versioncontrol.activity.AutoUpdateActivity b;

    public synthetic a(com.yunke.versioncontrol.activity.AutoUpdateActivity p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.versioncontrol.activity.AutoUpdateActivity.e(this.b);
                return;
            default:
                com.yunke.versioncontrol.activity.AutoUpdateActivity.d(this.b);
                return;
        }
    }
}
