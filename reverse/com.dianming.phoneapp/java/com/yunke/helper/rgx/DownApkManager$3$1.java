package com.yunke.helper.rgx;
 class DownApkManager$3$1 implements java.lang.Runnable {
    final synthetic com.yunke.helper.rgx.DownApkManager$3 this$1;
    final synthetic okhttp3.ResponseBody val$body;

    DownApkManager$3$1(com.yunke.helper.rgx.DownApkManager$3 p1, okhttp3.ResponseBody p2)
    {
        this.this$1 = p1;
        this.val$body = p2;
        return;
    }

    public void run()
    {
        java.io.File v0_0 = this.this$1;
        if (com.yunke.helper.rgx.DownApkManager.d(v0_0.this$0, this.val$body, v0_0.val$targetFile)) {
            java.io.File v0_11 = this.this$1;
            if (!this.this$1.val$expectedMd5.equalsIgnoreCase(com.yunke.helper.rgx.DownApkManager.a(v0_11.this$0, v0_11.val$targetFile))) {
                com.blankj.utilcode.util.h0.o(this.this$1.val$targetFile);
            } else {
                java.io.File v0_6 = this.this$1;
                com.yunke.helper.rgx.DownApkManager.b(v0_6.this$0, v0_6.val$targetFile.getAbsolutePath(), this.this$1.val$patchInfo);
                return;
            }
        }
        return;
    }
}
