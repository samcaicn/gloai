package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingAiReplyScreenKt$HostingAiReplyScreen$1$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic kotlin.jvm.functions.Function2 b;

    HostingAiReplyScreenKt$HostingAiReplyScreen$1$1(kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function2 p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final Object a(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent p2, kotlin.coroutines.Continuation p3)
    {
        if (!(p2 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$ShowToast)) {
            if ((p2 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$FinishAndReturn)) {
                this.b.invoke(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$FinishAndReturn) p2).e(), ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$FinishAndReturn) p2).f());
            }
        } else {
            this.a.invoke(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$ShowToast) p2).d());
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent) p1), p2);
    }
}
