package com.yunke.versioncontrol.activity;
public final synthetic class j implements android.view.View$OnClickListener {
    public final synthetic int a;
    public final synthetic android.app.AlertDialog b;

    public synthetic j(android.app.AlertDialog p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void onClick(android.view.View p2)
    {
        switch (this.a) {
            case 0:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.M(this.b, p2);
                return;
            default:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.e(this.b, p2);
                return;
        }
    }
}
