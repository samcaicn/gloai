package com.yunke.helper.ui;
 class CollectionMassSendGroupSettingActivity$3 extends com.yunke.net.a {
    final synthetic String a;
    final synthetic android.app.Activity b;
    final synthetic com.yunke.helper.ui.CollectionMassSendGroupSettingActivity c;

    CollectionMassSendGroupSettingActivity$3(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p1, String p2, android.app.Activity p3)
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
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.O(this.c, v5_2.getRemainingTimes());
                v0_1 = String.valueOf(v5_2.getRemainingTimes());
            }
            com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.c).appbarUi.a(this.b, v0_1, String.valueOf(v5_2.getCount()), "累计群发");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
