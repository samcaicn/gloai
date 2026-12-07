package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryList$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.paging.compose.LazyPagingItems a;
    final synthetic com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic int d;
    final synthetic int e;
    final synthetic kotlin.jvm.functions.Function1 f;
    final synthetic kotlin.jvm.functions.Function2 g;
    final synthetic kotlin.jvm.functions.Function1 h;
    final synthetic kotlin.jvm.functions.Function1 i;
    final synthetic kotlin.jvm.functions.Function1 j;
    final synthetic String k;
    final synthetic boolean l;
    final synthetic kotlin.jvm.functions.Function1 m;

    MaterialLibraryScreenKt$MaterialLibraryList$1(androidx.paging.compose.LazyPagingItems p1, com.yunke.helper.ui.newMain.material.screen.MaterialEmptySpec p2, kotlin.jvm.functions.Function0 p3, int p4, int p5, kotlin.jvm.functions.Function1 p6, kotlin.jvm.functions.Function2 p7, kotlin.jvm.functions.Function1 p8, kotlin.jvm.functions.Function1 p9, kotlin.jvm.functions.Function1 p10, String p11, boolean p12, kotlin.jvm.functions.Function1 p13)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        this.i = p9;
        this.j = p10;
        this.k = p11;
        this.l = p12;
        this.m = p13;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyListScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyListScope p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "$this$LazyColumn");
        if (this.a.getItemCount() != 0) {
            androidx.paging.compose.LazyPagingItemsKt.items(p14, this.a, com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryList$1$2.a, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1148378323, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryList$1$3(this.f, this.d, this.g, this.h, this.i, this.j, this.k, this.l, this.m)));
            com.yunke.helper.compose.components.PagingComponentsKt.pagingAppendFooter(p14, this.a.getLoadState().getAppend(), this.a.getItemCount(), new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryList$1$4(this.a));
            return;
        } else {
            p14.item("empty", "empty", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1624708384, 1, new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryList$1$1(this.b, this.c, this.d, this.e)));
            return;
        }
    }
}
