package com.yunke.helper.ui.materialHome;
final class HomeAiHistoryActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.HomeAiHistoryActivity a;

    HomeAiHistoryActivity$initLiveData$1(com.yunke.helper.ui.materialHome.HomeAiHistoryActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Double p2)
    {
        android.widget.TextView v0_1 = com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.K(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvAiCount.setText(String.valueOf(p2));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Double) p1));
        return kotlin.Unit.INSTANCE;
    }
}
