package com.yunke.helper.ui.materialHome;
final class HomeTaskDetailsActivity$initLiveData$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;

    HomeTaskDetailsActivity$initLiveData$4(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p6)
    {
        android.widget.TextView v0_3 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(this.a);
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v1_0 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        android.widget.TextView v0_5 = v0_3.tvStatus;
        int v3_1 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p6, "it");
        v0_5.setTextColor(androidx.core.content.ContextCompat.getColor(v3_1, p6.intValue()));
        android.widget.TextView v0_2 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.M(this.a);
        if (v0_2 != null) {
            v1_0 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvStatusType.setTextColor(androidx.core.content.ContextCompat.getColor(this.a, p6.intValue()));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
