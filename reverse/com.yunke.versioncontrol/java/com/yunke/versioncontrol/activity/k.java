package com.yunke.versioncontrol.activity;
public final synthetic class k implements android.view.View$OnClickListener {
    public final synthetic int a;
    public final synthetic android.app.AlertDialog b;
    public final synthetic Object c;

    public synthetic k(android.app.AlertDialog p2, Runnable p3)
    {
        this.a = 1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public synthetic k(com.yunke.versioncontrol.activity.SystemCheckUpdateActivity p2, android.app.AlertDialog p3)
    {
        this.a = 0;
        this.c = p2;
        this.b = p3;
        return;
    }

    public final void onClick(android.view.View p3)
    {
        switch (this.a) {
            case 0:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.d(((com.yunke.versioncontrol.activity.SystemCheckUpdateActivity) this.c), this.b, p3);
                return;
            default:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.v(this.b, ((Runnable) this.c), p3);
                return;
        }
    }
}
