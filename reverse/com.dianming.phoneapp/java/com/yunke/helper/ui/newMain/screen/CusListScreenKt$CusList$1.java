package com.yunke.helper.ui.newMain.screen;
final class CusListScreenKt$CusList$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.paging.compose.LazyPagingItems a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;

    CusListScreenKt$CusList$1(androidx.paging.compose.LazyPagingItems p1, kotlin.jvm.functions.Function1 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyListScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyListScope p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$this$LazyColumn");
        if (this.a.getItemCount() != 0) {
            androidx.paging.compose.LazyPagingItemsKt.items(p8, this.a, com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusList$1$1.a, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-848522512, 1, new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusList$1$2(this.b, this.c)));
            com.yunke.helper.compose.components.PagingComponentsKt.pagingAppendFooter(p8, this.a.getLoadState().getAppend(), this.a.getItemCount(), new com.yunke.helper.ui.newMain.screen.CusListScreenKt$CusList$1$3(this.a));
            return;
        } else {
            androidx.compose.foundation.lazy.LazyListScope.item$default(p8, "empty", 0, com.yunke.helper.ui.newMain.screen.ComposableSingletons$CusListScreenKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), 2, 0);
            return;
        }
    }
}
