package com.yunke.helper.ui;
 class VideoWatermarkSettingActivity$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.VideoWatermarkSettingActivity a;

    VideoWatermarkSettingActivity$1(com.yunke.helper.ui.VideoWatermarkSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p2)
    {
        com.yunke.helper.ui.VideoWatermarkSettingActivity.L(this.a, Integer.valueOf(p2.getData()).intValue());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
