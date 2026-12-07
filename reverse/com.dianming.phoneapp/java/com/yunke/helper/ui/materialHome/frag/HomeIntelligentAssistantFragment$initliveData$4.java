package com.yunke.helper.ui.materialHome.frag;
final class HomeIntelligentAssistantFragment$initliveData$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment a;

    HomeIntelligentAssistantFragment$initliveData$4(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p6)
    {
        boolean v4 = 0;
        if (!com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.u(this.a).Y()) {
            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment v6_2 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
            if (v6_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_2 = 0;
            }
            v6_2.clVip.setVisibility(4);
            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment v6_5 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
            if (v6_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_5 = 0;
            }
            v6_5.ivNotVip.setVisibility(0);
            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment v6_8 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
            if (v6_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_8 = 0;
            }
            v6_8.ivNotVipRobot.setVisibility(0);
            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment v6_11 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
            if (v6_11 != null) {
                v4 = v6_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4.clSzygTypeAll.setVisibility(8);
            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.o(this.a);
            this.a.O();
            return;
        } else {
            int v0_5 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
            if (v0_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_5 = 0;
            }
            v0_5.clVip.setVisibility(0);
            int v0_8 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
            if (v0_8 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_8 = 0;
            }
            v0_8.ivNotVip.setVisibility(8);
            int v0_11 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
            if (v0_11 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_11 = 0;
            }
            v0_11.ivNotVipRobot.setVisibility(8);
            int v0_14 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
            if (v0_14 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_14 = 0;
            }
            v0_14.clSzygTypeAll.setVisibility(0);
            com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.F(this.a, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p6, "it");
            if (!p6.booleanValue()) {
                com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.G(this.a);
                com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment v6_17 = this.a;
                v6_17.Q(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.v(v6_17));
                return;
            } else {
                com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.f0(this.a, 0, 1, 0);
                com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment v6_19 = this.a;
                v6_19.S(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.v(v6_19));
                return;
            }
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
