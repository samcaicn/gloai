package com.yunke.helper.ui.materialHome.screen;
final synthetic class MsgScreenKt$MsgScreen$onIntent$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    MsgScreenKt$MsgScreen$onIntent$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel) this.receiver).q(p2);
        return;
    }

    public final String getName()
    {
        return "onIntent";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel);
    }

    public final String getSignature()
    {
        return "onIntent(Lcom/yunke/helper/ui/materialHome/viewModel/HomeMsgViewModel$Intent;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent) p1));
        return kotlin.Unit.INSTANCE;
    }
}
