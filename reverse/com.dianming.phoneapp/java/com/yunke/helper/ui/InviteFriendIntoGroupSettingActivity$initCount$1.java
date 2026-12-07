package com.yunke.helper.ui;
public final class InviteFriendIntoGroupSettingActivity$initCount$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity a;
    final synthetic android.app.Activity b;

    InviteFriendIntoGroupSettingActivity$initCount$1(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p1, android.app.Activity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        if (p5 != null) {
            String v5_3 = ((com.yunke.common.net.entity.StatsInfoEntity) p5.getData());
            if (v5_3 != null) {
                String v0_2;
                if (v5_3.getUserType() != 3) {
                    v0_2 = "无限制";
                } else {
                    com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.R(this.a, v5_3.getRemainingTimes());
                    v0_2 = String.valueOf(v5_3.getRemainingTimes());
                }
                com.yunke.helper.ui.navigation.AppBarUi v1_2 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
                if (v1_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_2 = 0;
                }
                v1_2.appbarUi.a(this.b, v0_2, String.valueOf(v5_3.getCount()), "累计拉人");
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
