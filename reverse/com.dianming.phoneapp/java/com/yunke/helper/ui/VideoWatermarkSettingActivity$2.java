package com.yunke.helper.ui;
 class VideoWatermarkSettingActivity$2 implements retrofit2.Callback {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.VideoWatermarkSettingActivity b;

    VideoWatermarkSettingActivity$2(com.yunke.helper.ui.VideoWatermarkSettingActivity p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onFailure(retrofit2.Call p1, Throwable p2)
    {
        com.yunke.common.utils.f.a();
        com.yunke.helper.util.f.a(p2.getMessage());
        return;
    }

    public void onResponse(retrofit2.Call p2, retrofit2.Response p3)
    {
        com.yunke.common.utils.f.a();
        String v2_5 = ((com.yunke.common.net.entity.VIdeoDecodeEntity) p3.body());
        if (v2_5 != null) {
            if (v2_5.getRetCode() != 200) {
                if (!android.text.TextUtils.isEmpty(v2_5.getRetDesc())) {
                    com.yunke.helper.util.f.a(v2_5.getRetDesc());
                }
            } else {
                com.yunke.helper.ui.VideoWatermarkSettingActivity.J(this.b).setVisibility(0);
                com.yunke.helper.ui.VideoWatermarkSettingActivity.M(this.b, v2_5.getData().getVideo());
                String v2_4 = this.b;
                v2_4.P(com.yunke.helper.ui.VideoWatermarkSettingActivity.K(v2_4));
                if (this.a == 1) {
                    com.yunke.helper.ui.VideoWatermarkSettingActivity.N();
                    com.yunke.helper.ui.VideoWatermarkSettingActivity.L(this.b, 0);
                    return;
                }
            }
        }
        return;
    }
}
