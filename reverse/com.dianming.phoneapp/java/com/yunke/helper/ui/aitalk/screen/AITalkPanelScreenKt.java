package com.yunke.helper.ui.aitalk.screen;
public final class AITalkPanelScreenKt {
    private static final int LIST_HEIGHT_DP = 420;

    private static final void AITalkAlphaBar(float p38, kotlin.jvm.functions.Function1 p39, androidx.compose.runtime.Composer p40, int p41)
    {
        int v3_2;
        androidx.compose.runtime.Composer v9 = p40.startRestartGroup(976751647);
        if ((p41 & 14) != 0) {
            v3_2 = p41;
        } else {
            int v3_1;
            if (!v9.changed(p38)) {
                v3_1 = 2;
            } else {
                v3_1 = 4;
            }
            v3_2 = (v3_1 | p41);
        }
        if ((p41 & 112) == 0) {
            kotlin.ranges.ClosedFloatingPointRange v4_5;
            if (!v9.changedInstance(p39)) {
                v4_5 = 16;
            } else {
                v4_5 = 32;
            }
            v3_2 |= v4_5;
        }
        if (((v3_2 & 91) == 18) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
            androidx.compose.runtime.Composer v34 = v9;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(976751647, v3_2, -1, "com.yunke.helper.ui.aitalk.screen.AITalkAlphaBar (AITalkPanelScreen.kt:201)");
            }
            boolean v2_6 = androidx.compose.ui.Modifier.Companion;
            kotlin.ranges.ClosedFloatingPointRange v4_12 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_6, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 0)));
            int v5_14 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            v9.startReplaceableGroup(693286680);
            int v5_15 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v5_14, v9, 48);
            v9.startReplaceableGroup(-1323940314);
            int v7_10 = ((androidx.compose.ui.unit.Density) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_4 = ((androidx.compose.ui.unit.LayoutDirection) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_3 = ((androidx.compose.ui.platform.ViewConfiguration) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.foundation.layout.RowScopeInstance v13_2 = v11_1.getConstructor();
            kotlin.ranges.ClosedFloatingPointRange v4_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_12);
            if (v9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9.startReusableNode();
            if (!v9.getInserting()) {
                v9.useNode();
            } else {
                v9.createNode(v13_2);
            }
            v9.disableReusing();
            androidx.compose.foundation.layout.RowScopeInstance v13_3 = androidx.compose.runtime.Updater.constructor-impl(v9);
            androidx.compose.runtime.Updater.set-impl(v13_3, v5_15, v11_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_3, v7_10, v11_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_3, v8_4, v11_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_3, v10_3, v11_1.getSetViewConfiguration());
            v9.enableReusing();
            v4_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9)), v9, Integer.valueOf(0));
            v9.startReplaceableGroup(2058660585);
            v34 = v9;
            androidx.compose.material3.TextKt.Text--4IGK_g("透明度", 0, com.yunke.helper.compose.theme.AppColors.a.E3(), androidx.compose.ui.unit.TextUnitKt.getSp(11), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v34, 3462, 0, 131058);
            androidx.compose.material3.SliderKt.Slider(p38, p39, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v2_6, 1065353216, 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)), 0, 0, 0, 14, 0), 0, kotlin.ranges.RangesKt.rangeTo(1050253722, 1065353216), 0, 0, 0, 0, v9, (v3_2 & 126), 488);
            v34.endReplaceableGroup();
            v34.endNode();
            v34.endReplaceableGroup();
            v34.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_4 = v34.endRestartGroup();
        if (v2_4) {
            v2_4.updateScope(new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkAlphaBar$2(p38, p39, p41));
            return;
        } else {
            return;
        }
    }

    private static final void AITalkBall(kotlin.jvm.functions.Function0 p33, androidx.compose.runtime.Composer p34, int p35)
    {
        int v1_0;
        String v8_1 = p34.startRestartGroup(-1715160986);
        if ((p35 & 14) != 0) {
            v1_0 = p35;
        } else {
            int v1_7;
            if (!v8_1.changedInstance(p33)) {
                v1_7 = 2;
            } else {
                v1_7 = 4;
            }
            v1_0 = (v1_7 | p35);
        }
        if (((v1_0 & 11) == 2) && (v8_1.getSkipping())) {
            v8_1.skipToGroupEnd();
            androidx.compose.runtime.Composer v29 = v8_1;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1715160986, p35, -1, "com.yunke.helper.ui.aitalk.screen.AITalkBall (AITalkPanelScreen.kt:371)");
            }
            boolean v0_12 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(1110441984)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape(), 0, 0, 0, 28, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), com.yunke.helper.compose.theme.AppColors.a.I0(), 0, 2, 0), 0, 0, 0, p33, 7, 0);
            int v1_22 = androidx.compose.ui.Alignment.Companion.getCenter();
            v8_1.startReplaceableGroup(733328855);
            int v1_23 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v1_22, 0, v8_1, 6);
            v8_1.startReplaceableGroup(-1323940314);
            Integer v2_9 = ((androidx.compose.ui.unit.Density) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v5_3 = ((androidx.compose.ui.unit.LayoutDirection) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v6_3 = ((androidx.compose.ui.platform.ViewConfiguration) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v10_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v11_3 = v10_3.getConstructor();
            boolean v0_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_12);
            if (v8_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8_1.startReusableNode();
            if (!v8_1.getInserting()) {
                v8_1.useNode();
            } else {
                v8_1.createNode(v11_3);
            }
            v8_1.disableReusing();
            androidx.compose.runtime.Composer v11_0 = androidx.compose.runtime.Updater.constructor-impl(v8_1);
            androidx.compose.runtime.Updater.set-impl(v11_0, v1_23, v10_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_0, v2_9, v10_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_0, v5_3, v10_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_0, v6_3, v10_3.getSetViewConfiguration());
            v8_1.enableReusing();
            v0_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_1)), v8_1, Integer.valueOf(0));
            v8_1.startReplaceableGroup(2058660585);
            v29 = v8_1;
            androidx.compose.material3.TextKt.Text--4IGK_g("AI\n话术", 0, androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), androidx.compose.ui.unit.TextUnitKt.getSp(11), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), androidx.compose.ui.unit.TextUnitKt.getSp(14), 0, 0, 0, 0, 0, 0, v29, 3462, 6, 129522);
            v29.endReplaceableGroup();
            v29.endNode();
            v29.endReplaceableGroup();
            v29.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_5 = v29.endRestartGroup();
        if (v0_5) {
            v0_5.updateScope(new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkBall$2(p33, p35));
            return;
        } else {
            return;
        }
    }

    private static final void AITalkCard(com.yunke.helper.ui.aitalk.model.AITalkItemUiModel p39, kotlin.jvm.functions.Function1 p40, androidx.compose.runtime.Composer p41, int p42)
    {
        androidx.compose.ui.Modifier v5_5;
        String v4_8 = p41.startRestartGroup(-544985358);
        if ((p42 & 14) != 0) {
            v5_5 = p42;
        } else {
            androidx.compose.ui.Modifier v5_3;
            if (!v4_8.changed(p39)) {
                v5_3 = 2;
            } else {
                v5_3 = 4;
            }
            v5_5 = (v5_3 | p42);
        }
        if ((p42 & 112) == 0) {
            long v7_10;
            if (!v4_8.changedInstance(p40)) {
                v7_10 = 16;
            } else {
                v7_10 = 32;
            }
            v5_5 |= v7_10;
        }
        if (((v5_5 & 91) == 18) && (v4_8.getSkipping())) {
            v4_8.skipToGroupEnd();
            com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkCard$2 v25_1 = v4_8;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-544985358, v5_5, -1, "com.yunke.helper.ui.aitalk.screen.AITalkCard (AITalkPanelScreen.kt:313)");
            }
            long v9_10 = androidx.compose.ui.Modifier.Companion;
            boolean v3_18 = com.yunke.helper.compose.theme.AppColors.a;
            long v7_20 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v9_10, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)))), v3_18.P3(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)));
            v4_8.startReplaceableGroup(-483455358);
            int v10_17 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v29 = androidx.compose.ui.Alignment.Companion;
            int v11_17 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v10_17.getTop(), v29.getStart(), v4_8, 0);
            v4_8.startReplaceableGroup(-1323940314);
            int v14_9 = ((androidx.compose.ui.unit.Density) v4_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_9 = ((androidx.compose.ui.unit.LayoutDirection) v4_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v5_34 = ((androidx.compose.ui.platform.ViewConfiguration) v4_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_8 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v6_7 = v16_8.getConstructor();
            long v7_21 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_20);
            if (v4_8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_8.startReusableNode();
            if (!v4_8.getInserting()) {
                v4_8.useNode();
            } else {
                v4_8.createNode(v6_7);
            }
            v4_8.disableReusing();
            long v6_0 = androidx.compose.runtime.Updater.constructor-impl(v4_8);
            androidx.compose.runtime.Updater.set-impl(v6_0, v11_17, v16_8.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_0, v14_9, v16_8.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_0, v15_9, v16_8.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_0, v5_34, v16_8.getSetViewConfiguration());
            v4_8.enableReusing();
            v7_21.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_8)), v4_8, Integer.valueOf(0));
            v4_8.startReplaceableGroup(2058660585);
            long v7_0 = v29.getCenterVertically();
            v4_8.startReplaceableGroup(693286680);
            long v7_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v10_17.getStart(), v7_0, v4_8, 48);
            v4_8.startReplaceableGroup(-1323940314);
            long v8_8 = ((androidx.compose.ui.unit.Density) v4_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_3 = ((androidx.compose.ui.unit.LayoutDirection) v4_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) v4_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_0 = v16_8.getConstructor();
            int v14_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_10);
            if (v4_8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_8.startReusableNode();
            if (!v4_8.getInserting()) {
                v4_8.useNode();
            } else {
                v4_8.createNode(v12_0);
            }
            v4_8.disableReusing();
            int v12_1 = androidx.compose.runtime.Updater.constructor-impl(v4_8);
            androidx.compose.runtime.Updater.set-impl(v12_1, v7_1, v16_8.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v8_8, v16_8.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v10_3, v16_8.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v11_2, v16_8.getSetViewConfiguration());
            v4_8.enableReusing();
            v14_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_8)), v4_8, Integer.valueOf(0));
            v4_8.startReplaceableGroup(2058660585);
            int v10_4 = v9_10;
            com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkCard$2 v25_0 = v4_8;
            androidx.compose.ui.Modifier$Companion v30 = v10_4;
            androidx.compose.ui.text.style.TextOverflow$Companion v31 = androidx.compose.ui.text.style.TextOverflow.Companion;
            androidx.compose.runtime.ScopeUpdateScope v35 = v3_18;
            androidx.compose.material3.TextKt.Text--4IGK_g(p39.j(), androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v10_4, 1065353216, 0, 2, 0), v3_18.A3(), androidx.compose.ui.unit.TextUnitKt.getSp(13), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, v31.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, v25_0, 200064, 3120, 120784);
            androidx.compose.material3.TextKt.Text--4IGK_g(p39.i(), androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v30, androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)), 0, 0, 0, 14, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 999)))), v35.x3(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 2))), v35.E3(), androidx.compose.ui.unit.TextUnitKt.getSp(10), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_0, 3456, 0, 131056);
            v25_0.endReplaceableGroup();
            v25_0.endNode();
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            androidx.compose.material3.TextKt.Text--4IGK_g(p39.g(), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v30, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6)), 0, 0, 13, 0), v35.G3(), androidx.compose.ui.unit.TextUnitKt.getSp(12), 0, 0, 0, 0, 0, 0, androidx.compose.ui.unit.TextUnitKt.getSp(17), v31.getEllipsis-gIe3tQ8(), 0, 4, 0, 0, 0, v25_0, 3504, 3126, 119792);
            String v4_3 = v25_0;
            long v6_6 = v35.B3();
            androidx.compose.ui.Modifier v18_3 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE.align(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v30, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)), 0, 0, 13, 0), v29.getEnd()), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)))), v35.t1(), 0, 2, 0);
            v4_3.startReplaceableGroup(511388516);
            boolean v3_11 = (v4_3.changed(p40) | v4_3.changed(p39));
            androidx.compose.ui.Modifier v5_23 = v4_3.rememberedValue();
            if ((v3_11) || (v5_23 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_23 = new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkCard$1$2$1(p40, p39);
                v4_3.updateRememberedValue(v5_23);
            }
            v4_3.endReplaceableGroup();
            v25_1 = v4_3;
            androidx.compose.material3.TextKt.Text--4IGK_g("复制", androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v18_3, 0, 0, 0, ((kotlin.jvm.functions.Function0) v5_23), 7, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 14)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 5))), v6_6, androidx.compose.ui.unit.TextUnitKt.getSp(12), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_1, 3462, 0, 131056);
            v25_1.endReplaceableGroup();
            v25_1.endNode();
            v25_1.endReplaceableGroup();
            v25_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v3_17 = v25_1.endRestartGroup();
        if (v3_17) {
            v3_17.updateScope(new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkCard$2(p39, p40, p42));
            return;
        } else {
            return;
        }
    }

    private static final void AITalkHeader(boolean p32, kotlin.jvm.functions.Function0 p33, kotlin.jvm.functions.Function0 p34, kotlin.jvm.functions.Function0 p35, androidx.compose.runtime.Composer p36, int p37)
    {
        String v7_0;
        androidx.compose.runtime.ScopeUpdateScope v6_1 = p36.startRestartGroup(903969828);
        if ((p37 & 14) != 0) {
            v7_0 = p37;
        } else {
            String v7_2;
            if (!v6_1.changed(p32)) {
                v7_2 = 2;
            } else {
                v7_2 = 4;
            }
            v7_0 = (v7_2 | p37);
        }
        if ((p37 & 112) == 0) {
            Integer v9_4;
            if (!v6_1.changedInstance(p33)) {
                v9_4 = 16;
            } else {
                v9_4 = 32;
            }
            v7_0 |= v9_4;
        }
        if ((p37 & 896) == 0) {
            Integer v9_7;
            if (!v6_1.changedInstance(p34)) {
                v9_7 = 128;
            } else {
                v9_7 = 256;
            }
            v7_0 |= v9_7;
        }
        if ((p37 & 7168) == 0) {
            Integer v9_10;
            if (!v6_1.changedInstance(p35)) {
                v9_10 = 1024;
            } else {
                v9_10 = 2048;
            }
            v7_0 |= v9_10;
        }
        if (((v7_0 & 5851) == 1170) && (v6_1.getSkipping())) {
            v6_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(903969828, v7_0, -1, "com.yunke.helper.ui.aitalk.screen.AITalkHeader (AITalkPanelScreen.kt:159)");
            }
            int v12_1 = androidx.compose.ui.Modifier.Companion;
            boolean v0_20 = com.yunke.helper.compose.theme.AppColors.a;
            int v8_7 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v12_1, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(1110441984)), v0_20.x3(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 0, 2, 0);
            Integer v9_17 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            v6_1.startReplaceableGroup(693286680);
            Integer v9_18 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v9_17, v6_1, 48);
            v6_1.startReplaceableGroup(-1323940314);
            long v10_11 = ((androidx.compose.ui.unit.Density) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.foundation.layout.RowScopeInstance v11_2 = ((androidx.compose.ui.unit.LayoutDirection) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.text.font.FontWeight v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v15_0 = v14_0.getConstructor();
            int v8_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_7);
            if (v6_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6_1.startReusableNode();
            if (!v6_1.getInserting()) {
                v6_1.useNode();
            } else {
                v6_1.createNode(v15_0);
            }
            String v7_6;
            v6_1.disableReusing();
            long v15_1 = androidx.compose.runtime.Updater.constructor-impl(v6_1);
            com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkHeader$2 v36_1 = v0_20;
            androidx.compose.runtime.Updater.set-impl(v15_1, v9_18, v14_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_1, v10_11, v14_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_1, v11_2, v14_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_1, v13_2, v14_0.getSetViewConfiguration());
            v6_1.enableReusing();
            v8_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_1)), v6_1, Integer.valueOf(0));
            v6_1.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ScopeUpdateScope v27 = v6_1;
            boolean v0_10 = v7_0;
            androidx.compose.material3.TextKt.Text--4IGK_g("AI 话术", androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v12_1, 1065353216, 0, 2, 0), v36_1.A3(), androidx.compose.ui.unit.TextUnitKt.getSp(14), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27, 200070, 0, 131024);
            v6_1 = v27;
            com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.HeaderAction("透明", p33, v6_1, ((v0_10 & 112) | 6));
            if (!p32) {
                v7_6 = "收起";
            } else {
                v7_6 = "展开";
            }
            com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.HeaderAction(v7_6, p34, v6_1, ((v0_10 >> 3) & 112));
            com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.HeaderAction("×", p35, v6_1, (((v0_10 >> 6) & 112) | 6));
            v6_1.endReplaceableGroup();
            v6_1.endNode();
            v6_1.endReplaceableGroup();
            v6_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v6_2 = v6_1.endRestartGroup();
        if (v6_2 != null) {
            v6_2.updateScope(new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkHeader$2(p32, p33, p34, p35, p37));
            return;
        } else {
            return;
        }
    }

    private static final void AITalkList(androidx.paging.compose.LazyPagingItems p42, kotlin.jvm.functions.Function1 p43, androidx.compose.runtime.Composer p44, int p45)
    {
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState v2_2;
        int v15_4 = p44.startRestartGroup(332384338);
        if ((p45 & 14) != 0) {
            v2_2 = p45;
        } else {
            com.yunke.helper.compose.components.pullrefresh.PullRefreshState v2_1;
            if (!v15_4.changed(p42)) {
                v2_1 = 2;
            } else {
                v2_1 = 4;
            }
            v2_2 = (v2_1 | p45);
        }
        if ((p45 & 112) == 0) {
            androidx.compose.ui.Alignment v3_9;
            if (!v15_4.changedInstance(p43)) {
                v3_9 = 16;
            } else {
                v3_9 = 32;
            }
            v2_2 |= v3_9;
        }
        int v29;
        androidx.compose.ui.Modifier v9_5 = v2_2;
        if (((v9_5 & 91) == 18) && (v15_4.getSkipping())) {
            v15_4.skipToGroupEnd();
            v29 = v15_4;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(332384338, v9_5, -1, "com.yunke.helper.ui.aitalk.screen.AITalkList (AITalkPanelScreen.kt:226)");
            }
            androidx.compose.runtime.Composer v13_10;
            long v10_17 = p42.getLoadState().getRefresh();
            if (p42.getItemCount() != 0) {
                v13_10 = 0;
            } else {
                v13_10 = 1;
            }
            androidx.compose.ui.Alignment v1_18 = com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingPullRefreshState(p42, new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkList$1(p42), 0, v15_4, (androidx.paging.compose.LazyPagingItems.$stable | (v9_5 & 14)), 4);
            com.yunke.helper.compose.components.pullrefresh.PullRefreshState v2_12 = v1_18.a();
            androidx.compose.ui.Alignment v1_19 = v1_18.b();
            androidx.compose.ui.Alignment v3_15 = androidx.compose.ui.Modifier.Companion;
            String v8_28 = com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.pullRefresh(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_15, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 420))), v2_12);
            v15_4.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v33 = androidx.compose.ui.Alignment.Companion;
            int v14_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v33.getTopStart(), 0, v15_4, 0);
            v15_4.startReplaceableGroup(-1323940314);
            long v12_17 = ((androidx.compose.ui.unit.Density) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.foundation.layout.BoxScopeInstance v4_6 = ((androidx.compose.ui.unit.LayoutDirection) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.SkippableUpdater v5_1 = ((androidx.compose.ui.platform.ViewConfiguration) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v21_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_0 = v21_0.getConstructor();
            String v8_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_28);
            if (v15_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_4.startReusableNode();
            if (!v15_4.getInserting()) {
                v15_4.useNode();
            } else {
                v15_4.createNode(v11_0);
            }
            androidx.compose.ui.Alignment v1_7;
            v15_4.disableReusing();
            int v11_1 = androidx.compose.runtime.Updater.constructor-impl(v15_4);
            boolean v34 = v1_19;
            androidx.compose.runtime.Updater.set-impl(v11_1, v14_10, v21_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v12_17, v21_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v4_6, v21_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v5_1, v21_0.getSetViewConfiguration());
            v15_4.enableReusing();
            v8_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_4)), v15_4, Integer.valueOf(0));
            v15_4.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.BoxScopeInstance v4_1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            if ((v13_10 == null) || (!(v10_17 instanceof androidx.paging.LoadState$Loading))) {
                if ((v13_10 == null) || (!(v10_17 instanceof androidx.paging.LoadState$Error))) {
                    v1_7 = v3_15;
                    if (v13_10 == null) {
                        v15_4.startReplaceableGroup(-102991906);
                        v29 = v15_4;
                        androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_7, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 0, 2, 0), 0, androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 5, 0), 0, androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 10))), 0, 0, 0, new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkList$2$4(p42, p43, v9_5), v29, 24966, 234);
                        v29.endReplaceableGroup();
                    } else {
                        v15_4.startReplaceableGroup(-102992127);
                        com.yunke.helper.compose.components.EmptyStateKt.EmptyState("暂无话术", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v4_1.align(v1_7, v33.getTopCenter()), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 60)), 0, 0, 13, 0), 0, v15_4, 6, 4);
                        v15_4.endReplaceableGroup();
                        v29 = v15_4;
                    }
                } else {
                    v15_4.startReplaceableGroup(-102992938);
                    String v8_10 = v33.getCenterHorizontally();
                    androidx.compose.ui.Modifier v9_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getCenter();
                    long v10_7 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_15, 0, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v15_4, 0, 1), 0, 0, 0, 14, 0), 0, 0, 0, new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkList$2$2(p42), 7, 0);
                    v15_4.startReplaceableGroup(-483455358);
                    String v8_11 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v9_4, v8_10, v15_4, 54);
                    v15_4.startReplaceableGroup(-1323940314);
                    androidx.compose.ui.Modifier v9_9 = ((androidx.compose.ui.unit.Density) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                    int v11_12 = ((androidx.compose.ui.unit.LayoutDirection) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                    long v12_7 = ((androidx.compose.ui.platform.ViewConfiguration) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                    androidx.compose.runtime.Composer v13_4 = v21_0.getConstructor();
                    long v10_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_7);
                    if (v15_4.getApplier() == null) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    v15_4.startReusableNode();
                    if (!v15_4.getInserting()) {
                        v15_4.useNode();
                    } else {
                        v15_4.createNode(v13_4);
                    }
                    v15_4.disableReusing();
                    androidx.compose.runtime.Composer v13_5 = androidx.compose.runtime.Updater.constructor-impl(v15_4);
                    androidx.compose.runtime.Updater.set-impl(v13_5, v8_11, v21_0.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.set-impl(v13_5, v9_9, v21_0.getSetDensity());
                    androidx.compose.runtime.Updater.set-impl(v13_5, v11_12, v21_0.getSetLayoutDirection());
                    androidx.compose.runtime.Updater.set-impl(v13_5, v12_7, v21_0.getSetViewConfiguration());
                    v15_4.enableReusing();
                    v10_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_4)), v15_4, Integer.valueOf(0));
                    v15_4.startReplaceableGroup(2058660585);
                    androidx.compose.ui.Alignment v1_9 = com.yunke.helper.compose.theme.AppColors.a;
                    v29 = v15_4;
                    androidx.compose.material3.TextKt.Text--4IGK_g("网络异常,稍后重试", 0, v1_9.J3(), androidx.compose.ui.unit.TextUnitKt.getSp(14), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v29, 3462, 0, 131058);
                    int v16_3 = v3_15;
                    v1_7 = v16_3;
                    androidx.compose.material3.TextKt.Text--4IGK_g("点击重试", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v16_3, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 0, 0, 13, 0), v1_9.I0(), androidx.compose.ui.unit.TextUnitKt.getSp(14), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v29, 3510, 0, 131056);
                    int v15_2 = v29;
                    v15_2.endReplaceableGroup();
                    v15_2.endNode();
                    v15_2.endReplaceableGroup();
                    v15_2.endReplaceableGroup();
                    v15_2.endReplaceableGroup();
                }
            } else {
                v15_4.startReplaceableGroup(-102993425);
                androidx.compose.runtime.SkippableUpdater v5_9 = v33.getCenter();
                String v8_20 = androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_15, 0, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v15_4, 0, 1), 0, 0, 0, 14, 0);
                v15_4.startReplaceableGroup(733328855);
                androidx.compose.runtime.SkippableUpdater v5_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_9, 0, v15_4, 6);
                v15_4.startReplaceableGroup(-1323940314);
                androidx.compose.ui.Modifier v9_18 = ((androidx.compose.ui.unit.Density) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                long v10_16 = ((androidx.compose.ui.unit.LayoutDirection) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v11_15 = ((androidx.compose.ui.platform.ViewConfiguration) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                long v12_10 = v21_0.getConstructor();
                String v8_21 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_20);
                if (v15_4.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v15_4.startReusableNode();
                if (!v15_4.getInserting()) {
                    v15_4.useNode();
                } else {
                    v15_4.createNode(v12_10);
                }
                v15_4.disableReusing();
                long v12_11 = androidx.compose.runtime.Updater.constructor-impl(v15_4);
                androidx.compose.runtime.Updater.set-impl(v12_11, v5_10, v21_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v12_11, v9_18, v21_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v12_11, v10_16, v21_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v12_11, v11_15, v21_0.getSetViewConfiguration());
                v15_4.enableReusing();
                v8_21.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_4)), v15_4, Integer.valueOf(0));
                v15_4.startReplaceableGroup(2058660585);
                androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(0, com.yunke.helper.compose.theme.AppColors.a.I0(), 0, 0, 0, v15_4, 48, 29);
                v15_4.endReplaceableGroup();
                v15_4.endNode();
                v15_4.endReplaceableGroup();
                v15_4.endReplaceableGroup();
                v15_4.endReplaceableGroup();
                v1_7 = v3_15;
            }
            com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.PullRefreshIndicator-jB83MbM(v34, v2_12, v4_1.align(v1_7, v33.getTopCenter()), 0, 0, 0, v29, 0, 56);
            v29.endReplaceableGroup();
            v29.endNode();
            v29.endReplaceableGroup();
            v29.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.ui.Alignment v1_15 = v29.endRestartGroup();
        if (v1_15 != null) {
            v1_15.updateScope(new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkList$3(p42, p43, p45));
            return;
        } else {
            return;
        }
    }

    public static final void AITalkPanelRoot(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState p24, androidx.paging.compose.LazyPagingItems p25, boolean p26, kotlin.jvm.functions.Function0 p27, kotlin.jvm.functions.Function1 p28, kotlin.jvm.functions.Function1 p29, kotlin.jvm.functions.Function0 p30, androidx.compose.runtime.Composer p31, int p32)
    {
        kotlin.jvm.functions.Function1 v6_17;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "uiState");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "pagingItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "onAlphaBarToggle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "onIntent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "onCopy");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "onClose");
        int v8_0 = p31.startRestartGroup(262409180);
        if ((p32 & 14) != 0) {
            v6_17 = p32;
        } else {
            kotlin.jvm.functions.Function1 v6_20;
            if (!v8_0.changed(p24)) {
                v6_20 = 2;
            } else {
                v6_20 = 4;
            }
            v6_17 = (v6_20 | p32);
        }
        if ((p32 & 112) == 0) {
            int v9_21;
            if (!v8_0.changed(p25)) {
                v9_21 = 16;
            } else {
                v9_21 = 32;
            }
            v6_17 |= v9_21;
        }
        if ((p32 & 896) == 0) {
            int v9_25;
            if (!v8_0.changed(p26)) {
                v9_25 = 128;
            } else {
                v9_25 = 256;
            }
            v6_17 |= v9_25;
        }
        if ((p32 & 7168) == 0) {
            int v9_28;
            if (!v8_0.changedInstance(p27)) {
                v9_28 = 1024;
            } else {
                v9_28 = 2048;
            }
            v6_17 |= v9_28;
        }
        if ((57344 & p32) == 0) {
            int v9_32;
            if (!v8_0.changedInstance(p28)) {
                v9_32 = 8192;
            } else {
                v9_32 = 16384;
            }
            v6_17 |= v9_32;
        }
        if ((458752 & p32) == 0) {
            int v9_36;
            if (!v8_0.changedInstance(p29)) {
                v9_36 = 65536;
            } else {
                v9_36 = 131072;
            }
            v6_17 |= v9_36;
        }
        if ((3670016 & p32) == 0) {
            int v9_40;
            if (!v8_0.changedInstance(p30)) {
                v9_40 = 524288;
            } else {
                v9_40 = 1048576;
            }
            v6_17 |= v9_40;
        }
        androidx.compose.runtime.Composer v12_2 = v6_17;
        if (((2995931 & v12_2) == 599186) && (v8_0.getSkipping())) {
            v8_0.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(262409180, v12_2, -1, "com.yunke.helper.ui.aitalk.screen.AITalkPanelRoot (AITalkPanelScreen.kt:106)");
            }
            Object v5_33 = androidx.compose.ui.Modifier.Companion;
            v8_0.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function1 v6_0 = v8_0.changed(p24);
            int v9_0 = v8_0.rememberedValue();
            if ((v6_0 != null) || (v9_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v9_0 = new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkPanelRoot$1$1(p24);
                v8_0.updateRememberedValue(v9_0);
            }
            v8_0.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v6_4 = androidx.compose.animation.AnimationModifierKt.animateContentSize$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(v5_33, ((kotlin.jvm.functions.Function1) v9_0)), 0, 0, 3, 0);
            v8_0.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function2 v14_2 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.layout.MeasurePolicy v15_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v14_2.getTopStart(), 0, v8_0, 0);
            v8_0.startReplaceableGroup(-1323940314);
            int v9_8 = ((androidx.compose.ui.unit.Density) v8_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_3 = ((androidx.compose.ui.unit.LayoutDirection) v8_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v3_2 = ((androidx.compose.ui.platform.ViewConfiguration) v8_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v17 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v4_0 = v17.getConstructor();
            kotlin.jvm.functions.Function1 v6_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_4);
            if (v8_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8_0.startReusableNode();
            if (!v8_0.getInserting()) {
                v8_0.useNode();
            } else {
                v8_0.createNode(v4_0);
            }
            v8_0.disableReusing();
            int v4_1 = androidx.compose.runtime.Updater.constructor-impl(v8_0);
            androidx.compose.runtime.Updater.set-impl(v4_1, v15_1, v17.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v4_1, v9_8, v17.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v4_1, v13_3, v17.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v4_1, v3_2, v17.getSetViewConfiguration());
            v8_0.enableReusing();
            v6_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_0)), v8_0, Integer.valueOf(0));
            v8_0.startReplaceableGroup(2058660585);
            if ((!p24.h()) || (p24.g() != com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$CollapseMode.b)) {
                v8_0.startReplaceableGroup(-1228397477);
                int v31_1 = v12_2;
                int v4_10 = androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v5_33, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 14)))), com.yunke.helper.compose.theme.AppColors.a.G0(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 1)), androidx.compose.ui.graphics.ColorKt.Color(4292470527), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 14))));
                v8_0.startReplaceableGroup(-483455358);
                Object v5_12 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v14_2.getStart(), v8_0, 0);
                v8_0.startReplaceableGroup(-1323940314);
                kotlin.jvm.functions.Function1 v6_16 = ((androidx.compose.ui.unit.Density) v8_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v9_17 = ((androidx.compose.ui.unit.LayoutDirection) v8_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                androidx.compose.ui.platform.ViewConfiguration v11_6 = ((androidx.compose.ui.platform.ViewConfiguration) v8_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.runtime.Composer v12_0 = v17.getConstructor();
                int v4_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_10);
                if (v8_0.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v8_0.startReusableNode();
                if (!v8_0.getInserting()) {
                    v8_0.useNode();
                } else {
                    v8_0.createNode(v12_0);
                }
                v8_0.disableReusing();
                androidx.compose.runtime.Composer v12_1 = androidx.compose.runtime.Updater.constructor-impl(v8_0);
                androidx.compose.runtime.Updater.set-impl(v12_1, v5_12, v17.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v12_1, v6_16, v17.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v12_1, v9_17, v17.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v12_1, v11_6, v17.getSetViewConfiguration());
                v8_0.enableReusing();
                v4_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_0)), v8_0, Integer.valueOf(0));
                v8_0.startReplaceableGroup(2058660585);
                int v4_13 = p24.h();
                int v3_7 = (v31_1 >> 6);
                v8_0.startReplaceableGroup(1618982084);
                Object v5_21 = ((v8_0.changed(p24) | v8_0.changed(p30)) | v8_0.changed(p28));
                kotlin.jvm.functions.Function1 v6_23 = v8_0.rememberedValue();
                if ((v5_21 != null) || (v6_23 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v6_23 = new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkPanelRoot$2$2$1$1(p24, p30, p28);
                    v8_0.updateRememberedValue(v6_23);
                }
                v8_0.endReplaceableGroup();
                com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkHeader(v4_13, p27, ((kotlin.jvm.functions.Function0) v6_23), p30, v8_0, ((v3_7 & 112) | ((v31_1 >> 9) & 7168)));
                v8_0.startReplaceableGroup(-1272501794);
                if (p26) {
                    int v4_15 = p24.f();
                    v8_0.startReplaceableGroup(1157296644);
                    Object v5_28 = v8_0.changed(p28);
                    kotlin.jvm.functions.Function1 v6_26 = v8_0.rememberedValue();
                    if ((v5_28 != null) || (v6_26 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                        v6_26 = new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkPanelRoot$2$2$2$1(p28);
                        v8_0.updateRememberedValue(v6_26);
                    }
                    v8_0.endReplaceableGroup();
                    com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkAlphaBar(v4_15, ((kotlin.jvm.functions.Function1) v6_26), v8_0, 0);
                }
                v8_0.endReplaceableGroup();
                v8_0.startReplaceableGroup(-1228396388);
                if (!p24.h()) {
                    com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkList(p25, p29, v8_0, ((androidx.paging.compose.LazyPagingItems.$stable | ((v31_1 >> 3) & 14)) | ((v31_1 >> 12) & 112)));
                }
                v8_0.endReplaceableGroup();
                v8_0.endReplaceableGroup();
                v8_0.endNode();
                v8_0.endReplaceableGroup();
                v8_0.endReplaceableGroup();
                v8_0.endReplaceableGroup();
            } else {
                v8_0.startReplaceableGroup(-1228397581);
                v8_0.startReplaceableGroup(1157296644);
                int v3_17 = v8_0.changed(p28);
                int v4_20 = v8_0.rememberedValue();
                if ((v3_17 != 0) || (v4_20 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v4_20 = new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkPanelRoot$2$1$1(p28);
                    v8_0.updateRememberedValue(v4_20);
                }
                v8_0.endReplaceableGroup();
                com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkBall(((kotlin.jvm.functions.Function0) v4_20), v8_0, 0);
                v8_0.endReplaceableGroup();
            }
            v8_0.endReplaceableGroup();
            v8_0.endNode();
            v8_0.endReplaceableGroup();
            v8_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        int v9_22 = v8_0.endRestartGroup();
        if (v9_22 != 0) {
            v9_22.updateScope(new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkPanelRoot$3(p24, p25, p26, p27, p28, p29, p30, p32));
            return;
        } else {
            return;
        }
    }

    public static final void AITalkPanelScreen(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel p10, kotlin.jvm.functions.Function0 p11, androidx.compose.runtime.Composer p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "onClose");
        androidx.compose.runtime.Composer v5_1 = p12.startRestartGroup(-2117935627);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-2117935627, p13, -1, "com.yunke.helper.ui.aitalk.screen.AITalkPanelScreen (AITalkPanelScreen.kt:69)");
        }
        com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkPanelScreen$3 v12_4 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p10.d(), 0, 0, 0, v5_1, 8, 7);
        int v0_2 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p10.c(), 0, 0, 0, v5_1, 8, 7);
        androidx.paging.compose.LazyPagingItems v2_2 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(p10.b(), 0, v5_1, 8, 1);
        com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState v1_5 = androidx.paging.compose.LazyPagingItems.$stable;
        com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingRefresher(com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkPanelScreen$lambda$1(v0_2), v2_2, v5_1, (v1_5 << 3));
        v5_1.startReplaceableGroup(-492369756);
        int v0_6 = v5_1.rememberedValue();
        boolean v3_3 = androidx.compose.runtime.Composer.Companion;
        if (v0_6 == v3_3.getEmpty()) {
            v0_6 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
            v5_1.updateRememberedValue(v0_6);
        }
        v5_1.endReplaceableGroup();
        int v0_8 = ((androidx.compose.runtime.MutableState) v0_6);
        kotlin.jvm.functions.Function0 v4_3 = ((android.content.Context) v5_1.consume(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()));
        v5_1.startReplaceableGroup(1157296644);
        kotlin.jvm.functions.Function0 v7_2 = v5_1.changed(v4_3);
        androidx.compose.runtime.Composer v8_0 = v5_1.rememberedValue();
        if ((v7_2 != null) || (v8_0 == v3_3.getEmpty())) {
            v8_0 = new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkPanelScreen$onCopy$1$1(v4_3);
            v5_1.updateRememberedValue(v8_0);
        }
        v5_1.endReplaceableGroup();
        androidx.compose.runtime.Composer v8_2 = ((kotlin.jvm.functions.Function1) v8_0);
        com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkPanelScreen$3 v12_5 = com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkPanelScreen$lambda$0(v12_4);
        kotlin.jvm.functions.Function0 v4_4 = v3_3;
        boolean v3_4 = com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkPanelScreen$lambda$3(v0_8);
        v5_1.startReplaceableGroup(1157296644);
        kotlin.jvm.functions.Function1 v6_4 = v5_1.changed(v0_8);
        kotlin.jvm.functions.Function0 v7_4 = v5_1.rememberedValue();
        if ((v6_4 != null) || (v7_4 == v4_4.getEmpty())) {
            v7_4 = new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkPanelScreen$1$1(v0_8);
            v5_1.updateRememberedValue(v7_4);
        }
        v5_1.endReplaceableGroup();
        androidx.compose.runtime.Composer v8_3 = v5_1;
        com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkPanelRoot(v12_5, v2_2, v3_4, ((kotlin.jvm.functions.Function0) v7_4), new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkPanelScreen$2(p10), v8_2, p11, v8_3, ((v1_5 << 3) | ((p13 << 15) & 3670016)));
        androidx.compose.runtime.Composer v5_0 = v8_3;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v11_2 = v5_0.endRestartGroup();
        if (v11_2 != null) {
            v11_2.updateScope(new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$AITalkPanelScreen$3(p10, p11, p13));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState AITalkPanelScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState) p0.getValue());
    }

    private static final int AITalkPanelScreen$lambda$1(androidx.compose.runtime.State p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final boolean AITalkPanelScreen$lambda$3(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void AITalkPanelScreen$lambda$4(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final void HeaderAction(String p25, kotlin.jvm.functions.Function0 p26, androidx.compose.runtime.Composer p27, int p28)
    {
        com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$HeaderAction$1 v2_2;
        int v8_0 = p27.startRestartGroup(316905539);
        if ((p28 & 14) != 0) {
            v2_2 = p28;
        } else {
            com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$HeaderAction$1 v2_1;
            if (!v8_0.changed(p25)) {
                v2_1 = 2;
            } else {
                v2_1 = 4;
            }
            v2_2 = (p28 | v2_1);
        }
        if ((p28 & 112) == 0) {
            int v3_2;
            if (!v8_0.changedInstance(p26)) {
                v3_2 = 16;
            } else {
                v3_2 = 32;
            }
            v2_2 |= v3_2;
        }
        androidx.compose.runtime.Composer v21;
        long v9_0 = v2_2;
        if (((v9_0 & 91) == 18) && (v8_0.getSkipping())) {
            v8_0.skipToGroupEnd();
            v21 = v8_0;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(316905539, v9_0, -1, "com.yunke.helper.ui.aitalk.screen.HeaderAction (AITalkPanelScreen.kt:187)");
            }
            v21 = v8_0;
            androidx.compose.material3.TextKt.Text--4IGK_g(p25, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.Modifier.Companion, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)))), 0, 0, 0, p26, 7, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), com.yunke.helper.compose.theme.AppColors.a.E3(), androidx.compose.ui.unit.TextUnitKt.getSp(12), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21, ((v9_0 & 14) | 3456), 0, 131056);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_8 = v21.endRestartGroup();
        if (v1_8 != null) {
            v1_8.updateScope(new com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt$HeaderAction$1(p25, p26, p28));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$AITalkAlphaBar(float p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkAlphaBar(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$AITalkBall(kotlin.jvm.functions.Function0 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkBall(p0, p1, p2);
        return;
    }

    public static final synthetic void access$AITalkCard(com.yunke.helper.ui.aitalk.model.AITalkItemUiModel p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkCard(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$AITalkHeader(boolean p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkHeader(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$AITalkList(androidx.paging.compose.LazyPagingItems p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkList(p0, p1, p2, p3);
        return;
    }

    public static final synthetic boolean access$AITalkPanelScreen$lambda$3(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkPanelScreen$lambda$3(p0);
    }

    public static final synthetic void access$AITalkPanelScreen$lambda$4(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkPanelScreen$lambda$4(p0, p1);
        return;
    }

    public static final synthetic void access$HeaderAction(String p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.HeaderAction(p0, p1, p2, p3);
        return;
    }
}
