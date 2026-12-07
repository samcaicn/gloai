package com.yunke.helper.ui.newMain.screen;
final class TaskRecordScreenKt$TaskRecordScreen$11$1$6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic int e;

    TaskRecordScreenKt$TaskRecordScreen$11$1$6(com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function0 p4, int p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p18, androidx.compose.runtime.Composer p19, int p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "$this$stickyHeader");
        if (((p20 & 81) == 16) && (p19.getSkipping())) {
            p19.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1020155066, p20, -1, "com.yunke.helper.ui.newMain.screen.TaskRecordScreen.<anonymous>.<anonymous>.<anonymous> (TaskRecordScreen.kt:285)");
            }
            androidx.compose.ui.Modifier$Companion v13 = androidx.compose.ui.Modifier.Companion;
            boolean v1_11 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v13, 0, 1, 0);
            java.time.YearMonth v2_5 = this.a;
            kotlin.jvm.functions.Function1 v7 = this.b;
            kotlin.jvm.functions.Function1 v8 = this.c;
            kotlin.jvm.functions.Function0 v9 = this.d;
            boolean v3_3 = this.e;
            p19.startReplaceableGroup(-483455358);
            int v4_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), p19, 0);
            p19.startReplaceableGroup(-1323940314);
            java.time.LocalDate v5_7 = ((androidx.compose.ui.unit.Density) p19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_7 = ((androidx.compose.ui.unit.LayoutDirection) p19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_7 = ((androidx.compose.ui.platform.ViewConfiguration) p19.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v15_0 = v14_1.getConstructor();
            boolean v1_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_11);
            if (p19.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p19.startReusableNode();
            if (!p19.getInserting()) {
                p19.useNode();
            } else {
                p19.createNode(v15_0);
            }
            p19.disableReusing();
            androidx.compose.runtime.Composer v15_1 = androidx.compose.runtime.Updater.constructor-impl(p19);
            androidx.compose.runtime.Updater.set-impl(v15_1, v4_7, v14_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_1, v5_7, v14_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_1, v11_7, v14_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_1, v12_7, v14_1.getSetViewConfiguration());
            p19.enableReusing();
            v1_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p19)), p19, Integer.valueOf(0));
            p19.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v13, androidx.compose.ui.unit.Dp.constructor-impl(((float) 13))), p19, 6);
            int v4_0 = v2_5;
            java.util.Set v6_0 = v3_3;
            com.yunke.helper.compose.components.CalendarCardKt.CalendarCard(v2_5.s(), v4_0.n(), v4_0.m(), 0, v4_0.t(), v4_0.o(), v7, v8, v9, p19, ((((3670016 & v6_0) | 294984) | (29360128 & v6_0)) | (v6_0 & 234881024)), 8);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v13, com.yunke.helper.compose.theme.AppDimensions.a.qg()), p19, 6);
            p19.endReplaceableGroup();
            p19.endNode();
            p19.endReplaceableGroup();
            p19.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
