package com.yunke.common.module.update;
 class AppUpdateService$a extends android.os.Handler {
    final synthetic com.yunke.common.module.update.AppUpdateService a;

    AppUpdateService$a(com.yunke.common.module.update.AppUpdateService p1, android.os.Looper p2)
    {
        this.a = p1;
        super(p2);
        return;
    }

    public void handleMessage(android.os.Message p5)
    {
        int v0_0 = p5.what;
        if (v0_0 == 2000) {
            if ((com.yunke.common.module.update.AppUpdateService.d(this.a)) && ((com.yunke.net.d.b().e() != null) && (com.yunke.common.utils.p.a(this.a, 0, 0)))) {
                com.yunke.common.module.update.AppUpdateService.c(this.a);
            }
            com.yunke.common.module.update.AppUpdateService.b(this.a).removeMessages(2000);
            com.yunke.common.module.update.AppUpdateService.b(this.a).sendEmptyMessageDelayed(2000, com.yunke.common.module.update.AppUpdateService.f());
            return;
        } else {
            if (v0_0 == 2001) {
                com.yunke.common.module.update.NewVersionApkDownloadService.h(this.a, p5.getData().getString("url"), "");
                return;
            } else {
                return;
            }
        }
    }
}
