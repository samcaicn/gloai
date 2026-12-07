package com.yunke.helper.ui.newMain.screen;
final class HomeScreenKt$HomeScreen$onToggleExpand$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.runtime.MutableState a;

    HomeScreenKt$HomeScreen$onToggleExpand$1$1(androidx.compose.runtime.MutableState p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        androidx.compose.runtime.MutableState v0_1 = this.a;
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.newMain.screen.HomeScreenKt.access$HomeScreen$lambda$1(v0_1), p3)) {
            p3 = 0;
        }
        com.yunke.helper.ui.newMain.screen.HomeScreenKt.access$HomeScreen$lambda$2(v0_1, p3);
        return;
    }
}
