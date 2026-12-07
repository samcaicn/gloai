package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingGlobalSettingsScreenKt$HostingTasksCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic java.util.List a;
    final synthetic com.yunke.helper.compose.components.DragReorderState b;
    final synthetic androidx.compose.foundation.lazy.LazyListState c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic kotlin.jvm.functions.Function1 e;

    HostingGlobalSettingsScreenKt$HostingTasksCard$1(java.util.List p1, com.yunke.helper.compose.components.DragReorderState p2, androidx.compose.foundation.lazy.LazyListState p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function1 p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p20, androidx.compose.runtime.Composer p21, int p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "$this$HostingCard");
        if (((p22 & 81) == 16) && (p21.getSkipping())) {
            p21.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2063372247, p22, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingTasksCard.<anonymous> (HostingGlobalSettingsScreen.kt:395)");
            }
            androidx.compose.ui.Modifier$Companion v5_5 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v18 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.runtime.Composer v1_8 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v5_5, v18.n(), 0, 2, 0);
            androidx.compose.ui.Modifier v2_7 = this.a;
            int v6_2 = this.b;
            float v7_2 = this.c;
            int v8_2 = this.d;
            float v9_2 = this.e;
            p21.startReplaceableGroup(-483455358);
            int v11_6 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v12_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v11_6.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), p21, 0);
            p21.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier$Companion v13_7 = ((androidx.compose.ui.unit.Density) p21.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_5 = ((androidx.compose.ui.unit.LayoutDirection) p21.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_5 = ((androidx.compose.ui.platform.ViewConfiguration) p21.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v3_8 = v16_1.getConstructor();
            androidx.compose.runtime.Composer v1_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_8);
            if (p21.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p21.startReusableNode();
            if (!p21.getInserting()) {
                p21.useNode();
            } else {
                p21.createNode(v3_8);
            }
            int v15_1;
            boolean v0_1;
            p21.disableReusing();
            int v3_10 = androidx.compose.runtime.Updater.constructor-impl(p21);
            androidx.compose.runtime.Updater.set-impl(v3_10, v12_4, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_10, v13_7, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_10, v15_5, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_10, v14_5, v16_1.getSetViewConfiguration());
            p21.enableReusing();
            v1_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p21)), p21, Integer.valueOf(0));
            p21.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v1_1 = v11_6;
            int v11_0 = v5_5;
            androidx.compose.ui.Modifier$Companion v13_1 = v11_0;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.access$SectionTitle("托管任务", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v11_0, 0, v18.P6(), 0, v18.O6(), 5, 0), p21, 54, 0);
            p21.startReplaceableGroup(-1895338387);
            if (v2_7.isEmpty()) {
                v0_1 = 0;
                v15_1 = v8_2;
            } else {
                v15_1 = v8_2;
                v0_1 = 0;
                androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(com.yunke.helper.compose.components.DragReorderKt.dragReorderDetector(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v13_1, 0, 1, 0), v6_2), com.yunke.helper.compose.components.DragReorderKt.dragReorderListHeight-qDBjuR0(v2_7.size(), v18.F6(), v18.E6(), v18.F6(), v18.A6())), v7_2, 0, 0, v1_1.spacedBy-0680j_4(v18.E6()), 0, 0, 0, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingTasksCard$1$1$1(v2_7, v6_2, v9_2), p21, 24576, 236);
            }
            p21.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.access$AddTaskButton(v15_1, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v13_1, 0, v18.r6(), 0, v18.l6(), 5, 0), p21, 54, v0_1);
            p21.endReplaceableGroup();
            p21.endNode();
            p21.endReplaceableGroup();
            p21.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.layout.BoxScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
