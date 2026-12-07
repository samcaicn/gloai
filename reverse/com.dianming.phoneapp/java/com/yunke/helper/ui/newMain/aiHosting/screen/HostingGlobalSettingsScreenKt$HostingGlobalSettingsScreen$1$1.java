package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$1$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic kotlin.jvm.functions.Function0 b;

    HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$1$1(kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function0 p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final Object a(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent p1, kotlin.coroutines.Continuation p2)
    {
        if (!(p1 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$ShowToast)) {
            if ((p1 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$Finish)) {
                this.b.invoke();
            }
        } else {
            this.a.invoke(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent$ShowToast) p1).d());
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsEvent) p1), p2);
    }
}
