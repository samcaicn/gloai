package com.yunke.helper.rgx;
 class DownApkManager$2 implements java.lang.Runnable {
    final synthetic com.yunke.helper.rgx.DownApkManager this$0;
    final synthetic String val$patchFilePath;
    final synthetic com.yunke.common.module.AppApkConfigModel val$patchInfo;

    DownApkManager$2(com.yunke.helper.rgx.DownApkManager p1, com.yunke.common.module.AppApkConfigModel p2, String p3)
    {
        this.this$0 = p1;
        this.val$patchInfo = p2;
        this.val$patchFilePath = p3;
        return;
    }

    public void run()
    {
        Thread.sleep(2000);
        if (!com.yunke.helper.rgx.TinkerManager.getInstance().isPatchLoaded(com.yunke.helper.UiApp.mContext)) {
            com.yunke.helper.rgx.TinkerManager.getInstance().loadPatch(com.yunke.helper.UiApp.mContext, this.val$patchFilePath);
            Thread.sleep(3000);
            if (com.yunke.helper.rgx.TinkerManager.getInstance().isPatchLoaded(com.yunke.helper.UiApp.mContext)) {
                this.val$patchInfo.v(1);
                com.yunke.helper.rgx.DownApkManager.c(this.this$0, this.val$patchInfo);
            }
            return;
        } else {
            this.val$patchInfo.v(1);
            com.yunke.helper.rgx.DownApkManager.c(this.this$0, this.val$patchInfo);
            return;
        }
    }
}
