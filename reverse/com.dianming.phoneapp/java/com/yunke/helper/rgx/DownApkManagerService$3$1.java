package com.yunke.helper.rgx;
 class DownApkManagerService$3$1 implements java.lang.Runnable {
    final synthetic com.yunke.helper.rgx.DownApkManagerService$3 this$1;
    final synthetic okhttp3.ResponseBody val$body;

    DownApkManagerService$3$1(com.yunke.helper.rgx.DownApkManagerService$3 p1, okhttp3.ResponseBody p2)
    {
        this.this$1 = p1;
        this.val$body = p2;
        return;
    }

    public void run()
    {
        int v0_0 = this.this$1;
        if (!com.yunke.helper.rgx.DownApkManagerService.g(v0_0.this$0, this.val$body, v0_0.val$targetFile)) {
            int v0_16 = this.this$1;
            com.yunke.helper.rgx.DownApkManagerService.a(v0_16.this$0, v0_16.val$url, v0_16.val$targetFile, v0_16.val$expectedMd5, v0_16.val$patchInfo, v0_16.val$callbackId, (v0_16.val$retryCount + 1));
            return;
        } else {
            int v0_2 = this.this$1;
            if (!this.this$1.val$expectedMd5.equalsIgnoreCase(com.yunke.helper.rgx.DownApkManagerService.b(v0_2.this$0, v0_2.val$targetFile))) {
                com.blankj.utilcode.util.h0.o(this.this$1.val$targetFile);
                int v0_10 = this.this$1;
                com.yunke.helper.rgx.DownApkManagerService.a(v0_10.this$0, v0_10.val$url, v0_10.val$targetFile, v0_10.val$expectedMd5, v0_10.val$patchInfo, v0_10.val$callbackId, (v0_10.val$retryCount + 1));
                return;
            } else {
                int v0_12 = this.this$1;
                String v2_2 = this.this$1;
                com.yunke.helper.rgx.DownApkManagerService.c(v0_12.this$0, v0_12.val$targetFile.getAbsolutePath(), v2_2.val$patchInfo, v2_2.val$callbackId);
                return;
            }
        }
    }
}
