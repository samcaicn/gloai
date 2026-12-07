package com.yunke.helper.ui.newMain.screen;
public final class WorkBenchScreenKt {
    private static final int TOOL_COLUMNS = 4;
    private static final androidx.compose.foundation.shape.RoundedCornerShape ToolCellShape;
    private static final androidx.compose.ui.graphics.Brush WorkCardBrush;
    private static final androidx.compose.ui.graphics.Brush WorkTitleBrush;

    static WorkBenchScreenKt()
    {
        androidx.compose.foundation.shape.RoundedCornerShape v0_0 = androidx.compose.ui.graphics.Brush.Companion;
        com.yunke.helper.compose.theme.AppColors v7 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkCardBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.S3()), androidx.compose.ui.graphics.Color.box-impl(v7.S3())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkTitleBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.X3()), androidx.compose.ui.graphics.Color.box-impl(v7.A3())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.ToolCellShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.Kg());
        return;
    }

    public static final void WorkBenchScreen(java.util.List p34, kotlin.jvm.functions.Function1 p35, kotlin.jvm.functions.Function0 p36, kotlin.jvm.functions.Function0 p37, androidx.compose.runtime.Composer p38, int p39, int p40)
    {
        androidx.compose.runtime.SkippableUpdater v2_0;
        androidx.compose.runtime.Composer v11_3 = p38.startRestartGroup(1870358729);
        java.util.List v1_5 = (p40 & 1);
        if (v1_5 == null) {
            v2_0 = p39;
        } else {
            v2_0 = (p39 | 2);
        }
        com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$3 v4_1;
        androidx.compose.runtime.ScopeUpdateScope v3_6 = (p40 & 2);
        if (v3_6 == null) {
            if ((p39 & 112) != 0) {
                v4_1 = p35;
            } else {
                String v6_1;
                v4_1 = p35;
                if (!v11_3.changedInstance(p35)) {
                    v6_1 = 16;
                } else {
                    v6_1 = 32;
                }
                v2_0 |= v6_1;
            }
        } else {
            v2_0 |= 48;
        }
        int v7_16;
        String v6_3 = (p40 & 4);
        if (v6_3 == null) {
            if ((p39 & 896) != 0) {
                v7_16 = p36;
            } else {
                long v8_12;
                v7_16 = p36;
                if (!v11_3.changedInstance(p36)) {
                    v8_12 = 128;
                } else {
                    v8_12 = 256;
                }
                v2_0 |= v8_12;
            }
        } else {
            v2_0 |= 384;
        }
        int v9_11;
        long v8_15 = (p40 & 8);
        if (v8_15 == 0) {
            if ((p39 & 7168) != 0) {
                v9_11 = p37;
            } else {
                long v10_12;
                v9_11 = p37;
                if (!v11_3.changedInstance(p37)) {
                    v10_12 = 1024;
                } else {
                    v10_12 = 2048;
                }
                v2_0 |= v10_12;
            }
        } else {
            v2_0 |= 3072;
        }
        if ((v1_5 == 1) && (((v2_0 & 5851) == 1170) && (v11_3.getSkipping()))) {
            v11_3.skipToGroupEnd();
            java.util.List v1_2 = p34;
            androidx.compose.runtime.SkippableUpdater v2_10 = v4_1;
            androidx.compose.runtime.ScopeUpdateScope v3_4 = v7_16;
            com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$3 v4_7 = v9_11;
        } else {
            androidx.compose.runtime.SkippableUpdater v2_11;
            com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$3 v4_8;
            String v6_17;
            androidx.compose.runtime.ScopeUpdateScope v3_5;
            java.util.List v1_6;
            v11_3.startDefaults();
            if (((p39 & 1) != 0) && (!v11_3.getDefaultsInvalid())) {
                v11_3.skipToGroupEnd();
                if (v1_5 != null) {
                    v2_0 &= -15;
                }
                v1_6 = p34;
                v6_17 = v2_0;
                v3_5 = v4_1;
                v4_8 = v7_16;
                v2_11 = v9_11;
            } else {
                if (v1_5 == null) {
                    v1_6 = p34;
                } else {
                    v1_6 = com.yunke.helper.ui.newMain.model.WorkBenchData.a.a();
                    v2_0 &= -15;
                }
                if (v3_6 == null) {
                    v3_5 = v4_1;
                } else {
                    v3_5 = com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$1.a;
                }
                if (v6_3 == null) {
                    v4_8 = v7_16;
                } else {
                    v4_8 = com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$2.a;
                }
                if (v8_15 == 0) {
                    v6_17 = v2_0;
                } else {
                    v6_17 = v2_0;
                    v2_11 = com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$3.a;
                }
            }
            v11_3.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1870358729, v6_17, -1, "com.yunke.helper.ui.newMain.screen.WorkBenchScreen (WorkBenchScreen.kt:85)");
            }
            com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$3 v0_1 = androidx.compose.ui.Modifier.Companion;
            int v18_0 = com.yunke.helper.compose.theme.AppColors.a;
            int v9_0 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v0_1, 0, 1, 0), v18_0.a1(), 0, 2, 0);
            v11_3.startReplaceableGroup(733328855);
            int v16_1 = androidx.compose.ui.Alignment.Companion;
            int v13_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v16_1.getTopStart(), 0, v11_3, 0);
            v11_3.startReplaceableGroup(-1323940314);
            int v12_4 = ((androidx.compose.ui.unit.Density) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v15_4 = ((androidx.compose.ui.unit.LayoutDirection) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_3 = ((androidx.compose.ui.platform.ViewConfiguration) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v17_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v8_1 = v17_1.getConstructor();
            int v9_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_0);
            if (v11_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_3.startReusableNode();
            if (!v11_3.getInserting()) {
                v11_3.useNode();
            } else {
                v11_3.createNode(v8_1);
            }
            v11_3.disableReusing();
            long v8_2 = androidx.compose.runtime.Updater.constructor-impl(v11_3);
            androidx.compose.runtime.Updater.set-impl(v8_2, v13_2, v17_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_2, v12_4, v17_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_2, v15_4, v17_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_2, v7_3, v17_1.getSetViewConfiguration());
            v11_3.enableReusing();
            v9_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_3)), v11_3, Integer.valueOf(0));
            v11_3.startReplaceableGroup(2058660585);
            java.util.List v34_1 = v1_6;
            com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$3 v35_1 = v2_11;
            androidx.compose.runtime.ScopeUpdateScope v36_1 = v3_5;
            androidx.compose.ui.platform.ViewConfiguration v37_1 = v4_8;
            androidx.compose.ui.unit.LayoutDirection v5_1 = v6_17;
            int v13_6 = v11_3;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230912, v11_3, 0), 0, androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(androidx.compose.foundation.layout.AspectRatioKt.aspectRatio$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_1, 0, 1, 0), 1055683589, 0, 2, 0), v16_1.getTopStart()), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillBounds(), 0, 0, v13_6, 24632, 104);
            androidx.compose.runtime.Composer v11_1 = v13_6;
            String v6_5 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v0_1, 0, 1, 0), v11_1, 6);
            v11_1.startReplaceableGroup(-483455358);
            int v7_14 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v16_1.getStart(), v11_1, 0);
            v11_1.startReplaceableGroup(-1323940314);
            long v8_9 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_7 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v10_8 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_10 = v17_1.getConstructor();
            String v6_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_5);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v12_10);
            }
            androidx.compose.runtime.ScopeUpdateScope v3_2;
            com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$3 v0_3;
            v11_1.disableReusing();
            int v12_11 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v12_11, v7_14, v17_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_11, v8_9, v17_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_11, v9_7, v17_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_11, v10_8, v17_1.getSetViewConfiguration());
            v11_1.enableReusing();
            v6_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            long v8_13 = v37_1;
            com.yunke.helper.compose.components.PageTitleBarKt.PageTitleBar-FJfuzF0("工具", 2131231935, v8_13, 0, 0, v11_1, ((v5_1 & 896) | 6), 24);
            androidx.compose.ui.platform.ViewConfiguration v31 = v8_13;
            if (!v34_1.isEmpty()) {
                v11_1.startReplaceableGroup(769956345);
                v1_2 = v34_1;
                v0_3 = v35_1;
                v3_2 = v36_1;
                long v15_9 = v11_1;
                androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v0_1, 0, 1, 0), 0, androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, 0, 0, com.yunke.helper.compose.theme.AppDimensions.a.Bf(), 7, 0), 0, 0, 0, 0, 0, new com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$4$1$2(v1_2, v0_3, v5_1, v3_2), v15_9, 390, 250);
                v11_3 = v15_9;
                v11_3.endReplaceableGroup();
            } else {
                v11_1.startReplaceableGroup(769955778);
                com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$3 v0_4 = com.yunke.helper.compose.theme.AppDimensions.a;
                java.util.List v1_3 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_1, 0, 1, 0), 0, v0_4.jf(), 0, 0, 13, 0);
                androidx.compose.runtime.SkippableUpdater v2_2 = v16_1.getCenter();
                v11_1.startReplaceableGroup(733328855);
                androidx.compose.runtime.SkippableUpdater v2_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_2, 0, v11_1, 6);
                v11_1.startReplaceableGroup(-1323940314);
                com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$3 v4_6 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                androidx.compose.ui.unit.LayoutDirection v5_5 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                String v6_13 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v7_25 = v17_1.getConstructor();
                java.util.List v1_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_3);
                if (v11_1.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v11_1.startReusableNode();
                if (!v11_1.getInserting()) {
                    v11_1.useNode();
                } else {
                    v11_1.createNode(v7_25);
                }
                v11_1.disableReusing();
                int v7_26 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
                androidx.compose.runtime.Updater.set-impl(v7_26, v2_3, v17_1.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v7_26, v4_6, v17_1.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v7_26, v5_5, v17_1.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v7_26, v6_13, v17_1.getSetViewConfiguration());
                v11_1.enableReusing();
                v1_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
                v11_1.startReplaceableGroup(2058660585);
                androidx.compose.runtime.Composer v27_2 = v11_1;
                androidx.compose.material.TextKt.Text--4IGK_g("暂无可用工具", 0, v18_0.D3(), v0_4.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27_2, 3462, 0, 131058);
                v11_3 = v27_2;
                v11_3.endReplaceableGroup();
                v11_3.endNode();
                v11_3.endReplaceableGroup();
                v11_3.endReplaceableGroup();
                v11_3.endReplaceableGroup();
                v1_2 = v34_1;
                v0_3 = v35_1;
                v3_2 = v36_1;
            }
            v11_3.endReplaceableGroup();
            v11_3.endNode();
            v11_3.endReplaceableGroup();
            v11_3.endReplaceableGroup();
            v11_3.endReplaceableGroup();
            v11_3.endNode();
            v11_3.endReplaceableGroup();
            v11_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_7 = v0_3;
            v2_10 = v3_2;
            v3_4 = v31;
        }
        int v7_28 = v11_3.endRestartGroup();
        if (v7_28 != 0) {
            v7_28.updateScope(new com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreen$5(v1_2, v2_10, v3_4, v4_7, p39, p40));
            return;
        } else {
            return;
        }
    }

    private static final void WorkBenchScreenPreview(androidx.compose.runtime.Composer p8, int p9)
    {
        androidx.compose.runtime.Composer v5 = p8.startRestartGroup(1126381400);
        if ((p9 == 0) && (v5.getSkipping())) {
            v5.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1126381400, p9, -1, "com.yunke.helper.ui.newMain.screen.WorkBenchScreenPreview (WorkBenchScreen.kt:412)");
            }
            com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkBenchScreen(0, 0, 0, 0, v5, 0, 15);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v8_3 = v5.endRestartGroup();
        if (v8_3 != null) {
            v8_3.updateScope(new com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkBenchScreenPreview$1(p9));
            return;
        } else {
            return;
        }
    }

    private static final void WorkSectionCardPreview(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.Composer v4 = p10.startRestartGroup(1135545009);
        if ((p11 == 0) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1135545009, p11, -1, "com.yunke.helper.ui.newMain.screen.WorkSectionCardPreview (WorkBenchScreen.kt:418)");
            }
            int v1_4 = ((com.yunke.helper.ui.newMain.model.WorkSection) kotlin.collections.CollectionsKt.first(com.yunke.helper.ui.newMain.model.WorkBenchData.a.a()));
            v4.startReplaceableGroup(-483455358);
            java.util.Iterator v0_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v4, 0);
            v4.startReplaceableGroup(-1323940314);
            java.util.List v2_8 = ((androidx.compose.ui.unit.Density) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v3_3 = ((androidx.compose.ui.unit.LayoutDirection) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkSectionCardPreview$1$2$1 v5_3 = ((androidx.compose.ui.platform.ViewConfiguration) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v8_0 = v6_2.getConstructor();
            boolean v10_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
            if (v4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4.startReusableNode();
            if (!v4.getInserting()) {
                v4.useNode();
            } else {
                v4.createNode(v8_0);
            }
            v4.disableReusing();
            androidx.compose.runtime.Composer v8_1 = androidx.compose.runtime.Updater.constructor-impl(v4);
            androidx.compose.runtime.Updater.set-impl(v8_1, v0_7, v6_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_1, v2_8, v6_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_1, v3_3, v6_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_1, v5_3, v6_2.getSetViewConfiguration());
            v4.enableReusing();
            v10_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4)), v4, Integer.valueOf(0));
            v4.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkSectionHeader(v1_4, 1, com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkSectionCardPreview$1$1.a, v4, 432, 0);
            boolean v10_1 = kotlin.collections.CollectionsKt.chunked(v1_4.h(), 4);
            v4.startReplaceableGroup(1043844271);
            java.util.Iterator v0_2 = v10_1.iterator();
            int v1_0 = 0;
            while (v0_2.hasNext()) {
                java.util.List v2_1 = v0_2.next();
                int v3_0 = (v1_0 + 1);
                if (v1_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                int v1_2;
                if (v1_0 != kotlin.collections.CollectionsKt.getLastIndex(v10_1)) {
                    v1_2 = 0;
                } else {
                    v1_2 = 1;
                }
                com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkSectionRow(((java.util.List) v2_1), com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkSectionCardPreview$1$2$1.a, v1_2, v4, 56);
                v1_0 = v3_0;
            }
            v4.endReplaceableGroup();
            v4.endReplaceableGroup();
            v4.endNode();
            v4.endReplaceableGroup();
            v4.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v10_4 = v4.endRestartGroup();
        if (v10_4) {
            v10_4.updateScope(new com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkSectionCardPreview$2(p11));
            return;
        } else {
            return;
        }
    }

    private static final void WorkSectionHeader(com.yunke.helper.ui.newMain.model.WorkSection p64, boolean p65, kotlin.jvm.functions.Function0 p66, androidx.compose.runtime.Composer p67, int p68, int p69)
    {
        boolean v2_0;
        androidx.compose.runtime.Composer v12_0 = p67.startRestartGroup(462026658);
        if ((p69 & 1) == 0) {
            if ((p68 & 14) != 0) {
                v2_0 = p68;
            } else {
                boolean v2_2;
                if (!v12_0.changed(p64)) {
                    v2_2 = 2;
                } else {
                    v2_2 = 4;
                }
                v2_0 = (v2_2 | p68);
            }
        } else {
            v2_0 = (p68 | 6);
        }
        androidx.compose.ui.graphics.painter.Painter v5_1;
        androidx.compose.ui.Modifier v3_0 = (p69 & 2);
        if (v3_0 == null) {
            if ((p68 & 112) != 0) {
                v5_1 = p65;
            } else {
                String v6_8;
                v5_1 = p65;
                if (!v12_0.changed(p65)) {
                    v6_8 = 16;
                } else {
                    v6_8 = 32;
                }
                v2_0 |= v6_8;
            }
        } else {
            v2_0 |= 48;
        }
        androidx.compose.ui.Modifier v7_2;
        String v6_12 = (p69 & 4);
        if (v6_12 == null) {
            if ((p68 & 896) != 0) {
                v7_2 = p66;
            } else {
                int v8_12;
                v7_2 = p66;
                if (!v12_0.changedInstance(p66)) {
                    v8_12 = 128;
                } else {
                    v8_12 = 256;
                }
                v2_0 |= v8_12;
            }
        } else {
            v2_0 |= 384;
        }
        if (((v2_0 & 731) == 146) && (v12_0.getSkipping())) {
            v12_0.skipToGroupEnd();
            boolean v2_10 = v5_1;
            androidx.compose.ui.Modifier v3_1 = v7_2;
        } else {
            androidx.compose.ui.Modifier v3_2;
            if (v3_0 == null) {
                v3_2 = v5_1;
            } else {
                v3_2 = 0;
            }
            androidx.compose.ui.graphics.painter.Painter v5_10;
            if (v6_12 == null) {
                v5_10 = v7_2;
            } else {
                v5_10 = com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkSectionHeader$1.a;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(462026658, v2_0, -1, "com.yunke.helper.ui.newMain.screen.WorkSectionHeader (WorkBenchScreen.kt:182)");
            }
            androidx.compose.ui.Modifier v0_28 = com.yunke.helper.compose.theme.AppDimensions.a;
            String v6_22 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(v0_28.Pe(), v0_28.Pe(), 0, 0, 12, 0);
            v12_0.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v7_8 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Alignment$Companion v30 = androidx.compose.ui.Alignment.Companion;
            int v8_18 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v30.getTopStart(), 0, v12_0, 0);
            v12_0.startReplaceableGroup(-1323940314);
            int v10_15 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_16 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_0 = v14_0.getConstructor();
            float v15_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_8);
            if (v12_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_0.startReusableNode();
            if (!v12_0.getInserting()) {
                v12_0.useNode();
            } else {
                v12_0.createNode(v9_0);
            }
            v12_0.disableReusing();
            int v9_1 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
            com.yunke.helper.compose.theme.AppDimensions v66_1 = v0_28;
            androidx.compose.runtime.Updater.set-impl(v9_1, v8_18, v14_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v10_15, v14_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v11_16, v14_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v13_2, v14_0.getSetViewConfiguration());
            v12_0.enableReusing();
            v15_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
            v12_0.startReplaceableGroup(2058660585);
            float v15_1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            String v6_1 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.toolCardStroke(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v7_8, 0, 1, 0), v66_1.Se(), v66_1.Af(), v66_1.Se(), 0, 8, 0), v6_22), com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkCardBrush, 0, 0, 6, 0), 1, 0), v66_1.zf(), v66_1.Ve(), v66_1.Ig(), 0, 8, 0);
            v12_0.startReplaceableGroup(-483455358);
            int v8_5 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v9_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v8_5.getTop(), v30.getStart(), v12_0, 0);
            v12_0.startReplaceableGroup(-1323940314);
            int v10_5 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_3 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_5 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier v0_8 = v14_0.getConstructor();
            String v6_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_1);
            if (v12_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_0.startReusableNode();
            if (!v12_0.getInserting()) {
                v12_0.useNode();
            } else {
                v12_0.createNode(v0_8);
            }
            v12_0.disableReusing();
            androidx.compose.ui.Modifier v0_9 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
            androidx.compose.runtime.Updater.set-impl(v0_9, v9_4, v14_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_9, v10_5, v14_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_9, v11_3, v14_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_9, v13_5, v14_0.getSetViewConfiguration());
            v12_0.enableReusing();
            v6_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
            v12_0.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v0_13 = v30.getCenterVertically();
            v12_0.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v0_14 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v8_5.getStart(), v0_13, v12_0, 48);
            v12_0.startReplaceableGroup(-1323940314);
            boolean v1_12 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            String v6_7 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_8 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_5 = v14_0.getConstructor();
            int v10_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_8);
            if (v12_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_0.startReusableNode();
            if (!v12_0.getInserting()) {
                v12_0.useNode();
            } else {
                v12_0.createNode(v9_5);
            }
            float v15_2;
            int v65_1;
            androidx.compose.ui.Modifier v0_23;
            boolean v1_14;
            v12_0.disableReusing();
            int v9_6 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
            androidx.compose.runtime.Updater.set-impl(v9_6, v0_14, v14_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_6, v1_12, v14_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_6, v6_7, v14_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_6, v8_8, v14_0.getSetViewConfiguration());
            v12_0.enableReusing();
            v10_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
            v12_0.startReplaceableGroup(2058660585);
            v12_0.startReplaceableGroup(-1564804566);
            if (p64.g() == 0) {
                v0_23 = v5_10;
                v1_14 = v7_8;
                v65_1 = v15_1;
                v15_2 = 6;
            } else {
                v0_23 = v5_10;
                v65_1 = v15_1;
                v15_2 = 6;
                v1_14 = v7_8;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p64.g(), v12_0, 0), p64.f(), androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v7_8, v66_1.Qg(), v66_1.Pg()), 0, 0, 0, 0, v12_0, 392, 120);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v1_14, v66_1.tf()), v12_0, 6);
            }
            v12_0.endReplaceableGroup();
            androidx.compose.runtime.Composer v26 = v12_0;
            int v63 = v65_1;
            boolean v32_1 = v2_0;
            boolean v2_3 = v15_2;
            androidx.compose.material.TextKt.Text--4IGK_g(p64.f(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkTitleBrush, 0, v66_1.zg(), androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554418, 0), v26, 0, 0, 65534);
            v12_0 = v26;
            v12_0.endReplaceableGroup();
            v12_0.endNode();
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_14, v66_1.Af()), v12_0, v2_3);
            v12_0.endReplaceableGroup();
            v12_0.endNode();
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            v12_0.startReplaceableGroup(-1597736455);
            if (v3_2 != null) {
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231933, v12_0, 0), "新手指南", com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v63.align(v1_14, v30.getTopEnd()), 0, v66_1.Af(), v66_1.Se(), 0, 9, 0), v66_1.Ng(), v66_1.Mg()), v0_23, v12_0, ((v32_1 >> 3) & 112)), 0, 0, 0, 0, v12_0, 56, 120);
            }
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            v12_0.endNode();
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v2_10 = v3_2;
            v3_1 = v0_23;
        }
        String v6_18 = v12_0.endRestartGroup();
        if (v6_18 != null) {
            v6_18.updateScope(new com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkSectionHeader$3(p64, v2_10, v3_1, p68, p69));
            return;
        } else {
            return;
        }
    }

    private static final void WorkSectionRow(java.util.List p17, kotlin.jvm.functions.Function1 p18, boolean p19, androidx.compose.runtime.Composer p20, int p21)
    {
        androidx.compose.runtime.Composer v6 = p20.startRestartGroup(1802132310);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1802132310, p21, -1, "com.yunke.helper.ui.newMain.screen.WorkSectionRow (WorkBenchScreen.kt:265)");
        }
        com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkSectionRow$2 v3_11;
        if (!p19) {
            v3_11 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 0)));
        } else {
            com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkSectionRow$2 v3_12 = com.yunke.helper.compose.theme.AppDimensions.a;
            v3_11 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(0, 0, v3_12.Pe(), v3_12.Pe(), 3, 0);
        }
        com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkSectionRow$2 v3_18;
        java.util.List v4_10 = com.yunke.helper.compose.theme.AppDimensions.a;
        int v10_7 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.toolCardStroke(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v4_10.Se(), 0, v4_10.Se(), 0, 10, 0), v3_11), com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkCardBrush, 0, 0, 6, 0), 0, p19), v4_10.zf(), 0, 2, 0);
        if (!p19) {
            v3_18 = v4_10.Se();
        } else {
            v3_18 = v4_10.Ve();
        }
        com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkSectionRow$2 v3_20 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v10_7, 0, 0, 0, v3_18, 7, 0);
        java.util.List v4_12 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v4_10.nf());
        v6.startReplaceableGroup(693286680);
        java.util.List v4_13 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v4_12, androidx.compose.ui.Alignment.Companion.getTop(), v6, 6);
        v6.startReplaceableGroup(-1323940314);
        kotlin.jvm.functions.Function1 v5_12 = ((androidx.compose.ui.unit.Density) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.foundation.layout.RowScopeInstance v7_0 = ((androidx.compose.ui.unit.LayoutDirection) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.Modifier$Companion v8_2 = ((androidx.compose.ui.platform.ViewConfiguration) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.foundation.layout.RowScopeInstance v9_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v10_0 = v9_0.getConstructor();
        com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkSectionRow$2 v3_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_20);
        if (v6.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v6.startReusableNode();
        if (!v6.getInserting()) {
            v6.useNode();
        } else {
            v6.createNode(v10_0);
        }
        v6.disableReusing();
        int v10_1 = androidx.compose.runtime.Updater.constructor-impl(v6);
        androidx.compose.runtime.Updater.set-impl(v10_1, v4_13, v9_0.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v10_1, v5_12, v9_0.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v10_1, v7_0, v9_0.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v10_1, v8_2, v9_0.getSetViewConfiguration());
        v6.enableReusing();
        v3_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6)), v6, Integer.valueOf(0));
        v6.startReplaceableGroup(2058660585);
        androidx.compose.foundation.layout.RowScopeInstance v7_1 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
        v6.startReplaceableGroup(743090047);
        java.util.Iterator v13_0 = p17.iterator();
        while (v13_0.hasNext()) {
            androidx.compose.foundation.layout.RowScopeInstance v9_4 = v7_1;
            com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkToolItem(((com.yunke.helper.ui.newMain.model.WorkTool) v13_0.next()), p18, androidx.compose.foundation.layout.RowScope.weight$default(v7_1, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v6, (p21 & 112), 0);
            v7_1 = v9_4;
        }
        androidx.compose.foundation.layout.RowScopeInstance v9_1 = v7_1;
        v6.endReplaceableGroup();
        v6.startReplaceableGroup(1100572560);
        com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkSectionRow$2 v3_8 = (4 - p17.size());
        java.util.List v4_6 = 0;
        while (v4_6 < v3_8) {
            androidx.compose.foundation.layout.RowScopeInstance v7_2 = v9_1;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(v7_2, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v6, 0);
            v4_6++;
            v9_1 = v7_2;
        }
        v6.endReplaceableGroup();
        v6.endReplaceableGroup();
        v6.endNode();
        v6.endReplaceableGroup();
        v6.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v2_2 = v6.endRestartGroup();
        if (v2_2 != null) {
            v2_2.updateScope(new com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkSectionRow$2(p17, p18, p19, p21));
            return;
        } else {
            return;
        }
    }

    private static final void WorkToolItem(com.yunke.helper.ui.newMain.model.WorkTool p30, kotlin.jvm.functions.Function1 p31, androidx.compose.ui.Modifier p32, androidx.compose.runtime.Composer p33, int p34, int p35)
    {
        androidx.compose.ui.Modifier v3_0;
        int v12_1 = p33.startRestartGroup(-1072634358);
        if ((p35 & 1) == 0) {
            if ((p34 & 14) != 0) {
                v3_0 = p34;
            } else {
                androidx.compose.ui.Modifier v3_2;
                if (!v12_1.changed(p30)) {
                    v3_2 = 2;
                } else {
                    v3_2 = 4;
                }
                v3_0 = (v3_2 | p34);
            }
        } else {
            v3_0 = (p34 | 6);
        }
        if ((p35 & 2) == 0) {
            if ((p34 & 112) == 0) {
                String v5_14;
                if (!v12_1.changedInstance(p31)) {
                    v5_14 = 16;
                } else {
                    v5_14 = 32;
                }
                v3_0 |= v5_14;
            }
        } else {
            v3_0 |= 48;
        }
        int v6_14;
        String v5_16 = (p35 & 4);
        if (v5_16 == null) {
            if ((p34 & 896) != 0) {
                v6_14 = p32;
            } else {
                long v7_14;
                v6_14 = p32;
                if (!v12_1.changed(p32)) {
                    v7_14 = 128;
                } else {
                    v7_14 = 256;
                }
                v3_0 |= v7_14;
            }
        } else {
            v3_0 |= 384;
        }
        if (((v3_0 & 731) == 146) && (v12_1.getSkipping())) {
            v12_1.skipToGroupEnd();
            androidx.compose.ui.Modifier v3_5 = v6_14;
            androidx.compose.runtime.Composer v26 = v12_1;
        } else {
            androidx.compose.ui.Modifier v15;
            if (v5_16 == null) {
                v15 = v6_14;
            } else {
                v15 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1072634358, v3_0, -1, "com.yunke.helper.ui.newMain.screen.WorkToolItem (WorkBenchScreen.kt:315)");
            }
            androidx.compose.ui.Modifier v0_15 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v18_1 = com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.ToolCellShape;
            androidx.compose.ui.Modifier v3_9 = com.yunke.helper.compose.theme.AppColors.a;
            String v5_21 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v15, v0_15.Jg()), v0_15.Lg(), v18_1, 0, v3_9.R0(), v3_9.R0(), 4, 0), v18_1), v3_9.T3(), 0, 2, 0);
            int v6_17 = p30.h();
            v12_1.startReplaceableGroup(511388516);
            long v7_19 = (v12_1.changed(p31) | v12_1.changed(p30));
            int v8_0 = v12_1.rememberedValue();
            if ((v7_19 != 0) || (v8_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v8_0 = new com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkToolItem$1$1(p31, p30);
                v12_1.updateRememberedValue(v8_0);
            }
            v12_1.endReplaceableGroup();
            String v5_1 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v5_21, v6_17, 0, 0, ((kotlin.jvm.functions.Function0) v8_0), 6, 0), 0, v0_15.uf(), 1, 0);
            int v6_2 = androidx.compose.ui.Alignment.Companion.getCenterHorizontally();
            long v7_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getCenter();
            v12_1.startReplaceableGroup(-483455358);
            int v6_3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v7_4, v6_2, v12_1, 54);
            v12_1.startReplaceableGroup(-1323940314);
            long v7_8 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_8 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v9_5 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_1 = v10_1.getConstructor();
            String v5_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_1);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v11_1);
            }
            androidx.compose.ui.Modifier v0_4;
            v12_1.disableReusing();
            int v11_2 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v11_2, v6_3, v10_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_2, v7_8, v10_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_2, v8_8, v10_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_2, v9_5, v10_1.getSetViewConfiguration());
            v12_1.enableReusing();
            v5_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            long v7_10 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v32_1 = v0_15;
            androidx.compose.ui.Modifier v0_0 = v7_10;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p30.j(), v12_1, 0), p30.l(), androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v7_10, v0_15.Be()), 0, 0, 0, 0, v12_1, 392, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_0, v32_1.nf()), v12_1, 6);
            if (p30.l().length() <= 6) {
                v0_4 = p30.l();
            } else {
                androidx.compose.ui.Modifier v0_6 = kotlin.text.StringsKt.take(p30.l(), 6);
                String v5_11 = new StringBuilder();
                v5_11.append(v0_6);
                v5_11.append("…");
                v0_4 = v5_11.toString();
            }
            String v5_13 = v0_4;
            int v6_10;
            if (!p30.h()) {
                v6_10 = v3_9.J3();
            } else {
                v6_10 = v3_9.V3();
            }
            v26 = v12_1;
            androidx.compose.ui.Modifier v0_11 = v15;
            androidx.compose.material.TextKt.Text--4IGK_g(v5_13, 0, v6_10, v32_1.wg(), 0, 0, 0, v32_1.Og(), 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, v26, 12585984, 3120, 120178);
            v26.endReplaceableGroup();
            v26.endNode();
            v26.endReplaceableGroup();
            v26.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_5 = v0_11;
        }
        int v6_12 = v26.endRestartGroup();
        if (v6_12 != 0) {
            v6_12.updateScope(new com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$WorkToolItem$3(p30, p31, v3_5, p34, p35));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$WorkBenchScreenPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkBenchScreenPreview(p0, p1);
        return;
    }

    public static final synthetic void access$WorkSectionCardPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkSectionCardPreview(p0, p1);
        return;
    }

    public static final synthetic void access$WorkSectionHeader(com.yunke.helper.ui.newMain.model.WorkSection p0, boolean p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4, int p5)
    {
        com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkSectionHeader(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$WorkSectionRow(java.util.List p0, kotlin.jvm.functions.Function1 p1, boolean p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkSectionRow(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$WorkToolItem(com.yunke.helper.ui.newMain.model.WorkTool p0, kotlin.jvm.functions.Function1 p1, androidx.compose.ui.Modifier p2, androidx.compose.runtime.Composer p3, int p4, int p5)
    {
        com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkToolItem(p0, p1, p2, p3, p4, p5);
        return;
    }

    private static final androidx.compose.ui.Modifier toolCardStroke(androidx.compose.ui.Modifier p1, boolean p2, boolean p3)
    {
        return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(p1, new com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt$toolCardStroke$1(p2, p3));
    }
}
