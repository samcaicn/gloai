package com.yunke.helper.ui.materialHome.frag;
final class HomeMaterialFragment$initLiveData$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment a;

    HomeMaterialFragment$initLiveData$5(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1)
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
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.A(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "it");
        com.yunke.common.widget.CircleImageView v0_2 = 0;
        if (!p5.booleanValue()) {
            if (!android.text.TextUtils.isEmpty(((CharSequence) com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.v(this.a).Q().getValue()))) {
                com.yunke.common.widget.CircleImageView v5_12 = com.bumptech.glide.b.I(this.a.requireActivity()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131231988))).O(((String) com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.v(this.a).Q().getValue()));
                com.yunke.helper.ui.databinding.FragmentHomeMaterialBinding v2_13 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.r(this.a);
                if (v2_13 != null) {
                    v0_2 = v2_13;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v5_12.p1(v0_2.ivHead);
            }
            return;
        } else {
            com.yunke.common.widget.CircleImageView v5_14 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.r(this.a);
            if (v5_14 != null) {
                v0_2 = v5_14;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_2.ivHead.setImageResource(2131231804);
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
