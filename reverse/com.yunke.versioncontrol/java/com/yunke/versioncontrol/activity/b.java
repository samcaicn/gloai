package com.yunke.versioncontrol.activity;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic Object b;

    public synthetic b(Object p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback.a(((com.yunke.versioncontrol.activity.AutoUpdateActivity$AllAppStringCallback) this.b));
                return;
            case 1:
                com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback.a(((com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback) this.b));
                return;
            case 2:
                com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback$1.c(((com.yunke.versioncontrol.activity.RecommendActivity) this.b));
                return;
            case 3:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$1.b(((com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$1) this.b));
                return;
            case 4:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$2.a(((com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$2) this.b));
                return;
            case 5:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$3.b(((com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$3) this.b));
                return;
            case 6:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$4.d(((com.yunke.versioncontrol.activity.SystemCheckUpdateActivity$4) this.b));
                return;
            default:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.p(((android.view.View) this.b));
                return;
        }
    }
}
