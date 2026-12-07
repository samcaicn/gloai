package com.yunke.helper.ui.materialHome.screen;
final class MsgScreenKt$MsgList$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic boolean a;
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState b;
    final synthetic androidx.paging.compose.LazyPagingItems c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic int e;
    final synthetic kotlin.jvm.functions.Function0 f;
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch g;
    final synthetic kotlin.jvm.functions.Function1 h;

    MsgScreenKt$MsgList$1(boolean p1, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState p2, androidx.paging.compose.LazyPagingItems p3, kotlin.jvm.functions.Function0 p4, int p5, kotlin.jvm.functions.Function0 p6, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$ReadPatch p7, kotlin.jvm.functions.Function1 p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyListScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyListScope p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "$this$LazyColumn");
        if (!this.a) {
            androidx.compose.foundation.lazy.LazyListScope.item$default(p10, "permission", 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1147416042, 1, new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$1$1(this.d, this.e)), 2, 0);
        }
        androidx.compose.foundation.lazy.LazyListScope.item$default(p10, "browse", 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(822811025, 1, new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$1$2(this.b, this.f)), 2, 0);
        if (!this.b.k().isEmpty()) {
            int v8_0;
            String v1_11 = this.b.k();
            int v2_4 = com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$1$3.a;
            int v4_3 = this.g;
            int v5_3 = this.h;
            int v7 = v1_11.size();
            if (v2_4 == 0) {
                v8_0 = 0;
            } else {
                v8_0 = new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$1$invoke$$inlined$items$1(v2_4, v1_11);
            }
            p10.items(v7, v8_0, new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$1$invoke$$inlined$items$2(com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$1$4.a, v1_11), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-632812321, 1, new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$1$invoke$$inlined$items$3(v1_11, v4_3, v5_3)));
        }
        if ((this.c.getItemCount() != 0) || (!this.b.k().isEmpty())) {
            androidx.paging.compose.LazyPagingItemsKt.items(p10, this.c, com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$1$6.a, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-951470559, 1, new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$1$7(this.g, this.h)));
            com.yunke.helper.compose.components.PagingComponentsKt.pagingAppendFooter(p10, this.c.getLoadState().getAppend(), (this.c.getItemCount() + this.b.k().size()), new com.yunke.helper.ui.materialHome.screen.MsgScreenKt$MsgList$1$8(this.c));
            return;
        } else {
            androidx.compose.foundation.lazy.LazyListScope.item$default(p10, "empty", 0, com.yunke.helper.ui.materialHome.screen.ComposableSingletons$MsgScreenKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), 2, 0);
            return;
        }
    }
}
