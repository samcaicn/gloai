package com.yunke.helper.rgx;
 class DownApkManagerV2$1 implements com.yunke.helper.rgx.DownApkManagerService$DownloadPatchCallback {
    final synthetic com.yunke.helper.rgx.DownApkManagerV2 this$0;
    final synthetic com.yunke.common.module.AppApkConfigModel val$patchInfo;

    DownApkManagerV2$1(com.yunke.helper.rgx.DownApkManagerV2 p1, com.yunke.common.module.AppApkConfigModel p2)
    {
        this.this$0 = p1;
        this.val$patchInfo = p2;
        return;
    }

    public void onError(String p5)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("补丁下载或加载失败: ");
        v0_1.append(p5);
        com.yunke.util.j.c("DownApkManagerV2", v0_1.toString());
        String v1_0 = com.yunke.common.utils.b0.h("KEY_RGX_CODE", "");
        if (android.text.TextUtils.isEmpty(v1_0)) {
            if (this.val$patchInfo.s() == 2) {
                String v1_6 = new StringBuilder();
                v1_6.append(this.val$patchInfo.o());
                v1_6.append(this.val$patchInfo.l());
                v1_6.append(this.val$patchInfo.m());
                com.yunke.common.utils.b0.s("KEY_RGX_CODE", v1_6.toString());
                com.yunke.common.utils.b0.s("key_loaded_patches", "");
                com.yunke.helper.rgx.TinkerManager.getInstance().cleanPatchAndForceRestartApp();
            }
        } else {
            String v2_2 = new StringBuilder();
            v2_2.append(this.val$patchInfo.o());
            v2_2.append(this.val$patchInfo.l());
            v2_2.append(this.val$patchInfo.m());
            if (!v1_0.equals(v2_2.toString())) {
            }
        }
        return;
    }

    public void onSuccess(com.yunke.common.module.AppApkConfigModel p3)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("补丁下载并加载成功: ");
        v0_1.append(p3.o());
        com.yunke.util.j.a("DownApkManagerV2", v0_1.toString());
        return;
    }
}
