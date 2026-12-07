package com.yunke.helper.ui.materialHome.aiWork;
final class AiAutoSendActivity$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity a;

    AiAutoSendActivity$initLiveData$3(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p4)
    {
        boolean v0_1 = com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity.L(this.a);
        if (!v0_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity v1_1;
        boolean v0_5 = v0_1.clPermission;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p4, "it");
        if (!p4.booleanValue()) {
            v1_1 = 8;
        } else {
            v1_1 = 0;
        }
        v0_5.setVisibility(v1_1);
        if (p4.booleanValue()) {
            this.a.T(0);
            return;
        } else {
            com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity v4_3 = this.a;
            v4_3.T(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity.N(v4_3).n(this.a));
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
