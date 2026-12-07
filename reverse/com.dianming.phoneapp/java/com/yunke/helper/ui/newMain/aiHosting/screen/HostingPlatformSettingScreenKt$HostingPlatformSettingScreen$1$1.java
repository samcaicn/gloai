package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$1$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic kotlin.jvm.functions.Function3 b;

    HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$1$1(kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function3 p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final Object a(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent p3, kotlin.coroutines.Continuation p4)
    {
        if (!(p3 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$ShowToast)) {
            if ((p3 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult)) {
                this.b.invoke(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult) p3).h(), ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult) p3).f(), ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult) p3).g());
            }
        } else {
            this.a.invoke(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$ShowToast) p3).d());
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent) p1), p2);
    }
}
