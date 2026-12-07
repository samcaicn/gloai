package com.yunke.helper.ui.materialHome.frag;
final class HomeMineFragment$bindLiveData$8 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$bindLiveData$8(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p7)
    {
        androidx.constraintlayout.widget.ConstraintLayout v2 = 0;
        if ((p7 == null) || (p7.intValue() != 1)) {
            if ((p7 != null) && (p7.intValue() == 3)) {
                androidx.constraintlayout.widget.ConstraintLayout v7_8 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
                if (v7_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v7_8 = 0;
                }
                v7_8.clNetWork.setVisibility(0);
                androidx.constraintlayout.widget.ConstraintLayout v7_11 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
                if (v7_11 != null) {
                    v2 = v7_11;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.clGroupVip.setVisibility(8);
            }
            return;
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v7_1 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
            if (v7_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_1 = 0;
            }
            v7_1.clNetWork.setVisibility(8);
            androidx.constraintlayout.widget.ConstraintLayout v7_4 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
            if (v7_4 != null) {
                v2 = v7_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.clGroupVip.setVisibility(0);
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
