package com.yunke.helper.ui.materialHome.aiWork;
final class AiWeChatGrowUpNewActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity a;

    AiWeChatGrowUpNewActivity$initLiveData$2(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokGrowUpSettingEntity p3)
    {
        if (p3 != null) {
            com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity.Q(this.a, 1);
            com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity.P(this.a, p3);
            com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity.L(this.a).setPlatform(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity.N(this.a));
            return;
        } else {
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TiktokGrowUpSettingEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
