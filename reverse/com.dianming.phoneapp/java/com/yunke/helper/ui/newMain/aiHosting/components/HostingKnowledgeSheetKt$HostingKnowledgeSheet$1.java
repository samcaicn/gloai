package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingKnowledgeSheetKt$HostingKnowledgeSheet$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic kotlin.jvm.functions.Function0 c;

    HostingKnowledgeSheetKt$HostingKnowledgeSheet$1(kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p23, int p24)
    {
        if (((p24 & 11) == 2) && (p23.getSkipping())) {
            p23.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1072296823, p24, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheet.<anonymous> (HostingKnowledgeSheet.kt:51)");
            }
            androidx.compose.ui.Modifier$Companion v11 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v21 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v1_18 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11, 0, 1, 0)), 0, 0, 0, v21.b0(), 7, 0);
            int v2_10 = this.a;
            int v14_2 = this.b;
            int v15_2 = this.c;
            p23.startReplaceableGroup(-483455358);
            kotlin.jvm.functions.Function0 v3_8 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v16_1 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v4_14 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v3_8.getTop(), v16_1.getStart(), p23, 0);
            p23.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function0 v8_7 = ((androidx.compose.ui.unit.Density) p23.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_12 = ((androidx.compose.ui.unit.LayoutDirection) p23.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_8 = ((androidx.compose.ui.platform.ViewConfiguration) p23.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v18_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_3 = v18_1.getConstructor();
            boolean v1_19 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_18);
            if (p23.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p23.startReusableNode();
            if (!p23.getInserting()) {
                p23.useNode();
            } else {
                p23.createNode(v9_3);
            }
            p23.disableReusing();
            int v9_4 = androidx.compose.runtime.Updater.constructor-impl(p23);
            androidx.compose.runtime.Updater.set-impl(v9_4, v4_14, v18_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_4, v8_7, v18_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_4, v6_12, v18_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_4, v7_8, v18_1.getSetViewConfiguration());
            p23.enableReusing();
            v1_19.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p23)), p23, Integer.valueOf(0));
            p23.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v10_0 = v3_8;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt.HostingSheetHeader-JHQioms("选择知识库", v2_10, 0, 0, p23, 54, 12);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v11, v21.C2()), p23, 6);
            boolean v1_4 = v10_0.spacedBy-0680j_4(v21.w2());
            kotlin.jvm.functions.Function0 v3_2 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11, 0, 1, 0), v21.x2(), 0, 2, 0);
            p23.startReplaceableGroup(693286680);
            boolean v1_5 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v1_4, v16_1.getTop(), p23, 6);
            p23.startReplaceableGroup(-1323940314);
            int v2_5 = ((androidx.compose.ui.unit.Density) p23.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v4_9 = ((androidx.compose.ui.unit.LayoutDirection) p23.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_6 = ((androidx.compose.ui.platform.ViewConfiguration) p23.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v7_2 = v18_1.getConstructor();
            kotlin.jvm.functions.Function0 v3_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_2);
            if (p23.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p23.startReusableNode();
            if (!p23.getInserting()) {
                p23.useNode();
            } else {
                p23.createNode(v7_2);
            }
            p23.disableReusing();
            int v7_3 = androidx.compose.runtime.Updater.constructor-impl(p23);
            androidx.compose.runtime.Updater.set-impl(v7_3, v1_5, v18_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_3, v2_5, v18_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_3, v4_9, v18_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_3, v6_6, v18_1.getSetViewConfiguration());
            p23.enableReusing();
            v3_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p23)), p23, Integer.valueOf(0));
            p23.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v10_2 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            kotlin.jvm.functions.Function0 v8_4 = v15_2;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt.access$KnowledgeCard("上传新知识库", 2131232373, v14_2, androidx.compose.foundation.layout.RowScope.weight$default(v10_2, v11, 1065353216, 0, 2, 0), p23, 390, 0);
            com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt.access$KnowledgeCard("云端知识库", 2131232608, v8_4, androidx.compose.foundation.layout.RowScope.weight$default(v10_2, v11, 1065353216, 0, 2, 0), p23, 390, 0);
            p23.endReplaceableGroup();
            p23.endNode();
            p23.endReplaceableGroup();
            p23.endReplaceableGroup();
            p23.endReplaceableGroup();
            p23.endNode();
            p23.endReplaceableGroup();
            p23.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
