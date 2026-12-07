package com.yunke.helper.ui;
 class CollectionMassSendFriendSettingActivity$5 extends com.yunke.net.a {
    final synthetic String a;
    final synthetic android.app.Activity b;
    final synthetic com.yunke.helper.ui.CollectionMassSendFriendSettingActivity c;

    CollectionMassSendFriendSettingActivity$5(com.yunke.helper.ui.CollectionMassSendFriendSettingActivity p1, String p2, android.app.Activity p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        String v5_2 = ((com.yunke.common.net.entity.StatsInfoEntity) p5.getData());
        if (v5_2 != null) {
            String v0_1;
            if (v5_2.getUserType() != 3) {
                v0_1 = this.a;
            } else {
                com.yunke.helper.ui.CollectionMassSendFriendSettingActivity.a0(this.c, v5_2.getRemainingTimes());
                v0_1 = String.valueOf(v5_2.getRemainingTimes());
            }
            com.yunke.helper.ui.CollectionMassSendFriendSettingActivity.L(this.c).a(this.b, v0_1, String.valueOf(v5_2.getCount()), "累计群发");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
