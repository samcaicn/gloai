package com.yunke.helper.ui.materialHome.frag;
final class HomeIntelligentAssistantFragment$initliveData$7 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment a;

    HomeIntelligentAssistantFragment$initliveData$7(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p1)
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

    public final void invoke(String p5)
    {
        int v0_0 = com.yunke.util.LogUtils.a;
        int v1_6 = new StringBuilder();
        v1_6.append("---sss---");
        v1_6.append(p5);
        v0_0.c(v1_6.toString());
        if ((!android.text.TextUtils.isEmpty(p5)) && (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.u(this.a).N().getValue(), Boolean.FALSE))) {
            v0_0.c("--个人用户就不用显示了---");
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.u(this.a).N().getValue(), Boolean.TRUE)) {
            androidx.constraintlayout.widget.ConstraintLayout v2_2 = 0;
            if (!kotlin.jvm.internal.Intrinsics.areEqual("smartHosting", p5)) {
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
                    v2_2 = v5_9;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2_2.ivNotVip.setImageResource(2131232032);
            } else {
                android.widget.ImageView v5_12 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
                if (v5_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_12 = 0;
                }
                v5_12.clSzygOpenVipAll.setVisibility(8);
                android.widget.ImageView v5_15 = com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.p(this.a);
                if (v5_15 != null) {
                    v2_2 = v5_15;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2_2.clSzygTypeAll.setVisibility(0);
                return;
            }
        }
        return;
    }
}
