package com.yunke.material.frag;
final class IndividualMaterialFragment$bindLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.material.frag.IndividualMaterialFragment a;

    IndividualMaterialFragment$bindLiveData$3(com.yunke.material.frag.IndividualMaterialFragment p1)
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

    public final void invoke(java.util.List p5)
    {
        String v0_3 = com.yunke.material.frag.IndividualMaterialFragment.x(this.a);
        String v1 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        if ((p5 != null) && (!p5.isEmpty())) {
            com.yunke.material.frag.IndividualMaterialFragment$bindLiveData$3$1 v2_1 = 0;
        } else {
            v2_1 = 8;
        }
        v0_3.clLabel.setVisibility(v2_1);
        String v0_2 = com.yunke.material.frag.IndividualMaterialFragment.B(this.a);
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v0_2 = 0;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(p5, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.MaterialLabelEntity>");
        v0_2.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p5));
        com.zhy.view.flowlayout.TagFlowLayout v5_2 = this.a;
        String v0_4 = com.yunke.material.frag.IndividualMaterialFragment.B(v5_2);
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v0_4 = 0;
        }
        com.yunke.material.frag.IndividualMaterialFragment.E(v5_2, new com.yunke.material.frag.IndividualMaterialFragment$bindLiveData$3$1(this.a, v0_4.getData()));
        com.zhy.view.flowlayout.TagFlowLayout v5_4 = com.yunke.material.frag.IndividualMaterialFragment.z(this.a);
        if (v5_4 != null) {
            String v0_7 = com.yunke.material.frag.IndividualMaterialFragment.C(this.a);
            if (v0_7 != null) {
                v1 = v0_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelFlowAdapter");
            }
            v5_4.setAdapter(v1);
            return;
        } else {
            return;
        }
    }
}
