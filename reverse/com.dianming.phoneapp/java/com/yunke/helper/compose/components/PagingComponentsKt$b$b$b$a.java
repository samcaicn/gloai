package com.yunke.helper.compose.components;
final class PagingComponentsKt$b$b$b$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.paging.compose.LazyPagingItems a;

    PagingComponentsKt$b$b$b$a(androidx.paging.compose.LazyPagingItems p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final androidx.paging.LoadState a()
    {
        return this.a.getLoadState().getRefresh();
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
