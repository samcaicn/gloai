package com.yunke.helper.rgx;
public class DownApkManagerV2 {
    private static volatile com.yunke.helper.rgx.DownApkManagerV2 INSTANCE = None;
    private static final String TAG = "DownApkManagerV2";

    private DownApkManagerV2()
    {
        if (com.yunke.helper.rgx.DownApkManagerV2.INSTANCE != null) {
            throw new RuntimeException("请使用getInstance()获取单例");
        } else {
            return;
        }
    }

    public static com.yunke.helper.rgx.DownApkManagerV2 getInstance()
    {
        if (com.yunke.helper.rgx.DownApkManagerV2.INSTANCE == null) {
            if (com.yunke.helper.rgx.DownApkManagerV2.INSTANCE == null) {
                com.yunke.helper.rgx.DownApkManagerV2.INSTANCE = new com.yunke.helper.rgx.DownApkManagerV2();
            }
        }
        return com.yunke.helper.rgx.DownApkManagerV2.INSTANCE;
    }

    public void down(com.yunke.common.module.AppApkConfigModel p2)
    {
        this.down(p2, 0);
        return;
    }

    public void down(com.yunke.common.module.AppApkConfigModel p4, com.yunke.helper.rgx.DownApkManagerService$DownloadPatchCallback p5)
    {
        if (p4 != null) {
            String v1_2 = new StringBuilder();
            v1_2.append("开始下载补丁: ");
            v1_2.append(p4.o());
            com.yunke.util.j.a("DownApkManagerV2", v1_2.toString());
            if (p5 == null) {
                p5 = new com.yunke.helper.rgx.DownApkManagerV2$1(this, p4);
            }
            com.yunke.helper.rgx.DownApkManagerService.startDownloadPatch(com.yunke.helper.UiApp.mContext, p4, p5);
            return;
        } else {
            com.yunke.util.j.c("DownApkManagerV2", "补丁信息为空，无法下载");
            if (p5 != null) {
                p5.onError("补丁信息为空");
            }
            return;
        }
    }
}
