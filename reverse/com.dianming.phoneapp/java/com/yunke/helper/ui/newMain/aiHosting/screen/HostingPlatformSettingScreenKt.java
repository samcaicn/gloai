package com.yunke.helper.ui.newMain.aiHosting.screen;
public final class HostingPlatformSettingScreenKt {
    private static final String OCCLUSION_HINT_TEXT = "状态蒙层显示是否生效必须满足以下条件：\n 1. 微信或企业微信开启对应能力\n 2. 托管没有选择任务\n 3. 回复平台只能是微信或企业微信，\n   需和已配置平台保持一致";
    private static final String PLATFORM_ROW_TYPE = "aihosting_platform_row";
    private static final androidx.compose.foundation.shape.RoundedCornerShape PlatformRowShape;

    static HostingPlatformSettingScreenKt()
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.PlatformRowShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.E5());
        return;
    }

    public static final void HostingPlatformSettingContent(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState p26, kotlin.jvm.functions.Function0 p27, kotlin.jvm.functions.Function2 p28, kotlin.jvm.functions.Function0 p29, kotlin.jvm.functions.Function1 p30, kotlin.jvm.functions.Function0 p31, androidx.compose.runtime.Composer p32, int p33)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "onMove");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "onToggleOcclusion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "onOpenMsgReply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "onSave");
        androidx.compose.runtime.Composer v12_2 = p32.startRestartGroup(-1510518396);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1510518396, p33, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingContent (HostingPlatformSettingScreen.kt:134)");
        }
        v12_2.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContent$2 v0_25 = v12_2.rememberedValue();
        if (v0_25 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
            v12_2.updateRememberedValue(p27);
            v0_25 = p27;
        }
        v12_2.endReplaceableGroup();
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContent$2 v0_41 = ((kotlin.jvm.functions.Function0) v0_25);
        kotlin.jvm.functions.Function0 v6_6 = androidx.compose.ui.Modifier.Companion;
        int v13_16 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v6_6, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.b3(), 0, 2, 0);
        v12_2.startReplaceableGroup(733328855);
        androidx.compose.ui.Alignment$Companion v20 = androidx.compose.ui.Alignment.Companion;
        int v14_19 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v20.getTopStart(), 0, v12_2, 0);
        kotlin.jvm.functions.Function0 v32_2 = v13_16;
        v12_2.startReplaceableGroup(-1323940314);
        int v13_20 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.runtime.ScopeUpdateScope v8_29 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.Modifier v10_17 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v22 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v11_12 = v22.getConstructor();
        int v15_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v32_2);
        if (v12_2.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v12_2.startReusableNode();
        if (!v12_2.getInserting()) {
            v12_2.useNode();
        } else {
            v12_2.createNode(v11_12);
        }
        v12_2.disableReusing();
        int v11_13 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
        kotlin.jvm.functions.Function0 v32_1 = v0_41;
        androidx.compose.runtime.Updater.set-impl(v11_13, v14_19, v22.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v11_13, v13_20, v22.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v11_13, v8_29, v22.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v11_13, v10_17, v22.getSetViewConfiguration());
        v12_2.enableReusing();
        v15_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
        v12_2.startReplaceableGroup(2058660585);
        boolean v17_0 = v12_2;
        androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230971, v12_2, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_6, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, v17_0, 25016, 104);
        androidx.compose.runtime.Composer v12_1 = v17_0;
        androidx.compose.ui.Modifier v10_3 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v6_6, 0, 1, 0), v12_1, 6);
        v12_1.startReplaceableGroup(-483455358);
        int v19_1 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
        int v13_3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v19_1.getTop(), v20.getStart(), v12_1, 0);
        v12_1.startReplaceableGroup(-1323940314);
        int v15_5 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v11_5 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v14_6 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContent$2 v0_12 = v22.getConstructor();
        androidx.compose.ui.Modifier v10_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_3);
        if (v12_1.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v12_1.startReusableNode();
        if (!v12_1.getInserting()) {
            v12_1.useNode();
        } else {
            v12_1.createNode(v0_12);
        }
        v12_1.disableReusing();
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContent$2 v0_14 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
        androidx.compose.runtime.Updater.set-impl(v0_14, v13_3, v22.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v0_14, v15_5, v22.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v0_14, v11_5, v22.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v0_14, v14_6, v22.getSetViewConfiguration());
        v12_1.enableReusing();
        v10_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
        v12_1.startReplaceableGroup(2058660585);
        com.yunke.helper.compose.theme.AppDimensions v16_1 = v12_1;
        com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw("回复平台设置", v32_1, 2131231884, 0, 0, 0, v16_1, 54, 56);
        androidx.compose.runtime.Composer v12_4 = v16_1;
        com.yunke.helper.compose.theme.AppDimensions v16_3 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContent$2 v0_20 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.ColumnScope.weight$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, v6_6, 1065353216, 0, 2, 0), v16_3.M5(), 0, 2, 0);
        v12_4.startReplaceableGroup(-483455358);
        androidx.compose.runtime.ScopeUpdateScope v8_12 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v19_1.getTop(), v20.getStart(), v12_4, 0);
        v12_4.startReplaceableGroup(-1323940314);
        androidx.compose.ui.Modifier v10_10 = ((androidx.compose.ui.unit.Density) v12_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v13_10 = ((androidx.compose.ui.unit.LayoutDirection) v12_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v14_12 = ((androidx.compose.ui.platform.ViewConfiguration) v12_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v15_8 = v22.getConstructor();
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContent$2 v0_21 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_20);
        if (v12_4.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v12_4.startReusableNode();
        if (!v12_4.getInserting()) {
            v12_4.useNode();
        } else {
            v12_4.createNode(v15_8);
        }
        v12_4.disableReusing();
        int v15_9 = androidx.compose.runtime.Updater.constructor-impl(v12_4);
        androidx.compose.runtime.Updater.set-impl(v15_9, v8_12, v22.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v15_9, v10_10, v22.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v15_9, v13_10, v22.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v15_9, v14_12, v22.getSetViewConfiguration());
        v12_4.enableReusing();
        v0_21.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_4)), v12_4, Integer.valueOf(0));
        v12_4.startReplaceableGroup(2058660585);
        v12_4.startReplaceableGroup(-611445201);
        if (p26.h()) {
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.OcclusionCard(p26.j(), p29, v12_4, ((p33 >> 6) & 112));
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v6_6, v16_3.m()), v12_4, 6);
        }
        v12_4.endReplaceableGroup();
        int v13_12 = v12_4;
        com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v12_4, -819245940, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContent$1$1$1$1(p26, p28, p30, p33)), v13_12, 384, 3);
        androidx.compose.runtime.Composer v12_6 = v13_12;
        v12_6.endReplaceableGroup();
        v12_6.endNode();
        v12_6.endReplaceableGroup();
        v12_6.endReplaceableGroup();
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v6_6, v16_3.m()), v12_6, 6);
        com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButtonKt.HostingGradientButton("确 认", p31, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_6, 0, 1, 0), v16_3.L5(), 0, 2, 0), 0, v12_6, (((p33 >> 12) & 112) | 390), 8);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v6_6, v16_3.T5()), v12_6, 6);
        v12_6.endReplaceableGroup();
        v12_6.endNode();
        v12_6.endReplaceableGroup();
        v12_6.endReplaceableGroup();
        v12_6.endReplaceableGroup();
        v12_6.endNode();
        v12_6.endReplaceableGroup();
        v12_6.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v8_25 = v12_6.endRestartGroup();
        if (v8_25 != null) {
            v8_25.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContent$2(p26, p27, p28, p29, p30, p31, p33));
            return;
        } else {
            return;
        }
    }

    private static final void HostingPlatformSettingContentPreview(androidx.compose.runtime.Composer p17, int p18)
    {
        androidx.compose.runtime.Composer v8 = p17.startRestartGroup(-2014144011);
        if ((p18 == 0) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2014144011, p18, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingContentPreview (HostingPlatformSettingScreen.kt:419)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContentPreview$6 v2_2 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState;
            v2_2(com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.previewPlatformRows(), 0, 0, 0, 0, 24, 0);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.HostingPlatformSettingContent(v2_2, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContentPreview$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContentPreview$2.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContentPreview$3.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContentPreview$4.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContentPreview$5.a, v8, 224696);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_2 = v8.endRestartGroup();
        if (v1_2 != null) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingContentPreview$6(p18));
            return;
        } else {
            return;
        }
    }

    public static final void HostingPlatformSettingScreen(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel p21, kotlin.jvm.functions.Function0 p22, kotlin.jvm.functions.Function1 p23, kotlin.jvm.functions.Function3 p24, androidx.compose.runtime.Composer p25, int p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "onShowToast");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "onConfirmResult");
        kotlin.jvm.functions.Function1 v11_3 = p25.startRestartGroup(1683209375);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1683209375, p26, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreen (HostingPlatformSettingScreen.kt:75)");
        }
        androidx.compose.runtime.Composer v15 = v11_3;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$3 v0_16 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p21.i(), 0, 0, 0, v15, 8, 7);
        v15.startReplaceableGroup(-492369756);
        int v5_13 = v15.rememberedValue();
        int v16_1 = androidx.compose.runtime.Composer.Companion;
        if (v5_13 == v16_1.getEmpty()) {
            v15.updateRememberedValue(p22);
            v5_13 = p22;
        }
        v15.endReplaceableGroup();
        androidx.compose.runtime.ScopeUpdateScope v6_7 = ((kotlin.jvm.functions.Function0) v5_13);
        v15.startReplaceableGroup(-492369756);
        int v5_14 = v15.rememberedValue();
        if (v5_14 == v16_1.getEmpty()) {
            v15.updateRememberedValue(p23);
            v5_14 = p23;
        }
        v15.endReplaceableGroup();
        int v5_15 = ((kotlin.jvm.functions.Function1) v5_14);
        v15.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v7_11 = v15.rememberedValue();
        if (v7_11 == v16_1.getEmpty()) {
            v15.updateRememberedValue(p24);
            v7_11 = p24;
        }
        v15.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v7_12 = ((kotlin.jvm.functions.Function3) v7_11);
        v15.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v8_6 = v15.rememberedValue();
        if (v8_6 == v16_1.getEmpty()) {
            v8_6 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$onMove$1$1(p21);
            v15.updateRememberedValue(v8_6);
        }
        v15.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v8_8 = ((kotlin.reflect.KFunction) v8_6);
        v15.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function1 v9_6 = v15.rememberedValue();
        if (v9_6 == v16_1.getEmpty()) {
            v9_6 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$onToggleOcclusion$1$1(p21);
            v15.updateRememberedValue(v9_6);
        }
        v15.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v9_8 = ((kotlin.reflect.KFunction) v9_6);
        v15.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function1 v10_7 = v15.rememberedValue();
        if (v10_7 == v16_1.getEmpty()) {
            v10_7 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$onOpenMsgReply$1$1(p21);
            v15.updateRememberedValue(v10_7);
        }
        v15.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v10_0 = ((kotlin.reflect.KFunction) v10_7);
        v15.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function1 v11_0 = v15.rememberedValue();
        if (v11_0 == v16_1.getEmpty()) {
            v11_0 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$onSave$1$1(p21);
            v15.updateRememberedValue(v11_0);
        }
        v15.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v11_2 = ((kotlin.reflect.KFunction) v11_0);
        androidx.compose.runtime.State v17 = v0_16;
        androidx.compose.runtime.EffectsKt.LaunchedEffect(kotlin.Unit.INSTANCE, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$1(p21, v5_15, v7_12, 0), v15, 70);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$3 v0_3 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0);
        v15.startReplaceableGroup(733328855);
        int v5_6 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v15, 0);
        v15.startReplaceableGroup(-1323940314);
        kotlin.jvm.functions.Function1 v12_6 = ((androidx.compose.ui.unit.Density) v15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        kotlin.jvm.functions.Function0 v14_4 = ((androidx.compose.ui.unit.LayoutDirection) v15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        kotlin.jvm.functions.Function0 v7_4 = ((androidx.compose.ui.platform.ViewConfiguration) v15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v19 = androidx.compose.ui.node.ComposeUiNode.Companion;
        boolean v20_0 = v0_3;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$3 v0_4 = v19.getConstructor();
        kotlin.jvm.functions.Function0 v2_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v20_0);
        if (v15.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v15.startReusableNode();
        if (!v15.getInserting()) {
            v15.useNode();
        } else {
            v15.createNode(v0_4);
        }
        v15.disableReusing();
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$3 v0_5 = androidx.compose.runtime.Updater.constructor-impl(v15);
        androidx.compose.runtime.Updater.set-impl(v0_5, v5_6, v19.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v0_5, v12_6, v19.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v0_5, v14_4, v19.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v0_5, v7_4, v19.getSetViewConfiguration());
        v15.enableReusing();
        v2_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15)), v15, Integer.valueOf(0));
        v15.startReplaceableGroup(2058660585);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.HostingPlatformSettingContent(com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.HostingPlatformSettingScreen$lambda$0(v17), v6_7, ((kotlin.jvm.functions.Function2) v8_8), ((kotlin.jvm.functions.Function0) v9_8), ((kotlin.jvm.functions.Function1) v10_0), ((kotlin.jvm.functions.Function0) v11_2), v15, 224696);
        int v5_10 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.HostingPlatformSettingScreen$lambda$0(v17).i();
        v15.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_2 = v15.rememberedValue();
        if (v2_2 == v16_1.getEmpty()) {
            v2_2 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$2$1$1(p21);
            v15.updateRememberedValue(v2_2);
        }
        v15.endReplaceableGroup();
        androidx.compose.runtime.ScopeUpdateScope v6_2 = ((kotlin.jvm.functions.Function0) v2_2);
        v15.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_4 = v15.rememberedValue();
        if (v2_4 == v16_1.getEmpty()) {
            v2_4 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$2$2$1(p21);
            v15.updateRememberedValue(v2_4);
        }
        v15.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v7_8 = ((kotlin.jvm.functions.Function0) v2_4);
        v15.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_6 = v15.rememberedValue();
        if (v2_6 == v16_1.getEmpty()) {
            v2_6 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$2$3$1(p21);
            v15.updateRememberedValue(v2_6);
        }
        v15.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v8_3 = ((kotlin.jvm.functions.Function0) v2_6);
        v15.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_8 = v15.rememberedValue();
        if (v2_8 == v16_1.getEmpty()) {
            v2_8 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$2$4$1(p21);
            v15.updateRememberedValue(v2_8);
        }
        v15.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v9_3 = ((kotlin.jvm.functions.Function1) v2_8);
        v15.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_10 = v15.rememberedValue();
        if (v2_10 == v16_1.getEmpty()) {
            v2_10 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$2$5$1(p21);
            v15.updateRememberedValue(v2_10);
        }
        v15.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v10_5 = ((kotlin.jvm.functions.Function1) v2_10);
        v15.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_12 = v15.rememberedValue();
        if (v2_12 == v16_1.getEmpty()) {
            v2_12 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$2$6$1(p21);
            v15.updateRememberedValue(v2_12);
        }
        v15.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v11_7 = ((kotlin.jvm.functions.Function1) v2_12);
        v15.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_14 = v15.rememberedValue();
        if (v2_14 == v16_1.getEmpty()) {
            v2_14 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$2$7$1(p21);
            v15.updateRememberedValue(v2_14);
        }
        v15.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v12_9 = ((kotlin.jvm.functions.Function1) v2_14);
        v15.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_16 = v15.rememberedValue();
        if (v2_16 == v16_1.getEmpty()) {
            v2_16 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$2$8$1(p21);
            v15.updateRememberedValue(v2_16);
        }
        v15.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_18 = ((kotlin.jvm.functions.Function1) v2_16);
        v15.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$3 v0_11 = v15.rememberedValue();
        if (v0_11 == v16_1.getEmpty()) {
            v0_11 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$2$9$1(p21);
            v15.updateRememberedValue(v0_11);
        }
        v15.endReplaceableGroup();
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.HostingMsgReplySheet(v5_10, v6_2, v7_8, v8_3, v9_3, v10_5, v11_7, v12_9, v2_18, ((kotlin.jvm.functions.Function0) v0_11), v15, 920350128);
        v15.endReplaceableGroup();
        v15.endNode();
        v15.endReplaceableGroup();
        v15.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v6_4 = v15.endRestartGroup();
        if (v6_4 != null) {
            v6_4.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$3(p21, p22, p23, p24, p26));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState HostingPlatformSettingScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) p0.getValue());
    }

    private static final void HostingPlatformSettingSheetPreview(androidx.compose.runtime.Composer p26, int p27)
    {
        androidx.compose.runtime.Composer v8_1 = p26.startRestartGroup(-897169521);
        if ((p27 == 0) && (v8_1.getSkipping())) {
            v8_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-897169521, p27, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingSheetPreview (HostingPlatformSettingScreen.kt:433)");
            }
            boolean v1_4 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0);
            v8_1.startReplaceableGroup(733328855);
            com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState v2_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v8_1, 0);
            v8_1.startReplaceableGroup(-1323940314);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$7 v4_6 = ((androidx.compose.ui.unit.Density) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$8 v5_4 = ((androidx.compose.ui.unit.LayoutDirection) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$9 v6_4 = ((androidx.compose.ui.platform.ViewConfiguration) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$10 v7_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$12 v9_3 = v7_2.getConstructor();
            boolean v1_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_4);
            if (v8_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8_1.startReusableNode();
            if (!v8_1.getInserting()) {
                v8_1.useNode();
            } else {
                v8_1.createNode(v9_3);
            }
            v8_1.disableReusing();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$12 v9_4 = androidx.compose.runtime.Updater.constructor-impl(v8_1);
            androidx.compose.runtime.Updater.set-impl(v9_4, v2_10, v7_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_4, v4_6, v7_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_4, v5_4, v7_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_4, v6_4, v7_2.getSetViewConfiguration());
            v8_1.enableReusing();
            v1_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_1)), v8_1, Integer.valueOf(0));
            v8_1.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState v2_17 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState;
            v2_17(com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.previewPlatformRows(), 1, 1, 0, 0, 24, 0);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.HostingPlatformSettingContent(v2_17, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$2.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$3.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$4.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$5.a, v8_1, 224696);
            com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState v2_0 = new com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState;
            v2_0("wechat", 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 0, 1, 10, 1000);
            androidx.compose.runtime.Composer v12_0 = v8_1;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.HostingMsgReplySheet(v2_0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$6.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$7.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$8.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$9.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$10.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$11.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$12.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$13.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$1$14.a, v12_0, 920350134);
            v8_1 = v12_0;
            v8_1.endReplaceableGroup();
            v8_1.endNode();
            v8_1.endReplaceableGroup();
            v8_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_2 = v8_1.endRestartGroup();
        if (v1_2) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingSheetPreview$2(p27));
            return;
        } else {
            return;
        }
    }

    private static final void OcclusionCard(boolean p7, kotlin.jvm.functions.Function0 p8, androidx.compose.runtime.Composer p9, int p10)
    {
        boolean v9_2;
        androidx.compose.runtime.Composer v4 = p9.startRestartGroup(-1808541470);
        if ((p10 & 14) != 0) {
            v9_2 = p10;
        } else {
            boolean v9_1;
            if (!v4.changed(p7)) {
                v9_1 = 2;
            } else {
                v9_1 = 4;
            }
            v9_2 = (v9_1 | p10);
        }
        if ((p10 & 112) == 0) {
            int v2_2;
            if (!v4.changedInstance(p8)) {
                v2_2 = 16;
            } else {
                v2_2 = 32;
            }
            v9_2 |= v2_2;
        }
        if (((v9_2 & 91) == 18) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1808541470, v9_2, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.OcclusionCard (HostingPlatformSettingScreen.kt:323)");
            }
            v4.startReplaceableGroup(-492369756);
            int v2_7 = v4.rememberedValue();
            androidx.compose.runtime.internal.ComposableLambda v3_2 = androidx.compose.runtime.Composer.Companion;
            if (v2_7 == v3_2.getEmpty()) {
                v4.updateRememberedValue(p8);
                v2_7 = p8;
            }
            v4.endReplaceableGroup();
            int v2_8 = ((kotlin.jvm.functions.Function0) v2_7);
            v4.startReplaceableGroup(-492369756);
            int v0_2 = v4.rememberedValue();
            if (v0_2 == v3_2.getEmpty()) {
                v0_2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
                v4.updateRememberedValue(v0_2);
            }
            v4.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4, 2009079324, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$OcclusionCard$1(((androidx.compose.runtime.MutableState) v0_2), p7, v2_8, v9_2)), v4, 384, 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v9_6 = v4.endRestartGroup();
        if (v9_6) {
            v9_6.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$OcclusionCard$2(p7, p8, p10));
            return;
        } else {
            return;
        }
    }

    private static final boolean OcclusionCard$lambda$24(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void OcclusionCard$lambda$25(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final void PlatformDragList(java.util.List p16, kotlin.jvm.functions.Function2 p17, kotlin.jvm.functions.Function1 p18, androidx.compose.runtime.Composer p19, int p20)
    {
        androidx.compose.runtime.Composer v13 = p19.startRestartGroup(-1833879473);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1833879473, p20, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.PlatformDragList (HostingPlatformSettingScreen.kt:216)");
        }
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$PlatformDragList$2 v4_2 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(0, 0, v13, 0, 3);
        androidx.compose.runtime.ScopeUpdateScope v3_1 = com.yunke.helper.compose.theme.AppDimensions.a;
        androidx.compose.foundation.lazy.LazyListState v5_3 = com.yunke.helper.compose.components.DragReorderKt.rememberDragReorder-TN_CM5M(v4_2, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$PlatformDragList$drag$1(p16), v3_1.z5(), p17, 0, v13, (((p20 << 6) & 7168) | 384), 16);
        androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(com.yunke.helper.compose.components.DragReorderKt.dragReorderDetector(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v5_3), com.yunke.helper.compose.components.DragReorderKt.dragReorderListHeight-qDBjuR0(p16.size(), v3_1.A5(), v3_1.z5(), v3_1.A5(), v3_1.w5())), v4_2, androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, 0, 0, v3_1.v5(), 7, 0), 0, androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v3_1.z5()), 0, 0, 0, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$PlatformDragList$1(p16, v5_3, p18), v13, 24960, 232);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v3_5 = v13.endRestartGroup();
        if (v3_5 != null) {
            v3_5.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$PlatformDragList$2(p16, p17, p18, p20));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$HostingPlatformSettingContentPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.HostingPlatformSettingContentPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingPlatformSettingSheetPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.HostingPlatformSettingSheetPreview(p0, p1);
        return;
    }

    public static final synthetic void access$OcclusionCard(boolean p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.OcclusionCard(p0, p1, p2, p3);
        return;
    }

    public static final synthetic boolean access$OcclusionCard$lambda$24(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.OcclusionCard$lambda$24(p0);
    }

    public static final synthetic void access$OcclusionCard$lambda$25(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.OcclusionCard$lambda$25(p0, p1);
        return;
    }

    public static final synthetic void access$PlatformDragList(java.util.List p0, kotlin.jvm.functions.Function2 p1, kotlin.jvm.functions.Function1 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.PlatformDragList(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic androidx.compose.foundation.shape.RoundedCornerShape access$getPlatformRowShape$p()
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.PlatformRowShape;
    }

    private static final java.util.List previewPlatformRows()
    {
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformRowUiModel[] {new com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformRowUiModel("wechat", "微信", 2131231993, 1), new com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformRowUiModel("qw", "企业微信", 2131232175, 1), new com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformRowUiModel("tiktok", "抖音", 2131231418, 0), new com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformRowUiModel("xhs", "小红书", 2131231997, 0), new com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformRowUiModel("ks", "快手", 2131231569, 0)}));
    }
}
