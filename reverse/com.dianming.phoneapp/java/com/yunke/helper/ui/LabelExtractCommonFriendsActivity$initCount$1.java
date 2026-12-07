package com.yunke.helper.ui;
public final class LabelExtractCommonFriendsActivity$initCount$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.LabelExtractCommonFriendsActivity a;
    final synthetic android.app.Activity b;

    LabelExtractCommonFriendsActivity$initCount$1(com.yunke.helper.ui.LabelExtractCommonFriendsActivity p1, android.app.Activity p2)
    {
        this.a = p1;
        this.b = p2;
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
                v1_0 = "无限制";
            } else {
                v1_0 = String.valueOf(v5_1.getRemainingTimes());
            }
            android.app.Activity v2_1 = com.yunke.helper.ui.LabelExtractCommonFriendsActivity.J(this.a);
            if (v2_1 != null) {
                v0_0 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.appbarUi.a(this.b, v1_0, String.valueOf(v5_1.getCount()), "累计提取");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
