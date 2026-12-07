package com.yunke.helper.ui.newMain.material.components;
public final class MaterialChipRowKt {
    private static final androidx.compose.ui.graphics.Brush GroupChipFadeBrush;
    private static final androidx.compose.ui.graphics.Brush GroupChipSelectedBrush;

    static MaterialChipRowKt()
    {
        androidx.compose.ui.graphics.Brush v0_0 = androidx.compose.ui.graphics.Brush.Companion;
        com.yunke.helper.compose.theme.AppColors v7 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.GroupChipSelectedBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.S1()), androidx.compose.ui.graphics.Color.box-impl(v7.R1())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.GroupChipFadeBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(androidx.compose.ui.graphics.Color.Companion.getTransparent-0d7_KjU()), androidx.compose.ui.graphics.Color.box-impl(v7.Q1())})), 0, 0, 0, 14, 0);
        return;
    }

    private static final void GroupChipsContent(java.util.List p7, Integer p8, kotlin.jvm.functions.Function1 p9, androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.ScopeUpdateScope v10_1 = p10.startRestartGroup(-1859829861);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1859829861, p11, -1, "com.yunke.helper.ui.newMain.material.components.GroupChipsContent (MaterialChipRow.kt:194)");
        }
        v10_1.startReplaceableGroup(1157296644);
        com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$GroupChipsContent$2 v0_1 = v10_1.changed(p9);
        java.util.Iterator v1_0 = v10_1.rememberedValue();
        if ((v0_1 != null) || (v1_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
            v1_0 = new com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$GroupChipsContent$onAllClick$1$1(p9);
            v10_1.updateRememberedValue(v1_0);
        }
        com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$GroupChipsContent$2 v3_0;
        v10_1.endReplaceableGroup();
        if (p8 != null) {
            v3_0 = 0;
        } else {
            v3_0 = 1;
        }
        com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.MaterialGroupChip("全部", v3_0, ((kotlin.jvm.functions.Function0) v1_0), v10_1, 6);
        java.util.Iterator v1_3 = p7.iterator();
        while (v1_3.hasNext()) {
            com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$GroupChipsContent$2 v3_3 = ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v1_3.next());
            String v4_2 = Integer.valueOf(v3_3.g());
            v10_1.startReplaceableGroup(511388516);
            String v4_4 = (v10_1.changed(v4_2) | v10_1.changed(p9));
            kotlin.jvm.functions.Function0 v5_3 = v10_1.rememberedValue();
            if ((v4_4 != null) || (v5_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_3 = new com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$GroupChipsContent$1$onClick$1$1(p9, v3_3);
                v10_1.updateRememberedValue(v5_3);
            }
            com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$GroupChipsContent$2 v3_5;
            v10_1.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v5_5 = ((kotlin.jvm.functions.Function0) v5_3);
            String v4_7 = v3_3.h();
            com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$GroupChipsContent$2 v3_4 = v3_3.g();
            if ((p8 == null) || (v3_4 != p8.intValue())) {
                v3_5 = 0;
            } else {
                v3_5 = 1;
            }
            com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.MaterialGroupChip(v4_7, v3_5, v5_5, v10_1, 0);
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v10_2 = v10_1.endRestartGroup();
        if (v10_2 != null) {
            v10_2.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$GroupChipsContent$2(p7, p8, p9, p11));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialChipRow(java.util.List p38, Integer p39, boolean p40, kotlin.jvm.functions.Function1 p41, kotlin.jvm.functions.Function0 p42, androidx.compose.ui.Modifier p43, androidx.compose.runtime.Composer p44, int p45, int p46)
    {
        int v6_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "groups");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "onSelectGroup");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "onToggleExpand");
        androidx.compose.runtime.Composer v15_0 = p44.startRestartGroup(-543545936);
        if ((p46 & 32) == 0) {
            v6_0 = p43;
        } else {
            v6_0 = androidx.compose.ui.Modifier.Companion;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-543545936, p45, -1, "com.yunke.helper.ui.newMain.material.components.MaterialChipRow (MaterialChipRow.kt:69)");
        }
        androidx.compose.ui.Modifier$Companion v24_3;
        if (!p40) {
            v15_0.startReplaceableGroup(344741017);
            float v3_18 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.graphics.painter.Painter v8_11 = v3_18.getCenterVertically();
            int v11_13 = androidx.compose.foundation.layout.IntrinsicKt.height(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_0, 0, 1, 0), androidx.compose.foundation.layout.IntrinsicSize.Min);
            v15_0.startReplaceableGroup(693286680);
            int v13_14 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.graphics.painter.Painter v8_16 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v13_14.getStart(), v8_11, v15_0, 48);
            v15_0.startReplaceableGroup(-1323940314);
            int v12_24 = ((androidx.compose.ui.unit.Density) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_15 = ((androidx.compose.ui.unit.LayoutDirection) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v10_22 = ((androidx.compose.ui.platform.ViewConfiguration) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v20_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.graphics.painter.Painter v0_41 = v20_2.getConstructor();
            int v11_16 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_13);
            if (v15_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_0.startReusableNode();
            if (!v15_0.getInserting()) {
                v15_0.useNode();
            } else {
                v15_0.createNode(v0_41);
            }
            v15_0.disableReusing();
            androidx.compose.ui.graphics.painter.Painter v0_42 = androidx.compose.runtime.Updater.constructor-impl(v15_0);
            androidx.compose.runtime.Updater.set-impl(v0_42, v8_16, v20_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_42, v12_24, v20_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_42, v14_15, v20_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_42, v10_22, v20_2.getSetViewConfiguration());
            v15_0.enableReusing();
            v11_16.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_0)), v15_0, Integer.valueOf(0));
            v15_0.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier$Companion v24_0 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.graphics.painter.Painter v0_4 = androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v24_0, 1065353216, 0, 2, 0);
            v15_0.startReplaceableGroup(733328855);
            androidx.compose.ui.graphics.painter.Painter v8_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_18.getTopStart(), 0, v15_0, 0);
            v15_0.startReplaceableGroup(-1323940314);
            String v9_5 = ((androidx.compose.ui.unit.Density) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v10_2 = ((androidx.compose.ui.unit.LayoutDirection) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_0 = v20_2.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v0_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_4);
            if (v15_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_0.startReusableNode();
            if (!v15_0.getInserting()) {
                v15_0.useNode();
            } else {
                v15_0.createNode(v12_0);
            }
            v15_0.disableReusing();
            int v12_1 = androidx.compose.runtime.Updater.constructor-impl(v15_0);
            androidx.compose.runtime.Updater.set-impl(v12_1, v8_3, v20_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v9_5, v20_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v10_2, v20_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v11_2, v20_2.getSetViewConfiguration());
            v15_0.enableReusing();
            v0_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_0)), v15_0, Integer.valueOf(0));
            v15_0.startReplaceableGroup(2058660585);
            androidx.compose.ui.graphics.painter.Painter v8_9 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v10_5 = v13_14.spacedBy-0680j_4(v8_9.Ta());
            String v9_7 = v24_0;
            int v11_3 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.ScrollKt.horizontalScroll$default(v24_0, androidx.compose.foundation.ScrollKt.rememberScrollState(0, v15_0, 0, 1), 0, 0, 0, 14, 0), 0, 0, v8_9.Sa(), 0, 11, 0);
            v15_0.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v10_6 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v10_5, v3_18.getTop(), v15_0, 6);
            v15_0.startReplaceableGroup(-1323940314);
            int v12_7 = ((androidx.compose.ui.unit.Density) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_5 = ((androidx.compose.ui.unit.LayoutDirection) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_4 = ((androidx.compose.ui.platform.ViewConfiguration) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            boolean v23_1 = v3_18;
            float v3_5 = v20_2.getConstructor();
            int v11_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_3);
            if (v15_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_0.startReusableNode();
            if (!v15_0.getInserting()) {
                v15_0.useNode();
            } else {
                v15_0.createNode(v3_5);
            }
            v15_0.disableReusing();
            float v3_6 = androidx.compose.runtime.Updater.constructor-impl(v15_0);
            v24_3 = v6_0;
            androidx.compose.runtime.Updater.set-impl(v3_6, v10_6, v20_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_6, v12_7, v20_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_6, v14_5, v20_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_6, v13_4, v20_2.getSetViewConfiguration());
            v15_0.enableReusing();
            v11_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_0)), v15_0, Integer.valueOf(0));
            v15_0.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.GroupChipsContent(p38, p39, p41, v15_0, (((p45 & 112) | 8) | ((p45 >> 3) & 896)));
            v15_0.endReplaceableGroup();
            v15_0.endNode();
            v15_0.endReplaceableGroup();
            v15_0.endReplaceableGroup();
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v9_7, v23_1.getCenterEnd()), 0, 1, 0), v8_9.Sa()), com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.GroupChipFadeBrush, 0, 0, 6, 0), v15_0, 0);
            v15_0.endReplaceableGroup();
            v15_0.endNode();
            v15_0.endReplaceableGroup();
            v15_0.endReplaceableGroup();
            androidx.compose.ui.graphics.painter.Painter v0_12 = v23_1.getCenterEnd();
            float v3_17 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(v9_7, 0, 1, 0), p42, v15_0, (((p45 >> 9) & 112) | 6));
            v15_0.startReplaceableGroup(733328855);
            androidx.compose.ui.graphics.painter.Painter v0_13 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v0_12, 0, v15_0, 6);
            v15_0.startReplaceableGroup(-1323940314);
            int v6_16 = ((androidx.compose.ui.unit.Density) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v10_12 = ((androidx.compose.ui.unit.LayoutDirection) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_9 = ((androidx.compose.ui.platform.ViewConfiguration) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_12 = v20_2.getConstructor();
            float v3_19 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_17);
            if (v15_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_0.startReusableNode();
            if (!v15_0.getInserting()) {
                v15_0.useNode();
            } else {
                v15_0.createNode(v12_12);
            }
            v15_0.disableReusing();
            int v12_13 = androidx.compose.runtime.Updater.constructor-impl(v15_0);
            androidx.compose.runtime.Updater.set-impl(v12_13, v0_13, v20_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_13, v6_16, v20_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_13, v10_12, v20_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_13, v11_9, v20_2.getSetViewConfiguration());
            v15_0.enableReusing();
            v3_19.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_0)), v15_0, Integer.valueOf(0));
            v15_0.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231616, v15_0, 0), "展开全部分组", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v9_7, v8_9.eb()), 0, 0, 0, 0, v15_0, 440, 120);
            v15_0.endReplaceableGroup();
            v15_0.endNode();
            v15_0.endReplaceableGroup();
            v15_0.endReplaceableGroup();
            v15_0.endReplaceableGroup();
            v15_0.endNode();
            v15_0.endReplaceableGroup();
            v15_0.endReplaceableGroup();
            v15_0.endReplaceableGroup();
        } else {
            v15_0.startReplaceableGroup(344738330);
            int v13_13 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v14_9 = androidx.compose.ui.draw.ClipKt.clip(v6_0, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(0, 0, v13_13.db(), v13_13.db(), 3, 0));
            v15_0.startReplaceableGroup(733328855);
            androidx.compose.ui.graphics.painter.Painter v0_24 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v15_0, 0);
            v15_0.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v10_17 = ((androidx.compose.ui.unit.Density) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_19 = ((androidx.compose.ui.unit.LayoutDirection) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            float v3_23 = ((androidx.compose.ui.platform.ViewConfiguration) v15_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.graphics.painter.Painter v8_13 = v16_3.getConstructor();
            int v14_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v14_9);
            if (v15_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_0.startReusableNode();
            if (!v15_0.getInserting()) {
                v15_0.useNode();
            } else {
                v15_0.createNode(v8_13);
            }
            v15_0.disableReusing();
            androidx.compose.ui.graphics.painter.Painter v8_14 = androidx.compose.runtime.Updater.constructor-impl(v15_0);
            androidx.compose.runtime.Updater.set-impl(v8_14, v0_24, v16_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_14, v10_17, v16_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_14, v12_19, v16_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_14, v3_23, v16_3.getSetViewConfiguration());
            v15_0.enableReusing();
            v14_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_0)), v15_0, Integer.valueOf(0));
            v15_0.startReplaceableGroup(2058660585);
            androidx.compose.ui.graphics.painter.Painter v0_30 = v13_13;
            int v16_5 = v15_0;
            com.google.accompanist.flowlayout.FlowKt.FlowRow-07r0xoM(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.heightIn-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), 0, v0_30.Ra(), 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v15_0, 0, 1), 0, 0, 0, 14, 0), 0, 0, v13_13.Ta(), 0, v0_30.Wa(), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v15_0, 2067970613, 1, new com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$MaterialChipRow$1$1(p38, p39, p41, p45)), v16_5, 12782592, 86);
            v15_0 = v16_5;
            v15_0.endReplaceableGroup();
            v15_0.endNode();
            v15_0.endReplaceableGroup();
            v15_0.endReplaceableGroup();
            v15_0.endReplaceableGroup();
            v24_3 = v6_0;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        String v9_12 = v15_0.endRestartGroup();
        if (v9_12 != null) {
            v9_12.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$MaterialChipRow$3(p38, p39, p40, p41, p42, v24_3, p45, p46));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialChipRowCollapsedPreview(androidx.compose.runtime.Composer p16, int p17)
    {
        androidx.compose.runtime.Composer v8 = p16.startRestartGroup(-92799504);
        if ((p17 == 0) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-92799504, p17, -1, "com.yunke.helper.ui.newMain.material.components.MaterialChipRowCollapsedPreview (MaterialChipRow.kt:254)");
            }
            v8.startReplaceableGroup(-492369756);
            boolean v1_2 = v8.rememberedValue();
            if (v1_2 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v1_2 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(1, "企业动态", 0, 4, 0), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(2, "政策通知", 0, 4, 0), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(3, "活动物料", 0, 4, 0), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(4, "新加好友欢迎语", 0, 4, 0)}));
                v8.updateRememberedValue(v1_2);
            }
            v8.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.MaterialChipRow(((java.util.List) v1_2), 0, 0, com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$MaterialChipRowCollapsedPreview$1.a, com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$MaterialChipRowCollapsedPreview$2.a, 0, v8, 28088, 32);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_7 = v8.endRestartGroup();
        if (v1_7) {
            v1_7.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$MaterialChipRowCollapsedPreview$3(p17));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialChipRowExpandedPreview(androidx.compose.runtime.Composer p17, int p18)
    {
        androidx.compose.runtime.Composer v8 = p17.startRestartGroup(1600031292);
        if ((p18 == 0) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1600031292, p18, -1, "com.yunke.helper.ui.newMain.material.components.MaterialChipRowExpandedPreview (MaterialChipRow.kt:276)");
            }
            v8.startReplaceableGroup(-492369756);
            boolean v1_2 = v8.rememberedValue();
            if (v1_2 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v1_2 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(1, "企业动态", 0, 4, 0), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(2, "政策通知", 0, 4, 0), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(3, "活动物料", 0, 4, 0), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(4, "新加好友欢迎语", 0, 4, 0), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(5, "通知", 0, 4, 0)}));
                v8.updateRememberedValue(v1_2);
            }
            v8.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.MaterialChipRow(((java.util.List) v1_2), Integer.valueOf(1), 1, com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$MaterialChipRowExpandedPreview$1.a, com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$MaterialChipRowExpandedPreview$2.a, 0, v8, 28088, 32);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_8 = v8.endRestartGroup();
        if (v1_8) {
            v1_8.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$MaterialChipRowExpandedPreview$3(p18));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialGroupChip(String p41, boolean p42, kotlin.jvm.functions.Function0 p43, androidx.compose.runtime.Composer p44, int p45)
    {
        int v6_0;
        int v5_2 = p44.startRestartGroup(-36264093);
        if ((p45 & 14) != 0) {
            v6_0 = p45;
        } else {
            int v6_2;
            if (!v5_2.changed(p41)) {
                v6_2 = 2;
            } else {
                v6_2 = 4;
            }
            v6_0 = (v6_2 | p45);
        }
        if ((p45 & 112) == 0) {
            int v7_4;
            if (!v5_2.changed(p42)) {
                v7_4 = 16;
            } else {
                v7_4 = 32;
            }
            v6_0 |= v7_4;
        }
        if ((p45 & 896) == 0) {
            int v7_8;
            if (!v5_2.changedInstance(p43)) {
                v7_8 = 128;
            } else {
                v7_8 = 256;
            }
            v6_0 |= v7_8;
        }
        if (((v6_0 & 731) == 146) && (v5_2.getSkipping())) {
            v5_2.skipToGroupEnd();
            int v21_1 = v5_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-36264093, v6_0, -1, "com.yunke.helper.ui.newMain.material.components.MaterialGroupChip (MaterialChipRow.kt:214)");
            }
            long v4_13 = androidx.compose.ui.Alignment.Companion.getCenter();
            int v7_13 = androidx.compose.ui.Modifier.Companion;
            int v8_5 = androidx.compose.foundation.BackgroundKt.background-bw27NRU(v7_13, androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape());
            if (p42) {
                v7_13 = androidx.compose.foundation.BorderKt.border(v7_13, new androidx.compose.foundation.BorderStroke(androidx.compose.ui.unit.Dp.constructor-impl(((float) 4602678819172646912)), com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.GroupChipSelectedBrush, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape());
            }
            int v8_8 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v7_16 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v8_5.then(v7_13), p43, v5_2, ((v6_0 >> 3) & 112)), v8_8.Ua(), v8_8.Va());
            v5_2.startReplaceableGroup(733328855);
            long v4_14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v4_13, 0, v5_2, 6);
            v5_2.startReplaceableGroup(-1323940314);
            long v9_12 = ((androidx.compose.ui.unit.Density) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_1 = ((androidx.compose.ui.unit.LayoutDirection) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_2 = ((androidx.compose.ui.platform.ViewConfiguration) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v13_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v14_0 = v13_0.getConstructor();
            int v7_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_16);
            if (v5_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_2.startReusableNode();
            if (!v5_2.getInserting()) {
                v5_2.useNode();
            } else {
                v5_2.createNode(v14_0);
            }
            androidx.compose.ui.text.TextStyle v20_1;
            v5_2.disableReusing();
            int v14_1 = androidx.compose.runtime.Updater.constructor-impl(v5_2);
            androidx.compose.runtime.Updater.set-impl(v14_1, v4_14, v13_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_1, v9_12, v13_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_1, v11_1, v13_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_1, v12_2, v13_0.getSetViewConfiguration());
            v5_2.enableReusing();
            v7_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_2)), v5_2, Integer.valueOf(0));
            v5_2.startReplaceableGroup(2058660585);
            int v7_1 = v8_8.wg();
            if (!p42) {
                v20_1 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.compose.theme.AppColors.a.C1(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194302, 0);
            } else {
                v20_1 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.GroupChipSelectedBrush, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0);
            }
            v21_1 = v5_2;
            androidx.compose.material3.TextKt.Text--4IGK_g(p41, 0, 0, v7_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, v20_1, v21_1, ((v6_0 & 14) | 3072), 3072, 57334);
            v21_1.endReplaceableGroup();
            v21_1.endNode();
            v21_1.endReplaceableGroup();
            v21_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_3 = v21_1.endRestartGroup();
        if (v1_3) {
            v1_3.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt$MaterialGroupChip$2(p41, p42, p43, p45));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$GroupChipsContent(java.util.List p0, Integer p1, kotlin.jvm.functions.Function1 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.GroupChipsContent(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$MaterialChipRowCollapsedPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.MaterialChipRowCollapsedPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialChipRowExpandedPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.MaterialChipRowExpandedPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialGroupChip(String p0, boolean p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialChipRowKt.MaterialGroupChip(p0, p1, p2, p3, p4);
        return;
    }
}
