package com.yunke.helper.ui.newMain.screen;
final class CusListScreenKt$CusListScreen$onSelectAccount$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.viewModel.CusListViewModel a;
    final synthetic androidx.compose.runtime.MutableState b;

    CusListScreenKt$CusListScreen$onSelectAccount$1$1(com.yunke.helper.ui.newMain.viewModel.CusListViewModel p1, androidx.compose.runtime.MutableState p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wxId");
        this.a.l(p2);
        com.yunke.helper.ui.newMain.screen.CusListScreenKt.access$CusListScreen$lambda$3(this.b, 0);
        return;
    }
}
