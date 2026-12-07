package com.yunke.helper.ui.newMain.aiHosting.screen;
final synthetic class HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onMoveTask$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function2 {

    HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onMoveTask$1$1(Object p2)
    {
        super(2, p2);
        return;
    }

    public final void a(int p2, int p3)
    {
        ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel) this.receiver).r(p2, p3);
        return;
    }

    public final String getName()
    {
        return "moveTask";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel);
    }

    public final String getSignature()
    {
        return "moveTask(II)V";
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((Number) p1).intValue(), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
