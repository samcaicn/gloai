package com.yunke.helper.ui.materialHome;
final class HomeTaskDetailsActivity$initLiveData$7 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;

    HomeTaskDetailsActivity$initLiveData$7(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokTaskConfigModel p3)
    {
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v0_0 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.U(v0_0, p3);
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v0_1 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v0_2 = v0_1.tvTkScope;
        String v1_1 = p3.getIndustry();
        if (v1_1 == null) {
            v1_1 = "";
        }
        int v3_1;
        v0_2.setText(v1_1);
        if ((p3.getTodayMatch() <= 0) || (p3.getFollowMax() <= 0)) {
            v3_1 = 0;
        } else {
            v3_1 = ((int) ((((float) p3.getTodayMatch()) / ((float) p3.getFollowMax())) * ((float) 100)));
        }
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.K(this.a, v3_1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TiktokTaskConfigModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
