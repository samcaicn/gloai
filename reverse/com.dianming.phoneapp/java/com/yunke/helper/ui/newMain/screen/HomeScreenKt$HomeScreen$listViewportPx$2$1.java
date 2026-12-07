package com.yunke.helper.ui.newMain.screen;
final class HomeScreenKt$HomeScreen$listViewportPx$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.compose.foundation.lazy.LazyListState a;

    HomeScreenKt$HomeScreen$listViewportPx$2$1(androidx.compose.foundation.lazy.LazyListState p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Integer invoke()
    {
        return Integer.valueOf((this.a.getLayoutInfo().getViewportEndOffset() - this.a.getLayoutInfo().getViewportStartOffset()));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
