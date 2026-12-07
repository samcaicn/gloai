package com.yunke.helper.ui.aitalk.screen;
final class AITalkPanelScreenKt$AITalkPanelRoot$2$2$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic kotlin.jvm.functions.Function1 c;

    AITalkPanelScreenKt$AITalkPanelRoot$2$2$1$1(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function1 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        if (this.a.g() != com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode.c) {
            this.c.invoke(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent$ToggleCollapse.a);
            return;
        } else {
            this.b.invoke();
            return;
        }
    }
}
