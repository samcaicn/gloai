package com.yunke.helper.ui.materialHome.assistreply.screen;
final synthetic class AssistReplySettingScreenKt$AssistReplySettingScreen$onAlphaChange$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    AssistReplySettingScreenKt$AssistReplySettingScreen$onAlphaChange$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(int p2)
    {
        ((com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel) this.receiver).m(p2);
        return;
    }

    public final String getName()
    {
        return "onAlphaChange";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel);
    }

    public final String getSignature()
    {
        return "onAlphaChange(I)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Number) p1).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
