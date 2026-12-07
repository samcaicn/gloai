package com.yunke.helper.ui.materialHome.screen;
final class MsgScreenKt$MsgScreen$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel a;
    final synthetic boolean b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic androidx.compose.ui.Modifier e;
    final synthetic int f;
    final synthetic int g;

    MsgScreenKt$MsgScreen$1(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel p1, boolean p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4, androidx.compose.ui.Modifier p5, int p6, int p7)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p9, int p10)
    {
        com.yunke.helper.ui.materialHome.screen.MsgScreenKt.MsgScreen(this.a, this.b, this.c, this.d, this.e, p9, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.f | 1)), this.g);
        return;
    }
}
