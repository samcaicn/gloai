package com.yunke.helper.ui.materialHome.frag;
final class HomeWorkBenchesFragment$initliveData$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment a;

    HomeWorkBenchesFragment$initliveData$4(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p3)
    {
        androidx.constraintlayout.widget.ConstraintLayout v3_1 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.n(this.a);
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        if ((!android.text.TextUtils.isEmpty(((CharSequence) com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.s(this.a).O().getValue()))) && (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.s(this.a).O().getValue(), "0"))) {
            int v0_10 = 0;
        } else {
            v0_10 = 8;
        }
        v3_1.clWork.setVisibility(v0_10);
        return;
    }
}
