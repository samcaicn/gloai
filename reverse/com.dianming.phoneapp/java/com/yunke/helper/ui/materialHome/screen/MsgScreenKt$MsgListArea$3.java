package com.yunke.helper.ui.materialHome.screen;
final class MsgScreenKt$MsgListArea$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState a;
    final synthetic androidx.paging.compose.LazyPagingItems b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic boolean e;
    final synthetic int f;

    MsgScreenKt$MsgListArea$3(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState p1, androidx.paging.compose.LazyPagingItems p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function0 p4, boolean p5, int p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p8, int p9)
    {
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt.access$MsgListArea(this.a, this.b, this.c, this.d, this.e, p8, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.f | 1)));
        return;
    }
}
