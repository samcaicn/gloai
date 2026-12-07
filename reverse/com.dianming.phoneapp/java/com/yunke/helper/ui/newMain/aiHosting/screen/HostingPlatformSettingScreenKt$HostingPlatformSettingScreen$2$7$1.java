package com.yunke.helper.ui.newMain.aiHosting.screen;
final synthetic class HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$2$7$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$2$7$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(int p2)
    {
        ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel) this.receiver).c(p2);
        return;
    }

    public final String getName()
    {
        return "adjustContextCount";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel);
    }

    public final String getSignature()
    {
        return "adjustContextCount(I)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Number) p1).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
