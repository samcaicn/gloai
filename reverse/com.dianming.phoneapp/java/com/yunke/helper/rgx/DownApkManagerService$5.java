package com.yunke.helper.rgx;
 class DownApkManagerService$5 implements java.lang.Runnable {
    final synthetic com.yunke.helper.rgx.DownApkManagerService this$0;
    final synthetic String val$callbackId;
    final synthetic String val$message;

    DownApkManagerService$5(com.yunke.helper.rgx.DownApkManagerService p1, String p2, String p3)
    {
        this.this$0 = p1;
        this.val$callbackId = p2;
        this.val$message = p3;
        return;
    }

    public void run()
    {
        java.util.Map v0_3 = ((com.yunke.helper.rgx.DownApkManagerService$DownloadPatchCallback) com.yunke.helper.rgx.DownApkManagerService.h().get(this.val$callbackId));
        if (v0_3 != null) {
            v0_3.onError(this.val$message);
            com.yunke.helper.rgx.DownApkManagerService.h().remove(this.val$callbackId);
        }
        return;
    }
}
