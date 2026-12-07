package com.yunke.helper.ui.aitalk.screen;
final class AITalkPanelScreenKt$AITalkList$2$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.paging.compose.LazyPagingItems a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;

    AITalkPanelScreenKt$AITalkList$2$4(androidx.paging.compose.LazyPagingItems p1, kotlin.jvm.functions.Function1 p2, int p3)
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

    public final void invoke(androidx.compose.foundation.lazy.LazyListScope p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "$this$LazyColumn");
        androidx.paging.compose.LazyPagingItemsKt.items(p6, this.a, com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkList$2$4$1.a, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1467994794, 1, new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkList$2$4$2(this.b, this.c)));
        com.yunke.helper.compose.components.PagingComponentsKt.pagingAppendFooter(p6, this.a.getLoadState().getAppend(), this.a.getItemCount(), new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkList$2$4$3(this.a));
        return;
    }
}
