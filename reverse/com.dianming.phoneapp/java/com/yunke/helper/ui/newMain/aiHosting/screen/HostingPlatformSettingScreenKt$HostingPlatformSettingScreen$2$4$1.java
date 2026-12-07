package com.yunke.helper.ui.newMain.aiHosting.screen;
final synthetic class HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$2$4$1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {

    HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$2$4$1(Object p2)
    {
        super(1, p2);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel) this.receiver).q(p2);
        return;
    }

    public final String getName()
    {
        return "toggleGroupMode";
    }

    public final kotlin.reflect.KDeclarationContainer getOwner()
    {
        return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel);
    }

    public final String getSignature()
    {
        return "toggleGroupMode(Lcom/yunke/helper/ui/newMain/aiHosting/viewModel/GroupModeKind;)V";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind) p1));
        return kotlin.Unit.INSTANCE;
    }
}
