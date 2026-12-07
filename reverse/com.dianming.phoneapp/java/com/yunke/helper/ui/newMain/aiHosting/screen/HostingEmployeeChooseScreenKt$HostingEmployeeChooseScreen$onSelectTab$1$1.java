package com.yunke.helper.ui.newMain.aiHosting.screen;
final synthetic class HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$onSelectTab$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$onSelectTab$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel) this.receiver).G(p2);
        return;
    }

    public final String getName()
    {
        return "selectTab";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel);
    }

    public final String getSignature()
    {
        return "selectTab(Lcom/yunke/helper/ui/newMain/aiHosting/model/HostingEmployeeTab;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab) p1));
        return kotlin.Unit.INSTANCE;
    }
}
