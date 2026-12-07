package com.yunke.helper.ui.materialHome;
final class HomeTaskDetailsActivity$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;

    HomeTaskDetailsActivity$initLiveData$3(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p5)
    {
        android.widget.TextView v0_3 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(this.a);
        com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding v1 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        android.widget.TextView v0_5 = v0_3.tvStatus;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "it");
        v0_5.setBackgroundResource(p5.intValue());
        android.widget.TextView v0_2 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(this.a);
        if (v0_2 != null) {
            v1 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvStatusType.setBackgroundResource(p5.intValue());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
