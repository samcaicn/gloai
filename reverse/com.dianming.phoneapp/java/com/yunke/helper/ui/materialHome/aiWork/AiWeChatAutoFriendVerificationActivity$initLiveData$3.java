package com.yunke.helper.ui.materialHome.aiWork;
final class AiWeChatAutoFriendVerificationActivity$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity a;

    AiWeChatAutoFriendVerificationActivity$initLiveData$3(com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.TjNumber p5)
    {
        if (p5 != null) {
            com.yunke.view.YunkeNumberTextView v0_4 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.L(this.a);
            com.yunke.helper.ui.databinding.ActivityAiWeChatAutoFriendVerificationBinding v1 = 0;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v0_4.tvInteraction.setText(p5.getCumulative());
            com.yunke.view.YunkeNumberTextView v0_2 = com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity.L(this.a);
            if (v0_2 != null) {
                v1 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.tvNowInteraction.setText(p5.getToday());
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TjNumber) p1));
        return kotlin.Unit.INSTANCE;
    }
}
