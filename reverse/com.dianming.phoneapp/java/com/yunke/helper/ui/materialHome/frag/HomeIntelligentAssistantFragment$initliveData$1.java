package com.yunke.helper.ui.materialHome.frag;
final class HomeIntelligentAssistantFragment$initliveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment a;

    HomeIntelligentAssistantFragment$initliveData$1(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p6)
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.s(this.a);
        androidx.constraintlayout.widget.ConstraintLayout v2 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setNewInstance(p6);
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.s(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_1 = 0;
        }
        v0_1.notifyDataSetChanged();
        int v3 = 8;
        if (p6.size() <= 4) {
            androidx.constraintlayout.widget.ConstraintLayout v0_5 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
            if (v0_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_5 = 0;
            }
            v0_5.clTree.setVisibility(8);
        }
        com.yunke.util.j.a("functionList====", String.valueOf(com.yunke.util.GsonUtils.a.d(p6)));
        androidx.constraintlayout.widget.ConstraintLayout v0_11 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
        if (v0_11 != null) {
            v2 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (!p6.isEmpty()) {
            v3 = 0;
        }
        v2.clTopRvBase.setVisibility(v3);
        return;
    }
}
