package com.yunke.helper.ui.newMain.screen;
final class HomeScreenKt$HomeScreen$8$1$2 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic androidx.compose.runtime.MutableState a;

    HomeScreenKt$HomeScreen$8$1$2(androidx.compose.runtime.MutableState p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(androidx.compose.foundation.lazy.LazyListLayoutInfo p2, kotlin.coroutines.Continuation p3)
    {
        int v2_1 = com.yunke.helper.ui.newMain.screen.HomeScreenKt.access$stickyScrollDeficitPx(p2);
        if ((v2_1 != 0) && (v2_1.intValue() != com.yunke.helper.ui.newMain.screen.HomeScreenKt.access$HomeScreen$lambda$22(this.a))) {
            com.yunke.helper.ui.newMain.screen.HomeScreenKt.access$HomeScreen$lambda$23(this.a, v2_1.intValue());
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((androidx.compose.foundation.lazy.LazyListLayoutInfo) p1), p2);
    }
}
