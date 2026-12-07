package com.yunke.helper.ui;
 class AutomaticPraiseSettingActivity$3 extends com.yunke.net.a {
    final synthetic android.app.Activity a;
    final synthetic com.yunke.helper.ui.AutomaticPraiseSettingActivity b;

    AutomaticPraiseSettingActivity$3(com.yunke.helper.ui.AutomaticPraiseSettingActivity p1, android.app.Activity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        String v5_2 = ((com.yunke.common.net.entity.StatsInfoEntity) p5.getData());
        if (v5_2 != null) {
            String v0_2;
            if (v5_2.getUserType() != 3) {
                if (!com.yunke.helper.o0.e()) {
                    v0_2 = String.valueOf(com.yunke.util.FunctionalFrequencyUtil.a.w(this.b, com.yunke.common.utils.b0.d()));
                } else {
                    v0_2 = "无限制";
                }
            } else {
                com.yunke.helper.ui.AutomaticPraiseSettingActivity.N(this.b, v5_2.getRemainingTimes());
                v0_2 = String.valueOf(v5_2.getRemainingTimes());
            }
            com.yunke.helper.ui.AutomaticPraiseSettingActivity.K(this.b).a(this.a, v0_2, String.valueOf(v5_2.getCount()), "累计点赞");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
