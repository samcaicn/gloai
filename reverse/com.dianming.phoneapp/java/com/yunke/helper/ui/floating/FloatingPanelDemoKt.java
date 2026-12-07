package com.yunke.helper.ui.floating;
public final class FloatingPanelDemoKt {
    private static final float DEMO_HEADER_HEIGHT_DP = 16944;
    public static final String DEMO_PANEL_TAG = "demo_panel";
    private static final com.yunke.helper.floating.PanelDescriptor demoPanel;

    static FloatingPanelDemoKt()
    {
        com.yunke.helper.ui.floating.FloatingPanelDemoKt.demoPanel = com.yunke.helper.floating.PanelDescriptorKt.panelDescriptor("demo_panel", new com.yunke.helper.floating.PanelConfig(0, 0, 0, 0, Float.valueOf(1110441984), 0, 0, 0, 0, Integer.valueOf(32), 0, 0, 3567, 0), com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoKt.INSTANCE.getLambda-1$ui_yxz_dRelease());
        return;
    }

    private static final void DemoPanelButton(String p26, kotlin.jvm.functions.Function0 p27, androidx.compose.runtime.Composer p28, int p29)
    {
        long v2_2;
        int v8_1 = p28.startRestartGroup(1312411690);
        if ((p29 & 14) != 0) {
            v2_2 = p29;
        } else {
            long v2_1;
            if (!v8_1.changed(p26)) {
                v2_1 = 2;
            } else {
                v2_1 = 4;
            }
            v2_2 = (p29 | v2_1);
        }
        if ((p29 & 112) == 0) {
            androidx.compose.runtime.SkippableUpdater v3_8;
            if (!v8_1.changedInstance(p27)) {
                v3_8 = 16;
            } else {
                v3_8 = 32;
            }
            v2_2 |= v3_8;
        }
        androidx.compose.runtime.Composer v21_0;
        long v9_1 = v2_2;
        if (((v9_1 & 91) == 18) && (v8_1.getSkipping())) {
            v8_1.skipToGroupEnd();
            v21_0 = v8_1;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1312411690, v9_1, -1, "com.yunke.helper.ui.floating.DemoPanelButton (FloatingPanelDemo.kt:131)");
            }
            boolean v1_12 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.Modifier.Companion, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)))), androidx.compose.ui.graphics.Color.copy-wmQWz5c$default(androidx.compose.ui.graphics.ColorKt.Color(4283852799), 1036831949, 0, 0, 0, 14, 0), 0, 2, 0), 0, 0, 0, p27, 7, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 14)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 7)));
            androidx.compose.runtime.SkippableUpdater v3_15 = androidx.compose.ui.Alignment.Companion.getCenter();
            v8_1.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v3_16 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_15, 0, v8_1, 6);
            v8_1.startReplaceableGroup(-1323940314);
            long v4_11 = ((androidx.compose.ui.unit.Density) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_0 = ((androidx.compose.ui.unit.LayoutDirection) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_2 = ((androidx.compose.ui.platform.ViewConfiguration) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v10_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_0 = v10_0.getConstructor();
            boolean v1_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_12);
            if (v8_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8_1.startReusableNode();
            if (!v8_1.getInserting()) {
                v8_1.useNode();
            } else {
                v8_1.createNode(v11_0);
            }
            v8_1.disableReusing();
            int v11_1 = androidx.compose.runtime.Updater.constructor-impl(v8_1);
            androidx.compose.runtime.Updater.set-impl(v11_1, v3_16, v10_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v4_11, v10_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v6_0, v10_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v7_2, v10_0.getSetViewConfiguration());
            v8_1.enableReusing();
            v1_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_1)), v8_1, Integer.valueOf(0));
            v8_1.startReplaceableGroup(2058660585);
            v21_0 = v8_1;
            androidx.compose.material.TextKt.Text--4IGK_g(p26, 0, androidx.compose.ui.graphics.ColorKt.Color(4283852799), androidx.compose.ui.unit.TextUnitKt.getSp(12), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21_0, ((v9_1 & 14) | 3456), 0, 131058);
            v21_0.endReplaceableGroup();
            v21_0.endNode();
            v21_0.endReplaceableGroup();
            v21_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_7 = v21_0.endRestartGroup();
        if (v1_7) {
            v1_7.updateScope(new com.yunke.helper.ui.floating.FloatingPanelDemoKt$DemoPanelButton$2(p26, p27, p29));
            return;
        } else {
            return;
        }
    }

    public static final void DemoPanelContent(androidx.compose.runtime.Composer p44, int p45)
    {
        int v2_4 = p44.startRestartGroup(75764940);
        if ((p45 == 0) && (v2_4.getSkipping())) {
            v2_4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(75764940, p45, -1, "com.yunke.helper.ui.floating.DemoPanelContent (FloatingPanelDemo.kt:52)");
            }
            com.yunke.helper.ui.floating.FloatingPanelDemoKt$DemoPanelContent$1$1$3$2 v1_3 = ((com.yunke.helper.floating.PanelWindowHandle) v2_4.consume(com.yunke.helper.floating.PanelWindowHandleKt.getLocalFloatingPanelWindow()));
            v2_4.startReplaceableGroup(-492369756);
            int v3_3 = v2_4.rememberedValue();
            androidx.compose.runtime.Composer$Companion v27 = androidx.compose.runtime.Composer.Companion;
            if (v3_3 == v27.getEmpty()) {
                v3_3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
                v2_4.updateRememberedValue(v3_3);
            }
            v2_4.endReplaceableGroup();
            int v3_11 = ((androidx.compose.runtime.MutableState) v3_3);
            androidx.compose.ui.unit.LayoutDirection v4_12 = androidx.compose.ui.Modifier.Companion;
            int v8_13 = androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_12, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 14)))), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 1)), androidx.compose.ui.graphics.ColorKt.Color(4292470527), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 14))));
            v2_4.startReplaceableGroup(-483455358);
            int v10_6 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v28 = androidx.compose.ui.Alignment.Companion;
            int v11_14 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v10_6.getTop(), v28.getStart(), v2_4, 0);
            v2_4.startReplaceableGroup(-1323940314);
            int v14_12 = ((androidx.compose.ui.unit.Density) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_8 = ((androidx.compose.ui.unit.LayoutDirection) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_13 = ((androidx.compose.ui.platform.ViewConfiguration) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v29 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v6_0 = v29.getConstructor();
            int v8_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_13);
            if (v2_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_4.startReusableNode();
            if (!v2_4.getInserting()) {
                v2_4.useNode();
            } else {
                v2_4.createNode(v6_0);
            }
            v2_4.disableReusing();
            androidx.compose.runtime.Composer v6_1 = androidx.compose.runtime.Updater.constructor-impl(v2_4);
            androidx.compose.runtime.Updater.set-impl(v6_1, v11_14, v29.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_1, v14_12, v29.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_1, v15_8, v29.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_1, v5_13, v29.getSetViewConfiguration());
            v2_4.enableReusing();
            v8_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_4)), v2_4, Integer.valueOf(0));
            v2_4.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.floating.FloatingPanelDemoKt.DemoPanelHeader(v2_4, 0);
            androidx.compose.runtime.Composer v6_6 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(v4_12, androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)));
            kotlin.jvm.functions.Function2 v7_7 = v10_6.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)));
            v2_4.startReplaceableGroup(-483455358);
            kotlin.jvm.functions.Function2 v7_8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v7_7, v28.getStart(), v2_4, 6);
            v2_4.startReplaceableGroup(-1323940314);
            int v8_4 = ((androidx.compose.ui.unit.Density) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_2 = ((androidx.compose.ui.unit.LayoutDirection) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_2 = ((androidx.compose.ui.platform.ViewConfiguration) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_0 = v29.getConstructor();
            androidx.compose.runtime.Composer v6_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_6);
            if (v2_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_4.startReusableNode();
            if (!v2_4.getInserting()) {
                v2_4.useNode();
            } else {
                v2_4.createNode(v15_0);
            }
            v2_4.disableReusing();
            int v15_1 = androidx.compose.runtime.Updater.constructor-impl(v2_4);
            androidx.compose.runtime.Updater.set-impl(v15_1, v7_8, v29.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_1, v8_4, v29.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_1, v11_2, v29.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_1, v14_2, v29.getSetViewConfiguration());
            v2_4.enableReusing();
            v6_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_4)), v2_4, Integer.valueOf(0));
            v2_4.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_12, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 90))), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)))), androidx.compose.ui.graphics.ColorKt.Color(4283852799), 0, 2, 0), v2_4, 0);
            androidx.compose.runtime.MutableState v37 = v3_11;
            int v23_2 = v2_4;
            com.yunke.helper.ui.floating.FloatingPanelDemoKt$DemoPanelContent$2 v44_1 = v1_3;
            com.yunke.helper.ui.floating.FloatingPanelDemoKt$DemoPanelContent$1$1$3$2 v1_4 = v4_12;
            androidx.compose.foundation.layout.Arrangement v41 = v10_6;
            androidx.compose.material.TextKt.Text--4IGK_g("拖顶部标题栏移动窗口，松手吸附边缘；杀进程重开位置还原", 0, androidx.compose.ui.graphics.ColorKt.Color(4284252605), androidx.compose.ui.unit.TextUnitKt.getSp(11), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v23_2, 3462, 0, 131058);
            int v2_2 = v23_2;
            int v3_5 = com.yunke.helper.ui.floating.FloatingPanelDemoKt.DemoPanelContent$lambda$1(v37);
            v2_2.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function2 v9_8 = v37;
            androidx.compose.ui.unit.LayoutDirection v4_4 = v2_2.changed(v9_8);
            androidx.compose.ui.platform.ViewConfiguration v5_4 = v2_2.rememberedValue();
            if ((v4_4 != null) || (v5_4 == v27.getEmpty())) {
                v5_4 = new com.yunke.helper.ui.floating.FloatingPanelDemoKt$DemoPanelContent$1$1$1$1(v9_8);
                v2_2.updateRememberedValue(v5_4);
            }
            v2_2.endReplaceableGroup();
            int v22_3 = v2_2;
            androidx.compose.material.TextFieldKt.TextField(v3_5, ((kotlin.jvm.functions.Function1) v5_4), androidx.compose.ui.focus.FocusChangedModifierKt.onFocusChanged(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_4, 0, 1, 0), new com.yunke.helper.ui.floating.FloatingPanelDemoKt$DemoPanelContent$1$1$2(v44_1)), 0, 0, 0, 0, com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoKt.INSTANCE.getLambda-2$ui_yxz_dRelease(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v22_3, 12582912, 0, 1048440);
            v2_4 = v22_3;
            boolean v0_5 = v41.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)));
            v2_4.startReplaceableGroup(693286680);
            boolean v0_6 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v0_5, v28.getTop(), v2_4, 6);
            v2_4.startReplaceableGroup(-1323940314);
            int v3_15 = ((androidx.compose.ui.unit.Density) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v4_14 = ((androidx.compose.ui.unit.LayoutDirection) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_10 = ((androidx.compose.ui.platform.ViewConfiguration) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v6_12 = v29.getConstructor();
            com.yunke.helper.ui.floating.FloatingPanelDemoKt$DemoPanelContent$1$1$3$2 v1_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_4);
            if (v2_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_4.startReusableNode();
            if (!v2_4.getInserting()) {
                v2_4.useNode();
            } else {
                v2_4.createNode(v6_12);
            }
            v2_4.disableReusing();
            androidx.compose.runtime.Composer v6_14 = androidx.compose.runtime.Updater.constructor-impl(v2_4);
            androidx.compose.runtime.Updater.set-impl(v6_14, v0_6, v29.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_14, v3_15, v29.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_14, v4_14, v29.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_14, v5_10, v29.getSetViewConfiguration());
            v2_4.enableReusing();
            v1_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_4)), v2_4, Integer.valueOf(0));
            v2_4.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.floating.FloatingPanelDemoKt.DemoPanelButton("轻关", com.yunke.helper.ui.floating.FloatingPanelDemoKt$DemoPanelContent$1$1$3$1.a, v2_4, 54);
            com.yunke.helper.ui.floating.FloatingPanelDemoKt.DemoPanelButton("彻底销毁", com.yunke.helper.ui.floating.FloatingPanelDemoKt$DemoPanelContent$1$1$3$2.a, v2_4, 54);
            v2_4.endReplaceableGroup();
            v2_4.endNode();
            v2_4.endReplaceableGroup();
            v2_4.endReplaceableGroup();
            v2_4.endReplaceableGroup();
            v2_4.endNode();
            v2_4.endReplaceableGroup();
            v2_4.endReplaceableGroup();
            v2_4.endReplaceableGroup();
            v2_4.endNode();
            v2_4.endReplaceableGroup();
            v2_4.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_16 = v2_4.endRestartGroup();
        if (v0_16) {
            v0_16.updateScope(new com.yunke.helper.ui.floating.FloatingPanelDemoKt$DemoPanelContent$2(p45));
            return;
        } else {
            return;
        }
    }

    private static final String DemoPanelContent$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final void DemoPanelContent$lambda$2(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final void DemoPanelHeader(androidx.compose.runtime.Composer p30, int p31)
    {
        com.yunke.helper.ui.floating.FloatingPanelDemoKt$DemoPanelHeader$2 v23;
        String v2_5 = p30.startRestartGroup(-2109732174);
        if ((p31 == 0) && (v2_5.getSkipping())) {
            v2_5.skipToGroupEnd();
            v23 = v2_5;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2109732174, p31, -1, "com.yunke.helper.ui.floating.DemoPanelHeader (FloatingPanelDemo.kt:103)");
            }
            androidx.compose.ui.Modifier v5_4 = androidx.compose.ui.Modifier.Companion;
            boolean v1_12 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v5_4, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 44))), androidx.compose.ui.graphics.ColorKt.Color(4293850623), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 14)), 0, 2, 0);
            androidx.compose.ui.Modifier v3_12 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            v2_5.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v3_13 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v3_12, v2_5, 48);
            v2_5.startReplaceableGroup(-1323940314);
            long v4_12 = ((androidx.compose.ui.unit.Density) v2_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            float v7_12 = ((androidx.compose.ui.unit.LayoutDirection) v2_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_7 = ((androidx.compose.ui.platform.ViewConfiguration) v2_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_4 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_4 = v9_4.getConstructor();
            boolean v1_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_12);
            if (v2_5.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_5.startReusableNode();
            if (!v2_5.getInserting()) {
                v2_5.useNode();
            } else {
                v2_5.createNode(v10_4);
            }
            v2_5.disableReusing();
            int v10_5 = androidx.compose.runtime.Updater.constructor-impl(v2_5);
            androidx.compose.runtime.Updater.set-impl(v10_5, v3_13, v9_4.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_5, v4_12, v9_4.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_5, v7_12, v9_4.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_5, v8_7, v9_4.getSetViewConfiguration());
            v2_5.enableReusing();
            v1_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_5)), v2_5, Integer.valueOf(0));
            v2_5.startReplaceableGroup(2058660585);
            long v6_0 = v5_4;
            androidx.compose.ui.Modifier$Companion v27 = v6_0;
            v23 = v2_5;
            androidx.compose.material.TextKt.Text--4IGK_g("演示悬浮面板", androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v6_0, 1065353216, 0, 2, 0), com.yunke.helper.compose.theme.AppColors.a.A3(), androidx.compose.ui.unit.TextUnitKt.getSp(14), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v23, 200070, 0, 131024);
            androidx.compose.material.TextKt.Text--4IGK_g("×", androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v27, 0, 0, 0, com.yunke.helper.ui.floating.FloatingPanelDemoKt$DemoPanelHeader$1$1.a, 7, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), androidx.compose.ui.graphics.ColorKt.Color(4284252605), androidx.compose.ui.unit.TextUnitKt.getSp(16), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v23, 3462, 0, 131056);
            v23.endReplaceableGroup();
            v23.endNode();
            v23.endReplaceableGroup();
            v23.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_9 = v23.endRestartGroup();
        if (v1_9) {
            v1_9.updateScope(new com.yunke.helper.ui.floating.FloatingPanelDemoKt$DemoPanelHeader$2(p31));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$DemoPanelButton(String p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.floating.FloatingPanelDemoKt.DemoPanelButton(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$DemoPanelContent$lambda$2(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.ui.floating.FloatingPanelDemoKt.DemoPanelContent$lambda$2(p0, p1);
        return;
    }

    public static final synthetic void access$DemoPanelHeader(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.floating.FloatingPanelDemoKt.DemoPanelHeader(p0, p1);
        return;
    }

    public static final com.yunke.helper.floating.PanelDescriptor getDemoPanel()
    {
        return com.yunke.helper.ui.floating.FloatingPanelDemoKt.demoPanel;
    }
}
