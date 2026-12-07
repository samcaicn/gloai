package com.yunke.helper.assistreply.screen;
public final class AssistPanelScreenKt {
    private static final int RENDER_LIMIT = 30;
    private static final float SLIDE_TRIGGER_DISTANCE;

    static AssistPanelScreenKt()
    {
        com.yunke.helper.assistreply.screen.AssistPanelScreenKt.SLIDE_TRIGGER_DISTANCE = androidx.compose.ui.unit.Dp.constructor-impl(((float) 24));
        return;
    }

    private static final void AssistAlphaBar(float p38, kotlin.jvm.functions.Function1 p39, androidx.compose.runtime.Composer p40, int p41)
    {
        int v3_0;
        androidx.compose.runtime.Composer v9 = p40.startRestartGroup(191467756);
        if ((p41 & 14) != 0) {
            v3_0 = p41;
        } else {
            int v3_2;
            if (!v9.changed(p38)) {
                v3_2 = 2;
            } else {
                v3_2 = 4;
            }
            v3_0 = (v3_2 | p41);
        }
        if ((p41 & 112) == 0) {
            int v5_12;
            if (!v9.changedInstance(p39)) {
                v5_12 = 16;
            } else {
                v5_12 = 32;
            }
            v3_0 |= v5_12;
        }
        if (((v3_0 & 91) == 18) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
            androidx.compose.runtime.Composer v34 = v9;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(191467756, v3_0, -1, "com.yunke.helper.assistreply.screen.AssistAlphaBar (AssistPanelScreen.kt:337)");
            }
            boolean v2_6 = androidx.compose.ui.Modifier.Companion;
            kotlin.ranges.ClosedFloatingPointRange v4_3 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_6, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 0, 2, 0);
            int v5_20 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            v9.startReplaceableGroup(693286680);
            int v5_21 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v5_20, v9, 48);
            v9.startReplaceableGroup(-1323940314);
            int v6_13 = ((androidx.compose.ui.unit.Density) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_5 = ((androidx.compose.ui.unit.LayoutDirection) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_6 = ((androidx.compose.ui.platform.ViewConfiguration) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_1 = v10_1.getConstructor();
            kotlin.ranges.ClosedFloatingPointRange v4_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_3);
            if (v9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9.startReusableNode();
            if (!v9.getInserting()) {
                v9.useNode();
            } else {
                v9.createNode(v11_1);
            }
            v9.disableReusing();
            int v11_2 = androidx.compose.runtime.Updater.constructor-impl(v9);
            androidx.compose.runtime.Updater.set-impl(v11_2, v5_21, v10_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_2, v6_13, v10_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_2, v7_5, v10_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_2, v8_6, v10_1.getSetViewConfiguration());
            v9.enableReusing();
            v4_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9)), v9, Integer.valueOf(0));
            v9.startReplaceableGroup(2058660585);
            v34 = v9;
            androidx.compose.material3.TextKt.Text--4IGK_g("透明度", 0, com.yunke.helper.assistreply.screen.AssistPanelTokens.a.K(), androidx.compose.ui.unit.TextUnitKt.getSp(11), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v34, 3462, 0, 131058);
            androidx.compose.material3.SliderKt.Slider(p38, p39, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v2_6, 1065353216, 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)), 0, 0, 0, 14, 0), 0, kotlin.ranges.RangesKt.rangeTo(1050253722, 1065353216), 0, 0, 0, 0, v9, (v3_0 & 126), 488);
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
            v2_4.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$a(p38, p39, p41));
            return;
        } else {
            return;
        }
    }

    public static final void AssistEmptyState(androidx.compose.runtime.Composer p58, int p59)
    {
        androidx.compose.runtime.Composer v23_0;
        int v9_1 = p58.startRestartGroup(536580812);
        if ((p59 == 0) && (v9_1.getSkipping())) {
            v9_1.skipToGroupEnd();
            v23_0 = v9_1;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(536580812, p59, -1, "com.yunke.helper.assistreply.screen.AssistEmptyState (AssistPanelScreen.kt:289)");
            }
            boolean v1_1 = androidx.compose.ui.Modifier.Companion;
            String v2_17 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_1, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 300))), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)), 2, 0);
            v9_1.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v3_21 = androidx.compose.ui.Alignment.Companion;
            long v4_15 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_21.getTopStart(), 0, v9_1, 0);
            v9_1.startReplaceableGroup(-1323940314);
            int v7_12 = ((androidx.compose.ui.unit.Density) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_10 = ((androidx.compose.ui.unit.LayoutDirection) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_4 = ((androidx.compose.ui.platform.ViewConfiguration) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v11_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v15_11 = v11_2.getConstructor();
            String v2_19 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_17);
            if (v9_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_1.startReusableNode();
            if (!v9_1.getInserting()) {
                v9_1.useNode();
            } else {
                v9_1.createNode(v15_11);
            }
            v9_1.disableReusing();
            long v15_12 = androidx.compose.runtime.Updater.constructor-impl(v9_1);
            androidx.compose.runtime.Updater.set-impl(v15_12, v4_15, v11_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_12, v7_12, v11_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_12, v8_10, v11_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_12, v10_4, v11_2.getSetViewConfiguration());
            v9_1.enableReusing();
            v2_19.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_1)), v9_1, Integer.valueOf(0));
            v9_1.startReplaceableGroup(2058660585);
            int v25_0 = com.yunke.helper.assistreply.screen.AssistPanelTokens.a;
            long v4_6 = androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_1, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), 0, v25_0.c(), v25_0.c(), 4, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)))), v25_0.e(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 1)), v25_0.v(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))));
            androidx.compose.ui.Modifier v3_1 = v3_21.getCenterHorizontally();
            int v5_3 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getCenter();
            v9_1.startReplaceableGroup(-483455358);
            androidx.compose.ui.Modifier v3_2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v5_3, v3_1, v9_1, 54);
            v9_1.startReplaceableGroup(-1323940314);
            int v5_6 = ((androidx.compose.ui.unit.Density) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v6_2 = ((androidx.compose.ui.unit.LayoutDirection) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_7 = ((androidx.compose.ui.platform.ViewConfiguration) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_4 = v11_2.getConstructor();
            long v4_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_6);
            if (v9_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_1.startReusableNode();
            if (!v9_1.getInserting()) {
                v9_1.useNode();
            } else {
                v9_1.createNode(v8_4);
            }
            v9_1.disableReusing();
            int v8_5 = androidx.compose.runtime.Updater.constructor-impl(v9_1);
            androidx.compose.runtime.Updater.set-impl(v8_5, v3_2, v11_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_5, v5_6, v11_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_5, v6_2, v11_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_5, v7_7, v11_2.getSetViewConfiguration());
            v9_1.enableReusing();
            v4_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_1)), v9_1, Integer.valueOf(0));
            v9_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231337, v9_1, 0), 0, androidx.compose.foundation.layout.AspectRatioKt.aspectRatio$default(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v1_1, androidx.compose.ui.unit.Dp.constructor-impl(1127612416)), 1068375003, 0, 2, 0), 0, 0, 0, 0, v9_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 24))), v9_1, 6);
            androidx.compose.ui.text.TextStyle v22 = new androidx.compose.ui.text.TextStyle;
            v22(v25_0.f(), 0, androidx.compose.ui.unit.TextUnitKt.getSp(12), 0, 0, 0, 0, 0, androidx.compose.ui.unit.TextUnitKt.getSp(1), 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.unit.TextUnitKt.getSp(21), 0, 0, 0, 0, 0, 0, 33292026, 0);
            v23_0 = v9_1;
            androidx.compose.material3.TextKt.Text--4IGK_g("对话有新进展后，建议会出现在这里", androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v1_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 24)), 0, 2, 0), 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, v22, v23_0, 54, 0, 65020);
            v23_0.endReplaceableGroup();
            v23_0.endNode();
            v23_0.endReplaceableGroup();
            v23_0.endReplaceableGroup();
            v23_0.endReplaceableGroup();
            v23_0.endNode();
            v23_0.endReplaceableGroup();
            v23_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_4 = v23_0.endRestartGroup();
        if (v1_4) {
            v1_4.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$b(p59));
            return;
        } else {
            return;
        }
    }

    public static final void AssistPanelCardSurface(kotlin.jvm.functions.Function2 p11, androidx.compose.runtime.Composer p12, int p13)
    {
        int v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "content");
        androidx.compose.runtime.ScopeUpdateScope v12_2 = p12.startRestartGroup(1483456025);
        if ((p13 & 14) != 0) {
            v1_2 = p13;
        } else {
            int v1_1;
            if (!v12_2.changedInstance(p11)) {
                v1_1 = 2;
            } else {
                v1_1 = 4;
            }
            v1_2 = (v1_1 | p13);
        }
        if (((v1_2 & 11) == 2) && (v12_2.getSkipping())) {
            v12_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1483456025, v1_2, -1, "com.yunke.helper.assistreply.screen.AssistPanelCardSurface (AssistPanelScreen.kt:177)");
            }
            boolean v0_13 = ((android.view.View) v12_2.consume(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView())).getResources().getDisplayMetrics();
            if (com.yunke.helper.assistreply.AssistReplyManager.a.i0()) {
                Integer v3_13 = v0_13.widthPixels;
                boolean v0_14 = v0_13.density;
                int v4_3 = new StringBuilder();
                v4_3.append("AssistReply [PANEL] cardWidth=windowFullWidth screenPx=");
                v4_3.append(v3_13);
                v4_3.append(" density=");
                v4_3.append(v0_14);
                com.yunke.util.j.d(v4_3.toString());
            }
            boolean v0_20 = com.yunke.helper.assistreply.screen.AssistPanelTokens.a;
            boolean v0_23 = androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(1095237632), 0, 2, 0), com.yunke.helper.assistreply.screen.AssistPanelScreenKt$c.a), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)))), v0_20.u(), 0, 0, 6, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 2)), v0_20.v(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 15))));
            v12_2.startReplaceableGroup(-483455358);
            androidx.compose.runtime.SkippableUpdater v2_0 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v12_2, 0);
            v12_2.startReplaceableGroup(-1323940314);
            Integer v3_5 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v5_2 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v7_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v8_0 = v7_0.getConstructor();
            boolean v0_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_23);
            if (v12_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_2.startReusableNode();
            if (!v12_2.getInserting()) {
                v12_2.useNode();
            } else {
                v12_2.createNode(v8_0);
            }
            v12_2.disableReusing();
            androidx.compose.runtime.Composer v8_1 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
            androidx.compose.runtime.Updater.set-impl(v8_1, v2_0, v7_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_1, v3_5, v7_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_1, v5_2, v7_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_1, v6_2, v7_0.getSetViewConfiguration());
            v12_2.enableReusing();
            v0_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
            v12_2.startReplaceableGroup(2058660585);
            p11.invoke(v12_2, Integer.valueOf((v1_2 & 14)));
            v12_2.endReplaceableGroup();
            v12_2.endNode();
            v12_2.endReplaceableGroup();
            v12_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v12_1 = v12_2.endRestartGroup();
        if (v12_1 != null) {
            v12_1.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$d(p11, p13));
            return;
        } else {
            return;
        }
    }

    public static final void AssistPanelContent(com.yunke.helper.assistreply.viewModel.AssistPanelViewModel p14, kotlin.jvm.functions.Function1 p15, androidx.compose.runtime.Composer p16, int p17, int p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "viewModel");
        androidx.compose.runtime.Composer v11 = p16.startRestartGroup(-335710009);
        if ((p18 & 2) != 0) {
            p15 = com.yunke.helper.assistreply.screen.AssistPanelScreenKt$e.a;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-335710009, p17, -1, "com.yunke.helper.assistreply.screen.AssistPanelContent (AssistPanelScreen.kt:79)");
        }
        androidx.compose.runtime.State v4 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p14.b(), 0, 0, 0, v11, 8, 7);
        androidx.compose.runtime.State v5 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p14.a(), 0, 0, 0, v11, 8, 7);
        androidx.compose.runtime.ScopeUpdateScope v15_6 = com.yunke.helper.assistreply.screen.AssistPanelScreenKt$WhenMappings.a[com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelContent$lambda$0(v4).i().ordinal()];
        if (v15_6 == 1) {
            v11.startReplaceableGroup(-622746782);
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelCardSurface(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11, 1628886336, 1, new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$AssistPanelContent$2(v4, p14)), v11, 6);
            v11.endReplaceableGroup();
        } else {
            if (v15_6 == 2) {
                v11.startReplaceableGroup(-622744431);
                com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelCardSurface(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11, 656261623, 1, new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$f(p14, p15, p17, v4, v5)), v11, 6);
                v11.endReplaceableGroup();
            } else {
                v11.startReplaceableGroup(-622743150);
                v11.endReplaceableGroup();
            }
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v15_16 = v11.endRestartGroup();
        if (v15_16 != null) {
            v15_16.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$g(p14, p15, p17, p18));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.assistreply.model.AssistUiState AssistPanelContent$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.assistreply.model.AssistUiState) p0.getValue());
    }

    private static final java.util.List AssistPanelContent$lambda$1(androidx.compose.runtime.State p0)
    {
        return ((java.util.List) p0.getValue());
    }

    private static final void AssistSuggestionList(java.util.List p24, com.yunke.helper.assistreply.model.AssistUiState p25, com.yunke.helper.assistreply.viewModel.AssistPanelViewModel p26, kotlin.jvm.functions.Function1 p27, androidx.compose.runtime.Composer p28, int p29)
    {
        androidx.compose.runtime.Composer v8 = p28.startRestartGroup(-1639914516);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1639914516, p29, -1, "com.yunke.helper.assistreply.screen.AssistSuggestionList (AssistPanelScreen.kt:216)");
        }
        v8.startReplaceableGroup(-2082009251);
        if (!p24.isEmpty()) {
            v8.endReplaceableGroup();
            int v2_21 = kotlin.collections.CollectionsKt.takeLast(p24, 30);
            v8.startReplaceableGroup(-492369756);
            java.util.List v1_14 = v8.rememberedValue();
            kotlin.jvm.functions.Function1 v7_3 = androidx.compose.runtime.Composer.Companion;
            if (v1_14 == v7_3.getEmpty()) {
                v1_14 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, 2, 0);
                v8.updateRememberedValue(v1_14);
            }
            v8.endReplaceableGroup();
            androidx.compose.runtime.MutableState v14_1 = ((androidx.compose.runtime.MutableState) v1_14);
            androidx.compose.foundation.ScrollState v17_1 = androidx.compose.foundation.ScrollKt.rememberScrollState(0, v8, 0, 1);
            v8.startReplaceableGroup(-492369756);
            java.util.List v1_19 = v8.rememberedValue();
            if (v1_19 == v7_3.getEmpty()) {
                v1_19 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(0), 0, 2, 0);
                v8.updateRememberedValue(v1_19);
            }
            v8.endReplaceableGroup();
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt$k v4_14 = ((androidx.compose.runtime.MutableState) v1_19);
            v8.startReplaceableGroup(-492369756);
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt$m v0_20 = v8.rememberedValue();
            if (v0_20 == v7_3.getEmpty()) {
                v0_20 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, 0, 2, 0);
                v8.updateRememberedValue(v0_20);
            }
            java.util.List v1_31;
            v8.endReplaceableGroup();
            String v5_6 = ((androidx.compose.runtime.MutableState) v0_20);
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt$m v0_25 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity())).toPx-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 44)));
            int v10_2 = Integer.valueOf(v2_21.size());
            java.util.List v1_29 = ((com.yunke.helper.assistreply.timeline.Suggestion) kotlin.collections.CollectionsKt.lastOrNull(v2_21));
            if (v1_29 == null) {
                v1_31 = 0;
            } else {
                java.util.List v1_30 = v1_29.p();
                if (v1_30 == null) {
                } else {
                    v1_31 = Integer.valueOf(v1_30.length());
                }
            }
            com.yunke.helper.assistreply.viewModel.AssistPanelViewModel v3_0 = v17_1;
            com.yunke.helper.assistreply.model.AssistUiState v23 = v2_21;
            androidx.compose.runtime.EffectsKt.LaunchedEffect(v10_2, v1_31, new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$i(v2_21, v3_0, v4_14, v5_6, 0), v8, 512);
            java.util.List v1_2 = Boolean.valueOf(v3_0.isScrollInProgress());
            int v2_1 = Float.valueOf(v0_25);
            v8.startReplaceableGroup(1618982084);
            int v2_3 = (v8.changed(v2_1) | (v8.changed(v3_0) | v8.changed(v5_6)));
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt$k v4_3 = v8.rememberedValue();
            if ((v2_3 != 0) || (v4_3 == v7_3.getEmpty())) {
                v4_3 = new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$j(v3_0, v0_25, v5_6, 0);
                v8.updateRememberedValue(v4_3);
            }
            v8.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.LaunchedEffect(v1_2, ((kotlin.jvm.functions.Function2) v4_3), v8, 64);
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt$m v0_7 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.heightIn-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 300)), 1, 0), v3_0, 0, 0, 0, 14, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 0, 2, 0);
            java.util.List v1_5 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)));
            v8.startReplaceableGroup(-483455358);
            java.util.List v1_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v1_5, androidx.compose.ui.Alignment.Companion.getStart(), v8, 6);
            v8.startReplaceableGroup(-1323940314);
            int v2_20 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.assistreply.viewModel.AssistPanelViewModel v3_4 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt$k v4_8 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            String v5_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            kotlin.jvm.functions.Function1 v6_1 = v5_1.getConstructor();
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt$m v0_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_7);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v6_1);
            }
            v8.disableReusing();
            kotlin.jvm.functions.Function1 v6_2 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v6_2, v1_6, v5_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_2, v2_20, v5_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_2, v3_4, v5_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_2, v4_8, v5_1.getSetViewConfiguration());
            v8.enableReusing();
            v0_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            v8.startReplaceableGroup(-2082007500);
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt$m v0_13 = v23.iterator();
            int v2_23 = 0;
            while (v0_13.hasNext()) {
                java.util.List v1_16 = v0_13.next();
                int v11_1 = (v2_23 + 1);
                if (v2_23 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                com.yunke.helper.assistreply.viewModel.AssistPanelViewModel v3_7;
                java.util.List v1_17 = ((com.yunke.helper.assistreply.timeline.Suggestion) v1_16);
                if (v2_23 != kotlin.collections.CollectionsKt.getLastIndex(v23)) {
                    v3_7 = 0;
                } else {
                    v3_7 = 1;
                }
                kotlin.jvm.functions.Function1 v6_5;
                com.yunke.helper.assistreply.screen.AssistPanelScreenKt$k v4_11 = new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$k(p26);
                kotlin.jvm.functions.Function1 v6_4 = com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistSuggestionList$lambda$4(v14_1);
                if (v6_4 == null) {
                    v6_5 = 0;
                } else {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_4.f(), v1_17.t())) {
                        v6_4 = 0;
                    }
                    if (v6_4 == null) {
                    } else {
                        v6_5 = v6_4.e();
                    }
                }
                v8.startReplaceableGroup(511388516);
                kotlin.jvm.functions.Function1 v7_8 = (v8.changed(v1_17) | v8.changed(v14_1));
                int v9_3 = v8.rememberedValue();
                if ((v7_8 != null) || (v9_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v9_3 = new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$l(v1_17, v14_1);
                    v8.updateRememberedValue(v9_3);
                }
                v8.endReplaceableGroup();
                com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(v1_17, v2_23, v3_7, v4_11, v6_5, ((kotlin.jvm.functions.Function1) v9_3), p27, v8, ((p29 << 9) & 3670016), 0);
                v2_23 = v11_1;
            }
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            kotlin.jvm.functions.Function1 v6_3 = v8.endRestartGroup();
            if (v6_3 != null) {
                v6_3.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$m(p24, p25, p26, p27, p29));
                return;
            }
        } else {
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistEmptyState(v8, 0);
            v8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            kotlin.jvm.functions.Function1 v6_7 = v8.endRestartGroup();
            if (v6_7 != null) {
                v6_7.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$h(p24, p25, p26, p27, p29));
                return;
            }
        }
        return;
    }

    private static final boolean AssistSuggestionList$lambda$10(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void AssistSuggestionList$lambda$11(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final com.yunke.helper.assistreply.screen.AssistMatchExpandKey AssistSuggestionList$lambda$4(androidx.compose.runtime.MutableState p0)
    {
        return ((com.yunke.helper.assistreply.screen.AssistMatchExpandKey) p0.getValue());
    }

    private static final void AssistSuggestionList$lambda$5(androidx.compose.runtime.MutableState p0, com.yunke.helper.assistreply.screen.AssistMatchExpandKey p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final int AssistSuggestionList$lambda$7(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void AssistSuggestionList$lambda$8(androidx.compose.runtime.MutableState p0, int p1)
    {
        p0.setValue(Integer.valueOf(p1));
        return;
    }

    public static final void FoldSlideIcon(androidx.compose.ui.Modifier p11, androidx.compose.runtime.Composer p12, int p13, int p14)
    {
        int v2_2;
        androidx.compose.runtime.Composer v8 = p12.startRestartGroup(-483364203);
        boolean v12_3 = (p14 & 1);
        if (!v12_3) {
            if ((p13 & 14) != 0) {
                v2_2 = p13;
            } else {
                int v2_1;
                if (!v8.changed(p11)) {
                    v2_1 = 2;
                } else {
                    v2_1 = 4;
                }
                v2_2 = (v2_1 | p13);
            }
        } else {
            v2_2 = (p13 | 6);
        }
        if (((v2_2 & 11) == 2) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (v12_3) {
                p11 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-483364203, p13, -1, "com.yunke.helper.assistreply.screen.FoldSlideIcon (AssistPanelScreen.kt:366)");
            }
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231348, v8, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(p11, androidx.compose.ui.unit.Dp.constructor-impl(((float) 28)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10))), 0, 0, 0, 0, v8, 56, 120);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v12_9 = v8.endRestartGroup();
        if (v12_9) {
            v12_9.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$n(p11, p13, p14));
            return;
        } else {
            return;
        }
    }

    public static final void HandleBar(androidx.compose.ui.Modifier p8, androidx.compose.runtime.Composer p9, int p10, int p11)
    {
        long v3_2;
        androidx.compose.runtime.ScopeUpdateScope v9_1 = p9.startRestartGroup(-640333417);
        int v1_2 = (p11 & 1);
        if (v1_2 == 0) {
            if ((p10 & 14) != 0) {
                v3_2 = p10;
            } else {
                long v3_1;
                if (!v9_1.changed(p8)) {
                    v3_1 = 2;
                } else {
                    v3_1 = 4;
                }
                v3_2 = (v3_1 | p10);
            }
        } else {
            v3_2 = (p10 | 6);
        }
        if (((v3_2 & 11) == 2) && (v9_1.getSkipping())) {
            v9_1.skipToGroupEnd();
        } else {
            if (v1_2 != 0) {
                p8 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-640333417, p10, -1, "com.yunke.helper.assistreply.screen.HandleBar (AssistPanelScreen.kt:381)");
            }
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(p8, androidx.compose.ui.unit.Dp.constructor-impl(((float) 28)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4612811918334230528))), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), com.yunke.helper.assistreply.screen.AssistPanelTokens.a.i(), 0, 2, 0), v9_1, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_2 = v9_1.endRestartGroup();
        if (v9_2 != null) {
            v9_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$o(p8, p10, p11));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewAlphaBar(androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.ScopeUpdateScope v9_2 = p9.startRestartGroup(246686432);
        if ((p10 == 0) && (v9_2.getSkipping())) {
            v9_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(246686432, p10, -1, "com.yunke.helper.assistreply.screen.PreviewAlphaBar (AssistPanelScreen.kt:460)");
            }
            boolean v0_4 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.graphics.ColorKt.Color(4293783021), 0, 2, 0);
            v9_2.startReplaceableGroup(733328855);
            int v1_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v9_2, 0);
            v9_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v3_4 = ((androidx.compose.ui.unit.Density) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v4_3 = ((androidx.compose.ui.unit.LayoutDirection) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v6_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_1 = v6_1.getConstructor();
            boolean v0_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_4);
            if (v9_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_2.startReusableNode();
            if (!v9_2.getInserting()) {
                v9_2.useNode();
            } else {
                v9_2.createNode(v7_1);
            }
            v9_2.disableReusing();
            androidx.compose.runtime.Composer v7_2 = androidx.compose.runtime.Updater.constructor-impl(v9_2);
            androidx.compose.runtime.Updater.set-impl(v7_2, v1_4, v6_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_2, v3_4, v6_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_2, v4_3, v6_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_2, v5_2, v6_1.getSetViewConfiguration());
            v9_2.enableReusing();
            v0_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_2)), v9_2, Integer.valueOf(0));
            v9_2.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelCardSurface(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelScreenKt.INSTANCE.getLambda-2$ui_yxz_dRelease(), v9_2, 6);
            v9_2.endReplaceableGroup();
            v9_2.endNode();
            v9_2.endReplaceableGroup();
            v9_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_1 = v9_2.endRestartGroup();
        if (v9_1 != null) {
            v9_1.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$p(p10));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewEmptyState(androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.ScopeUpdateScope v9_2 = p9.startRestartGroup(1907359439);
        if ((p10 == 0) && (v9_2.getSkipping())) {
            v9_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1907359439, p10, -1, "com.yunke.helper.assistreply.screen.PreviewEmptyState (AssistPanelScreen.kt:452)");
            }
            boolean v0_4 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.graphics.ColorKt.Color(4293783021), 0, 2, 0);
            v9_2.startReplaceableGroup(733328855);
            int v1_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v9_2, 0);
            v9_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v3_4 = ((androidx.compose.ui.unit.Density) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v4_3 = ((androidx.compose.ui.unit.LayoutDirection) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v6_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_1 = v6_1.getConstructor();
            boolean v0_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_4);
            if (v9_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_2.startReusableNode();
            if (!v9_2.getInserting()) {
                v9_2.useNode();
            } else {
                v9_2.createNode(v7_1);
            }
            v9_2.disableReusing();
            androidx.compose.runtime.Composer v7_2 = androidx.compose.runtime.Updater.constructor-impl(v9_2);
            androidx.compose.runtime.Updater.set-impl(v7_2, v1_4, v6_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_2, v3_4, v6_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_2, v4_3, v6_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_2, v5_2, v6_1.getSetViewConfiguration());
            v9_2.enableReusing();
            v0_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_2)), v9_2, Integer.valueOf(0));
            v9_2.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelCardSurface(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelScreenKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), v9_2, 6);
            v9_2.endReplaceableGroup();
            v9_2.endNode();
            v9_2.endReplaceableGroup();
            v9_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_1 = v9_2.endRestartGroup();
        if (v9_1 != null) {
            v9_1.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$q(p10));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$AssistAlphaBar(float p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistAlphaBar(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.assistreply.model.AssistUiState access$AssistPanelContent$lambda$0(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelContent$lambda$0(p0);
    }

    public static final synthetic java.util.List access$AssistPanelContent$lambda$1(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelContent$lambda$1(p0);
    }

    public static final synthetic void access$AssistSuggestionList(java.util.List p0, com.yunke.helper.assistreply.model.AssistUiState p1, com.yunke.helper.assistreply.viewModel.AssistPanelViewModel p2, kotlin.jvm.functions.Function1 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistSuggestionList(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic boolean access$AssistSuggestionList$lambda$10(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistSuggestionList$lambda$10(p0);
    }

    public static final synthetic void access$AssistSuggestionList$lambda$11(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistSuggestionList$lambda$11(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.assistreply.screen.AssistMatchExpandKey access$AssistSuggestionList$lambda$4(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistSuggestionList$lambda$4(p0);
    }

    public static final synthetic void access$AssistSuggestionList$lambda$5(androidx.compose.runtime.MutableState p0, com.yunke.helper.assistreply.screen.AssistMatchExpandKey p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistSuggestionList$lambda$5(p0, p1);
        return;
    }

    public static final synthetic int access$AssistSuggestionList$lambda$7(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistSuggestionList$lambda$7(p0);
    }

    public static final synthetic void access$AssistSuggestionList$lambda$8(androidx.compose.runtime.MutableState p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistSuggestionList$lambda$8(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewAlphaBar(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelScreenKt.PreviewAlphaBar(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewEmptyState(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelScreenKt.PreviewEmptyState(p0, p1);
        return;
    }

    public static final synthetic float access$getSLIDE_TRIGGER_DISTANCE$p()
    {
        return com.yunke.helper.assistreply.screen.AssistPanelScreenKt.SLIDE_TRIGGER_DISTANCE;
    }

    public static final synthetic androidx.compose.ui.Modifier access$slideBarGesture-d8LSEHM(androidx.compose.ui.Modifier p0, boolean p1, float p2, kotlin.jvm.functions.Function0 p3)
    {
        return com.yunke.helper.assistreply.screen.AssistPanelScreenKt.slideBarGesture-d8LSEHM(p0, p1, p2, p3);
    }

    private static final androidx.compose.ui.Modifier slideBarGesture-d8LSEHM(androidx.compose.ui.Modifier p3, boolean p4, float p5, kotlin.jvm.functions.Function0 p6)
    {
        return androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(p3, kotlin.Unit.INSTANCE, new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$r(p5, p6, p4, 0));
    }

    static synthetic androidx.compose.ui.Modifier slideBarGesture-d8LSEHM$default(androidx.compose.ui.Modifier p0, boolean p1, float p2, kotlin.jvm.functions.Function0 p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = com.yunke.helper.assistreply.screen.AssistPanelScreenKt.SLIDE_TRIGGER_DISTANCE;
        }
        return com.yunke.helper.assistreply.screen.AssistPanelScreenKt.slideBarGesture-d8LSEHM(p0, p1, p2, p3);
    }
}
