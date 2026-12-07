package com.yunke.helper.ui.voice;
public final class VoiceGroupScreenKt {
    private static final float ActionBarSize;
    private static final float IndicatorBottomPadding;
    private static final long IndicatorGreen;
    private static final float IndicatorHeight;
    private static final float IndicatorRadius;
    private static final float IndicatorWidth;
    private static final long PagerGapGray;
    private static final long TabNormalGray;
    private static final long TitleBarLine;

    static VoiceGroupScreenKt()
    {
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.IndicatorGreen = androidx.compose.ui.graphics.ColorKt.Color(4279619986);
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.TabNormalGray = androidx.compose.ui.graphics.ColorKt.Color(4289572269);
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.TitleBarLine = androidx.compose.ui.graphics.ColorKt.Color(1347474114);
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.PagerGapGray = androidx.compose.ui.graphics.ColorKt.Color(4294506744);
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.ActionBarSize = androidx.compose.ui.unit.Dp.constructor-impl(((float) 56));
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.IndicatorWidth = androidx.compose.ui.unit.Dp.constructor-impl(((float) 8));
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.IndicatorHeight = androidx.compose.ui.unit.Dp.constructor-impl(((float) 4));
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.IndicatorRadius = androidx.compose.ui.unit.Dp.constructor-impl(((float) 2));
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.IndicatorBottomPadding = androidx.compose.ui.unit.Dp.constructor-impl(((float) 4));
        return;
    }

