package com.yunke.helper.ui.newMain.aiHosting.screen;
final synthetic class HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onSelectIdle$1$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onSelectIdle$1$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel) this.receiver).z(p2);
        return;
    }

    public final String getName()
    {
        return "selectIdle";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel);
    }

    public final String getSignature()
    {
        return "selectIdle(Lcom/yunke/helper/ui/newMain/aiHosting/model/HostingIdleDuration;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration) p1));
        return kotlin.Unit.INSTANCE;
    }
}
