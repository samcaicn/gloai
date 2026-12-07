package com.yunke.helper.rgx;
 class DownApkManager$3 implements retrofit2.Callback {
    final synthetic com.yunke.helper.rgx.DownApkManager this$0;
    final synthetic String val$expectedMd5;
    final synthetic com.yunke.common.module.AppApkConfigModel val$patchInfo;
    final synthetic java.io.File val$targetFile;

    DownApkManager$3(com.yunke.helper.rgx.DownApkManager p1, java.io.File p2, String p3, com.yunke.common.module.AppApkConfigModel p4)
    {
        this.this$0 = p1;
        this.val$targetFile = p2;
        this.val$expectedMd5 = p3;
        this.val$patchInfo = p4;
        return;
    }

    public void onFailure(retrofit2.Call p1, Throwable p2)
    {
        p2.getMessage();
        return;
    }

    public void onResponse(retrofit2.Call p2, retrofit2.Response p3)
    {
        if (!p3.isSuccessful()) {
            p3.code();
            return;
        } else {
            okhttp3.ResponseBody v2_2 = ((okhttp3.ResponseBody) p3.body());
            if (v2_2 != null) {
                new Thread(new com.yunke.helper.rgx.DownApkManager$3$1(this, v2_2)).start();
            }
            return;
        }
    }
}
