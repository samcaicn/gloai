package com.yunke.helper.ui.materialHome.frag;
final class HomeIntelligentAssistantFragment$initliveData$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment a;

    HomeIntelligentAssistantFragment$initliveData$5(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p5)
    {
        String v1_2 = new StringBuilder();
        v1_2.append("--是否绑定企业----");
        v1_2.append(p5);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "it");
        com.yunke.common.widget.CircleImageView v0_1 = 0;
        if (!p5.booleanValue()) {
            android.widget.ImageView v5_3 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
            if (v5_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_3 = 0;
            }
            v5_3.ivPlay.setVisibility(0);
            if (!android.text.TextUtils.isEmpty(((CharSequence) com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.u(this.a).Q().getValue()))) {
                android.widget.ImageView v5_15 = com.bumptech.glide.b.I(this.a.requireActivity()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131231988))).O(((String) com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.u(this.a).Q().getValue()));
                com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantNewBinding v2_14 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
                if (v2_14 != null) {
                    v0_1 = v2_14;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v5_15.p1(v0_1.ivHead);
            }
            return;
        } else {
            android.widget.ImageView v5_17 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
            if (v5_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_17 = 0;
            }
            v5_17.ivHead.setImageResource(2131231804);
            android.widget.ImageView v5_20 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
            if (v5_20 != null) {
                v0_1 = v5_20;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_1.ivPlay.setVisibility(8);
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
