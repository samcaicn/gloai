package com.yunke.helper.ui.newMain.screen;
final class HomeScreenKt$HomeScreen$recommendPinned$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.compose.foundation.lazy.LazyListState a;

    HomeScreenKt$HomeScreen$recommendPinned$2$1(androidx.compose.foundation.lazy.LazyListState p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        int v1 = 1;
        if (this.a.getFirstVisibleItemIndex() < 1) {
            v1 = 0;
        }
        return Boolean.valueOf(v1);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
