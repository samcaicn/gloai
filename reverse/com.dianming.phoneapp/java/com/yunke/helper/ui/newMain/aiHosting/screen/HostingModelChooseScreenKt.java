package com.yunke.helper.ui.newMain.aiHosting.screen;
public final class HostingModelChooseScreenKt {

    public static final void HostingModelChooseScreen(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel p64, kotlin.jvm.functions.Function0 p65, kotlin.jvm.functions.Function3 p66, androidx.compose.runtime.Composer p67, int p68)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p64, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p65, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p66, "onConfirm");
        androidx.compose.runtime.Composer v11_2 = p67.startRestartGroup(1370975369);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1370975369, p68, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreen (HostingModelChooseScreen.kt:54)");
        }
        androidx.compose.runtime.Composer v9_2 = v11_2;
        kotlin.jvm.functions.Function3 v4_1 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p64.c(), 0, 0, 0, v9_2, 8, 7);
        v9_2.startReplaceableGroup(-492369756);
        String v6_17 = v9_2.rememberedValue();
        String v7_8 = androidx.compose.runtime.Composer.Companion;
        if (v6_17 == v7_8.getEmpty()) {
            v9_2.updateRememberedValue(p65);
            v6_17 = p65;
        }
        v9_2.endReplaceableGroup();
        int v15_3 = ((kotlin.jvm.functions.Function0) v6_17);
        v9_2.startReplaceableGroup(-492369756);
        String v6_21 = v9_2.rememberedValue();
        if (v6_21 == v7_8.getEmpty()) {
            v6_21 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt$HostingModelChooseScreen$onSelect$1$1(p64);
            v9_2.updateRememberedValue(v6_21);
        }
        v9_2.endReplaceableGroup();
        String v6_29 = ((kotlin.reflect.KFunction) v6_21);
        v9_2.startReplaceableGroup(-492369756);
        String v5_19 = v9_2.rememberedValue();
        if (v5_19 == v7_8.getEmpty()) {
            v9_2.updateRememberedValue(p66);
            v5_19 = p66;
        }
        v9_2.endReplaceableGroup();
        String v5_20 = ((kotlin.jvm.functions.Function3) v5_19);
        String v7_41 = androidx.compose.ui.Modifier.Companion;
        int v22_3 = com.yunke.helper.compose.theme.AppColors.a;
        int v12_25 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v7_41, 0, 1, 0), v22_3.b3(), 0, 2, 0);
        v9_2.startReplaceableGroup(733328855);
        int v23_3 = androidx.compose.ui.Alignment.Companion;
        kotlin.reflect.KFunction v67_1 = v6_29;
        int v14_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v23_3.getTopStart(), 0, v9_2, 0);
        v9_2.startReplaceableGroup(-1323940314);
        int v13_23 = ((androidx.compose.ui.unit.Density) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        boolean v8_33 = ((androidx.compose.ui.unit.LayoutDirection) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.Modifier v10_2 = ((androidx.compose.ui.platform.ViewConfiguration) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v24_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
        androidx.compose.runtime.Composer v11_0 = v24_0.getConstructor();
        int v12_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_25);
        if (v9_2.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v9_2.startReusableNode();
        if (!v9_2.getInserting()) {
            v9_2.useNode();
        } else {
            v9_2.createNode(v11_0);
        }
        v9_2.disableReusing();
        androidx.compose.runtime.Composer v11_1 = androidx.compose.runtime.Updater.constructor-impl(v9_2);
        androidx.compose.runtime.Updater.set-impl(v11_1, v14_10, v24_0.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v11_1, v13_23, v24_0.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v11_1, v8_33, v24_0.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v11_1, v10_2, v24_0.getSetViewConfiguration());
        v9_2.enableReusing();
        v12_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_2)), v9_2, Integer.valueOf(0));
        v9_2.startReplaceableGroup(2058660585);
        int v14_0 = v7_41;
        int v28_0 = v15_3;
        androidx.compose.runtime.ScopeUpdateScope v0_1 = v14_0;
        kotlin.jvm.functions.Function3 v30 = v5_20;
        int v12_2 = v9_2;
        androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230971, v9_2, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14_0, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, v12_2, 25016, 104);
        androidx.compose.runtime.Composer v9_1 = v12_2;
        String v5_5 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v0_1, 0, 1, 0), v9_1, 6);
        v9_1.startReplaceableGroup(-483455358);
        String v7_1 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
        boolean v8_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v7_1.getTop(), v23_3.getStart(), v9_1, 0);
        v9_1.startReplaceableGroup(-1323940314);
        androidx.compose.runtime.Composer v11_7 = ((androidx.compose.ui.unit.Density) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v12_5 = ((androidx.compose.ui.unit.LayoutDirection) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v13_4 = ((androidx.compose.ui.platform.ViewConfiguration) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        String v6_10 = v24_0.getConstructor();
        String v5_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_5);
        if (v9_1.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v9_1.startReusableNode();
        if (!v9_1.getInserting()) {
            v9_1.useNode();
        } else {
            v9_1.createNode(v6_10);
        }
        v9_1.disableReusing();
        String v6_11 = androidx.compose.runtime.Updater.constructor-impl(v9_1);
        androidx.compose.runtime.Updater.set-impl(v6_11, v8_5, v24_0.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v6_11, v11_7, v24_0.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v6_11, v12_5, v24_0.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v6_11, v13_4, v24_0.getSetViewConfiguration());
        v9_1.enableReusing();
        v5_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_1)), v9_1, Integer.valueOf(0));
        v9_1.startReplaceableGroup(2058660585);
        androidx.compose.runtime.Composer v11_9 = v9_1;
        int v14_3 = v7_1;
        com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw("选择大模型", v28_0, 2131231884, 0, 0, 0, v11_9, 54, 56);
        androidx.compose.runtime.Composer v9_4 = v11_9;
        String v6_16 = com.yunke.helper.compose.theme.AppDimensions.a;
        String v5_11 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.ColumnScope.weight$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, v0_1, 1065353216, 0, 2, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v9_4, 0, 1), 0, 0, 0, 14, 0), v6_16.Xe(), 0, 2, 0);
        String v7_6 = v14_3.spacedBy-0680j_4(v6_16.J2());
        v9_4.startReplaceableGroup(-483455358);
        String v7_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v7_6, v23_3.getStart(), v9_4, 6);
        int v14_4 = -1323940314;
        v9_4.startReplaceableGroup(-1323940314);
        androidx.compose.ui.Modifier v10_15 = ((androidx.compose.ui.unit.Density) v9_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.runtime.Composer v11_13 = ((androidx.compose.ui.unit.LayoutDirection) v9_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v12_9 = ((androidx.compose.ui.platform.ViewConfiguration) v9_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v13_6 = v24_0.getConstructor();
        String v5_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_11);
        if (v9_4.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v9_4.startReusableNode();
        if (!v9_4.getInserting()) {
            v9_4.useNode();
        } else {
            v9_4.createNode(v13_6);
        }
        androidx.compose.runtime.ScopeUpdateScope v0_2;
        int v15_1;
        v9_4.disableReusing();
        int v13_7 = androidx.compose.runtime.Updater.constructor-impl(v9_4);
        androidx.compose.runtime.Updater.set-impl(v13_7, v7_7, v24_0.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v13_7, v10_15, v24_0.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v13_7, v11_13, v24_0.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v13_7, v12_9, v24_0.getSetViewConfiguration());
        v9_4.enableReusing();
        v5_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_4)), v9_4, Integer.valueOf(0));
        String v5_14 = 2058660585;
        v9_4.startReplaceableGroup(2058660585);
        if ((!com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt.HostingModelChooseScreen$lambda$0(v4_1).g().isEmpty()) || (com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt.HostingModelChooseScreen$lambda$0(v4_1).f())) {
            v0_2 = 0;
            v15_1 = 6;
            v9_4.startReplaceableGroup(1409597142);
            int v16_3 = kotlin.collections.CollectionsKt.chunked(com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt.HostingModelChooseScreen$lambda$0(v4_1).g(), 2).iterator();
            while (v16_3.hasNext()) {
                int v17_4 = ((java.util.List) v16_3.next());
                String v7_26 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.J2());
                v9_4.startReplaceableGroup(693286680);
                String v7_27 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v7_26, androidx.compose.ui.Alignment.Companion.getTop(), v9_4, 6);
                v9_4.startReplaceableGroup(v14_4);
                androidx.compose.ui.Modifier v10_20 = ((androidx.compose.ui.unit.Density) v9_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                androidx.compose.runtime.Composer v11_16 = ((androidx.compose.ui.unit.LayoutDirection) v9_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v12_12 = ((androidx.compose.ui.platform.ViewConfiguration) v9_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v13_8 = androidx.compose.ui.node.ComposeUiNode.Companion;
                String v6_19 = v13_8.getConstructor();
                boolean v8_21 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
                if (v9_4.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v9_4.startReusableNode();
                if (!v9_4.getInserting()) {
                    v9_4.useNode();
                } else {
                    v9_4.createNode(v6_19);
                }
                v9_4.disableReusing();
                String v6_20 = androidx.compose.runtime.Updater.constructor-impl(v9_4);
                androidx.compose.runtime.Updater.set-impl(v6_20, v7_27, v13_8.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v6_20, v10_20, v13_8.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v6_20, v11_16, v13_8.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v6_20, v12_12, v13_8.getSetViewConfiguration());
                v9_4.enableReusing();
                v8_21.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_4)), v9_4, Integer.valueOf(0));
                v9_4.startReplaceableGroup(v5_14);
                androidx.compose.foundation.layout.RowScopeInstance v19_4 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
                v9_4.startReplaceableGroup(-938102921);
                int v14_6 = v17_4.iterator();
                while (v14_6.hasNext()) {
                    String v6_28 = ((com.yunke.repository.model.GetEnterpriseAiListModel) v14_6.next());
                    String v7_32 = v6_28.getName();
                    if (kotlin.text.StringsKt.isBlank(v7_32)) {
                        v7_32 = v6_28.getModel_name();
                    }
                    boolean v8_24 = v6_28.getRemark();
                    androidx.compose.ui.Modifier v10_21 = "";
                    if (!v8_24) {
                        v8_24 = "";
                    }
                    androidx.compose.runtime.Composer v11_17 = v6_28.getLogo();
                    if (v11_17 != null) {
                        v10_21 = v11_17;
                    }
                    int v12_19;
                    androidx.compose.runtime.Composer v11_19 = kotlin.jvm.internal.Intrinsics.areEqual(v6_28.getId(), com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt.HostingModelChooseScreen$lambda$0(v4_1).h());
                    int v12_15 = v6_28.getId();
                    v9_4.startReplaceableGroup(1157296644);
                    int v12_16 = v9_4.changed(v12_15);
                    int v13_10 = v9_4.rememberedValue();
                    if ((v12_16 == 0) && (v13_10 != androidx.compose.runtime.Composer.Companion.getEmpty())) {
                        v12_19 = v67_1;
                    } else {
                        v12_19 = v67_1;
                        v13_10 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt$HostingModelChooseScreen$1$1$1$2$1$1$2$1(v12_19, v6_28);
                        v9_4.updateRememberedValue(v13_10);
                    }
                    v9_4.endReplaceableGroup();
                    String v32_1 = v5_14;
                    kotlin.reflect.KFunction v18_5 = v12_19;
                    androidx.compose.runtime.Composer v11_20 = v9_4;
                    com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt.ModelCard(v7_32, v8_24, v10_21, v11_19, ((kotlin.jvm.functions.Function0) v13_10), androidx.compose.foundation.layout.RowScope.weight$default(v19_4, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v11_20, 0, 0);
                    v9_4 = v11_20;
                    v67_1 = v18_5;
                    v5_14 = v32_1;
                }
                kotlin.reflect.KFunction v18_4 = v67_1;
                String v32_0 = v5_14;
                v9_4.endReplaceableGroup();
                v9_4.startReplaceableGroup(1409598022);
                if (v17_4.size() == 1) {
                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(v19_4, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v9_4, 0);
                }
                v9_4.endReplaceableGroup();
                v9_4.endReplaceableGroup();
                v9_4.endNode();
                v9_4.endReplaceableGroup();
                v9_4.endReplaceableGroup();
                v67_1 = v18_4;
                v5_14 = v32_0;
                v14_4 = -1323940314;
            }
            v9_4.endReplaceableGroup();
        } else {
            v9_4.startReplaceableGroup(1409596556);
            androidx.compose.runtime.ScopeUpdateScope v0_5 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_1, 0, 1, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 80)), 0, 0, 13, 0);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt$HostingModelChooseScreen$2 v1_2 = v23_3.getCenter();
            v9_4.startReplaceableGroup(733328855);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt$HostingModelChooseScreen$2 v1_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v1_2, 0, v9_4, 6);
            v9_4.startReplaceableGroup(-1323940314);
            String v7_39 = ((androidx.compose.ui.unit.Density) v9_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            boolean v8_28 = ((androidx.compose.ui.unit.LayoutDirection) v9_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v10_25 = ((androidx.compose.ui.platform.ViewConfiguration) v9_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_21 = v24_0.getConstructor();
            androidx.compose.runtime.ScopeUpdateScope v0_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_5);
            if (v9_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_4.startReusableNode();
            if (!v9_4.getInserting()) {
                v9_4.useNode();
            } else {
                v9_4.createNode(v12_21);
            }
            v9_4.disableReusing();
            int v12_22 = androidx.compose.runtime.Updater.constructor-impl(v9_4);
            androidx.compose.runtime.Updater.set-impl(v12_22, v1_3, v24_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_22, v7_39, v24_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_22, v8_28, v24_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_22, v10_25, v24_0.getSetViewConfiguration());
            v9_4.enableReusing();
            v0_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_4)), v9_4, Integer.valueOf(0));
            v9_4.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v26_3 = v9_4;
            v0_2 = 0;
            androidx.compose.material3.TextKt.Text--4IGK_g("暂无内容", 0, v22_3.u0(), v6_16.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v26_3, 3462, 0, 65522);
            v9_4 = v26_3;
            v9_4.endReplaceableGroup();
            v9_4.endNode();
            v9_4.endReplaceableGroup();
            v9_4.endReplaceableGroup();
            v9_4.endReplaceableGroup();
            v15_1 = 6;
        }
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt$HostingModelChooseScreen$2 v1_10 = androidx.compose.ui.Modifier.Companion;
        kotlin.jvm.functions.Function0 v3_2 = com.yunke.helper.compose.theme.AppDimensions.a;
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_10, v3_2.a0()), v9_4, v15_1);
        v9_4.endReplaceableGroup();
        v9_4.endNode();
        v9_4.endReplaceableGroup();
        v9_4.endReplaceableGroup();
        String v5_27 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt.HostingModelChooseScreen$lambda$0(v4_1).h();
        String v6_34 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt.HostingModelChooseScreen$lambda$0(v4_1).g();
        v9_4.startReplaceableGroup(511388516);
        String v5_29 = (v9_4.changed(v5_27) | v9_4.changed(v6_34));
        String v6_36 = v9_4.rememberedValue();
        if ((v5_29 != null) || (v6_36 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
            v6_36 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt$HostingModelChooseScreen$1$1$2$1(v4_1, v30);
            v9_4.updateRememberedValue(v6_36);
        }
        v9_4.endReplaceableGroup();
        com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButtonKt.HostingGradientButton("保 存", ((kotlin.jvm.functions.Function0) v6_36), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v1_10, v3_2.L5(), v0_2, 2, 0)), 0, 0, 0, v3_2.T5(), 7, 0), 0, v9_4, 6, 8);
        v9_4.endReplaceableGroup();
        v9_4.endNode();
        v9_4.endReplaceableGroup();
        v9_4.endReplaceableGroup();
        v9_4.endReplaceableGroup();
        v9_4.endNode();
        v9_4.endReplaceableGroup();
        v9_4.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v0_10 = v9_4.endRestartGroup();
        if (v0_10 != null) {
            v0_10.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt$HostingModelChooseScreen$2(p64, p65, p66, p68));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState HostingModelChooseScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState) p0.getValue());
    }

    private static final void HostingModelChooseScreenPreview(androidx.compose.runtime.Composer p14, int p15)
    {
        androidx.compose.runtime.Composer v7 = p14.startRestartGroup(173494554);
        if ((p15 == 0) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(173494554, p15, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenPreview (HostingModelChooseScreen.kt:238)");
            }
            boolean v14_3 = androidx.compose.ui.Modifier.Companion;
            int v0_5 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v14_3, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.b3(), 0, 2, 0);
            v7.startReplaceableGroup(733328855);
            String v1_11 = androidx.compose.ui.Alignment.Companion;
            String v2_9 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v1_11.getTopStart(), 0, v7, 0);
            v7.startReplaceableGroup(-1323940314);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt$HostingModelChooseScreenPreview$1$1$1 v5_6 = ((androidx.compose.ui.unit.Density) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_5 = ((androidx.compose.ui.unit.LayoutDirection) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_7 = ((androidx.compose.ui.platform.ViewConfiguration) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v10_0 = v9_2.getConstructor();
            int v0_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_5);
            if (v7.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7.startReusableNode();
            if (!v7.getInserting()) {
                v7.useNode();
            } else {
                v7.createNode(v10_0);
            }
            v7.disableReusing();
            androidx.compose.runtime.Composer v10_1 = androidx.compose.runtime.Updater.constructor-impl(v7);
            androidx.compose.runtime.Updater.set-impl(v10_1, v2_9, v9_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v5_6, v9_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v6_5, v9_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v8_7, v9_2.getSetViewConfiguration());
            v7.enableReusing();
            v0_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7)), v7, Integer.valueOf(0));
            v7.startReplaceableGroup(2058660585);
            boolean v14_8 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(v14_3, com.yunke.helper.compose.theme.AppDimensions.a.Xe());
            v7.startReplaceableGroup(-483455358);
            String v1_1 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v1_11.getStart(), v7, 0);
            v7.startReplaceableGroup(-1323940314);
            String v2_4 = ((androidx.compose.ui.unit.Density) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_2 = ((androidx.compose.ui.unit.LayoutDirection) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt$HostingModelChooseScreenPreview$1$1$1 v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_0 = v9_2.getConstructor();
            boolean v14_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v14_8);
            if (v7.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7.startReusableNode();
            if (!v7.getInserting()) {
                v7.useNode();
            } else {
                v7.createNode(v6_0);
            }
            v7.disableReusing();
            int v6_1 = androidx.compose.runtime.Updater.constructor-impl(v7);
            androidx.compose.runtime.Updater.set-impl(v6_1, v1_1, v9_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_1, v2_4, v9_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_1, v4_2, v9_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_1, v5_2, v9_2.getSetViewConfiguration());
            v7.enableReusing();
            v14_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7)), v7, Integer.valueOf(0));
            v7.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt.ModelCard("豆包pro_32k", "字节跳动提供的大模型", "", 1, com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt$HostingModelChooseScreenPreview$1$1$1.a, 0, v7, 28086, 32);
            v7.endReplaceableGroup();
            v7.endNode();
            v7.endReplaceableGroup();
            v7.endReplaceableGroup();
            v7.endReplaceableGroup();
            v7.endNode();
            v7.endReplaceableGroup();
            v7.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v14_5 = v7.endRestartGroup();
        if (v14_5) {
            v14_5.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt$HostingModelChooseScreenPreview$2(p15));
            return;
        } else {
            return;
        }
    }

    private static final void ModelCard(String p69, String p70, String p71, boolean p72, kotlin.jvm.functions.Function0 p73, androidx.compose.ui.Modifier p74, androidx.compose.runtime.Composer p75, int p76, int p77)
    {
        int v3_0;
        int v15_4 = p75.startRestartGroup(-633604051);
        if ((p77 & 1) == 0) {
            if ((p76 & 14) != 0) {
                v3_0 = p76;
            } else {
                int v3_8;
                if (!v15_4.changed(p69)) {
                    v3_8 = 2;
                } else {
                    v3_8 = 4;
                }
                v3_0 = (v3_8 | p76);
            }
        } else {
            v3_0 = (p76 | 6);
        }
        float v6_2;
        if ((p77 & 2) == 0) {
            if ((p76 & 112) != 0) {
                v6_2 = p70;
            } else {
                androidx.compose.ui.graphics.painter.Painter v8_4;
                v6_2 = p70;
                if (!v15_4.changed(p70)) {
                    v8_4 = 16;
                } else {
                    v8_4 = 32;
                }
                v3_0 |= v8_4;
            }
        } else {
            v3_0 |= 48;
        }
        androidx.compose.ui.graphics.painter.Painter v8_11;
        if ((p77 & 4) == 0) {
            if ((p76 & 896) != 0) {
                v8_11 = p71;
            } else {
                int v9_12;
                v8_11 = p71;
                if (!v15_4.changed(p71)) {
                    v9_12 = 128;
                } else {
                    v9_12 = 256;
                }
                v3_0 |= v9_12;
            }
        } else {
            v3_0 |= 384;
        }
        if ((p77 & 8) == 0) {
            if ((p76 & 7168) == 0) {
                int v9_22;
                if (!v15_4.changed(p72)) {
                    v9_22 = 1024;
                } else {
                    v9_22 = 2048;
                }
                v3_0 |= v9_22;
            }
        } else {
            v3_0 |= 3072;
        }
        if ((p77 & 16) == 0) {
            if ((57344 & p76) == 0) {
                int v9_27;
                if (!v15_4.changedInstance(p73)) {
                    v9_27 = 8192;
                } else {
                    v9_27 = 16384;
                }
                v3_0 |= v9_27;
            }
        } else {
            v3_0 |= 24576;
        }
        androidx.compose.ui.Modifier v10_17;
        int v9_28 = (p77 & 32);
        if (v9_28 == 0) {
            if ((458752 & p76) != 0) {
                v10_17 = p74;
            } else {
                int v11_12;
                v10_17 = p74;
                if (!v15_4.changed(p74)) {
                    v11_12 = 65536;
                } else {
                    v11_12 = 131072;
                }
                v3_0 |= v11_12;
            }
        } else {
            v3_0 |= 196608;
        }
        if (((374491 & v3_0) == 74898) && (v15_4.getSkipping())) {
            v15_4.skipToGroupEnd();
            float v6_3 = v10_17;
            int v29_3 = v15_4;
        } else {
            int v9_29;
            if (v9_28 == 0) {
                v9_29 = v10_17;
            } else {
                v9_29 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-633604051, v3_0, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.ModelCard (HostingModelChooseScreen.kt:141)");
            }
            int v3_1;
            boolean v0_0 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v10_3 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_0.G2());
            String v33 = v3_0;
            androidx.compose.foundation.layout.BoxScopeInstance v2_1 = androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v9_29, 0, 1, 0), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v10_3);
            if (!p72) {
                v3_1 = androidx.compose.ui.Modifier.Companion;
            } else {
                v3_1 = androidx.compose.foundation.BorderKt.border-ziNgDLE(androidx.compose.ui.Modifier.Companion, v0_0.H2(), com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush(), v10_3);
            }
            androidx.compose.foundation.layout.BoxScopeInstance v2_3 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v2_1.then(v3_1), p73, v15_4, ((v33 >> 9) & 112));
            v15_4.startReplaceableGroup(733328855);
            int v3_6 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v10_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_6.getTopStart(), 0, v15_4, 0);
            v15_4.startReplaceableGroup(-1323940314);
            int v11_6 = ((androidx.compose.ui.unit.Density) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_5 = ((androidx.compose.ui.unit.LayoutDirection) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_3 = ((androidx.compose.ui.platform.ViewConfiguration) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v19_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_1 = v19_0.getConstructor();
            androidx.compose.foundation.layout.BoxScopeInstance v2_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_3);
            if (v15_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_4.startReusableNode();
            if (!v15_4.getInserting()) {
                v15_4.useNode();
            } else {
                v15_4.createNode(v13_1);
            }
            v15_4.disableReusing();
            int v13_2 = androidx.compose.runtime.Updater.constructor-impl(v15_4);
            com.yunke.helper.compose.theme.AppDimensions v34 = v0_0;
            androidx.compose.runtime.Updater.set-impl(v13_2, v10_5, v19_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_2, v11_6, v19_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_2, v14_5, v19_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_2, v12_3, v19_0.getSetViewConfiguration());
            v15_4.enableReusing();
            v2_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_4)), v15_4, Integer.valueOf(0));
            v15_4.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v10_7 = v3_6.getCenterHorizontally();
            int v11_7 = androidx.compose.ui.Modifier.Companion;
            int v12_6 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11_7, 0, 1, 0), v34.F2());
            v15_4.startReplaceableGroup(-483455358);
            androidx.compose.ui.Modifier v10_8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v10_7, v15_4, 48);
            v15_4.startReplaceableGroup(-1323940314);
            int v13_11 = ((androidx.compose.ui.unit.Density) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_10 = ((androidx.compose.ui.unit.LayoutDirection) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            boolean v0_10 = ((androidx.compose.ui.platform.ViewConfiguration) v15_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            float v1_2 = v19_0.getConstructor();
            int v12_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_6);
            if (v15_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_4.startReusableNode();
            if (!v15_4.getInserting()) {
                v15_4.useNode();
            } else {
                v15_4.createNode(v1_2);
            }
            int v3_13;
            int v12_10;
            boolean v0_17;
            float v1_6;
            v15_4.disableReusing();
            float v1_3 = androidx.compose.runtime.Updater.constructor-impl(v15_4);
            androidx.compose.ui.Alignment$Companion v35 = v3_6;
            androidx.compose.runtime.Updater.set-impl(v1_3, v10_8, v19_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v1_3, v13_11, v19_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v1_3, v14_10, v19_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v1_3, v0_10, v19_0.getSetViewConfiguration());
            v15_4.enableReusing();
            v12_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_4)), v15_4, Integer.valueOf(0));
            v15_4.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v11_7, v34.L2()), v15_4, 6);
            if (v8_11.length() <= 0) {
                v3_13 = v9_29;
                v1_6 = v11_7;
                int v12_8 = v15_4;
                v0_17 = 0;
                v12_8.startReplaceableGroup(-1520795417);
                int v15_0 = v12_8;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131232364, v12_8, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v1_6, v34.K2()), 0, 0, 0, 0, v15_0, 440, 120);
                v12_10 = v15_0;
                v12_10.endReplaceableGroup();
            } else {
                v15_4.startReplaceableGroup(-1520795643);
                v1_6 = v11_7;
                v12_10 = v15_4;
                v3_13 = v9_29;
                v0_17 = 0;
                com.yunke.helper.ui.newMain.aiHosting.components.HostingFuncIconKt.HostingFuncIcon-DzVHIIc(v8_11, v34.K2(), 0, 2131232364, v12_10, (((v33 >> 6) & 14) | 48), 4);
                v12_10.endReplaceableGroup();
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_6, v34.N2()), v12_10, 6);
            androidx.compose.ui.text.TextStyle v36_0 = com.yunke.helper.compose.theme.AppColors.a;
            int v29_1 = v12_10;
            long v37_0 = androidx.compose.ui.text.style.TextOverflow.Companion;
            androidx.compose.ui.text.style.TextAlign$Companion v38 = androidx.compose.ui.text.style.TextAlign.Companion;
            float v74_1 = v3_13;
            androidx.compose.material3.TextKt.Text--4IGK_g(p69, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v1_6, androidx.compose.ui.unit.Dp.constructor-impl(((float) 7)), 0, 2, 0), v36_0.O3(), v34.M2(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(v38.getCenter-e0LSkKk()), 0, v37_0.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(v0_17), 0, 0, 0, 3932159, 0), v29_1, ((v33 & 14) | 200112), 3120, 54736);
            int v12_12 = v29_1;
            v12_12.startReplaceableGroup(-1520794477);
            if (v6_2.length() > 0) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_6, v34.P2()), v12_12, 6);
                androidx.compose.ui.Modifier v10_13 = v36_0.Q();
                int v29_2 = v12_12;
                int v12_13 = v34.O2();
                int v23_1 = v37_0.getEllipsis-gIe3tQ8();
                boolean v0_29 = v38.getCenter-e0LSkKk();
                androidx.compose.ui.text.TextStyle v28_1 = new androidx.compose.ui.text.TextStyle;
                v28_1(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0);
                androidx.compose.material3.TextKt.Text--4IGK_g(v6_2, 0, v10_13, v12_13, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(v0_29), 0, v23_1, 0, 1, 0, 0, v28_1, v29_2, (((v33 >> 3) & 14) | 3456), 3120, 54770);
                v12_12 = v29_2;
            }
            boolean v0_35;
            v12_12.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_6, v34.F2()), v12_12, 6);
            v12_12.endReplaceableGroup();
            v12_12.endNode();
            v12_12.endReplaceableGroup();
            v12_12.endReplaceableGroup();
            if (!p72) {
                v0_35 = 2131231297;
            } else {
                v0_35 = 2131231296;
            }
            int v9_18;
            androidx.compose.ui.graphics.painter.Painter v8_17 = androidx.compose.ui.res.PainterResources_androidKt.painterResource(v0_35, v12_12, 0);
            if (!p72) {
                v9_18 = 0;
            } else {
                v9_18 = "已选择";
            }
            v29_3 = v12_12;
            androidx.compose.foundation.ImageKt.Image(v8_17, v9_18, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v1_6, v35.getTopEnd()), v34.F2()), v34.I2()), 0, 0, 0, 0, v29_3, 8, 120);
            v29_3.endReplaceableGroup();
            v29_3.endNode();
            v29_3.endReplaceableGroup();
            v29_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v6_3 = v74_1;
        }
        int v9_21 = v29_3.endRestartGroup();
        if (v9_21 != 0) {
            v9_21.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt$ModelCard$2(p69, p70, p71, p72, p73, v6_3, p76, p77));
            return;
        } else {
            return;
        }
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState access$HostingModelChooseScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt.HostingModelChooseScreen$lambda$0(p0);
    }

    public static final synthetic void access$HostingModelChooseScreenPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt.HostingModelChooseScreenPreview(p0, p1);
        return;
    }

    public static final synthetic void access$ModelCard(String p0, String p1, String p2, boolean p3, kotlin.jvm.functions.Function0 p4, androidx.compose.ui.Modifier p5, androidx.compose.runtime.Composer p6, int p7, int p8)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingModelChooseScreenKt.ModelCard(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }
}
