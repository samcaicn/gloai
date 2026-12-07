package com.yunke.helper.rgx;
 class DownApkManagerService$2 implements java.lang.Runnable {
    final synthetic com.yunke.helper.rgx.DownApkManagerService this$0;
    final synthetic String val$callbackId;
    final synthetic com.yunke.common.module.AppApkConfigModel val$patchInfo;

    DownApkManagerService$2(com.yunke.helper.rgx.DownApkManagerService p1, com.yunke.common.module.AppApkConfigModel p2, String p3)
    {
        this.this$0 = p1;
        this.val$patchInfo = p2;
        this.val$callbackId = p3;
        return;
    }

    public void run()
    {
        try {
            Thread.sleep(2000);
        } catch (Exception) {
            return;
        }
        if (!com.yunke.helper.rgx.TinkerManager.getInstance().isPatchLoaded(com.yunke.helper.UiApp.mContext)) {
            return;
        } else {
            this.val$patchInfo.x(com.yunke.common.module.PatchStatus.c);
            this.val$patchInfo.v(1);
            com.yunke.helper.rgx.DownApkManagerService.f(this.this$0, this.val$patchInfo);
            com.yunke.helper.rgx.DownApkManagerService.e(this.this$0, this.val$patchInfo, this.val$callbackId);
            return;
        }
    }
}
