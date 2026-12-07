package com.yunke.helper.ui.aitalk.screen;
final synthetic class AITalkPanelScreenKt$AITalkPanelScreen$2 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    AITalkPanelScreenKt$AITalkPanelScreen$2(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        ((com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel) this.receiver).e(p2);
        return;
    }

    public final String getName()
    {
        return "onIntent";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel);
    }

    public final String getSignature()
    {
        return "onIntent(Lcom/yunke/helper/ui/aitalk/viewModel/AITalkViewModel$Intent;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent) p1));
        return kotlin.Unit.INSTANCE;
    }
}
