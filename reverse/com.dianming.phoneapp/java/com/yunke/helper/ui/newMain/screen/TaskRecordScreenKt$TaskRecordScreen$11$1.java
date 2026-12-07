package com.yunke.helper.ui.newMain.screen;
final class TaskRecordScreenKt$TaskRecordScreen$11$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState a;
    final synthetic androidx.paging.compose.LazyPagingItems b;
    final synthetic int c;
    final synthetic kotlinx.coroutines.CoroutineScope d;
    final synthetic androidx.compose.foundation.lazy.LazyListState e;
    final synthetic kotlin.jvm.functions.Function0 f;
    final synthetic kotlin.jvm.functions.Function1 g;
    final synthetic kotlin.jvm.functions.Function1 h;
    final synthetic kotlin.jvm.functions.Function1 i;
    final synthetic kotlin.jvm.functions.Function1 j;
    final synthetic kotlin.jvm.functions.Function0 k;
    final synthetic kotlin.jvm.functions.Function1 l;
    final synthetic androidx.compose.runtime.MutableState m;

    TaskRecordScreenKt$TaskRecordScreen$11$1(com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState p1, androidx.paging.compose.LazyPagingItems p2, int p3, kotlinx.coroutines.CoroutineScope p4, androidx.compose.foundation.lazy.LazyListState p5, kotlin.jvm.functions.Function0 p6, kotlin.jvm.functions.Function1 p7, kotlin.jvm.functions.Function1 p8, kotlin.jvm.functions.Function1 p9, kotlin.jvm.functions.Function1 p10, kotlin.jvm.functions.Function0 p11, kotlin.jvm.functions.Function1 p12, androidx.compose.runtime.MutableState p13)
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

    public final void invoke(androidx.compose.foundation.lazy.LazyListScope p18)
    {
        com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1 v0 = this;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "$this$LazyColumn");
        p18.item("page_header", "pageHeader", com.yunke.helper.ui.newMain.screen.ComposableSingletons$TaskRecordScreenKt.INSTANCE.getLambda-1$ui_yxz_dRelease());
        p18.item("stats_row", "statsRow", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-389488198, 1, new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$1(v0.a, v0.c, this.d, this.e, this.f)));
        int v6_5 = 0;
        if (!this.a.q().isEmpty()) {
            p18.item("section_header_pending", "sectionHeader", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-672266018, 1, new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$2(this.a, this.g, this.c)));
            int v8_4 = this.h;
            androidx.compose.runtime.internal.ComposableLambda v9_6 = this.c;
            androidx.compose.runtime.internal.ComposableLambda v2_21 = this.a.q().iterator();
            int v10_3 = 0;
            while (v2_21.hasNext()) {
                com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$5$1 v11_3 = v2_21.next();
                StringBuilder v12_2 = (v10_3 + 1);
                if (v10_3 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$5$1 v11_4 = ((com.yunke.helper.ui.newMain.model.TaskCardUiModel) v11_3);
                String v13_1 = v11_4.i();
                StringBuilder v14_1 = new StringBuilder();
                v14_1.append("pending_card_");
                v14_1.append(v13_1);
                v14_1.append("_");
                v14_1.append(v10_3);
                p18.item(v14_1.toString(), "taskCard", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-871108605, 1, new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$3$1(v11_4, v8_4, v9_6)));
                v10_3 = v12_2;
            }
        }
        if (!this.a.u().isEmpty()) {
            p18.item("section_header_todo", "sectionHeader", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-504530411, 1, new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$4(this.a, this.g, this.c)));
            com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$7$3 v7_4 = this.h;
            int v8_8 = this.c;
            androidx.compose.runtime.internal.ComposableLambda v2_31 = this.a.u().iterator();
            while (v2_31.hasNext()) {
                androidx.compose.runtime.internal.ComposableLambda v9_1 = v2_31.next();
                int v10_1 = (v6_5 + 1);
                if (v6_5 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                androidx.compose.runtime.internal.ComposableLambda v9_2 = ((com.yunke.helper.ui.newMain.model.TaskCardUiModel) v9_1);
                com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$5$1 v11_0 = v9_2.i();
                StringBuilder v12_1 = new StringBuilder();
                v12_1.append("todo_card_");
                v12_1.append(v11_0);
                v12_1.append("_");
                v12_1.append(v6_5);
                p18.item(v12_1.toString(), "taskCard", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1681271802, 1, new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$5$1(v9_2, v7_4, v8_8)));
                v6_5 = v10_1;
            }
        }
        p18.stickyHeader("calendar", "calendar", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1020155066, 1, new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$6(this.a, this.i, this.j, this.k, this.c)));
        androidx.compose.runtime.internal.ComposableLambda v2_35 = this.b;
        if (v2_35 != null) {
            if (v2_35.getItemCount() != 0) {
                androidx.paging.compose.LazyPagingItemsKt.items(p18, v2_35, com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$7$2.a, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1783075457, 1, new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$7$3(this.l, this.c)));
                com.yunke.helper.compose.components.PagingComponentsKt.pagingAppendFooter(p18, v2_35.getLoadState().getAppend(), v2_35.getItemCount(), new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$7$4(v2_35));
            } else {
                String v4_5 = v2_35.getLoadState().getRefresh();
                if (!(v4_5 instanceof androidx.paging.LoadState$NotLoading)) {
                    if ((v4_5 instanceof androidx.paging.LoadState$Error)) {
                        p18.item("timeline_error", "timelineError", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1945207258, 1, new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$7$1(v2_35)));
                    }
                } else {
                    p18.item("timeline_empty", "timelineEmpty", com.yunke.helper.ui.newMain.screen.ComposableSingletons$TaskRecordScreenKt.INSTANCE.getLambda-2$ui_yxz_dRelease());
                }
            }
        }
        if (com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.access$TaskRecordScreen$lambda$2(this.m) > 0) {
            p18.item("sticky_fill", "stickyFill", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1586999126, 1, new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$8(this.m)));
        }
        return;
    }
}
