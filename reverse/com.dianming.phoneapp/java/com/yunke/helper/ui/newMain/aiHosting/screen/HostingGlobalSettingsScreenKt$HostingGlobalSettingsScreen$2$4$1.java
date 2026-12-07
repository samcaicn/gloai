package com.yunke.helper.ui.newMain.aiHosting.screen;
final synthetic class HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$2$4$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function2 {

    HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$2$4$1(Object p2)
    {
        super(2, p2);
        return;
    }

    public final void a(String p2, com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "p1");
        ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel) this.receiver).G(p2, p3);
        return;
    }

    public final String getName()
    {
        return "toggleMultiOpenAccount";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel);
    }

    public final String getSignature()
    {
        return "toggleMultiOpenAccount(Ljava/lang/String;Lcom/yunke/helper/ui/newMain/aiHosting/model/MultiOpenAccountUiModel;)V";
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((String) p1), ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel) p2));
        return kotlin.Unit.INSTANCE;
    }
}
