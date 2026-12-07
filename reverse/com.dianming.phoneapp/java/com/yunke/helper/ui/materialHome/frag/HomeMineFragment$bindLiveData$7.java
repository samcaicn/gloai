package com.yunke.helper.ui.materialHome.frag;
final class HomeMineFragment$bindLiveData$7 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$bindLiveData$7(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        int v0_1 = 0;
        if (!p3.booleanValue()) {
            androidx.constraintlayout.widget.ConstraintLayout v3_7 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
            if (v3_7 != null) {
                v0_1 = v3_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_1.clWallet.setVisibility(0);
            return;
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v3_3 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
            if (v3_3 != null) {
                v0_1 = v3_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_1.clWallet.setVisibility(8);
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
