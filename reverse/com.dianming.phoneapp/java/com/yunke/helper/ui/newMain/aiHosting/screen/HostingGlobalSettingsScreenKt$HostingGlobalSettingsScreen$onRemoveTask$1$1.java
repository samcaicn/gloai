package com.yunke.helper.ui.newMain.aiHosting.screen;
final synthetic class HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onRemoveTask$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onRemoveTask$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel) this.receiver).w(p2);
        return;
    }

    public final String getName()
    {
        return "removeTask";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel);
    }

    public final String getSignature()
    {
        return "removeTask(Ljava/lang/String;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((String) p1));
        return kotlin.Unit.INSTANCE;
    }
}
