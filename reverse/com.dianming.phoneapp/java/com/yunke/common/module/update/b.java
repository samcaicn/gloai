package com.yunke.common.module.update;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic com.yunke.common.module.update.NewVersionApkDownloadService a;
    public final synthetic String b;

    public synthetic b(com.yunke.common.module.update.NewVersionApkDownloadService p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.common.module.update.NewVersionApkDownloadService.a(this.a, this.b);
        return;
    }
}
