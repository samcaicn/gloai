package com.yunke.helper.ui.materialHome;
final class HomeMsgActivity$setContentId$view$1$1$1$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic com.yunke.helper.ui.materialHome.HomeMsgActivity a;

    HomeMsgActivity$setContentId$view$1$1$1$1(com.yunke.helper.ui.materialHome.HomeMsgActivity p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgUiEvent p1, kotlin.coroutines.Continuation p2)
    {
        com.yunke.helper.ui.materialHome.HomeMsgActivity.M(this.a, p1);
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgUiEvent) p1), p2);
    }
}
