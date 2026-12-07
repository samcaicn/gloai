package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingModelChooseScreenKt$HostingModelChooseScreen$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic kotlin.jvm.functions.Function3 c;
    final synthetic int d;

    HostingModelChooseScreenKt$HostingModelChooseScreen$2(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function3 p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt.HostingModelChooseScreen(this.a, this.b, this.c, p4, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.d | 1)));
        return;
    }
}
