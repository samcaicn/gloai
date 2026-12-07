package com.yunke.helper.ui.materialHome.aiWork;
final class AiWechatGrowUpSettingNewActivity$initView$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiWechatGrowUpSettingNewActivity a;

    AiWechatGrowUpSettingNewActivity$initView$2(com.yunke.helper.ui.materialHome.aiWork.AiWechatGrowUpSettingNewActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "it");
        if (p2.booleanValue()) {
            this.a.finish();
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
