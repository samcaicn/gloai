package com.yunke.versioncontrol.activity;
public final synthetic class m implements java.lang.Runnable {
    public final synthetic int a;

    public synthetic m(int p1)
    {
        this.a = p1;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.u();
                return;
            default:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.Q();
                return;
        }
    }
}
