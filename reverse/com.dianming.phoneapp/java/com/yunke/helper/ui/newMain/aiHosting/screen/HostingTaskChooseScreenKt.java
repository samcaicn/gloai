package com.yunke.helper.ui.newMain.aiHosting.screen;
public final class HostingTaskChooseScreenKt {

    private static final void HostingTaskChoosePreview(androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.Composer v7 = p9.startRestartGroup(-642809304);
        if ((p10 == 0) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-642809304, p10, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChoosePreview (HostingTaskChooseScreen.kt:305)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt.HostingTaskChooseScreen(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel(), com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChoosePreview$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChoosePreview$2.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChoosePreview$3.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChoosePreview$4.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChoosePreview$5.a, v7, 224696);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_3 = v7.endRestartGroup();
        if (v9_3 != null) {
            v9_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChoosePreview$6(p10));
            return;
        } else {
            return;
        }
    }

    public static final void HostingTaskChooseScreen(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel p39, kotlin.jvm.functions.Function0 p40, kotlin.jvm.functions.Function0 p41, kotlin.jvm.functions.Function1 p42, kotlin.jvm.functions.Function1 p43, kotlin.jvm.functions.Function1 p44, androidx.compose.runtime.Composer p45, int p46)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "onSaveClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "onToggleTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "onSettingClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p44, "onShowToast");
        androidx.compose.runtime.Composer v11_1 = p45.startRestartGroup(-1551184095);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1551184095, p46, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreen (HostingTaskChooseScreen.kt:56)");
        }
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChooseScreen$3 v0_8 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p39.f(), 0, 0, 0, v11_1, 8, 7);
        v11_1.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v8_19 = v11_1.rememberedValue();
        androidx.compose.runtime.Composer v9_18 = androidx.compose.runtime.Composer.Companion;
        if (v8_19 == v9_18.getEmpty()) {
            v11_1.updateRememberedValue(p40);
            v8_19 = p40;
        }
        v11_1.endReplaceableGroup();
        androidx.compose.ui.Modifier v17_2 = ((kotlin.jvm.functions.Function0) v8_19);
        v11_1.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v8_26 = v11_1.rememberedValue();
        if (v8_26 == v9_18.getEmpty()) {
            v11_1.updateRememberedValue(p41);
            v8_26 = p41;
        }
        v11_1.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v8_28 = ((kotlin.jvm.functions.Function0) v8_26);
        v11_1.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function1 v10_18 = v11_1.rememberedValue();
        if (v10_18 == v9_18.getEmpty()) {
            v11_1.updateRememberedValue(p42);
            v10_18 = p42;
        }
        v11_1.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v10_19 = ((kotlin.jvm.functions.Function1) v10_18);
        v11_1.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function1 v12_13 = v11_1.rememberedValue();
        if (v12_13 == v9_18.getEmpty()) {
            v11_1.updateRememberedValue(p43);
            v12_13 = p43;
        }
        v11_1.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v12_14 = ((kotlin.jvm.functions.Function1) v12_13);
        v11_1.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel v7_33 = v11_1.rememberedValue();
        if (v7_33 == v9_18.getEmpty()) {
            v11_1.updateRememberedValue(p44);
            v7_33 = p44;
        }
        v11_1.endReplaceableGroup();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(kotlin.Unit.INSTANCE, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChooseScreen$1(p39, ((kotlin.jvm.functions.Function1) v7_33), 0), v11_1, 70);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel v7_36 = androidx.compose.ui.Modifier.Companion;
        androidx.compose.foundation.layout.Arrangement v16_1 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v7_36, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.b3(), 0, 2, 0);
        v11_1.startReplaceableGroup(733328855);
        androidx.compose.ui.Alignment$Companion v24 = androidx.compose.ui.Alignment.Companion;
        int v18_1 = v8_28;
        androidx.compose.runtime.Composer v9_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v24.getTopStart(), 0, v11_1, 0);
        int v19_1 = v10_19;
        v11_1.startReplaceableGroup(-1323940314);
        kotlin.jvm.functions.Function1 v10_3 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v13_3 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel v15_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v25 = androidx.compose.ui.node.ComposeUiNode.Companion;
        kotlin.jvm.functions.Function0 v8_1 = v25.getConstructor();
        androidx.compose.runtime.State v26 = v0_8;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChooseScreen$3 v0_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v16_1);
        if (v11_1.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v11_1.startReusableNode();
        if (!v11_1.getInserting()) {
            v11_1.useNode();
        } else {
            v11_1.createNode(v8_1);
        }
        v11_1.disableReusing();
        kotlin.jvm.functions.Function0 v8_2 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
        androidx.compose.runtime.Updater.set-impl(v8_2, v9_2, v25.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v8_2, v10_3, v25.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v8_2, v13_3, v25.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v8_2, v15_2, v25.getSetViewConfiguration());
        v11_1.enableReusing();
        v0_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
        v11_1.startReplaceableGroup(2058660585);
        androidx.compose.runtime.Composer v14_0 = v11_1;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChooseScreen$3 v0_7 = v7_36;
        kotlin.jvm.functions.Function0 v29 = v18_1;
        kotlin.jvm.functions.Function1 v30 = v19_1;
        kotlin.jvm.functions.Function1 v31 = v12_14;
        androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230971, v11_1, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v7_36, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, v14_0, 25016, 104);
        androidx.compose.runtime.Composer v11_2 = v14_0;
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel v7_3 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v0_7, 0, 1, 0), v11_2, 6);
        v11_2.startReplaceableGroup(-483455358);
        kotlin.jvm.functions.Function1 v10_6 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
        kotlin.jvm.functions.Function1 v12_2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v10_6.getTop(), v24.getStart(), v11_2, 0);
        v11_2.startReplaceableGroup(-1323940314);
        androidx.compose.runtime.Composer v14_3 = ((androidx.compose.ui.unit.Density) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel v15_7 = ((androidx.compose.ui.unit.LayoutDirection) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        kotlin.jvm.functions.Function0 v8_9 = ((androidx.compose.ui.platform.ViewConfiguration) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.runtime.Composer v9_6 = v25.getConstructor();
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel v7_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_3);
        if (v11_2.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v11_2.startReusableNode();
        if (!v11_2.getInserting()) {
            v11_2.useNode();
        } else {
            v11_2.createNode(v9_6);
        }
        v11_2.disableReusing();
        androidx.compose.runtime.Composer v9_7 = androidx.compose.runtime.Updater.constructor-impl(v11_2);
        androidx.compose.runtime.Updater.set-impl(v9_7, v12_2, v25.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v9_7, v14_3, v25.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v9_7, v15_7, v25.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v9_7, v8_9, v25.getSetViewConfiguration());
        v11_2.enableReusing();
        v7_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_2)), v11_2, Integer.valueOf(0));
        v11_2.startReplaceableGroup(2058660585);
        int v13_10 = v11_2;
        androidx.compose.foundation.layout.Arrangement v16_7 = v10_6;
        com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw("选择托管任务", v17_2, 2131231884, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11_2, -1946714774, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChooseScreen$2$1$1(v29)), v13_10, 196662, 24);
        androidx.compose.runtime.Composer v11_4 = v13_10;
        kotlin.jvm.functions.Function0 v2_3 = com.yunke.helper.compose.theme.AppDimensions.a;
        boolean v3_3 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.ColumnScope.weight$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, v0_7, 1065353216, 0, 2, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v11_4, 0, 1), 0, 0, 0, 14, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 0, 2, 0)), 0, 0, 0, v2_3.T5(), 7, 0);
        v11_4.startReplaceableGroup(-483455358);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel v7_15 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v16_7.getTop(), v24.getStart(), v11_4, 0);
        v11_4.startReplaceableGroup(-1323940314);
        androidx.compose.runtime.Composer v9_16 = ((androidx.compose.ui.unit.Density) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        kotlin.jvm.functions.Function1 v10_11 = ((androidx.compose.ui.unit.LayoutDirection) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        kotlin.jvm.functions.Function1 v12_10 = ((androidx.compose.ui.platform.ViewConfiguration) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.runtime.Composer v14_6 = v25.getConstructor();
        boolean v3_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_3);
        if (v11_4.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v11_4.startReusableNode();
        if (!v11_4.getInserting()) {
            v11_4.useNode();
        } else {
            v11_4.createNode(v14_6);
        }
        v11_4.disableReusing();
        androidx.compose.runtime.Composer v14_7 = androidx.compose.runtime.Updater.constructor-impl(v11_4);
        androidx.compose.runtime.Updater.set-impl(v14_7, v7_15, v25.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v14_7, v9_16, v25.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v14_7, v10_11, v25.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v14_7, v12_10, v25.getSetViewConfiguration());
        v11_4.enableReusing();
        v3_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_4)), v11_4, Integer.valueOf(0));
        v11_4.startReplaceableGroup(2058660585);
        kotlin.jvm.functions.Function0 v2_5 = v16_7.spacedBy-0680j_4(v2_3.m());
        v11_4.startReplaceableGroup(-483455358);
        kotlin.jvm.functions.Function0 v2_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v2_5, v24.getStart(), v11_4, 6);
        v11_4.startReplaceableGroup(-1323940314);
        boolean v3_9 = ((androidx.compose.ui.unit.Density) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel v7_26 = ((androidx.compose.ui.unit.LayoutDirection) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        kotlin.jvm.functions.Function0 v8_22 = ((androidx.compose.ui.platform.ViewConfiguration) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.runtime.Composer v9_19 = v25.getConstructor();
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChooseScreen$3 v0_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_7);
        if (v11_4.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v11_4.startReusableNode();
        if (!v11_4.getInserting()) {
            v11_4.useNode();
        } else {
            v11_4.createNode(v9_19);
        }
        v11_4.disableReusing();
        androidx.compose.runtime.Composer v9_20 = androidx.compose.runtime.Updater.constructor-impl(v11_4);
        androidx.compose.runtime.Updater.set-impl(v9_20, v2_6, v25.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v9_20, v3_9, v25.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v9_20, v7_26, v25.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v9_20, v8_22, v25.getSetViewConfiguration());
        v11_4.enableReusing();
        v0_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_4)), v11_4, Integer.valueOf(0));
        v11_4.startReplaceableGroup(2058660585);
        v11_4.startReplaceableGroup(1324617235);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChooseScreen$3 v0_13 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt.HostingTaskChooseScreen$lambda$0(v26).d().iterator();
        while (v0_13.hasNext()) {
            kotlin.jvm.functions.Function1 v10_16;
            kotlin.jvm.functions.Function0 v2_15 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel) v0_13.next());
            boolean v3_12 = v2_15.j();
            v11_4.startReplaceableGroup(1157296644);
            boolean v3_13 = v11_4.changed(v3_12);
            kotlin.jvm.functions.Function0 v8_24 = v11_4.rememberedValue();
            if ((!v3_13) && (v8_24 != androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v10_16 = v30;
            } else {
                v10_16 = v30;
                v8_24 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChooseScreen$2$1$2$1$1$onToggle$1$1(v10_16, v2_15);
                v11_4.updateRememberedValue(v8_24);
            }
            kotlin.jvm.functions.Function1 v12_11;
            v11_4.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v8_27 = ((kotlin.jvm.functions.Function0) v8_24);
            boolean v3_16 = v2_15.j();
            v11_4.startReplaceableGroup(1157296644);
            boolean v3_17 = v11_4.changed(v3_16);
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel v7_30 = v11_4.rememberedValue();
            if ((!v3_17) && (v7_30 != androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v12_11 = v31;
            } else {
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel v15_12;
                if (!com.yunke.helper.ui.newMain.aiHosting.model.HostingGlobalSettingsModelsKt.getHostingTaskSettingTypes().contains(v2_15.n())) {
                    v12_11 = v31;
                    v15_12 = 0;
                } else {
                    v12_11 = v31;
                    v15_12 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChooseScreen$2$1$2$1$1$onSetting$1$1(v12_11, v2_15);
                }
                v11_4.updateRememberedValue(v15_12);
                v7_30 = v15_12;
            }
            v11_4.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt.TaskChooseCard(v2_15, v8_27, ((kotlin.jvm.functions.Function0) v7_30), v11_4, 0);
            v30 = v10_16;
            v31 = v12_11;
        }
        v11_4.endReplaceableGroup();
        v11_4.endReplaceableGroup();
        v11_4.endNode();
        v11_4.endReplaceableGroup();
        v11_4.endReplaceableGroup();
        v11_4.endReplaceableGroup();
        v11_4.endNode();
        v11_4.endReplaceableGroup();
        v11_4.endReplaceableGroup();
        v11_4.endReplaceableGroup();
        v11_4.endNode();
        v11_4.endReplaceableGroup();
        v11_4.endReplaceableGroup();
        v11_4.endReplaceableGroup();
        v11_4.endNode();
        v11_4.endReplaceableGroup();
        v11_4.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        kotlin.jvm.functions.Function0 v8_23 = v11_4.endRestartGroup();
        if (v8_23 != null) {
            v8_23.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$HostingTaskChooseScreen$3(p39, p40, p41, p42, p43, p44, p46));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState HostingTaskChooseScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState) p0.getValue());
    }

    private static final void SaveAction(kotlin.jvm.functions.Function0 p41, androidx.compose.ui.Modifier p42, androidx.compose.runtime.Composer p43, int p44, int p45)
    {
        int v5_0;
        boolean v4_4 = p43.startRestartGroup(94104946);
        if ((p45 & 1) == 0) {
            if ((p44 & 14) != 0) {
                v5_0 = p44;
            } else {
                int v5_2;
                if (!v4_4.changedInstance(p41)) {
                    v5_2 = 2;
                } else {
                    v5_2 = 4;
                }
                v5_0 = (v5_2 | p44);
            }
        } else {
            v5_0 = (p44 | 6);
        }
        com.yunke.helper.compose.theme.AppDimensions v7_1;
        long v6_7 = (p45 & 2);
        if (v6_7 == 0) {
            if ((p44 & 112) != 0) {
                v7_1 = p42;
            } else {
                long v8_2;
                v7_1 = p42;
                if (!v4_4.changed(p42)) {
                    v8_2 = 16;
                } else {
                    v8_2 = 32;
                }
                v5_0 |= v8_2;
            }
        } else {
            v5_0 |= 48;
        }
        if (((v5_0 & 91) == 18) && (v4_4.getSkipping())) {
            v4_4.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v25 = v4_4;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$SaveAction$2 v3_4 = v7_1;
        } else {
            int v5_8;
            if (v6_7 == 0) {
                v5_8 = v7_1;
            } else {
                v5_8 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(94104946, p44, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.SaveAction (HostingTaskChooseScreen.kt:137)");
            }
            v4_4.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$SaveAction$2 v3_7 = v4_4.rememberedValue();
            if (v3_7 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v4_4.updateRememberedValue(p41);
                v3_7 = p41;
            }
            v4_4.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$SaveAction$2 v3_8 = ((kotlin.jvm.functions.Function0) v3_7);
            long v6_13 = androidx.compose.ui.Alignment.Companion.getCenterStart();
            com.yunke.helper.compose.theme.AppDimensions v7_3 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$SaveAction$2 v3_9 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v5_8, v7_3.pf()), v3_8, v4_4, 48);
            v4_4.startReplaceableGroup(733328855);
            long v6_14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_13, 0, v4_4, 6);
            v4_4.startReplaceableGroup(-1323940314);
            androidx.compose.ui.text.TextStyle v9_8 = ((androidx.compose.ui.unit.Density) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_4 = ((androidx.compose.ui.unit.LayoutDirection) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_4 = ((androidx.compose.ui.platform.ViewConfiguration) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v13_2 = v12_2.getConstructor();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$SaveAction$2 v3_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_9);
            if (v4_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_4.startReusableNode();
            if (!v4_4.getInserting()) {
                v4_4.useNode();
            } else {
                v4_4.createNode(v13_2);
            }
            v4_4.disableReusing();
            long v13_0 = androidx.compose.runtime.Updater.constructor-impl(v4_4);
            androidx.compose.runtime.Updater.set-impl(v13_0, v6_14, v12_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_0, v9_8, v12_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_0, v10_4, v12_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_0, v11_4, v12_2.getSetViewConfiguration());
            v4_4.enableReusing();
            v3_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_4)), v4_4, Integer.valueOf(0));
            v4_4.startReplaceableGroup(2058660585);
            v25 = v4_4;
            v3_4 = v5_8;
            androidx.compose.material3.TextKt.Text--4IGK_g("保存", 0, 0, v7_3.R6(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush(), 0, 0, 0, int v15, int v16, 0, 0, 0, 0, 0, int v23, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 0, 32505854, 0), v25, 3078, 0, 65526);
            v25.endReplaceableGroup();
            v25.endNode();
            v25.endReplaceableGroup();
            v25.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v4_2 = v25.endRestartGroup();
        if (v4_2) {
            v4_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$SaveAction$2(p41, v3_4, p44, p45));
            return;
        } else {
            return;
        }
    }

    private static final void SettingTag(kotlin.jvm.functions.Function0 p63, androidx.compose.ui.Modifier p64, androidx.compose.runtime.Composer p65, int p66, int p67)
    {
        androidx.compose.ui.graphics.painter.Painter v4_0;
        androidx.compose.runtime.Composer v11_1 = p65.startRestartGroup(1584795195);
        if ((p67 & 1) == 0) {
            if ((p66 & 14) != 0) {
                v4_0 = p66;
            } else {
                androidx.compose.ui.graphics.painter.Painter v4_5;
                if (!v11_1.changedInstance(p63)) {
                    v4_5 = 2;
                } else {
                    v4_5 = 4;
                }
                v4_0 = (v4_5 | p66);
            }
        } else {
            v4_0 = (p66 | 6);
        }
        androidx.compose.ui.Modifier v6_9;
        int v5_0 = (p67 & 2);
        if (v5_0 == 0) {
            if ((p66 & 112) != 0) {
                v6_9 = p64;
            } else {
                int v7_2;
                v6_9 = p64;
                if (!v11_1.changed(p64)) {
                    v7_2 = 16;
                } else {
                    v7_2 = 32;
                }
                v4_0 |= v7_2;
            }
        } else {
            v4_0 |= 48;
        }
        if (((v4_0 & 91) == 18) && (v11_1.getSkipping())) {
            v11_1.skipToGroupEnd();
        } else {
            int v5_4;
            if (v5_0 == 0) {
                v5_4 = v6_9;
            } else {
                v5_4 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1584795195, v4_0, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.SettingTag (HostingTaskChooseScreen.kt:222)");
            }
            boolean v3_14 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v6_14 = v3_14.getTopEnd();
            com.yunke.helper.compose.theme.AppDimensions v29 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v7_8 = androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v5_4, v29.pf());
            v11_1.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v6_15 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_14, 0, v11_1, 6);
            v11_1.startReplaceableGroup(-1323940314);
            int v10_15 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_11 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_7 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier v14_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v15_6 = v14_1.getConstructor();
            int v7_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_8);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v15_6);
            }
            v11_1.disableReusing();
            int v15_7 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v15_7, v6_15, v14_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_7, v10_15, v14_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_7, v12_11, v14_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_7, v13_7, v14_1.getSetViewConfiguration());
            v11_1.enableReusing();
            v7_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            boolean v3_0 = v3_14.getCenterVertically();
            int v7_0 = androidx.compose.ui.Modifier.Companion;
            int v8_1 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.ui.graphics.painter.Painter v4_6 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background-bw27NRU(v7_0, v8_1.q0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(0, v29.o(), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 5, 0)), p63, v11_1, ((v4_0 << 3) & 112)), v29.L6(), v29.M6());
            v11_1.startReplaceableGroup(693286680);
            boolean v3_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v3_0, v11_1, 48);
            v11_1.startReplaceableGroup(-1323940314);
            int v9_2 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_10 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_5 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_0 = v14_1.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v4_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_6);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v13_0);
            }
            v11_1.disableReusing();
            int v13_1 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v13_1, v3_1, v14_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v9_2, v14_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v10_10, v14_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v12_5, v14_1.getSetViewConfiguration());
            v11_1.enableReusing();
            v4_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v25 = v11_1;
            androidx.compose.ui.Modifier v31_1 = v5_4;
            androidx.compose.ui.Modifier$Companion v60 = v7_0;
            androidx.compose.material3.TextKt.Text--4IGK_g("设置", 0, v8_1.r0(), v29.N6(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v25, 3462, 0, 65522);
            v11_1 = v25;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231314, v11_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v60, v29.J6()), 0, 0, 0, 0, v11_1, 440, 120);
            v11_1.endReplaceableGroup();
            v11_1.endNode();
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            v11_1.endNode();
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v6_9 = v31_1;
        }
        boolean v3_13 = v11_1.endRestartGroup();
        if (v3_13) {
            v3_13.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$SettingTag$2(p63, v6_9, p66, p67));
            return;
        } else {
            return;
        }
    }

    private static final void TaskChooseCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel p7, kotlin.jvm.functions.Function0 p8, kotlin.jvm.functions.Function0 p9, androidx.compose.runtime.Composer p10, int p11)
    {
        boolean v10_2;
        androidx.compose.runtime.Composer v4 = p10.startRestartGroup(-1931869179);
        if ((p11 & 14) != 0) {
            v10_2 = p11;
        } else {
            boolean v10_1;
            if (!v4.changed(p7)) {
                v10_1 = 2;
            } else {
                v10_1 = 4;
            }
            v10_2 = (v10_1 | p11);
        }
        if ((p11 & 112) == 0) {
            int v1_2;
            if (!v4.changedInstance(p8)) {
                v1_2 = 16;
            } else {
                v1_2 = 32;
            }
            v10_2 |= v1_2;
        }
        if ((p11 & 896) == 0) {
            int v1_5;
            if (!v4.changedInstance(p9)) {
                v1_5 = 128;
            } else {
                v1_5 = 256;
            }
            v10_2 |= v1_5;
        }
        if (((v10_2 & 731) == 146) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1931869179, v10_2, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.TaskChooseCard (HostingTaskChooseScreen.kt:165)");
            }
            v4.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$TaskChooseCard$2 v0_2 = v4.rememberedValue();
            if (v0_2 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v4.updateRememberedValue(p8);
                v0_2 = p8;
            }
            v4.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4, -274039413, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$TaskChooseCard$1(p9, v10_2, p7, ((kotlin.jvm.functions.Function0) v0_2))), v4, 384, 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v10_6 = v4.endRestartGroup();
        if (v10_6) {
            v10_6.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$TaskChooseCard$2(p7, p8, p9, p11));
            return;
        } else {
            return;
        }
    }

    private static final void TaskChooseCardPreview(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.ScopeUpdateScope v10_1 = p10.startRestartGroup(115344922);
        if ((p11 == 0) && (v10_1.getSkipping())) {
            v10_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(115344922, p11, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.TaskChooseCardPreview (HostingTaskChooseScreen.kt:318)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt.TaskChooseCard(new com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel("1", "微信发客户消息任务", "通过任务频道创建的发客户消息任务，开启托管后将在托管时间内优先执行", "", "101", 1), com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$TaskChooseCardPreview$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$TaskChooseCardPreview$2.a, v10_1, 438);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v10_2 = v10_1.endRestartGroup();
        if (v10_2 != null) {
            v10_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$TaskChooseCardPreview$3(p11));
            return;
        } else {
            return;
        }
    }

    private static final void ToggleAction(boolean p49, kotlin.jvm.functions.Function0 p50, androidx.compose.ui.Modifier p51, androidx.compose.runtime.Composer p52, int p53, int p54)
    {
        androidx.compose.ui.Modifier v3_1;
        int v12_1 = p52.startRestartGroup(228604767);
        if ((p54 & 1) == 0) {
            if ((p53 & 14) != 0) {
                v3_1 = p53;
            } else {
                androidx.compose.ui.Modifier v3_4;
                if (!v12_1.changed(p49)) {
                    v3_4 = 2;
                } else {
                    v3_4 = 4;
                }
                v3_1 = (v3_4 | p53);
            }
        } else {
            v3_1 = (p53 | 6);
        }
        if ((p54 & 2) == 0) {
            if ((p53 & 112) == 0) {
                String v5_9;
                if (!v12_1.changedInstance(p50)) {
                    v5_9 = 16;
                } else {
                    v5_9 = 32;
                }
                v3_1 |= v5_9;
            }
        } else {
            v3_1 |= 48;
        }
        int v6_6;
        String v5_10 = (p54 & 4);
        if (v5_10 == null) {
            if ((p53 & 896) != 0) {
                v6_6 = p51;
            } else {
                long v7_4;
                v6_6 = p51;
                if (!v12_1.changed(p51)) {
                    v7_4 = 128;
                } else {
                    v7_4 = 256;
                }
                v3_1 |= v7_4;
            }
        } else {
            v3_1 |= 384;
        }
        if (((v3_1 & 731) == 146) && (v12_1.getSkipping())) {
            v12_1.skipToGroupEnd();
            androidx.compose.ui.Modifier v3_7 = v6_6;
            androidx.compose.runtime.Composer v26_1 = v12_1;
        } else {
            androidx.compose.ui.Modifier v15;
            if (v5_10 == null) {
                v15 = v6_6;
            } else {
                v15 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(228604767, v3_1, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.ToggleAction (HostingTaskChooseScreen.kt:264)");
            }
            androidx.compose.ui.Modifier v0_19 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            int v16_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v3_11 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v15, v16_1.pf()), p50, v12_1, (v3_1 & 112));
            v12_1.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v0_20 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v0_19, v12_1, 48);
            v12_1.startReplaceableGroup(-1323940314);
            String v5_22 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_11 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v7_9 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_4 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v9_0 = v8_4.getConstructor();
            androidx.compose.ui.Modifier v3_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_11);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v9_0);
            }
            androidx.compose.ui.Modifier v0_6;
            v12_1.disableReusing();
            long v9_1 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v9_1, v0_20, v8_4.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v5_22, v8_4.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v6_11, v8_4.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v7_9, v8_4.getSetViewConfiguration());
            v12_1.enableReusing();
            v3_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            if (!p49) {
                v0_6 = 2131231265;
            } else {
                v0_6 = 2131231266;
            }
            int v6_1;
            androidx.compose.ui.Modifier v0_7 = androidx.compose.ui.res.PainterResources_androidKt.painterResource(v0_6, v12_1, 0);
            if (!p49) {
                v6_1 = "添加";
            } else {
                v6_1 = "移除";
            }
            String v5_4;
            long v7_0 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Modifier v0_8 = v7_0;
            androidx.compose.foundation.ImageKt.Image(v0_7, v6_1, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v7_0, v16_1.w6()), 0, 0, 0, 0, v12_1, 392, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_8, v16_1.j6()), v12_1, 6);
            if (!p49) {
                v5_4 = "添加";
            } else {
                v5_4 = "移除";
            }
            int v6_2;
            if (!p49) {
                v6_2 = com.yunke.helper.compose.theme.AppColors.a.o0();
            } else {
                v6_2 = com.yunke.helper.compose.theme.AppColors.a.p0();
            }
            v26_1 = v12_1;
            androidx.compose.ui.Modifier v0_14 = v15;
            androidx.compose.material3.TextKt.Text--4IGK_g(v5_4, 0, v6_2, v16_1.k6(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, int v24, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v26_1, 3072, 0, 65522);
            v26_1.endReplaceableGroup();
            v26_1.endNode();
            v26_1.endReplaceableGroup();
            v26_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_7 = v0_14;
        }
        int v6_4 = v26_1.endRestartGroup();
        if (v6_4 != 0) {
            v6_4.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt$ToggleAction$2(p49, p50, v3_7, p53, p54));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$HostingTaskChoosePreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt.HostingTaskChoosePreview(p0, p1);
        return;
    }

    public static final synthetic void access$SaveAction(kotlin.jvm.functions.Function0 p0, androidx.compose.ui.Modifier p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt.SaveAction(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$SettingTag(kotlin.jvm.functions.Function0 p0, androidx.compose.ui.Modifier p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt.SettingTag(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$TaskChooseCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt.TaskChooseCard(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$TaskChooseCardPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt.TaskChooseCardPreview(p0, p1);
        return;
    }

    public static final synthetic void access$ToggleAction(boolean p0, kotlin.jvm.functions.Function0 p1, androidx.compose.ui.Modifier p2, androidx.compose.runtime.Composer p3, int p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt.ToggleAction(p0, p1, p2, p3, p4, p5);
        return;
    }
}
