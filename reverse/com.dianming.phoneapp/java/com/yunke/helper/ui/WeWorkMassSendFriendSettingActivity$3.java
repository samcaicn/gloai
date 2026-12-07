package com.yunke.helper.ui;
 class WeWorkMassSendFriendSettingActivity$3 extends com.yunke.net.a {
    final synthetic android.app.Activity a;
    final synthetic com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity b;

    WeWorkMassSendFriendSettingActivity$3(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p1, android.app.Activity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        String v5_2 = ((com.yunke.common.net.entity.StatsInfoEntity) p5.getData());
        if (v5_2 != null) {
            String v0_1;
            if (v5_2.getUserType() != 3) {
                v0_1 = "无限制";
            } else {
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.a0(this.b, v5_2.getRemainingTimes());
                v0_1 = String.valueOf(v5_2.getRemainingTimes());
            }
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.N(this.b).a(this.a, v0_1, String.valueOf(v5_2.getCount()), "累计群发");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
