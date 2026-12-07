package com.yunke.helper.ui.aitalk.screen;
final class AITalkPanelScreenKt$AITalkPanelRoot$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState a;
    final synthetic androidx.paging.compose.LazyPagingItems b;
    final synthetic boolean c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic kotlin.jvm.functions.Function1 e;
    final synthetic kotlin.jvm.functions.Function1 f;
    final synthetic kotlin.jvm.functions.Function0 g;
    final synthetic int h;

    AITalkPanelScreenKt$AITalkPanelRoot$3(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState p1, androidx.paging.compose.LazyPagingItems p2, boolean p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function1 p6, kotlin.jvm.functions.Function0 p7, int p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p10, int p11)
    {
        com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkPanelRoot(this.a, this.b, this.c, this.d, this.e, this.f, this.g, p10, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.h | 1)));
        return;
    }
}
