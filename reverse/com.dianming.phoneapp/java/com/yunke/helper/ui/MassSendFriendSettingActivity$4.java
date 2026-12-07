package com.yunke.helper.ui;
 class MassSendFriendSettingActivity$4 extends com.yunke.net.a {
    final synthetic android.app.Activity a;
    final synthetic com.yunke.helper.ui.MassSendFriendSettingActivity b;

    MassSendFriendSettingActivity$4(com.yunke.helper.ui.MassSendFriendSettingActivity p1, android.app.Activity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        String v5_4 = ((com.yunke.common.net.entity.StatsInfoEntity) p5.getData());
        if (v5_4 != null) {
            com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.b).appbarUi.a(this.a, "无限制", String.valueOf(v5_4.getCount()), "累计群发");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
