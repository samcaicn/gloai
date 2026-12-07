package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryContent$6$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.paging.compose.LazyPagingItems a;

    MaterialLibraryScreenKt$MaterialLibraryContent$6$1(androidx.paging.compose.LazyPagingItems p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final kotlin.Pair a()
    {
        return kotlin.TuplesKt.to(this.a.getLoadState().getRefresh(), Integer.valueOf(this.a.getItemCount()));
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
