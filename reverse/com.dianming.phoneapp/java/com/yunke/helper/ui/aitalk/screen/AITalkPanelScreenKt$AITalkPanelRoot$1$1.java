package com.yunke.helper.ui.aitalk.screen;
final class AITalkPanelScreenKt$AITalkPanelRoot$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState a;

    AITalkPanelScreenKt$AITalkPanelRoot$1$1(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.GraphicsLayerScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.GraphicsLayerScope p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$this$graphicsLayer");
        p2.setAlpha(this.a.f());
        return;
    }
}
