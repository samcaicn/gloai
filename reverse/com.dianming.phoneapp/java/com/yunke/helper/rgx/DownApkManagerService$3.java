package com.yunke.helper.rgx;
 class DownApkManagerService$3 implements retrofit2.Callback {
    final synthetic com.yunke.helper.rgx.DownApkManagerService this$0;
    final synthetic String val$callbackId;
    final synthetic String val$expectedMd5;
    final synthetic com.yunke.common.module.AppApkConfigModel val$patchInfo;
    final synthetic int val$retryCount;
    final synthetic java.io.File val$targetFile;
    final synthetic String val$url;

    DownApkManagerService$3(com.yunke.helper.rgx.DownApkManagerService p1, java.io.File p2, String p3, com.yunke.common.module.AppApkConfigModel p4, String p5, String p6, int p7)
    {
        this.this$0 = p1;
        this.val$targetFile = p2;
        this.val$expectedMd5 = p3;
        this.val$patchInfo = p4;
        this.val$callbackId = p5;
        this.val$url = p6;
        this.val$retryCount = p7;
        return;
    }

    public void onFailure(retrofit2.Call p8, Throwable p9)
    {
        if (this.val$retryCount >= 3) {
            int v8_6 = this.this$0;
            com.yunke.helper.rgx.DownApkManagerService v0_4 = new StringBuilder();
            v0_4.append("下载失败: ");
            v0_4.append(p9.getMessage());
            com.yunke.helper.rgx.DownApkManagerService.d(v8_6, v0_4.toString(), this.val$callbackId);
            return;
        } else {
            p9.getMessage();
            try {
                Thread.sleep(((long) ((this.val$retryCount + 1) * 1000)));
            } catch (InterruptedException) {
            }
            com.yunke.helper.rgx.DownApkManagerService.a(this.this$0, this.val$url, this.val$targetFile, this.val$expectedMd5, this.val$patchInfo, this.val$callbackId, (this.val$retryCount + 1));
            return;
        }
    }

    public void onResponse(retrofit2.Call p9, retrofit2.Response p10)
    {
        if (!p10.isSuccessful()) {
            if (this.val$retryCount >= 3) {
                int v9_12 = this.this$0;
                com.yunke.helper.rgx.DownApkManagerService v0_7 = new StringBuilder();
                v0_7.append("下载失败，响应码: ");
                v0_7.append(p10.code());
                com.yunke.helper.rgx.DownApkManagerService.d(v9_12, v0_7.toString(), this.val$callbackId);
                return;
            } else {
                p10.code();
                try {
                    Thread.sleep(((long) ((this.val$retryCount + 1) * 1000)));
                } catch (InterruptedException) {
                }
                com.yunke.helper.rgx.DownApkManagerService.a(this.this$0, this.val$url, this.val$targetFile, this.val$expectedMd5, this.val$patchInfo, this.val$callbackId, (this.val$retryCount + 1));
                return;
            }
        } else {
            int v9_7 = ((okhttp3.ResponseBody) p10.body());
            if (v9_7 == 0) {
                if (this.val$retryCount >= 3) {
                    com.yunke.helper.rgx.DownApkManagerService.d(this.this$0, "下载响应体为空", this.val$callbackId);
                    return;
                } else {
                    com.yunke.helper.rgx.DownApkManagerService.a(this.this$0, this.val$url, this.val$targetFile, this.val$expectedMd5, this.val$patchInfo, this.val$callbackId, (this.val$retryCount + 1));
                    return;
                }
            } else {
                com.yunke.helper.rgx.DownApkManagerService.i().execute(new com.yunke.helper.rgx.DownApkManagerService$3$1(this, v9_7));
                return;
            }
        }
    }
}
