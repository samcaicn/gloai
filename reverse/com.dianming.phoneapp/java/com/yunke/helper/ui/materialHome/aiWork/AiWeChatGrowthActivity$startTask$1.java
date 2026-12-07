package com.yunke.helper.ui.materialHome.aiWork;
final class AiWeChatGrowthActivity$startTask$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic String a;

    AiWeChatGrowthActivity$startTask$1(String p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        String v1 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "postJson");
        return Boolean.valueOf(com.yunke.helper.script.WechatSupportScriptSend.a.O(v1));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
