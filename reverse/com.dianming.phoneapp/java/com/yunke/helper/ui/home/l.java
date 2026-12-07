package com.yunke.helper.ui.home;
public final synthetic class l implements java.lang.Runnable {
    public final synthetic com.yunke.entity.DataEntity a;
    public final synthetic com.yunke.helper.ui.home.MainActivity b;

    public synthetic l(com.yunke.entity.DataEntity p1, com.yunke.helper.ui.home.MainActivity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.home.MainActivity$getOprateLimit$1.a(this.a, this.b);
        return;
    }
}
