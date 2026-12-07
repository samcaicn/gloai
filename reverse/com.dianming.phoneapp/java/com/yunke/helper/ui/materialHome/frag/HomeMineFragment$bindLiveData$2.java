package com.yunke.helper.ui.materialHome.frag;
final class HomeMineFragment$bindLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$bindLiveData$2(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p3)
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v3_2;
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_1.clWallet;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        if (!p3.booleanValue()) {
            v3_2 = 8;
        } else {
            v3_2 = 0;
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
