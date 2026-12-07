package com.yunke.helper.ui.newMain.aiHosting;
final synthetic class HostingEmployeeChooseActivity$setContentId$view$1$1$onEnable$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    HostingEmployeeChooseActivity$setContentId$view$1$1$onEnable$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel) this.receiver).q(p2);
        return;
    }

    public final String getName()
    {
        return "enable";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel);
    }

    public final String getSignature()
    {
        return "enable(Lcom/yunke/helper/ui/newMain/aiHosting/model/HostingEmployeeUiModel;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
