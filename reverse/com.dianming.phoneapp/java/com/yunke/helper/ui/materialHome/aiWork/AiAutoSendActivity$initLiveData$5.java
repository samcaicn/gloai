package com.yunke.helper.ui.materialHome.aiWork;
final class AiAutoSendActivity$initLiveData$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity a;

    AiAutoSendActivity$initLiveData$5(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.AutoReplyCountEntity p6)
    {
        if (p6 != null) {
            com.yunke.view.YunkeNumberTextView v0_0 = this.a;
            com.yunke.view.YunkeNumberTextView v1_0 = com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity.L(v0_0);
            com.yunke.helper.ui.databinding.ActivityAiAutoSendBinding v2 = 0;
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_0 = 0;
            }
            v1_0.tvInteraction.setText(String.valueOf(p6.getTotal()));
            com.yunke.view.YunkeNumberTextView v0_1 = com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity.L(v0_0);
            if (v0_1 != null) {
                v2 = v0_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.tvNowInteraction.setText(String.valueOf(p6.getToday()));
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.AutoReplyCountEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
