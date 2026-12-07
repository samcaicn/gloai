package com.yunke.versioncontrol.activity;
public final synthetic class f implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback$1 b;

    public synthetic f(com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback$1 p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback$1.b(this.b);
                return;
            default:
                com.yunke.versioncontrol.activity.RecommendActivity$CenterAppStringCallback$1.a(this.b);
                return;
        }
    }
}
