package com.yunke.helper.ui.floating;
public final class FloatingPanelSecondPanelKt {
    public static final String SECOND_PANEL_TAG = "second_panel";
    private static final com.yunke.helper.floating.PanelDescriptor secondPanel;

    static FloatingPanelSecondPanelKt()
    {
        com.yunke.helper.ui.floating.FloatingPanelSecondPanelKt.secondPanel = com.yunke.helper.floating.PanelDescriptorKt.panelDescriptor("second_panel", new com.yunke.helper.floating.PanelConfig(0, 0, 0, 0, 0, 0, 0, Float.valueOf(1128792064), 0, 0, 0, 0, 3885, 0), com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelSecondPanelKt.INSTANCE.getLambda-1$ui_yxz_dRelease());
        return;
    }

    private static final void SecondPanelContent(androidx.compose.runtime.Composer p36, int p37)
    {
        int v23_0;
        String v2_6 = p36.startRestartGroup(-910692288);
        if ((p37 == 0) && (v2_6.getSkipping())) {
            v2_6.skipToGroupEnd();
            v23_0 = v2_6;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-910692288, p37, -1, "com.yunke.helper.ui.floating.SecondPanelContent (FloatingPanelSecondPanel.kt:45)");
            }
            v2_6.startReplaceableGroup(-492369756);
            long v1_4 = v2_6.rememberedValue();
            androidx.compose.runtime.Composer$Companion v27 = androidx.compose.runtime.Composer.Companion;
            if (v1_4 == v27.getEmpty()) {
                v1_4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(0), 0, 2, 0);
                v2_6.updateRememberedValue(v1_4);
            }
            v2_6.endReplaceableGroup();
            long v1_11 = ((androidx.compose.runtime.MutableState) v1_4);
            androidx.compose.ui.Modifier v3_11 = androidx.compose.ui.Modifier.Companion;
            int v9_10 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_11, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)))), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 14)));
            long v11_12 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)));
            v2_6.startReplaceableGroup(-483455358);
            long v11_13 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v11_12, androidx.compose.ui.Alignment.Companion.getStart(), v2_6, 6);
            v2_6.startReplaceableGroup(-1323940314);
            int v13_14 = ((androidx.compose.ui.unit.Density) v2_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v15_9 = ((androidx.compose.ui.unit.LayoutDirection) v2_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v4_14 = ((androidx.compose.ui.platform.ViewConfiguration) v2_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            String v5_4 = v16_3.getConstructor();
            int v9_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_10);
            if (v2_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_6.startReusableNode();
            if (!v2_6.getInserting()) {
                v2_6.useNode();
            } else {
                v2_6.createNode(v5_4);
            }
            v2_6.disableReusing();
            String v5_0 = androidx.compose.runtime.Updater.constructor-impl(v2_6);
            androidx.compose.runtime.Updater.set-impl(v5_0, v11_13, v16_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_0, v13_14, v16_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_0, v15_9, v16_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_0, v4_14, v16_3.getSetViewConfiguration());
            v2_6.enableReusing();
            v9_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_6)), v2_6, Integer.valueOf(0));
            v2_6.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppColors v28 = com.yunke.helper.compose.theme.AppColors.a;
            int v23_1 = v2_6;
            boolean v0_1 = v3_11;
            com.yunke.helper.ui.floating.FloatingPanelSecondPanelKt$SecondPanelContent$2 v29_1 = v1_11;
            androidx.compose.material.TextKt.Text--4IGK_g("第二面板（通用性验收）", 0, v28.A3(), androidx.compose.ui.unit.TextUnitKt.getSp(13), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v23_1, 3462, 0, 131058);
            String v2_1 = v23_1;
            androidx.compose.ui.Modifier v3_3 = com.yunke.helper.ui.floating.FloatingPanelSecondPanelKt.SecondPanelContent$lambda$1(v29_1);
            long v4_8 = new StringBuilder();
            v4_8.append("点击次数：");
            v4_8.append(v3_3);
            androidx.compose.ui.Modifier v3_4 = v4_8.toString();
            long v6_5 = androidx.compose.ui.unit.TextUnitKt.getSp(12);
            long v4_9 = v28.B3();
            long v15_2 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(v0_1, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 6)))), v28.t1(), 0, 2, 0);
            v2_1.startReplaceableGroup(1157296644);
            int v8_4 = v29_1;
            int v9_3 = v2_1.changed(v8_4);
            int v10_2 = v2_1.rememberedValue();
            if ((v9_3 != 0) || (v10_2 == v27.getEmpty())) {
                v10_2 = new com.yunke.helper.ui.floating.FloatingPanelSecondPanelKt$SecondPanelContent$1$1$1(v8_4);
                v2_1.updateRememberedValue(v10_2);
            }
            v2_1.endReplaceableGroup();
            v23_0 = v2_1;
            androidx.compose.material.TextKt.Text--4IGK_g(v3_4, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v15_2, 0, 0, 0, ((kotlin.jvm.functions.Function0) v10_2), 7, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), v4_9, v6_5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v23_0, 3456, 0, 131056);
            androidx.compose.material.TextKt.Text--4IGK_g("× 轻关", androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v0_1, 0, 0, 0, com.yunke.helper.ui.floating.FloatingPanelSecondPanelKt$SecondPanelContent$1$2.a, 7, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 2)), 1, 0), v28.E3(), androidx.compose.ui.unit.TextUnitKt.getSp(12), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v23_0, 3462, 0, 131056);
            v23_0.endReplaceableGroup();
            v23_0.endNode();
            v23_0.endReplaceableGroup();
            v23_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_4 = v23_0.endRestartGroup();
        if (v0_4) {
            v0_4.updateScope(new com.yunke.helper.ui.floating.FloatingPanelSecondPanelKt$SecondPanelContent$2(p37));
            return;
        } else {
            return;
        }
    }

    private static final int SecondPanelContent$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void SecondPanelContent$lambda$2(androidx.compose.runtime.MutableState p0, int p1)
    {
        p0.setValue(Integer.valueOf(p1));
        return;
    }

    public static final synthetic void access$SecondPanelContent(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.floating.FloatingPanelSecondPanelKt.SecondPanelContent(p0, p1);
        return;
    }

    public static final synthetic int access$SecondPanelContent$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.floating.FloatingPanelSecondPanelKt.SecondPanelContent$lambda$1(p0);
    }

    public static final synthetic void access$SecondPanelContent$lambda$2(androidx.compose.runtime.MutableState p0, int p1)
    {
        com.yunke.helper.ui.floating.FloatingPanelSecondPanelKt.SecondPanelContent$lambda$2(p0, p1);
        return;
    }

    public static final com.yunke.helper.floating.PanelDescriptor getSecondPanel()
    {
        return com.yunke.helper.ui.floating.FloatingPanelSecondPanelKt.secondPanel;
    }
}
