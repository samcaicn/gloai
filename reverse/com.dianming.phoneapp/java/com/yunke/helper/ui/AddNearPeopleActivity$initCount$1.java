package com.yunke.helper.ui;
public final class AddNearPeopleActivity$initCount$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.AddNearPeopleActivity a;
    final synthetic android.app.Activity b;
    final synthetic String c;

    AddNearPeopleActivity$initCount$1(com.yunke.helper.ui.AddNearPeopleActivity p1, android.app.Activity p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        String v5_2;
        com.yunke.helper.ui.navigation.AppBarUi v0_0 = 0;
        if (p5 == null) {
            v5_2 = 0;
        } else {
            v5_2 = ((com.yunke.common.net.entity.StatsInfoEntity) p5.getData());
        }
        if (v5_2 != null) {
            android.app.Activity v1_3 = com.yunke.helper.ui.AddNearPeopleActivity.N(this.a);
            if (v1_3 != null) {
                v0_0 = v1_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.appbarUi.a(this.b, this.c, String.valueOf(v5_2.getCount()), "累计添加");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
