package com.yunke.helper.ui.newMain.aiHosting.screen;
final synthetic class HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$7$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$7$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(boolean p2)
    {
        ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel) this.receiver).l(p2);
        return;
    }

    public final String getName()
    {
        return "chooseKnowledgeSource";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel);
    }

    public final String getSignature()
    {
        return "chooseKnowledgeSource(Z)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
