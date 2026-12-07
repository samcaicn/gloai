package com.yunke.helper.ui.materialHome.frag;
final class HomeIntelligentAssistantFragment$initliveData$6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment a;

    HomeIntelligentAssistantFragment$initliveData$6(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p5)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.u(this.a).N().getValue(), Boolean.FALSE)) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "it");
            androidx.constraintlayout.widget.ConstraintLayout v2 = 0;
            if (!p5.booleanValue()) {
                android.widget.ImageView v5_3 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
                if (v5_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_3 = 0;
                }
                v5_3.clSzygOpenVipAll.setVisibility(0);
                android.widget.ImageView v5_6 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
                if (v5_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_6 = 0;
                }
                v5_6.clSzygTypeAll.setVisibility(8);
                android.widget.ImageView v5_9 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
                if (v5_9 != null) {
                    v2 = v5_9;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.ivNotVip.setImageResource(2131232034);
            } else {
                android.widget.ImageView v5_12 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
                if (v5_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_12 = 0;
                }
                v5_12.clSzygOpenVipAll.setVisibility(8);
                android.widget.ImageView v5_15 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
                if (v5_15 != null) {
                    v2 = v5_15;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.clSzygTypeAll.setVisibility(0);
                return;
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