    public static final void VoiceGroupContent(com.yunke.helper.ui.voice.VoiceViewModel$UiState p50, kotlin.jvm.functions.Function1 p51, kotlin.jvm.functions.Function0 p52, kotlin.jvm.functions.Function0 p53, androidx.compose.runtime.Composer p54, int p55)
    {
        kotlin.jvm.functions.Function0 v4_7;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p50, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p51, "onIntent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p52, "onRecordClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "onBackClick");
        androidx.compose.runtime.Composer v15_2 = p54.startRestartGroup(-1315057682);
        if ((p55 & 14) != 0) {
            v4_7 = p55;
        } else {
            kotlin.jvm.functions.Function0 v4_11;
            if (!v15_2.changed(p50)) {
                v4_11 = 2;
            } else {
                v4_11 = 4;
            }
            v4_7 = (v4_11 | p55);
        }
        if ((p55 & 112) == 0) {
            int v6_19;
            if (!v15_2.changedInstance(p51)) {
                v6_19 = 16;
            } else {
                v6_19 = 32;
            }
            v4_7 |= v6_19;
        }
        if ((p55 & 896) == 0) {
            int v6_25;
            if (!v15_2.changedInstance(p52)) {
                v6_25 = 128;
            } else {
                v6_25 = 256;
            }
            v4_7 |= v6_25;
        }
        if ((p55 & 7168) == 0) {
            int v6_29;
            if (!v15_2.changedInstance(p53)) {
                v6_29 = 1024;
            } else {
                v6_29 = 2048;
            }
            v4_7 |= v6_29;
        }
        if (((v4_7 & 5851) == 1170) && (v15_2.getSkipping())) {
            v15_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1315057682, v4_7, -1, "com.yunke.helper.ui.voice.VoiceGroupContent (VoiceGroupScreen.kt:82)");
            }
            kotlin.Unit v1_1 = com.yunke.helper.ui.voice.VoiceTab.values();
            kotlin.jvm.functions.Function1 v0_8 = androidx.compose.foundation.pager.PagerStateKt.rememberPagerState(0, 0, v15_2, 0, 3);
            v15_2.startReplaceableGroup(773894976);
            v15_2.startReplaceableGroup(-492369756);
            int v12_15 = v15_2.rememberedValue();
            com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$5 v13_10 = androidx.compose.runtime.Composer.Companion;
            if (v12_15 == v13_10.getEmpty()) {
                int v14_21 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, v15_2));
                v15_2.updateRememberedValue(v14_21);
                v12_15 = v14_21;
            }
            v15_2.endReplaceableGroup();
            int v12_22 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) v12_15).getCoroutineScope();
            v15_2.endReplaceableGroup();
            v15_2.startReplaceableGroup(-492369756);
            int v14_0 = v15_2.rememberedValue();
            if (v14_0 == v13_10.getEmpty()) {
                v14_0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, 2, 0);
                v15_2.updateRememberedValue(v14_0);
            }
            v15_2.endReplaceableGroup();
            int v7_1 = ((androidx.compose.runtime.MutableState) v14_0);
            v15_2.startReplaceableGroup(-492369756);
            int v14_1 = v15_2.rememberedValue();
            if (v14_1 == v13_10.getEmpty()) {
                v14_1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, 2, 0);
                v15_2.updateRememberedValue(v14_1);
            }
            v15_2.endReplaceableGroup();
            androidx.compose.runtime.MutableState v8_2 = ((androidx.compose.runtime.MutableState) v14_1);
            v15_2.startReplaceableGroup(-492369756);
            int v11_1 = v15_2.rememberedValue();
            if (v11_1 == v13_10.getEmpty()) {
                v11_1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, 2, 0);
                v15_2.updateRememberedValue(v11_1);
            }
            v15_2.endReplaceableGroup();
            androidx.compose.runtime.Composer v5_2 = ((androidx.compose.runtime.MutableState) v11_1);
            int v11_2 = androidx.compose.ui.Modifier.Companion;
            kotlin.jvm.functions.Function0 v2_4 = androidx.compose.ui.graphics.Color.Companion;
            androidx.compose.foundation.layout.RowScopeInstance v16_2 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v11_2, 0, 1, 0), v2_4.getWhite-0d7_KjU(), 0, 2, 0);
            v15_2.startReplaceableGroup(-483455358);
            int v6_3 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v37 = androidx.compose.ui.Alignment.Companion;
            int v17_2 = v2_4;
            kotlin.jvm.functions.Function0 v2_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v6_3.getTop(), v37.getStart(), v15_2, 0);
            v15_2.startReplaceableGroup(-1323940314);
            int v14_7 = ((androidx.compose.ui.unit.Density) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v3_8 = ((androidx.compose.ui.unit.LayoutDirection) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function0 v39 = v4_7;
            kotlin.jvm.functions.Function0 v4_6 = ((androidx.compose.ui.platform.ViewConfiguration) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v40_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.MutableState v41 = v5_2;
            androidx.compose.runtime.Composer v5_3 = v40_0.getConstructor();
            int v42_0 = v6_3;
            int v6_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v16_2);
            if (v15_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_2.startReusableNode();
            if (!v15_2.getInserting()) {
                v15_2.useNode();
            } else {
                v15_2.createNode(v5_3);
            }
            v15_2.disableReusing();
            androidx.compose.runtime.Composer v5_5 = androidx.compose.runtime.Updater.constructor-impl(v15_2);
            androidx.compose.runtime.MutableState v43 = v7_1;
            androidx.compose.runtime.Updater.set-impl(v5_5, v2_6, v40_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_5, v14_7, v40_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_5, v3_8, v40_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_5, v4_6, v40_0.getSetViewConfiguration());
            v15_2.enableReusing();
            v6_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_2)), v15_2, Integer.valueOf(0));
            v15_2.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function0 v4_10 = com.yunke.helper.ui.voice.VoiceGroupScreenKt.ActionBarSize;
            androidx.compose.runtime.Composer v5_7 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11_2, 0, 1, 0), v4_10), v17_2.getWhite-0d7_KjU(), 0, 2, 0);
            v15_2.startReplaceableGroup(733328855);
            int v14_9 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v37.getTopStart(), 0, v15_2, 0);
            v15_2.startReplaceableGroup(-1323940314);
            int v6_10 = ((androidx.compose.ui.unit.Density) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_7 = ((androidx.compose.ui.unit.LayoutDirection) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function0 v2_15 = ((androidx.compose.ui.platform.ViewConfiguration) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function0 v3_12 = v40_0.getConstructor();
            androidx.compose.runtime.Composer v5_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_7);
            if (v15_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_2.startReusableNode();
            if (!v15_2.getInserting()) {
                v15_2.useNode();
            } else {
                v15_2.createNode(v3_12);
            }
            v15_2.disableReusing();
            kotlin.jvm.functions.Function0 v3_13 = androidx.compose.runtime.Updater.constructor-impl(v15_2);
            androidx.compose.runtime.MutableState v45 = v8_2;
            androidx.compose.runtime.Updater.set-impl(v3_13, v14_9, v40_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_13, v6_10, v40_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_13, v7_7, v40_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_13, v2_15, v40_0.getSetViewConfiguration());
            v15_2.enableReusing();
            v5_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_2)), v15_2, Integer.valueOf(0));
            v15_2.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function0 v2_19 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            kotlin.jvm.functions.Function0 v3_15 = v37.getCenterStart();
            androidx.compose.foundation.layout.RowScopeInstance v16_7 = androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_19.align(v11_2, v37.getCenterStart()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 50)));
            v15_2.startReplaceableGroup(1157296644);
            int v6_18 = v15_2.changed(p53);
            int v7_8 = v15_2.rememberedValue();
            if ((v6_18 != 0) || (v7_8 == v13_10.getEmpty())) {
                v7_8 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$1$1$1(p53);
                v15_2.updateRememberedValue(v7_8);
            }
            v15_2.endReplaceableGroup();
            int v6_21 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v16_7, 0, 0, 0, ((kotlin.jvm.functions.Function0) v7_8), 7, 0);
            v15_2.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function0 v3_16 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_15, 0, v15_2, 6);
            v15_2.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.MutableState v8_9 = ((androidx.compose.ui.unit.Density) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$5 v13_2 = ((androidx.compose.ui.unit.LayoutDirection) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_12 = ((androidx.compose.ui.platform.ViewConfiguration) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v5_12 = v40_0.getConstructor();
            int v6_23 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_21);
            if (v15_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_2.startReusableNode();
            if (!v15_2.getInserting()) {
                v15_2.useNode();
            } else {
                v15_2.createNode(v5_12);
            }
            v15_2.disableReusing();
            androidx.compose.runtime.Composer v5_13 = androidx.compose.runtime.Updater.constructor-impl(v15_2);
            androidx.compose.runtime.Updater.set-impl(v5_13, v3_16, v40_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_13, v8_9, v40_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_13, v13_2, v40_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_13, v14_12, v40_0.getSetViewConfiguration());
            v15_2.enableReusing();
            v6_23.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_2)), v15_2, Integer.valueOf(0));
            v15_2.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v16_10 = v11_2;
            int v6_26 = v16_10;
            androidx.compose.runtime.Composer v5_0 = v12_22;
            androidx.compose.runtime.Composer v32_1 = v15_2;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131232109, v15_2, 0), "返回", androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v16_10, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 0, 0, 0, 14, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 11)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 19))), 0, 0, 0, 0, v32_1, 440, 120);
            v32_1.endReplaceableGroup();
            v32_1.endNode();
            v32_1.endReplaceableGroup();
            v32_1.endReplaceableGroup();
            androidx.compose.material3.TextKt.Text--4IGK_g("语音转发", v2_19.align(v6_26, v37.getCenter()), androidx.compose.ui.graphics.ColorKt.Color(4281545523), androidx.compose.ui.unit.TextUnitKt.getSp(18), 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, v32_1, 3462, 3072, 122864);
            androidx.compose.runtime.Composer v15_1 = v32_1;
            v15_1.endReplaceableGroup();
            v15_1.endNode();
            v15_1.endReplaceableGroup();
            v15_1.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v2_21 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_26, 0, 1, 0), v4_10);
            v15_1.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function0 v4_14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v37.getTopStart(), 0, v15_1, 0);
            v15_1.startReplaceableGroup(-1323940314);
            int v11_12 = ((androidx.compose.ui.unit.Density) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_6 = ((androidx.compose.ui.unit.LayoutDirection) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$5 v13_7 = ((androidx.compose.ui.platform.ViewConfiguration) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_14 = v40_0.getConstructor();
            kotlin.jvm.functions.Function0 v2_22 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_21);
            if (v15_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_1.startReusableNode();
            if (!v15_1.getInserting()) {
                v15_1.useNode();
            } else {
                v15_1.createNode(v14_14);
            }
            v15_1.disableReusing();
            int v14_15 = androidx.compose.runtime.Updater.constructor-impl(v15_1);
            androidx.compose.runtime.Updater.set-impl(v14_15, v4_14, v40_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_15, v11_12, v40_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_15, v12_6, v40_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_15, v13_7, v40_0.getSetViewConfiguration());
            v15_1.enableReusing();
            v2_22.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_1)), v15_1, Integer.valueOf(0));
            v15_1.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function0 v4_20 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v6_26, 0, 1, 0);
            v15_1.startReplaceableGroup(693286680);
            kotlin.jvm.functions.Function0 v2_27 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v42_0.getStart(), v37.getTop(), v15_1, 0);
            v15_1.startReplaceableGroup(-1323940314);
            int v6_35 = ((androidx.compose.ui.unit.Density) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_21 = ((androidx.compose.ui.unit.LayoutDirection) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.MutableState v8_18 = ((androidx.compose.ui.platform.ViewConfiguration) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_15 = v40_0.getConstructor();
            kotlin.jvm.functions.Function0 v4_21 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_20);
            if (v15_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_1.startReusableNode();
            if (!v15_1.getInserting()) {
                v15_1.useNode();
            } else {
                v15_1.createNode(v11_15);
            }
            v15_1.disableReusing();
            int v11_16 = androidx.compose.runtime.Updater.constructor-impl(v15_1);
            androidx.compose.runtime.Updater.set-impl(v11_16, v2_27, v40_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_16, v6_35, v40_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_16, v7_21, v40_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_16, v8_18, v40_0.getSetViewConfiguration());
            v15_1.enableReusing();
            v4_21.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_1)), v15_1, Integer.valueOf(0));
            v15_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v16_0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            v15_1.startReplaceableGroup(1576696942);
            kotlin.jvm.functions.Function0 v2_2 = v1_1.length;
            kotlin.jvm.functions.Function0 v4_1 = 0;
            int v6_1 = 0;
            while (v4_1 < v2_2) {
                int v7_24 = v1_1[v4_1];
                androidx.compose.runtime.MutableState v8_24 = (v6_1 + 1);
                v0_8.getCurrentPage();
                int v40_1 = v4_1;
                com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$5 v13_11 = androidx.compose.ui.graphics.ColorKt.lerp-jxsXWHM(com.yunke.helper.ui.voice.VoiceGroupScreenKt.TabNormalGray, androidx.compose.ui.graphics.ColorKt.Color(4281545523), com.yunke.helper.ui.voice.VoiceGroupScreenKt.pagerTabFraction(v0_8.getCurrentPage(), v0_8.getCurrentPageOffsetFraction(), v6_1));
                kotlin.jvm.functions.Function0 v3_51 = androidx.compose.ui.Alignment.Companion.getCenter();
                int v42_1 = v2_2;
                androidx.compose.foundation.layout.RowScopeInstance v48 = v16_0;
                kotlin.jvm.functions.Function0 v2_64 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.foundation.layout.RowScope.weight$default(v16_0, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), 0, 1, 0), 0, 0, 0, new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$2$1$1$1(v5_0, v0_8, v6_1), 7, 0);
                v15_1.startReplaceableGroup(733328855);
                kotlin.jvm.functions.Function0 v3_52 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_51, 0, v15_1, 6);
                v15_1.startReplaceableGroup(-1323940314);
                int v12_26 = ((androidx.compose.ui.unit.Density) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                kotlin.jvm.functions.Function0 v4_52 = ((androidx.compose.ui.unit.LayoutDirection) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v6_52 = ((androidx.compose.ui.platform.ViewConfiguration) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.foundation.layout.RowScopeInstance v16_18 = androidx.compose.ui.node.ComposeUiNode.Companion;
                int v11_29 = v16_18.getConstructor();
                kotlin.jvm.functions.Function0 v2_65 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_64);
                if (v15_1.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v15_1.startReusableNode();
                if (!v15_1.getInserting()) {
                    v15_1.useNode();
                } else {
                    v15_1.createNode(v11_29);
                }
                v15_1.disableReusing();
                int v11_30 = androidx.compose.runtime.Updater.constructor-impl(v15_1);
                androidx.compose.runtime.MutableState v49 = v5_0;
                androidx.compose.runtime.Updater.set-impl(v11_30, v3_52, v16_18.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v11_30, v12_26, v16_18.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v11_30, v4_52, v16_18.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v11_30, v6_52, v16_18.getSetViewConfiguration());
                v15_1.enableReusing();
                v2_65.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_1)), v15_1, Integer.valueOf(0));
                v15_1.startReplaceableGroup(2058660585);
                androidx.compose.runtime.Composer v32_0 = v15_1;
                androidx.compose.material3.TextKt.Text--4IGK_g(v7_24.b(), 0, v13_11, androidx.compose.ui.unit.TextUnitKt.getSp(16), 0, androidx.compose.ui.text.font.FontWeight.Companion.getBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v32_0, 199680, 0, 131026);
                v15_1 = v32_0;
                v15_1.endReplaceableGroup();
                v15_1.endNode();
                v15_1.endReplaceableGroup();
                v15_1.endReplaceableGroup();
                v4_1 = (v40_1 + 1);
                v6_1 = v8_24;
                v2_2 = v42_1;
                v16_0 = v48;
                v5_0 = v49;
            }
            int v11_23;
            v15_1.endReplaceableGroup();
            v15_1.endReplaceableGroup();
            v15_1.endNode();
            v15_1.endReplaceableGroup();
            v15_1.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v2_35 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.BoxWithConstraintsKt.BoxWithConstraints(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v2_35, 0, 1, 0), 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v15_1, -482598985, 1, new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$2$2(v0_8, v1_1)), v15_1, 3078, 6);
            v15_1.endReplaceableGroup();
            v15_1.endNode();
            v15_1.endReplaceableGroup();
            v15_1.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_35, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 9))), com.yunke.helper.ui.voice.VoiceGroupScreenKt.PagerGapGray, 0, 2, 0), v15_1, 0);
            int v6_41 = v41;
            androidx.compose.runtime.Composer v5_20 = v43;
            int v7_22 = v45;
            androidx.compose.runtime.MutableState v8_23 = v6_41;
            androidx.compose.runtime.Composer v25_1 = v15_1;
            androidx.compose.foundation.pager.PagerKt.HorizontalPager-AlbwjTQ(v1_1.length, androidx.compose.foundation.layout.ColumnScope.weight$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_35, 0, 1, 0), 1065353216, 0, 2, 0), v0_8, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v15_1, -240750971, 1, new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$3(v1_1, p50, p51, v39, v5_20, v6_41, v7_22, p52)), v25_1, 0, 3072, 8184);
            v15_2 = v25_1;
            v15_2.endReplaceableGroup();
            v15_2.endNode();
            v15_2.endReplaceableGroup();
            v15_2.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v2_38 = com.yunke.helper.ui.voice.VoiceGroupScreenKt.VoiceGroupContent$lambda$2(v5_20);
            v15_2.startReplaceableGroup(-70053467);
            if (v2_38 != null) {
                kotlin.jvm.functions.Function0 v3_34 = v2_38.n();
                v15_2.startReplaceableGroup(1618982084);
                kotlin.jvm.functions.Function0 v4_29 = ((v15_2.changed(p51) | v15_2.changed(v2_38)) | v15_2.changed(v5_20));
                int v6_44 = v15_2.rememberedValue();
                if ((v4_29 != null) || (v6_44 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v6_44 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$2$1$1(p51, v2_38, v5_20);
                    v15_2.updateRememberedValue(v6_44);
                }
                v15_2.endReplaceableGroup();
                int v6_46 = ((kotlin.jvm.functions.Function1) v6_44);
                v11_23 = 1157296644;
                v15_2.startReplaceableGroup(1157296644);
                kotlin.jvm.functions.Function0 v2_39 = v15_2.changed(v5_20);
                kotlin.jvm.functions.Function0 v4_32 = v15_2.rememberedValue();
                if ((v2_39 != null) || (v4_32 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v4_32 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$2$2$1(v5_20);
                    v15_2.updateRememberedValue(v4_32);
                }
                v15_2.endReplaceableGroup();
                com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceRemarkDialog(v3_34, v6_46, ((kotlin.jvm.functions.Function0) v4_32), v15_2, 0);
            } else {
                v11_23 = 1157296644;
            }
            int v7_23;
            v15_2.endReplaceableGroup();
            kotlin.Unit v1_4 = com.yunke.helper.ui.voice.VoiceGroupScreenKt.VoiceGroupContent$lambda$5(v7_22);
            v15_2.startReplaceableGroup(-70053164);
            if (v1_4 != null) {
                v15_2.startReplaceableGroup(511388516);
                kotlin.jvm.functions.Function0 v2_44 = (v15_2.changed(p51) | v15_2.changed(v1_4));
                kotlin.jvm.functions.Function0 v3_36 = v15_2.rememberedValue();
                if ((v2_44 != null) || (v3_36 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v3_36 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$3$1$1(p51, v1_4);
                    v15_2.updateRememberedValue(v3_36);
                }
                v15_2.endReplaceableGroup();
                kotlin.jvm.functions.Function0 v2_48 = ((kotlin.jvm.functions.Function0) v3_36);
                v15_2.startReplaceableGroup(511388516);
                kotlin.jvm.functions.Function0 v3_39 = (v15_2.changed(p51) | v15_2.changed(v1_4));
                kotlin.jvm.functions.Function0 v4_36 = v15_2.rememberedValue();
                if ((v3_39 != null) || (v4_36 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v4_36 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$3$2$1(p51, v1_4);
                    v15_2.updateRememberedValue(v4_36);
                }
                v15_2.endReplaceableGroup();
                kotlin.jvm.functions.Function0 v3_43 = ((kotlin.jvm.functions.Function0) v4_36);
                v15_2.startReplaceableGroup(v11_23);
                kotlin.jvm.functions.Function0 v4_38 = v15_2.changed(v7_22);
                androidx.compose.runtime.Composer v5_21 = v15_2.rememberedValue();
                if ((v4_38 != null) || (v5_21 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v5_21 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$3$3$1(v7_22);
                    v15_2.updateRememberedValue(v5_21);
                }
                v15_2.endReplaceableGroup();
                v7_23 = 0;
                com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceMoreDialog(v1_4, v2_48, v3_43, ((kotlin.jvm.functions.Function0) v5_21), v15_2, 0);
            } else {
                v7_23 = 0;
            }
            v15_2.endReplaceableGroup();
            kotlin.Unit v1_5 = com.yunke.helper.ui.voice.VoiceGroupScreenKt.VoiceGroupContent$lambda$8(v8_23);
            if (v1_5 != null) {
                v15_2.startReplaceableGroup(511388516);
                kotlin.jvm.functions.Function0 v2_50 = (v15_2.changed(p51) | v15_2.changed(v1_5));
                kotlin.jvm.functions.Function0 v3_45 = v15_2.rememberedValue();
                if ((v2_50 != null) || (v3_45 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v3_45 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$4$1$1(p51, v1_5);
                    v15_2.updateRememberedValue(v3_45);
                }
                v15_2.endReplaceableGroup();
                kotlin.jvm.functions.Function0 v3_47 = ((kotlin.jvm.functions.Function0) v3_45);
                v15_2.startReplaceableGroup(511388516);
                kotlin.jvm.functions.Function0 v2_54 = (v15_2.changed(p51) | v15_2.changed(v1_5));
                kotlin.jvm.functions.Function0 v4_44 = v15_2.rememberedValue();
                if ((v2_54 != null) || (v4_44 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v4_44 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$4$2$1(p51, v1_5);
                    v15_2.updateRememberedValue(v4_44);
                }
                v15_2.endReplaceableGroup();
                kotlin.jvm.functions.Function0 v4_46 = ((kotlin.jvm.functions.Function0) v4_44);
                v15_2.startReplaceableGroup(v11_23);
                kotlin.Unit v1_6 = v15_2.changed(v8_23);
                kotlin.jvm.functions.Function0 v2_57 = v15_2.rememberedValue();
                if ((v1_6 != null) || (v2_57 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v2_57 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$4$3$1(v8_23);
                    v15_2.updateRememberedValue(v2_57);
                }
                v15_2.endReplaceableGroup();
                com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceShareDialog(v3_47, v4_46, ((kotlin.jvm.functions.Function0) v2_57), v15_2, v7_23);
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        int v6_48 = v15_2.endRestartGroup();
        if (v6_48 != 0) {
            v6_48.updateScope(new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$5(p50, p51, p52, p53, p55));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.voice.VoiceUiModel VoiceGroupContent$lambda$2(androidx.compose.runtime.MutableState p0)
    {
        return ((com.yunke.helper.ui.voice.VoiceUiModel) p0.getValue());
    }

    private static final void VoiceGroupContent$lambda$3(androidx.compose.runtime.MutableState p0, com.yunke.helper.ui.voice.VoiceUiModel p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final com.yunke.helper.ui.voice.VoiceUiModel VoiceGroupContent$lambda$5(androidx.compose.runtime.MutableState p0)
    {
        return ((com.yunke.helper.ui.voice.VoiceUiModel) p0.getValue());
    }

    private static final void VoiceGroupContent$lambda$6(androidx.compose.runtime.MutableState p0, com.yunke.helper.ui.voice.VoiceUiModel p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final com.yunke.helper.ui.voice.VoiceUiModel VoiceGroupContent$lambda$8(androidx.compose.runtime.MutableState p0)
    {
        return ((com.yunke.helper.ui.voice.VoiceUiModel) p0.getValue());
    }

    private static final void VoiceGroupContent$lambda$9(androidx.compose.runtime.MutableState p0, com.yunke.helper.ui.voice.VoiceUiModel p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final void VoiceGroupContentPreview(androidx.compose.runtime.Composer p14, int p15)
    {
        androidx.compose.runtime.Composer v5 = p14.startRestartGroup(-626460556);
        if ((p15 == 0) && (v5.getSkipping())) {
            v5.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-626460556, p15, -1, "com.yunke.helper.ui.voice.VoiceGroupContentPreview (VoiceGroupScreen.kt:283)");
            }
            com.yunke.helper.ui.voice.VoiceViewModel$UiState v1_1 = new com.yunke.helper.ui.voice.VoiceViewModel$UiState;
            v1_1(new com.yunke.helper.ui.voice.VoiceListState$Content(kotlin.collections.CollectionsKt.emptyList(), 1), new com.yunke.helper.ui.voice.VoiceListState$Content(kotlin.collections.CollectionsKt.emptyList(), 1), 0, 0, 0, 28, 0);
            com.yunke.helper.ui.voice.VoiceGroupScreenKt.VoiceGroupContent(v1_1, com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContentPreview$1.a, com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContentPreview$2.a, com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContentPreview$3.a, v5, 3504);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v14_5 = v5.endRestartGroup();
        if (v14_5 != null) {
            v14_5.updateScope(new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContentPreview$4(p15));
            return;
        } else {
            return;
        }
    }

    public static final void VoiceGroupScreen(com.yunke.helper.ui.voice.VoiceViewModel p8, kotlin.jvm.functions.Function0 p9, kotlin.jvm.functions.Function0 p10, androidx.compose.runtime.Composer p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "onRecordClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "onBackClick");
        androidx.compose.runtime.Composer v5 = p11.startRestartGroup(-744576095);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-744576095, p12, -1, "com.yunke.helper.ui.voice.VoiceGroupScreen (VoiceGroupScreen.kt:66)");
        }
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.VoiceGroupContent(com.yunke.helper.ui.voice.VoiceGroupScreenKt.VoiceGroupScreen$lambda$0(androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p8.v(), 0, 0, 0, v5, 8, 7)), new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupScreen$1(p8), p9, p10, v5, ((p12 << 3) & 8064));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v9_2 = v5.endRestartGroup();
        if (v9_2 != null) {
            v9_2.updateScope(new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupScreen$2(p8, p9, p10, p12));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.voice.VoiceViewModel$UiState VoiceGroupScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.voice.VoiceViewModel$UiState) p0.getValue());
    }

    public static final synthetic void access$VoiceGroupContent$lambda$3(androidx.compose.runtime.MutableState p0, com.yunke.helper.ui.voice.VoiceUiModel p1)
    {
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.VoiceGroupContent$lambda$3(p0, p1);
        return;
    }

    public static final synthetic void access$VoiceGroupContent$lambda$6(androidx.compose.runtime.MutableState p0, com.yunke.helper.ui.voice.VoiceUiModel p1)
    {
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.VoiceGroupContent$lambda$6(p0, p1);
        return;
    }

    public static final synthetic void access$VoiceGroupContent$lambda$9(androidx.compose.runtime.MutableState p0, com.yunke.helper.ui.voice.VoiceUiModel p1)
    {
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.VoiceGroupContent$lambda$9(p0, p1);
        return;
    }

    public static final synthetic void access$VoiceGroupContentPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.VoiceGroupContentPreview(p0, p1);
        return;
    }

    public static final synthetic float access$getIndicatorBottomPadding$p()
    {
        return com.yunke.helper.ui.voice.VoiceGroupScreenKt.IndicatorBottomPadding;
    }

    public static final synthetic long access$getIndicatorGreen$p()
    {
        return com.yunke.helper.ui.voice.VoiceGroupScreenKt.IndicatorGreen;
    }

    public static final synthetic float access$getIndicatorHeight$p()
    {
        return com.yunke.helper.ui.voice.VoiceGroupScreenKt.IndicatorHeight;
    }

    public static final synthetic float access$getIndicatorRadius$p()
    {
        return com.yunke.helper.ui.voice.VoiceGroupScreenKt.IndicatorRadius;
    }

    public static final synthetic float access$getIndicatorWidth$p()
    {
        return com.yunke.helper.ui.voice.VoiceGroupScreenKt.IndicatorWidth;
    }

    private static final float pagerTabFraction(int p2, float p3, int p4)
    {
        if (p4 != p2) {
            float v2_3;
            if (p3 < 0) {
                v2_3 = (p2 - 1);
            } else {
                v2_3 = (p2 + 1);
            }
            if (p4 != v2_3) {
                return 0;
            } else {
                return Math.abs(p3);
            }
        } else {
            return (1065353216 - Math.abs(p3));
        }
    }
}
