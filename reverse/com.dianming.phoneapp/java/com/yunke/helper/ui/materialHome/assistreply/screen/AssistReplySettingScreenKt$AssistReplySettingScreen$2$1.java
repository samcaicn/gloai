package com.yunke.helper.ui.materialHome.assistreply.screen;
final class AssistReplySettingScreenKt$AssistReplySettingScreen$2$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlin.jvm.functions.Function1 a;

    AssistReplySettingScreenKt$AssistReplySettingScreen$2$1(kotlin.jvm.functions.Function1 p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingEvent p1, kotlin.coroutines.Continuation p2)
    {
        if ((p1 instanceof com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingEvent$ShowToast)) {
            this.a.invoke(((com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingEvent$ShowToast) p1).d());
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingEvent) p1), p2);
    }
}
