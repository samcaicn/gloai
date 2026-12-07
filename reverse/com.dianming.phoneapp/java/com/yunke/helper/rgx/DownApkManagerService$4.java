package com.yunke.helper.rgx;
 class DownApkManagerService$4 implements java.lang.Runnable {
    final synthetic com.yunke.helper.rgx.DownApkManagerService this$0;
    final synthetic String val$callbackId;
    final synthetic com.yunke.common.module.AppApkConfigModel val$patchInfo;

    DownApkManagerService$4(com.yunke.helper.rgx.DownApkManagerService p1, String p2, com.yunke.common.module.AppApkConfigModel p3)
    {
        this.this$0 = p1;
        this.val$callbackId = p2;
        this.val$patchInfo = p3;
        return;
    }

    public void run()
    {
        java.util.Map v0_3 = ((com.yunke.helper.rgx.DownApkManagerService$DownloadPatchCallback) com.yunke.helper.rgx.DownApkManagerService.h().get(this.val$callbackId));
        if (v0_3 != null) {
            v0_3.onSuccess(this.val$patchInfo);
            com.yunke.helper.rgx.DownApkManagerService.h().remove(this.val$callbackId);
        }
        return;
    }
}
