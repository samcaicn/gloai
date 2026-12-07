package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingTaskChooseScreenKt$HostingTaskChooseScreen$1$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlin.jvm.functions.Function1 a;

    HostingTaskChooseScreenKt$HostingTaskChooseScreen$1$1(kotlin.jvm.functions.Function1 p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseEvent p1, kotlin.coroutines.Continuation p2)
    {
        if ((p1 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseEvent$ShowToast)) {
            this.a.invoke(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseEvent$ShowToast) p1).d());
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseEvent) p1), p2);
    }
}
