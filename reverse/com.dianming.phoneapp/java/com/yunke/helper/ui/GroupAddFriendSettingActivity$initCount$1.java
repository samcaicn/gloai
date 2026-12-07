package com.yunke.helper.ui;
public final class GroupAddFriendSettingActivity$initCount$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.GroupAddFriendSettingActivity a;
    final synthetic String b;
    final synthetic android.app.Activity c;

    GroupAddFriendSettingActivity$initCount$1(com.yunke.helper.ui.GroupAddFriendSettingActivity p1, String p2, android.app.Activity p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        String v5_1;
        com.yunke.helper.ui.navigation.AppBarUi v0_0 = 0;
        if (p5 == null) {
            v5_1 = 0;
        } else {
            v5_1 = ((com.yunke.common.net.entity.StatsInfoEntity) p5.getData());
        }
        if (v5_1 != null) {
            String v1_0;
            if (v5_1.getUserType() != 3) {
                v1_0 = this.b;
            } else {
                com.yunke.helper.ui.GroupAddFriendSettingActivity.U(this.a, v5_1.getRemainingTimes());
                v1_0 = String.valueOf(v5_1.getRemainingTimes());
            }
            android.app.Activity v2_2 = com.yunke.helper.ui.GroupAddFriendSettingActivity.P(this.a);
            if (v2_2 != null) {
                v0_0 = v2_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.appbarUi.a(this.c, v1_0, String.valueOf(v5_1.getCount()), "累计添加");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
