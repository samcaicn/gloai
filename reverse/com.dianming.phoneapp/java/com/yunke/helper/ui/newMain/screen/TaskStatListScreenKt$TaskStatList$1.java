package com.yunke.helper.ui.newMain.screen;
final class TaskStatListScreenKt$TaskStatList$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.paging.compose.LazyPagingItems a;
    final synthetic com.yunke.helper.ui.newMain.model.TaskStatSection b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic int d;

    TaskStatListScreenKt$TaskStatList$1(androidx.paging.compose.LazyPagingItems p1, com.yunke.helper.ui.newMain.model.TaskStatSection p2, kotlin.jvm.functions.Function1 p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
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
            androidx.paging.compose.LazyPagingItemsKt.items(p8, this.a, com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatList$1$1.a, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1367317330, 1, new com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatList$1$2(this.b, this.c, this.d)));
            com.yunke.helper.compose.components.PagingComponentsKt.pagingAppendFooter(p8, this.a.getLoadState().getAppend(), this.a.getItemCount(), new com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatList$1$3(this.a));
            return;
        } else {
            androidx.compose.foundation.lazy.LazyListScope.item$default(p8, "empty", 0, com.yunke.helper.ui.newMain.screen.ComposableSingletons$TaskStatListScreenKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), 2, 0);
            return;
        }
    }
}
