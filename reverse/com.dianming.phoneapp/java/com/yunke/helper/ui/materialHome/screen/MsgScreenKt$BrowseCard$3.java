package com.yunke.helper.ui.materialHome.screen;
final class MsgScreenKt$BrowseCard$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;

    MsgScreenKt$BrowseCard$3(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel p1, kotlin.jvm.functions.Function0 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt.access$BrowseCard(this.a, this.b, p3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.c | 1)));
        return;
    }
}
