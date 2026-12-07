package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onConfirmWorkTime$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel a;
    final synthetic kotlin.jvm.functions.Function1 b;

    HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onConfirmWorkTime$1$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((String) p1), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "start");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "end");
        if (!this.a.j(p2, p3)) {
            this.b.invoke("时间选择错误");
        }
        return;
    }
}
