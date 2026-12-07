package com.yunke.helper.ui.newMain.frag;
final class NewTaskFragment$onCreateView$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.frag.NewTaskFragment a;

    NewTaskFragment$onCreateView$2$1(com.yunke.helper.ui.newMain.frag.NewTaskFragment p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p17, int p18)
    {
        if (((p18 & 11) == 2) && (p17.getSkipping())) {
            p17.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-507256064, p18, -1, "com.yunke.helper.ui.newMain.frag.NewTaskFragment.onCreateView.<anonymous>.<anonymous> (NewTaskFragment.kt:79)");
            }
            kotlin.jvm.functions.Function1 v8_2 = ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(com.yunke.helper.ui.newMain.frag.NewTaskFragment.m(this.a).n(), 0, 0, 0, p17, 8, 7).getValue());
            kotlin.jvm.functions.Function0 v9_1 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(com.yunke.helper.ui.newMain.frag.NewTaskFragment.m(this.a).k(), 0, p17, 8, 1);
            int v3_5 = ((Number) androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(com.yunke.helper.ui.newMain.frag.NewTaskFragment.m(this.a).m(), 0, 0, 0, p17, 8, 7).getValue()).intValue();
            boolean v1_24 = this.a;
            p17.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v4_2 = p17.rememberedValue();
            kotlin.jvm.functions.Function0 v6_4 = androidx.compose.runtime.Composer.Companion;
            if (v4_2 == v6_4.getEmpty()) {
                v4_2 = new com.yunke.helper.ui.newMain.frag.NewTaskFragment$onCreateView$2$1$onAllClick$1$1(v1_24);
                p17.updateRememberedValue(v4_2);
            }
            p17.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v4_4 = ((kotlin.jvm.functions.Function1) v4_2);
            boolean v1_25 = this.a;
            p17.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v7_3 = p17.rememberedValue();
            if (v7_3 == v6_4.getEmpty()) {
                v7_3 = new com.yunke.helper.ui.newMain.frag.NewTaskFragment$onCreateView$2$1$onTaskAction$1$1(v1_25);
                p17.updateRememberedValue(v7_3);
            }
            p17.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v7_5 = ((kotlin.jvm.functions.Function1) v7_3);
            boolean v1_26 = this.a;
            p17.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v10_2 = p17.rememberedValue();
            if (v10_2 == v6_4.getEmpty()) {
                v10_2 = new com.yunke.helper.ui.newMain.frag.NewTaskFragment$onCreateView$2$1$onDoneStatClick$1$1(v1_26);
                p17.updateRememberedValue(v10_2);
            }
            p17.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v10_4 = ((kotlin.jvm.functions.Function0) v10_2);
            boolean v1_27 = this.a;
            p17.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v11_1 = p17.rememberedValue();
            if (v11_1 == v6_4.getEmpty()) {
                v11_1 = new com.yunke.helper.ui.newMain.frag.NewTaskFragment$onCreateView$2$1$onDateSelected$1$1(v1_27);
                p17.updateRememberedValue(v11_1);
            }
            p17.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v11_2 = ((kotlin.reflect.KFunction) v11_1);
            boolean v1_1 = this.a;
            p17.startReplaceableGroup(-492369756);
            androidx.compose.runtime.Composer v12_1 = p17.rememberedValue();
            if (v12_1 == v6_4.getEmpty()) {
                v12_1 = new com.yunke.helper.ui.newMain.frag.NewTaskFragment$onCreateView$2$1$onMonthChanged$1$1(v1_1);
                p17.updateRememberedValue(v12_1);
            }
            p17.endReplaceableGroup();
            androidx.compose.runtime.Composer v12_3 = ((kotlin.reflect.KFunction) v12_1);
            boolean v1_2 = this.a;
            p17.startReplaceableGroup(-492369756);
            int v13_1 = p17.rememberedValue();
            if (v13_1 == v6_4.getEmpty()) {
                v13_1 = new com.yunke.helper.ui.newMain.frag.NewTaskFragment$onCreateView$2$1$onCalendarToggle$1$1(v1_2);
                p17.updateRememberedValue(v13_1);
            }
            p17.endReplaceableGroup();
            int v13_3 = ((kotlin.reflect.KFunction) v13_1);
            boolean v1_3 = this.a;
            p17.startReplaceableGroup(-492369756);
            int v14_1 = p17.rememberedValue();
            if (v14_1 == v6_4.getEmpty()) {
                v14_1 = new com.yunke.helper.ui.newMain.frag.NewTaskFragment$onCreateView$2$1$onCreateClick$1$1(v1_3);
                p17.updateRememberedValue(v14_1);
            }
            p17.endReplaceableGroup();
            int v14_3 = ((kotlin.reflect.KFunction) v14_1);
            boolean v1_4 = this.a;
            p17.startReplaceableGroup(-492369756);
            androidx.paging.compose.LazyPagingItems v2_2 = p17.rememberedValue();
            if (v2_2 == v6_4.getEmpty()) {
                v2_2 = new com.yunke.helper.ui.newMain.frag.NewTaskFragment$onCreateView$2$1$onTimelineTaskClick$1$1(v1_4);
                p17.updateRememberedValue(v2_2);
            }
            p17.endReplaceableGroup();
            com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskRecordScreen(v8_2, v9_1, v3_5, v4_4, v7_5, v10_4, ((kotlin.jvm.functions.Function1) v11_2), ((kotlin.jvm.functions.Function1) v12_3), ((kotlin.jvm.functions.Function0) v13_3), ((kotlin.jvm.functions.Function1) v2_2), ((kotlin.jvm.functions.Function0) v14_3), p17, ((androidx.paging.compose.LazyPagingItems.$stable << 3) | 920349696), 6, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
