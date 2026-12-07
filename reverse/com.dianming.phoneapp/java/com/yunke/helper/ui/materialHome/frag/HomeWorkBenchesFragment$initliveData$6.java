package com.yunke.helper.ui.materialHome.frag;
final class HomeWorkBenchesFragment$initliveData$6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment a;

    HomeWorkBenchesFragment$initliveData$6(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p3)
    {
        android.widget.ImageView v0_1 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.n(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v3_2;
        android.widget.ImageView v0_3 = v0_1.ivSwitch;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        if (!p3.booleanValue()) {
            v3_2 = 0;
        } else {
            v3_2 = 8;
        }
        v0_3.setVisibility(v3_2);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
