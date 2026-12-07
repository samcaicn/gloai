package com.yunke.helper.ui.newMain.aiHosting.screen;
public final class HostingGlobalSettingsScreenKt {

    private static final void AddTaskButton(kotlin.jvm.functions.Function0 p51, androidx.compose.ui.Modifier p52, androidx.compose.runtime.Composer p53, int p54, int p55)
    {
        boolean v4_0;
        androidx.compose.runtime.Composer v11_1 = p53.startRestartGroup(1292059519);
        if ((p55 & 1) == 0) {
            if ((p54 & 14) != 0) {
                v4_0 = p54;
            } else {
                boolean v4_3;
                if (!v11_1.changedInstance(p51)) {
                    v4_3 = 2;
                } else {
                    v4_3 = 4;
                }
                v4_0 = (v4_3 | p54);
            }
        } else {
            v4_0 = (p54 | 6);
        }
        long v6_4;
        int v5_6 = (p55 & 2);
        if (v5_6 == 0) {
            if ((p54 & 112) != 0) {
                v6_4 = p52;
            } else {
                int v7_15;
                v6_4 = p52;
                if (!v11_1.changed(p52)) {
                    v7_15 = 16;
                } else {
                    v7_15 = 32;
                }
                v4_0 |= v7_15;
            }
        } else {
            v4_0 |= 48;
        }
        if (((v4_0 & 91) == 18) && (v11_1.getSkipping())) {
            v11_1.skipToGroupEnd();
            androidx.compose.ui.Modifier v3_3 = v6_4;
        } else {
            androidx.compose.ui.Modifier v14;
            if (v5_6 == 0) {
                v14 = v6_4;
            } else {
                v14 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1292059519, v4_0, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.AddTaskButton (HostingGlobalSettingsScreen.kt:517)");
            }
            androidx.compose.ui.Modifier v3_5 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v5_22 = v3_5.p6();
            long v6_8 = androidx.compose.ui.Alignment.Companion;
            int v7_18 = v6_8.getCenter();
            long v8_9 = androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14, 0, 1, 0), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 10))));
            int v9_10 = androidx.compose.ui.unit.Dp.box-impl(v5_22);
            v11_1.startReplaceableGroup(1157296644);
            int v9_11 = v11_1.changed(v9_10);
            int v12_10 = v11_1.rememberedValue();
            if ((v9_11 != 0) || (v12_10 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v12_10 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$AddTaskButton$1$1(v5_22);
                v11_1.updateRememberedValue(v12_10);
            }
            v11_1.endReplaceableGroup();
            boolean v4_17 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.ui.draw.DrawModifierKt.drawBehind(v8_9, ((kotlin.jvm.functions.Function1) v12_10)), p51, v11_1, ((v4_0 << 3) & 112));
            v11_1.startReplaceableGroup(733328855);
            int v7_0 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v7_18, 0, v11_1, 6);
            v11_1.startReplaceableGroup(-1323940314);
            int v9_2 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_2 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v5_0 = v16_0.getConstructor();
            boolean v4_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_17);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v5_0);
            }
            v11_1.disableReusing();
            int v5_1 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v5_1, v7_0, v16_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_1, v9_2, v16_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_1, v12_2, v16_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_1, v13_2, v16_0.getSetViewConfiguration());
            v11_1.enableReusing();
            v4_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            int v5_4 = v6_8.getCenterVertically();
            int v15_1 = androidx.compose.ui.Modifier.Companion;
            long v6_1 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v15_1, 0, v3_5.o6(), 1, 0);
            v11_1.startReplaceableGroup(693286680);
            int v5_5 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v5_4, v11_1, 48);
            v11_1.startReplaceableGroup(-1323940314);
            int v7_11 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v8_3 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_7 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_0 = v16_0.getConstructor();
            long v6_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_1);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v10_0);
            }
            v11_1.disableReusing();
            int v10_1 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v10_1, v5_5, v16_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v7_11, v16_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v8_3, v16_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v9_7, v16_0.getSetViewConfiguration());
            v11_1.enableReusing();
            v6_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppDimensions v52_1 = v3_5;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231315, v11_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v15_1, v3_5.m6()), 0, 0, 0, 0, v11_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v15_1, v52_1.n6()), v11_1, 6);
            androidx.compose.runtime.Composer v25_1 = v11_1;
            v3_3 = v14;
            androidx.compose.material3.TextKt.Text--4IGK_g("增加托管任务", 0, 0, v52_1.q6(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 0, 32505854, 0), v25_1, 3078, 0, 65526);
            v11_1 = v25_1;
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
        }
        boolean v4_11 = v11_1.endRestartGroup();
        if (v4_11) {
            v4_11.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$AddTaskButton$3(p51, v3_3, p54, p55));
            return;
        } else {
            return;
        }
    }

    private static final void HostingGlobalSettingsPreview(androidx.compose.runtime.Composer p11, int p12)
    {
        androidx.compose.runtime.Composer v9 = p11.startRestartGroup(-913599384);
        if ((p12 == 0) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-913599384, p12, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsPreview (HostingGlobalSettingsScreen.kt:670)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingGlobalSettingsScreen(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel(), com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsPreview$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsPreview$2.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsPreview$3.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsPreview$4.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsPreview$5.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsPreview$6.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsPreview$7.a, v9, 14380472);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v11_3 = v9.endRestartGroup();
        if (v11_3 != null) {
            v11_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsPreview$8(p12));
            return;
        } else {
            return;
        }
    }

    public static final void HostingGlobalSettingsScreen(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel p46, kotlin.jvm.functions.Function0 p47, kotlin.jvm.functions.Function0 p48, kotlin.jvm.functions.Function0 p49, kotlin.jvm.functions.Function0 p50, kotlin.jvm.functions.Function0 p51, kotlin.jvm.functions.Function0 p52, kotlin.jvm.functions.Function1 p53, androidx.compose.runtime.Composer p54, int p55)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p46, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p47, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p48, "onAiReplyClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p49, "onAddTaskClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p50, "onMultiOpenClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p51, "onUpdateAccounts");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p52, "onSaved");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "onShowToast");
        androidx.compose.runtime.Composer v13_0 = p54.startRestartGroup(-1786489735);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1786489735, p55, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreen (HostingGlobalSettingsScreen.kt:83)");
        }
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$3 v0_8 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p46.n(), 0, 0, 0, v13_0, 8, 7);
        v13_0.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ScopeUpdateScope v10_20 = v13_0.rememberedValue();
        androidx.compose.runtime.Composer$Companion v19 = androidx.compose.runtime.Composer.Companion;
        if (v10_20 == v19.getEmpty()) {
            v13_0.updateRememberedValue(p47);
            v10_20 = p47;
        }
        v13_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v20_1 = ((kotlin.jvm.functions.Function0) v10_20);
        v13_0.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ScopeUpdateScope v10_25 = v13_0.rememberedValue();
        if (v10_25 == v19.getEmpty()) {
            v13_0.updateRememberedValue(p48);
            v10_25 = p48;
        }
        v13_0.endReplaceableGroup();
        androidx.compose.runtime.ScopeUpdateScope v10_30 = ((kotlin.jvm.functions.Function0) v10_25);
        v13_0.startReplaceableGroup(-492369756);
        boolean v11_18 = v13_0.rememberedValue();
        if (v11_18 == v19.getEmpty()) {
            v13_0.updateRememberedValue(p49);
            v11_18 = p49;
        }
        v13_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v21_1 = ((kotlin.jvm.functions.Function0) v11_18);
        v13_0.startReplaceableGroup(-492369756);
        boolean v11_19 = v13_0.rememberedValue();
        if (v11_19 == v19.getEmpty()) {
            v13_0.updateRememberedValue(p50);
            v11_19 = p50;
        }
        v13_0.endReplaceableGroup();
        boolean v11_20 = ((kotlin.jvm.functions.Function0) v11_19);
        v13_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v12_24 = v13_0.rememberedValue();
        if (v12_24 == v19.getEmpty()) {
            v13_0.updateRememberedValue(p51);
            v12_24 = p51;
        }
        v13_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v22_1 = ((kotlin.jvm.functions.Function0) v12_24);
        v13_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v12_0 = v13_0.rememberedValue();
        if (v12_0 == v19.getEmpty()) {
            v13_0.updateRememberedValue(p52);
            v12_0 = p52;
        }
        v13_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v12_1 = ((kotlin.jvm.functions.Function0) v12_0);
        v13_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v14_1 = v13_0.rememberedValue();
        if (v14_1 == v19.getEmpty()) {
            v13_0.updateRememberedValue(p53);
            v14_1 = p53;
        }
        v13_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v14_2 = ((kotlin.jvm.functions.Function1) v14_1);
        v13_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v15_1 = v13_0.rememberedValue();
        if (v15_1 == v19.getEmpty()) {
            v15_1 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onSave$1$1(p46);
            v13_0.updateRememberedValue(v15_1);
        }
        v13_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v23_1 = ((kotlin.jvm.functions.Function0) v15_1);
        v13_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v15_3 = v13_0.rememberedValue();
        if (v15_3 == v19.getEmpty()) {
            v15_3 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onSelectIdle$1$1(p46);
            v13_0.updateRememberedValue(v15_3);
        }
        v13_0.endReplaceableGroup();
        androidx.compose.ui.Modifier v24_1 = ((kotlin.reflect.KFunction) v15_3);
        v13_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v15_5 = v13_0.rememberedValue();
        if (v15_5 == v19.getEmpty()) {
            v15_5 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onRemoveTask$1$1(p46);
            v13_0.updateRememberedValue(v15_5);
        }
        v13_0.endReplaceableGroup();
        int v25_1 = ((kotlin.reflect.KFunction) v15_5);
        v13_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v15_7 = v13_0.rememberedValue();
        if (v15_7 == v19.getEmpty()) {
            v15_7 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onMoveTask$1$1(p46);
            v13_0.updateRememberedValue(v15_7);
        }
        v13_0.endReplaceableGroup();
        int v26_1 = ((kotlin.reflect.KFunction) v15_7);
        v13_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v15_9 = v13_0.rememberedValue();
        if (v15_9 == v19.getEmpty()) {
            v15_9 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onShowWorkTimeSheet$1$1(p46);
            v13_0.updateRememberedValue(v15_9);
        }
        v13_0.endReplaceableGroup();
        int v27_1 = ((kotlin.reflect.KFunction) v15_9);
        v13_0.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v15_11 = v13_0.rememberedValue();
        if (v15_11 == v19.getEmpty()) {
            v15_11 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onDismissWorkTimeSheet$1$1(p46);
            v13_0.updateRememberedValue(v15_11);
        }
        v13_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v15_13 = ((kotlin.reflect.KFunction) v15_11);
        v13_0.startReplaceableGroup(1157296644);
        int v9_12 = v13_0.changed(v14_2);
        kotlin.jvm.functions.Function0 v2_1 = v13_0.rememberedValue();
        if ((v9_12 != 0) || (v2_1 == v19.getEmpty())) {
            v2_1 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$onConfirmWorkTime$1$1(p46, v14_2);
            v13_0.updateRememberedValue(v2_1);
        }
        v13_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_3 = ((kotlin.jvm.functions.Function2) v2_1);
        androidx.compose.runtime.Composer v16_0 = v10_30;
        androidx.compose.runtime.EffectsKt.LaunchedEffect(kotlin.Unit.INSTANCE, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$1(p46, v14_2, v12_1, 0), v13_0, 70);
        kotlin.jvm.functions.Function0 v3_3 = androidx.compose.ui.Modifier.Companion;
        kotlin.jvm.functions.Function0 v14_4 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_3, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.b3(), 0, 2, 0);
        v13_0.startReplaceableGroup(733328855);
        androidx.compose.ui.Alignment$Companion v34 = androidx.compose.ui.Alignment.Companion;
        androidx.compose.foundation.layout.Arrangement v18_0 = v14_4;
        int v9_18 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v34.getTopStart(), 0, v13_0, 0);
        float v28_1 = v15_13;
        v13_0.startReplaceableGroup(-1323940314);
        kotlin.jvm.functions.Function0 v15_17 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.runtime.ScopeUpdateScope v10_3 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        kotlin.jvm.functions.Function0 v12_6 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v35 = androidx.compose.ui.node.ComposeUiNode.Companion;
        kotlin.jvm.functions.Function0 v14_6 = v35.getConstructor();
        kotlin.jvm.functions.Function0 v4_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v18_0);
        if (v13_0.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v13_0.startReusableNode();
        if (!v13_0.getInserting()) {
            v13_0.useNode();
        } else {
            v13_0.createNode(v14_6);
        }
        v13_0.disableReusing();
        kotlin.jvm.functions.Function0 v14_7 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
        androidx.compose.runtime.Updater.set-impl(v14_7, v9_18, v35.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v14_7, v15_17, v35.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v14_7, v10_3, v35.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v14_7, v12_6, v35.getSetViewConfiguration());
        v13_0.enableReusing();
        v4_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
        v13_0.startReplaceableGroup(2058660585);
        androidx.compose.runtime.Composer v16_1 = v13_0;
        kotlin.reflect.KFunction v38 = v28_1;
        kotlin.jvm.functions.Function0 v37 = v11_20;
        kotlin.jvm.functions.Function0 v5_8 = v16_0;
        androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230971, v13_0, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_3, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, v16_1, 25016, 104);
        androidx.compose.runtime.Composer v13_2 = v16_1;
        int v9_26 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_3, 0, 1, 0), v13_2, 6);
        v13_2.startReplaceableGroup(-483455358);
        androidx.compose.foundation.layout.Arrangement v18_5 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
        kotlin.jvm.functions.Function0 v12_10 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v18_5.getTop(), v34.getStart(), v13_2, 0);
        v13_2.startReplaceableGroup(-1323940314);
        kotlin.jvm.functions.Function0 v15_22 = ((androidx.compose.ui.unit.Density) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.runtime.ScopeUpdateScope v10_10 = ((androidx.compose.ui.unit.LayoutDirection) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        boolean v11_5 = ((androidx.compose.ui.platform.ViewConfiguration) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        kotlin.jvm.functions.Function0 v14_12 = v35.getConstructor();
        int v9_28 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_26);
        if (v13_2.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v13_2.startReusableNode();
        if (!v13_2.getInserting()) {
            v13_2.useNode();
        } else {
            v13_2.createNode(v14_12);
        }
        v13_2.disableReusing();
        kotlin.jvm.functions.Function0 v14_14 = androidx.compose.runtime.Updater.constructor-impl(v13_2);
        androidx.compose.runtime.Updater.set-impl(v14_14, v12_10, v35.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v14_14, v15_22, v35.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v14_14, v10_10, v35.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v14_14, v11_5, v35.getSetViewConfiguration());
        v13_2.enableReusing();
        v9_28.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_2)), v13_2, Integer.valueOf(0));
        v13_2.startReplaceableGroup(2058660585);
        kotlin.jvm.functions.Function0 v15_24 = v13_2;
        com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw("全局设置", v20_1, 2131231884, 0, 0, 0, v15_24, 54, 56);
        androidx.compose.runtime.Composer v13_4 = v15_24;
        kotlin.jvm.functions.Function0 v15_25 = com.yunke.helper.compose.theme.AppDimensions.a;
        int v9_32 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.ColumnScope.weight$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, v3_3, 1065353216, 0, 2, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v13_4, 0, 1), 0, 0, 0, 14, 0), v15_25.s(), 0, 2, 0);
        v13_4.startReplaceableGroup(-483455358);
        kotlin.jvm.functions.Function0 v4_13 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v18_5.getTop(), v34.getStart(), v13_4, 0);
        v13_4.startReplaceableGroup(-1323940314);
        androidx.compose.runtime.ScopeUpdateScope v10_19 = ((androidx.compose.ui.unit.Density) v13_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        kotlin.jvm.functions.Function0 v12_16 = ((androidx.compose.ui.unit.LayoutDirection) v13_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        kotlin.jvm.functions.Function0 v14_20 = ((androidx.compose.ui.platform.ViewConfiguration) v13_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        kotlin.jvm.functions.Function1 v8_1 = v35.getConstructor();
        int v9_34 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_32);
        if (v13_4.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v13_4.startReusableNode();
        if (!v13_4.getInserting()) {
            v13_4.useNode();
        } else {
            v13_4.createNode(v8_1);
        }
        v13_4.disableReusing();
        kotlin.jvm.functions.Function1 v8_2 = androidx.compose.runtime.Updater.constructor-impl(v13_4);
        androidx.compose.runtime.Updater.set-impl(v8_2, v4_13, v35.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v8_2, v10_19, v35.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v8_2, v12_16, v35.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v8_2, v14_20, v35.getSetViewConfiguration());
        v13_4.enableReusing();
        v9_34.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_4)), v13_4, Integer.valueOf(0));
        v13_4.startReplaceableGroup(2058660585);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingValueRowCard("AI智能回复", com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingGlobalSettingsScreen$lambda$0(v0_8).p(), v5_8, v13_4, 390);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_3, v15_25.m()), v13_4, 6);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingValueRowCard("工作时间", com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingGlobalSettingsScreen$lambda$0(v0_8).C(), ((kotlin.jvm.functions.Function0) v27_1), v13_4, 390);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_3, v15_25.m()), v13_4, 6);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.IdleHostingCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingGlobalSettingsScreen$lambda$0(v0_8).s(), ((kotlin.jvm.functions.Function1) v24_1), v13_4, 48);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_3, v15_25.m()), v13_4, 6);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingTasksCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingGlobalSettingsScreen$lambda$0(v0_8).z(), ((kotlin.jvm.functions.Function1) v25_1), ((kotlin.jvm.functions.Function2) v26_1), v21_1, v13_4, 3512);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_3, v15_25.m()), v13_4, 6);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.MultiOpenCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingGlobalSettingsScreen$lambda$0(v0_8).u(), v37, v13_4, 56);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_3, v15_25.m()), v13_4, 6);
        v13_4.endReplaceableGroup();
        v13_4.endNode();
        v13_4.endReplaceableGroup();
        v13_4.endReplaceableGroup();
        com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButtonKt.HostingGradientButton("保存设置", v23_1, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v3_3, v15_25.s(), 0, 2, 0)), 0, 0, 0, v15_25.T5(), 7, 0), (com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingGlobalSettingsScreen$lambda$0(v0_8).w() ^ 1), v13_4, 54, 0);
        v13_4.endReplaceableGroup();
        v13_4.endNode();
        v13_4.endReplaceableGroup();
        v13_4.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v15_27 = v38;
        kotlin.jvm.functions.Function0 v14_23 = v13_4;
        com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt.HostingOverlay(com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingGlobalSettingsScreen$lambda$0(v0_8).y(), ((kotlin.jvm.functions.Function0) v15_27), 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v13_4, -63093684, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$2$2(v2_3, v15_27, v0_8)), v14_23, 24624, 12);
        androidx.compose.runtime.Composer v13_6 = v14_23;
        int v9_41 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingGlobalSettingsScreen$lambda$0(v0_8).x();
        androidx.compose.runtime.ScopeUpdateScope v10_29 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingGlobalSettingsScreen$lambda$0(v0_8).t();
        boolean v11_17 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingGlobalSettingsScreen$lambda$0(v0_8).q();
        v13_6.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_8 = v13_6.rememberedValue();
        if (v2_8 == v19.getEmpty()) {
            v2_8 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$2$3$1(p46);
            v13_6.updateRememberedValue(v2_8);
        }
        v13_6.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v12_21 = ((kotlin.jvm.functions.Function0) v2_8);
        v13_6.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_10 = v13_6.rememberedValue();
        if (v2_10 == v19.getEmpty()) {
            v2_10 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$2$4$1(p46);
            v13_6.updateRememberedValue(v2_10);
        }
        v13_6.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_12 = ((kotlin.jvm.functions.Function2) v2_10);
        v13_6.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$3 v0_11 = v13_6.rememberedValue();
        if (v0_11 == v19.getEmpty()) {
            v0_11 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$2$5$1(p46);
            v13_6.updateRememberedValue(v0_11);
        }
        v13_6.endReplaceableGroup();
        androidx.compose.runtime.Composer v16_6 = v13_6;
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt.HostingMultiOpenSheet(v9_41, v10_29, v11_17, v12_21, v2_12, v22_1, ((kotlin.jvm.functions.Function0) v0_11), v16_6, 1797184);
        androidx.compose.runtime.Composer v13_8 = v16_6;
        v13_8.endReplaceableGroup();
        v13_8.endNode();
        v13_8.endReplaceableGroup();
        v13_8.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v10_31 = v13_8.endRestartGroup();
        if (v10_31 != null) {
            v10_31.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$3(p46, p47, p48, p49, p50, p51, p52, p53, p55));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState HostingGlobalSettingsScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) p0.getValue());
    }

    private static final void HostingTaskRow(com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskUiModel p62, kotlin.jvm.functions.Function0 p63, androidx.compose.ui.Modifier p64, androidx.compose.runtime.Composer p65, int p66, int p67)
    {
        androidx.compose.ui.Modifier v3_0;
        float v1_0;
        androidx.compose.runtime.Composer v12_1 = p65.startRestartGroup(2133146616);
        if ((p67 & 1) == 0) {
            if ((p66 & 14) != 0) {
                v1_0 = p62;
                v3_0 = p66;
            } else {
                androidx.compose.ui.Modifier v3_2;
                v1_0 = p62;
                if (!v12_1.changed(p62)) {
                    v3_2 = 2;
                } else {
                    v3_2 = 4;
                }
                v3_0 = (v3_2 | p66);
            }
        } else {
            v3_0 = (p66 | 6);
            v1_0 = p62;
        }
        if ((p67 & 2) == 0) {
            if ((p66 & 112) == 0) {
                androidx.compose.ui.graphics.painter.Painter v5_19;
                if (!v12_1.changedInstance(p63)) {
                    v5_19 = 16;
                } else {
                    v5_19 = 32;
                }
                v3_0 |= v5_19;
            }
        } else {
            v3_0 |= 48;
        }
        String v6_15;
        androidx.compose.ui.graphics.painter.Painter v5_25 = (p67 & 4);
        if (v5_25 == null) {
            if ((p66 & 896) != 0) {
                v6_15 = p64;
            } else {
                androidx.compose.ui.Modifier v7_8;
                v6_15 = p64;
                if (!v12_1.changed(p64)) {
                    v7_8 = 128;
                } else {
                    v7_8 = 256;
                }
                v3_0 |= v7_8;
            }
        } else {
            v3_0 |= 384;
        }
        if (((v3_0 & 731) == 146) && (v12_1.getSkipping())) {
            v12_1.skipToGroupEnd();
            androidx.compose.ui.Modifier v3_7 = v6_15;
        } else {
            androidx.compose.ui.Modifier$Companion v15_1;
            if (v5_25 == null) {
                v15_1 = v6_15;
            } else {
                v15_1 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2133146616, v3_0, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskRow (HostingGlobalSettingsScreen.kt:458)");
            }
            boolean v0_5 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.graphics.painter.Painter v5_32 = v0_5.getCenterVertically();
            int v16_2 = com.yunke.helper.compose.theme.AppColors.a;
            com.yunke.helper.compose.theme.AppDimensions v30 = com.yunke.helper.compose.theme.AppDimensions.a;
            String v6_21 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v15_1, 0, 1, 0), v16_2.P(), com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.getHostingInnerRowShape()), v30.G6(), 0, 0, 0, 14, 0);
            v12_1.startReplaceableGroup(693286680);
            androidx.compose.ui.graphics.painter.Painter v5_33 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v5_32, v12_1, 48);
            v12_1.startReplaceableGroup(-1323940314);
            int v8_2 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_2 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v31 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_0 = v31.getConstructor();
            String v6_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_21);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v11_0);
            }
            v12_1.disableReusing();
            int v11_1 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v11_1, v5_33, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_2, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_2, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v10_2, v31.getSetViewConfiguration());
            v12_1.enableReusing();
            v6_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            int v9_4 = androidx.compose.ui.Modifier.Companion;
            int v23_0 = v15_1;
            androidx.compose.ui.Modifier$Companion v15_0 = v9_4;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231310, v12_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v9_4, v30.x6()), 0, 0, 0, 0, v12_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v15_0, v30.t5()), v12_1, 6);
            v12_1.startReplaceableGroup(-1688966280);
            if (!kotlin.text.StringsKt.isBlank(v1_0.f())) {
                com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt.HostingFuncIcon-DzVHIIc(v1_0.f(), v30.y6(), 0, 0, v12_1, 48, 12);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v15_0, v30.z6()), v12_1, 6);
            }
            v12_1.endReplaceableGroup();
            androidx.compose.runtime.Composer v26 = v12_1;
            androidx.compose.ui.Modifier v33_2 = v23_0;
            androidx.compose.ui.Alignment$Companion v64_1 = v0_5;
            boolean v0_1 = v15_0;
            androidx.compose.material3.TextKt.Text--4IGK_g(v1_0.h(), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v15_0, 1065353216, 0, 2, 0), 0, v30.H6(), 0, v30.H6(), 5, 0), v16_2.O3(), v30.I6(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v26, 3456, 0, 65520);
            v12_1 = v26;
            androidx.compose.ui.graphics.painter.Painter v5_20 = v64_1.getCenter();
            androidx.compose.ui.Modifier v3_5 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_1, v30.D6()), p63, v12_1, ((v3_0 & 112) | 6));
            v12_1.startReplaceableGroup(733328855);
            float v1_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_20, 0, v12_1, 6);
            v12_1.startReplaceableGroup(-1323940314);
            androidx.compose.ui.graphics.painter.Painter v5_24 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            String v6_13 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v7_5 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_6 = v31.getConstructor();
            androidx.compose.ui.Modifier v3_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_5);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v8_6);
            }
            v12_1.disableReusing();
            int v8_7 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v8_7, v1_4, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_7, v5_24, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_7, v6_13, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_7, v7_5, v31.getSetViewConfiguration());
            v12_1.enableReusing();
            v3_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231316, v12_1, 0), "移除任务", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_1, v30.C6()), 0, 0, 0, 0, v12_1, 440, 120);
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_7 = v33_2;
        }
        String v6_17 = v12_1.endRestartGroup();
        if (v6_17 != null) {
            v6_17.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingTaskRow$2(p62, p63, v3_7, p66, p67));
            return;
        } else {
            return;
        }
    }

    private static final void HostingTasksCard(java.util.List p18, kotlin.jvm.functions.Function1 p19, kotlin.jvm.functions.Function2 p20, kotlin.jvm.functions.Function0 p21, androidx.compose.runtime.Composer p22, int p23)
    {
        androidx.compose.runtime.Composer v11_0 = p22.startRestartGroup(-392797359);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-392797359, p23, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingTasksCard (HostingGlobalSettingsScreen.kt:380)");
        }
        kotlin.jvm.functions.Function0 v4;
        v11_0.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingTasksCard$2 v0_2 = v11_0.rememberedValue();
        if (v0_2 != androidx.compose.runtime.Composer.Companion.getEmpty()) {
            v4 = p21;
        } else {
            v4 = p21;
            v11_0.updateRememberedValue(p21);
            v0_2 = p21;
        }
        v11_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v16_1 = ((kotlin.jvm.functions.Function0) v0_2);
        androidx.compose.foundation.lazy.LazyListState v15 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(0, 0, v11_0, 0, 3);
        androidx.compose.runtime.Composer v9_1 = v11_0;
        com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11_0, 2063372247, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingTasksCard$1(p18, com.yunke.helper.compose.components.DragReorderKt.rememberDragReorder-TN_CM5M(v15, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingTasksCard$drag$1(p18), com.yunke.helper.compose.theme.AppDimensions.a.E6(), p20, 0, v11_0, (((p23 << 3) & 7168) | 384), 16), v15, v16_1, p19)), v9_1, 384, 3);
        androidx.compose.runtime.Composer v11_2 = v9_1;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v6_2 = v11_2.endRestartGroup();
        if (v6_2 != null) {
            v6_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingTasksCard$2(p18, p19, p20, v4, p23));
            return;
        } else {
            return;
        }
    }

    private static final void HostingValueRowCard(String p7, String p8, kotlin.jvm.functions.Function0 p9, androidx.compose.runtime.Composer p10, int p11)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingValueRowCard$2 v10_2;
        androidx.compose.runtime.Composer v4 = p10.startRestartGroup(-802939381);
        if ((p11 & 14) != 0) {
            v10_2 = p11;
        } else {
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingValueRowCard$2 v10_1;
            if (!v4.changed(p7)) {
                v10_1 = 2;
            } else {
                v10_1 = 4;
            }
            v10_2 = (v10_1 | p11);
        }
        if ((p11 & 112) == 0) {
            kotlin.jvm.functions.Function0 v1_2;
            if (!v4.changed(p8)) {
                v1_2 = 16;
            } else {
                v1_2 = 32;
            }
            v10_2 |= v1_2;
        }
        if ((p11 & 896) == 0) {
            kotlin.jvm.functions.Function0 v1_5;
            if (!v4.changedInstance(p9)) {
                v1_5 = 128;
            } else {
                v1_5 = 256;
            }
            v10_2 |= v1_5;
        }
        if (((v10_2 & 731) == 146) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
            kotlin.jvm.functions.Function0 v1_8 = p9;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-802939381, v10_2, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingValueRowCard (HostingGlobalSettingsScreen.kt:281)");
            }
            v1_8 = p9;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(p9, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4, 485109905, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingValueRowCard$1(p7, v10_2, p8)), v4, (((v10_2 >> 6) & 14) | 384), 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_2 = v4.endRestartGroup();
        if (v9_2 != null) {
            v9_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$HostingValueRowCard$2(p7, p8, v1_8, p11));
            return;
        } else {
            return;
        }
    }

    private static final void IdleHostingCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration p7, kotlin.jvm.functions.Function1 p8, androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.ScopeUpdateScope v9_2;
        androidx.compose.runtime.Composer v4 = p9.startRestartGroup(-130960635);
        if ((p10 & 14) != 0) {
            v9_2 = p10;
        } else {
            androidx.compose.runtime.ScopeUpdateScope v9_1;
            if (!v4.changed(p7)) {
                v9_1 = 2;
            } else {
                v9_1 = 4;
            }
            v9_2 = (v9_1 | p10);
        }
        if ((p10 & 112) == 0) {
            int v1_2;
            if (!v4.changedInstance(p8)) {
                v1_2 = 16;
            } else {
                v1_2 = 32;
            }
            v9_2 |= v1_2;
        }
        if (((v9_2 & 91) == 18) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-130960635, v9_2, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.IdleHostingCard (HostingGlobalSettingsScreen.kt:323)");
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4, 733821963, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$IdleHostingCard$1(p7, p8, v9_2)), v4, 384, 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_6 = v4.endRestartGroup();
        if (v9_6 != null) {
            v9_6.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$IdleHostingCard$2(p7, p8, p10));
            return;
        } else {
            return;
        }
    }

    private static final void MultiOpenAvatar(String p11, androidx.compose.runtime.Composer p12, int p13)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$MultiOpenAvatar$1 v12_2;
        androidx.compose.runtime.Composer v8 = p12.startRestartGroup(-782966399);
        if ((p13 & 14) != 0) {
            v12_2 = p13;
        } else {
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$MultiOpenAvatar$1 v12_1;
            if (!v8.changed(p11)) {
                v12_1 = 2;
            } else {
                v12_1 = 4;
            }
            v12_2 = (v12_1 | p13);
        }
        if (((v12_2 & 11) == 2) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
            String v1_1 = p11;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-782966399, v12_2, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.MultiOpenAvatar (HostingGlobalSettingsScreen.kt:657)");
            }
            v1_1 = p11;
            com.yunke.helper.compose.components.GlideCircleAvatarKt.GlideCircleAvatar-GQHYyFg(p11, com.yunke.helper.compose.theme.AppDimensions.a.s3(), 0, 2131231604, androidx.compose.ui.unit.Dp.constructor-impl(((float) 0)), 0, v8, ((v12_2 & 14) | 24624), 36);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v11_2 = v8.endRestartGroup();
        if (v11_2 != null) {
            v11_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$MultiOpenAvatar$1(v1_1, p13));
            return;
        } else {
            return;
        }
    }

    private static final void MultiOpenCard(java.util.List p7, kotlin.jvm.functions.Function0 p8, androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.Composer v4 = p9.startRestartGroup(1181039811);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1181039811, p10, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.MultiOpenCard (HostingGlobalSettingsScreen.kt:567)");
        }
        v4.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ScopeUpdateScope v9_1 = v4.rememberedValue();
        if (v9_1 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
            v4.updateRememberedValue(p8);
            v9_1 = p8;
        }
        v4.endReplaceableGroup();
        com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(((kotlin.jvm.functions.Function0) v9_1), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4, 1577660157, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$MultiOpenCard$1(p7)), v4, 390, 2);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v9_5 = v4.endRestartGroup();
        if (v9_5 != null) {
            v9_5.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$MultiOpenCard$2(p7, p8, p10));
            return;
        } else {
            return;
        }
    }

    private static final void MultiOpenPlatformRow(com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel p21, androidx.compose.runtime.Composer p22, int p23)
    {
        int v3_9;
        androidx.compose.runtime.Composer v10 = p22.startRestartGroup(-1475472565);
        if ((p23 & 14) != 0) {
            v3_9 = p23;
        } else {
            int v3_7;
            if (!v10.changed(p21)) {
                v3_7 = 2;
            } else {
                v3_7 = 4;
            }
            v3_9 = (v3_7 | p23);
        }
        if (((v3_9 & 11) == 2) && (v10.getSkipping())) {
            v10.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1475472565, p23, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.MultiOpenPlatformRow (HostingGlobalSettingsScreen.kt:615)");
            }
            boolean v2_13 = androidx.compose.ui.Alignment.Companion;
            int v3_20 = v2_13.getCenterVertically();
            androidx.compose.ui.node.ComposeUiNode$Companion v13_1 = androidx.compose.ui.Modifier.Companion;
            int v5_8 = com.yunke.helper.compose.theme.AppDimensions.a;
            String v4_16 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v13_1, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.P(), com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.getHostingInnerRowShape()), v5_8.G6(), v5_8.w3());
            v10.startReplaceableGroup(693286680);
            androidx.compose.runtime.Composer v15_2 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v3_27 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v15_2.getStart(), v3_20, v10, 48);
            v10.startReplaceableGroup(-1323940314);
            int v8_9 = ((androidx.compose.ui.unit.Density) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.Density v9_12 = ((androidx.compose.ui.unit.LayoutDirection) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.unit.LayoutDirection v11_6 = ((androidx.compose.ui.platform.ViewConfiguration) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            boolean v16_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.platform.ViewConfiguration v12_4 = v16_2.getConstructor();
            String v4_18 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_16);
            if (v10.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10.startReusableNode();
            if (!v10.getInserting()) {
                v10.useNode();
            } else {
                v10.createNode(v12_4);
            }
            v10.disableReusing();
            androidx.compose.ui.platform.ViewConfiguration v12_5 = androidx.compose.runtime.Updater.constructor-impl(v10);
            androidx.compose.runtime.Updater.set-impl(v12_5, v3_27, v16_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_5, v8_9, v16_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_5, v9_12, v16_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_5, v11_6, v16_2.getSetViewConfiguration());
            v10.enableReusing();
            v4_18.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10)), v10, Integer.valueOf(0));
            v10.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p21.h(), v10, 0), p21.j(), androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v13_1, v5_8.u3()), 0, 0, 0, 0, v10, 392, 120);
            int v5_2 = v13_1;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v5_2, 1065353216, 0, 2, 0), v10, 0);
            boolean v2_0 = v2_13.getCenterVertically();
            v10.startReplaceableGroup(693286680);
            boolean v2_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v15_2.getStart(), v2_0, v10, 48);
            int v3_12 = -1323940314;
            v10.startReplaceableGroup(-1323940314);
            String v4_7 = ((androidx.compose.ui.unit.Density) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_5 = ((androidx.compose.ui.unit.LayoutDirection) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            Integer v7_4 = ((androidx.compose.ui.platform.ViewConfiguration) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_4 = v16_2.getConstructor();
            int v5_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_2);
            if (v10.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10.startReusableNode();
            if (!v10.getInserting()) {
                v10.useNode();
            } else {
                v10.createNode(v8_4);
            }
            v10.disableReusing();
            int v8_5 = androidx.compose.runtime.Updater.constructor-impl(v10);
            androidx.compose.runtime.Updater.set-impl(v8_5, v2_1, v16_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_5, v4_7, v16_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_5, v6_5, v16_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_5, v7_4, v16_2.getSetViewConfiguration());
            v10.enableReusing();
            v5_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10)), v10, Integer.valueOf(0));
            v10.startReplaceableGroup(2058660585);
            v10.startReplaceableGroup(558184967);
            boolean v2_10 = p21.g().iterator();
            int v6_6 = 0;
            while (v2_10.hasNext()) {
                String v4_10 = v2_10.next();
                int v5_4 = (v6_6 + 1);
                if (v6_6 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                int v6_9;
                String v4_11 = ((String) v4_10);
                if (v6_6 != 0) {
                    int v6_7 = com.yunke.helper.compose.theme.AppDimensions.a;
                    v6_9 = androidx.compose.ui.unit.Dp.constructor-impl((v6_7.s3() - v6_7.r3()));
                } else {
                    v6_9 = com.yunke.helper.compose.theme.AppDimensions.a.s3();
                }
                int v6_11 = androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(androidx.compose.ui.Modifier.Companion, v6_9);
                v10.startReplaceableGroup(733328855);
                Integer v7_9 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v10, 0);
                v10.startReplaceableGroup(v3_12);
                androidx.compose.ui.unit.Density v9_9 = ((androidx.compose.ui.unit.Density) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                androidx.compose.ui.unit.LayoutDirection v11_3 = ((androidx.compose.ui.unit.LayoutDirection) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                androidx.compose.ui.platform.ViewConfiguration v12_3 = ((androidx.compose.ui.platform.ViewConfiguration) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.ui.node.ComposeUiNode$Companion v13_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
                androidx.compose.runtime.Composer v15_0 = v13_0.getConstructor();
                int v6_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_11);
                if (v10.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v10.startReusableNode();
                if (!v10.getInserting()) {
                    v10.useNode();
                } else {
                    v10.createNode(v15_0);
                }
                v10.disableReusing();
                androidx.compose.runtime.Composer v15_1 = androidx.compose.runtime.Updater.constructor-impl(v10);
                androidx.compose.runtime.Updater.set-impl(v15_1, v7_9, v13_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v15_1, v9_9, v13_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v15_1, v11_3, v13_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v15_1, v12_3, v13_0.getSetViewConfiguration());
                v10.enableReusing();
                v6_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10)), v10, Integer.valueOf(0));
                v10.startReplaceableGroup(2058660585);
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.MultiOpenAvatar(v4_11, v10, 0);
                v10.endReplaceableGroup();
                v10.endNode();
                v10.endReplaceableGroup();
                v10.endReplaceableGroup();
                v6_6 = v5_4;
                v3_12 = -1323940314;
            }
            v10.endReplaceableGroup();
            v10.endReplaceableGroup();
            v10.endNode();
            v10.endReplaceableGroup();
            v10.endReplaceableGroup();
            v10.endReplaceableGroup();
            v10.endNode();
            v10.endReplaceableGroup();
            v10.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_12 = v10.endRestartGroup();
        if (v2_12) {
            v2_12.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$MultiOpenPlatformRow$2(p21, p23));
            return;
        } else {
            return;
        }
    }

    private static final void SectionTitle(String p41, androidx.compose.ui.Modifier p42, androidx.compose.runtime.Composer p43, int p44, int p45)
    {
        int v3_4;
        boolean v2_3 = p43.startRestartGroup(1956874209);
        if ((p45 & 1) == 0) {
            if ((p44 & 14) != 0) {
                v3_4 = p44;
            } else {
                int v3_3;
                if (!v2_3.changed(p41)) {
                    v3_3 = 2;
                } else {
                    v3_3 = 4;
                }
                v3_4 = (p44 | v3_3);
            }
        } else {
            v3_4 = (p44 | 6);
        }
        long v5_2;
        long v4_2 = (p45 & 2);
        if (v4_2 == 0) {
            if ((p44 & 112) != 0) {
                v5_2 = p42;
            } else {
                int v6_1;
                v5_2 = p42;
                if (!v2_3.changed(p42)) {
                    v6_1 = 16;
                } else {
                    v6_1 = 32;
                }
                v3_4 |= v6_1;
            }
        } else {
            v3_4 |= 48;
        }
        if (((v3_4 & 91) == 18) && (v2_3.getSkipping())) {
            v2_3.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v21_0 = v2_3;
            int v1_1 = v5_2;
        } else {
            long v4_3;
            if (v4_2 == 0) {
                v4_3 = v5_2;
            } else {
                v4_3 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1956874209, v3_4, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.SectionTitle (HostingGlobalSettingsScreen.kt:360)");
            }
            v21_0 = v2_3;
            v1_1 = v4_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(p41, v1_1, com.yunke.helper.compose.theme.AppColors.a.O3(), com.yunke.helper.compose.theme.AppDimensions.a.R5(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v21_0, ((200064 | (v3_4 & 14)) | (v3_4 & 112)), 0, 65488);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_1 = v21_0.endRestartGroup();
        if (v2_1) {
            v2_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$SectionTitle$1(p41, v1_1, p44, p45));
            return;
        } else {
            return;
        }
    }

    private static final void ValueRowArrow(androidx.compose.runtime.Composer p11, int p12)
    {
        androidx.compose.runtime.Composer v8 = p11.startRestartGroup(1581066380);
        if ((p12 == 0) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1581066380, p12, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.ValueRowArrow (HostingGlobalSettingsScreen.kt:313)");
            }
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231263, v8, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppDimensions.a.a()), 0, 0, 0, 0, v8, 440, 120);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v11_5 = v8.endRestartGroup();
        if (v11_5 != null) {
            v11_5.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$ValueRowArrow$1(p12));
            return;
        } else {
            return;
        }
    }

    private static final void WorkTimeSheetContent(String p64, String p65, kotlin.jvm.functions.Function2 p66, kotlin.jvm.functions.Function0 p67, androidx.compose.runtime.Composer p68, int p69)
    {
        String v6_0;
        androidx.compose.runtime.Composer v10_2 = p68.startRestartGroup(2139418874);
        if ((p69 & 14) != 0) {
            v6_0 = p69;
        } else {
            String v6_2;
            if (!v10_2.changed(p64)) {
                v6_2 = 2;
            } else {
                v6_2 = 4;
            }
            v6_0 = (v6_2 | p69);
        }
        if ((p69 & 112) == 0) {
            kotlin.jvm.functions.Function0 v7_4;
            if (!v10_2.changed(p65)) {
                v7_4 = 16;
            } else {
                v7_4 = 32;
            }
            v6_0 |= v7_4;
        }
        if ((p69 & 896) == 0) {
            kotlin.jvm.functions.Function0 v7_11;
            if (!v10_2.changedInstance(p66)) {
                v7_11 = 128;
            } else {
                v7_11 = 256;
            }
            v6_0 |= v7_11;
        }
        if ((p69 & 7168) == 0) {
            kotlin.jvm.functions.Function0 v7_18;
            if (!v10_2.changedInstance(p67)) {
                v7_18 = 1024;
            } else {
                v7_18 = 2048;
            }
            v6_0 |= v7_18;
        }
        if (((v6_0 & 5851) == 1170) && (v10_2.getSkipping())) {
            v10_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2139418874, p69, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.WorkTimeSheetContent (HostingGlobalSettingsScreen.kt:229)");
            }
            v10_2.startReplaceableGroup(-492369756);
            String v6_29 = v10_2.rememberedValue();
            androidx.compose.runtime.Composer$Companion v31 = androidx.compose.runtime.Composer.Companion;
            if (v6_29 == v31.getEmpty()) {
                v10_2.updateRememberedValue(p66);
                v6_29 = p66;
            }
            v10_2.endReplaceableGroup();
            float v15_5 = ((kotlin.jvm.functions.Function2) v6_29);
            v10_2.startReplaceableGroup(-492369756);
            String v6_31 = v10_2.rememberedValue();
            if (v6_31 == v31.getEmpty()) {
                v10_2.updateRememberedValue(p67);
                v6_31 = p67;
            }
            v10_2.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v7_29 = ((kotlin.jvm.functions.Function0) v6_31);
            v10_2.startReplaceableGroup(-492369756);
            String v6_32 = v10_2.rememberedValue();
            if (v6_32 == v31.getEmpty()) {
                v6_32 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(p64, 0, 2, 0);
                v10_2.updateRememberedValue(v6_32);
            }
            v10_2.endReplaceableGroup();
            String v6_34 = ((androidx.compose.runtime.MutableState) v6_32);
            v10_2.startReplaceableGroup(-492369756);
            boolean v0_8 = v10_2.rememberedValue();
            if (v0_8 == v31.getEmpty()) {
                v0_8 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(p65, 0, 2, 0);
                v10_2.updateRememberedValue(v0_8);
            }
            v10_2.endReplaceableGroup();
            boolean v0_0 = ((androidx.compose.runtime.MutableState) v0_8);
            androidx.compose.ui.Modifier v8_0 = androidx.compose.ui.Modifier.Companion;
            int v13_0 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v8_0, 0, 1, 0);
            v10_2.startReplaceableGroup(-483455358);
            int v16_0 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v17_0 = androidx.compose.ui.Alignment.Companion;
            int v9_2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v16_0.getTop(), v17_0.getStart(), v10_2, 0);
            v10_2.startReplaceableGroup(-1323940314);
            int v11_5 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_3 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_4 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v21_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Modifier$Companion v3_0 = v21_0.getConstructor();
            int v13_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_0);
            if (v10_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_2.startReusableNode();
            if (!v10_2.getInserting()) {
                v10_2.useNode();
            } else {
                v10_2.createNode(v3_0);
            }
            v10_2.disableReusing();
            androidx.compose.ui.Modifier$Companion v3_1 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
            androidx.compose.runtime.Updater.set-impl(v3_1, v9_2, v21_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_1, v11_5, v21_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_1, v12_3, v21_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_1, v14_4, v21_0.getSetViewConfiguration());
            v10_2.enableReusing();
            v13_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
            v10_2.startReplaceableGroup(2058660585);
            int v11_6 = v10_2;
            androidx.compose.ui.Modifier$Companion v3_5 = v8_0;
            int v24_2 = v15_5;
            int v14_6 = v6_34;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt.HostingSheetHeader-JHQioms("工作时间", v7_29, 0, 0, v11_6, 54, 12);
            androidx.compose.runtime.Composer v10_0 = v11_6;
            String v6_4 = v17_0.getCenterVertically();
            com.yunke.helper.compose.theme.AppDimensions v5_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            kotlin.jvm.functions.Function0 v7_1 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_5, 0, 1, 0), 0, v5_1.T6(), 0, 0, 13, 0);
            v10_0.startReplaceableGroup(693286680);
            String v6_5 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v16_0.getStart(), v6_4, v10_0, 48);
            v10_0.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v8_7 = ((androidx.compose.ui.unit.Density) v10_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_8 = ((androidx.compose.ui.unit.LayoutDirection) v10_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_9 = ((androidx.compose.ui.platform.ViewConfiguration) v10_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_5 = v21_0.getConstructor();
            kotlin.jvm.functions.Function0 v7_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_1);
            if (v10_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_0.startReusableNode();
            if (!v10_0.getInserting()) {
                v10_0.useNode();
            } else {
                v10_0.createNode(v12_5);
            }
            v10_0.disableReusing();
            int v12_6 = androidx.compose.runtime.Updater.constructor-impl(v10_0);
            androidx.compose.runtime.Updater.set-impl(v12_6, v6_5, v21_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_6, v8_7, v21_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_6, v9_8, v21_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_6, v11_9, v21_0.getSetViewConfiguration());
            v10_0.enableReusing();
            v7_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_0)), v10_0, Integer.valueOf(0));
            v10_0.startReplaceableGroup(2058660585);
            int v16_1 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            com.yunke.helper.ui.newMain.aiHosting.model.WorkTimeOptions v32 = com.yunke.helper.ui.newMain.aiHosting.model.WorkTimeOptions.a;
            String v6_12 = v32.a();
            kotlin.jvm.functions.Function0 v7_8 = kotlin.ranges.RangesKt.coerceAtLeast(v32.a().indexOf(p64), 0);
            v10_0.startReplaceableGroup(1157296644);
            androidx.compose.ui.Modifier v8_10 = v10_0.changed(v14_6);
            int v9_9 = v10_0.rememberedValue();
            if ((v8_10 != null) || (v9_9 == v31.getEmpty())) {
                v9_9 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$WorkTimeSheetContent$1$1$1$1(v14_6);
                v10_0.updateRememberedValue(v9_9);
            }
            v10_0.endReplaceableGroup();
            androidx.compose.foundation.layout.RowScopeInstance v33_1 = v16_1;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt.HostingWheelPicker(v6_12, v7_8, ((kotlin.jvm.functions.Function1) v9_9), androidx.compose.foundation.layout.RowScope.weight$default(v16_1, v3_5, 1065353216, 0, 2, 0), v10_0, 8, 0);
            androidx.compose.ui.Modifier v8_14 = com.yunke.helper.compose.theme.AppColors.a.O3();
            androidx.compose.runtime.Composer v27 = v10_0;
            androidx.compose.runtime.Composer v10_1 = v5_1.a7();
            androidx.compose.ui.text.TextStyle v26 = new androidx.compose.ui.text.TextStyle;
            v26(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0);
            int v35 = 2;
            androidx.compose.ui.Modifier$Companion v34_2 = v3_5;
            int v1_1 = v24_2;
            int v4_8 = v14_6;
            androidx.compose.material3.TextKt.Text--4IGK_g("至", 0, v8_14, v10_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26, v27, 3462, 0, 65522);
            v10_2 = v27;
            String v6_17 = v32.b();
            kotlin.jvm.functions.Function0 v7_17 = kotlin.ranges.RangesKt.coerceAtLeast(v32.b().indexOf(p65), 0);
            v10_2.startReplaceableGroup(1157296644);
            androidx.compose.ui.Modifier$Companion v3_9 = v10_2.changed(v0_0);
            androidx.compose.ui.Modifier v8_15 = v10_2.rememberedValue();
            if ((v3_9 != null) || (v8_15 == v31.getEmpty())) {
                v8_15 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$WorkTimeSheetContent$1$1$2$1(v0_0);
                v10_2.updateRememberedValue(v8_15);
            }
            v10_2.endReplaceableGroup();
            int v17_4 = v34_2;
            androidx.compose.ui.Modifier$Companion v3_11 = v17_4;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt.HostingWheelPicker(v6_17, v7_17, ((kotlin.jvm.functions.Function1) v8_15), androidx.compose.foundation.layout.RowScope.weight$default(v33_1, v17_4, 1065353216, 0, 2, 0), v10_2, 8, 0);
            v10_2.endReplaceableGroup();
            v10_2.endNode();
            v10_2.endReplaceableGroup();
            v10_2.endReplaceableGroup();
            v10_2.startReplaceableGroup(1618982084);
            String v6_22 = ((v10_2.changed(v1_1) | v10_2.changed(v4_8)) | v10_2.changed(v0_0));
            kotlin.jvm.functions.Function0 v7_21 = v10_2.rememberedValue();
            if ((v6_22 != null) || (v7_21 == v31.getEmpty())) {
                v7_21 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$WorkTimeSheetContent$1$2$1(v1_1, v4_8, v0_0);
                v10_2.updateRememberedValue(v7_21);
            }
            v10_2.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButtonKt.HostingGradientButton("确 认", ((kotlin.jvm.functions.Function0) v7_21), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v3_11, v5_1.a6(), 0, 2, 0)), 0, 0, 0, v5_1.Z5(), 7, 0), 0, v10_2, 6, 8);
            v10_2.endReplaceableGroup();
            v10_2.endNode();
            v10_2.endReplaceableGroup();
            v10_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        String v6_26 = v10_2.endRestartGroup();
        if (v6_26 != null) {
            v6_26.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt$WorkTimeSheetContent$2(p64, p65, p66, p67, p69));
            return;
        } else {
            return;
        }
    }

    private static final String WorkTimeSheetContent$lambda$24(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final void WorkTimeSheetContent$lambda$25(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final String WorkTimeSheetContent$lambda$27(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final void WorkTimeSheetContent$lambda$28(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    public static final synthetic void access$AddTaskButton(kotlin.jvm.functions.Function0 p0, androidx.compose.ui.Modifier p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.AddTaskButton(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$HostingGlobalSettingsPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingGlobalSettingsPreview(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState access$HostingGlobalSettingsScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingGlobalSettingsScreen$lambda$0(p0);
    }

    public static final synthetic void access$HostingTaskRow(com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskUiModel p0, kotlin.jvm.functions.Function0 p1, androidx.compose.ui.Modifier p2, androidx.compose.runtime.Composer p3, int p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingTaskRow(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$HostingTasksCard(java.util.List p0, kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function2 p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingTasksCard(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$HostingValueRowCard(String p0, String p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.HostingValueRowCard(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$IdleHostingCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.IdleHostingCard(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$MultiOpenAvatar(String p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.MultiOpenAvatar(p0, p1, p2);
        return;
    }

    public static final synthetic void access$MultiOpenCard(java.util.List p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.MultiOpenCard(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$MultiOpenPlatformRow(com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.MultiOpenPlatformRow(p0, p1, p2);
        return;
    }

    public static final synthetic void access$SectionTitle(String p0, androidx.compose.ui.Modifier p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.SectionTitle(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$ValueRowArrow(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.ValueRowArrow(p0, p1);
        return;
    }

    public static final synthetic void access$WorkTimeSheetContent(String p0, String p1, kotlin.jvm.functions.Function2 p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.WorkTimeSheetContent(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic String access$WorkTimeSheetContent$lambda$24(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.WorkTimeSheetContent$lambda$24(p0);
    }

    public static final synthetic void access$WorkTimeSheetContent$lambda$25(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.WorkTimeSheetContent$lambda$25(p0, p1);
        return;
    }

    public static final synthetic String access$WorkTimeSheetContent$lambda$27(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.WorkTimeSheetContent$lambda$27(p0);
    }

    public static final synthetic void access$WorkTimeSheetContent$lambda$28(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.WorkTimeSheetContent$lambda$28(p0, p1);
        return;
    }
}
