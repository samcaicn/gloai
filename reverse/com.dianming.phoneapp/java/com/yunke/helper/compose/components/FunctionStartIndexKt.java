package com.yunke.helper.compose.components;
public final class FunctionStartIndexKt {

    public static final void FunctionStartIndex(String p84, String p85, String p86, String p87, kotlin.jvm.functions.Function1 p88, androidx.compose.ui.Modifier p89, androidx.compose.runtime.Composer p90, int p91, int p92)
    {
        long v4_2;
        String v3_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p87, "startIndex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p88, "onStartIndexChange");
        String v9_0 = p90.startRestartGroup(-27218807);
        androidx.compose.ui.Modifier v2_2 = (p92 & 1);
        if (v2_2 == null) {
            if ((p91 & 14) != 0) {
                v3_3 = p84;
                v4_2 = p91;
            } else {
                long v4_4;
                v3_3 = p84;
                if (!v9_0.changed(p84)) {
                    v4_4 = 2;
                } else {
                    v4_4 = 4;
                }
                v4_2 = (v4_4 | p91);
            }
        } else {
            v4_2 = (p91 | 6);
            v3_3 = p84;
        }
        androidx.compose.ui.Modifier v6_9;
        kotlin.jvm.functions.Function1 v5_4 = (p92 & 2);
        if (v5_4 == null) {
            if ((p91 & 112) != 0) {
                v6_9 = p85;
            } else {
                int v12_11;
                v6_9 = p85;
                if (!v9_0.changed(p85)) {
                    v12_11 = 16;
                } else {
                    v12_11 = 32;
                }
                v4_2 |= v12_11;
            }
        } else {
            v4_2 |= 48;
        }
        long v13_16;
        int v12_12 = (p92 & 4);
        if (v12_12 == 0) {
            if ((p91 & 896) != 0) {
                v13_16 = p86;
            } else {
                com.yunke.helper.compose.components.FunctionStartIndexKt$e v14_13;
                v13_16 = p86;
                if (!v9_0.changed(p86)) {
                    v14_13 = 128;
                } else {
                    v14_13 = 256;
                }
                v4_2 |= v14_13;
            }
        } else {
            v4_2 |= 384;
        }
        if ((p92 & 8) == 0) {
            if ((p91 & 7168) == 0) {
                com.yunke.helper.compose.components.FunctionStartIndexKt$e v14_23;
                if (!v9_0.changed(p87)) {
                    v14_23 = 1024;
                } else {
                    v14_23 = 2048;
                }
                v4_2 |= v14_23;
            }
        } else {
            v4_2 |= 3072;
        }
        if ((p92 & 16) == 0) {
            if ((57344 & p91) == 0) {
                com.yunke.helper.compose.components.FunctionStartIndexKt$e v14_28;
                if (!v9_0.changedInstance(p88)) {
                    v14_28 = 8192;
                } else {
                    v14_28 = 16384;
                }
                v4_2 |= v14_28;
            }
        } else {
            v4_2 |= 24576;
        }
        int v15_20;
        com.yunke.helper.compose.components.FunctionStartIndexKt$e v14_32 = (p92 & 32);
        if (v14_32 == null) {
            if ((458752 & p91) != 0) {
                v15_20 = p89;
            } else {
                int v16_9;
                v15_20 = p89;
                if (!v9_0.changed(p89)) {
                    v16_9 = 65536;
                } else {
                    v16_9 = 131072;
                }
                v4_2 |= v16_9;
            }
        } else {
            v4_2 |= 196608;
        }
        if (((v4_2 & 374491) == 74898) && (v9_0.getSkipping())) {
            v9_0.skipToGroupEnd();
            String v1_3 = v3_3;
            androidx.compose.ui.Modifier v2_0 = v6_9;
            androidx.compose.runtime.ScopeUpdateScope v30_0 = v9_0;
            String v3_0 = v13_16;
            androidx.compose.ui.Modifier v6_0 = v15_20;
        } else {
            androidx.compose.ui.Modifier v10_3;
            if (v2_2 == null) {
                v10_3 = v3_3;
            } else {
                v10_3 = "设置起点";
            }
            androidx.compose.ui.Modifier v34;
            if (v5_4 == null) {
                v34 = v6_9;
            } else {
                v34 = "从第";
            }
            String v35;
            if (v12_12 == 0) {
                v35 = v13_16;
            } else {
                v35 = "个好友开始添加";
            }
            long v11_3;
            if (v14_32 == null) {
                v11_3 = v15_20;
            } else {
                v11_3 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-27218807, v4_2, -1, "com.yunke.helper.compose.components.FunctionStartIndex (FunctionStartIndex.kt:42)");
            }
            v9_0.startReplaceableGroup(-492369756);
            String v0_3 = v9_0.rememberedValue();
            androidx.compose.runtime.Composer$Companion v36 = androidx.compose.runtime.Composer.Companion;
            if (v0_3 == v36.getEmpty()) {
                v0_3 = new androidx.compose.ui.focus.FocusRequester();
                v9_0.updateRememberedValue(v0_3);
            }
            v9_0.endReplaceableGroup();
            int v20_3 = ((androidx.compose.ui.focus.FocusRequester) v0_3);
            android.content.Context v37_1 = ((android.content.Context) v9_0.consume(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()));
            android.view.View v38_1 = ((android.view.View) v9_0.consume(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()));
            v9_0.startReplaceableGroup(773894976);
            v9_0.startReplaceableGroup(-492369756);
            String v0_10 = v9_0.rememberedValue();
            if (v0_10 == v36.getEmpty()) {
                androidx.compose.ui.Modifier v2_11 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, v9_0));
                v9_0.updateRememberedValue(v2_11);
                v0_10 = v2_11;
            }
            v9_0.endReplaceableGroup();
            kotlinx.coroutines.CoroutineScope v39 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) v0_10).getCoroutineScope();
            v9_0.endReplaceableGroup();
            v9_0.startReplaceableGroup(-492369756);
            String v0_14 = v9_0.rememberedValue();
            if (v0_14 == v36.getEmpty()) {
                v0_14 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Float.valueOf(0), 0, 2, 0);
                v9_0.updateRememberedValue(v0_14);
            }
            String v40;
            v9_0.endReplaceableGroup();
            int v15_3 = ((androidx.compose.runtime.MutableState) v0_14);
            int v17_2 = ((v4_2 >> 9) & 14);
            v9_0.startReplaceableGroup(1157296644);
            androidx.compose.ui.Modifier v2_14 = v9_0.changed(p87);
            String v3_4 = v9_0.rememberedValue();
            if ((v2_14 == null) && (v3_4 != v36.getEmpty())) {
                v40 = v4_2;
            } else {
                v40 = v4_2;
                v3_4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(new androidx.compose.ui.text.input.TextFieldValue(p87, androidx.compose.ui.text.TextRangeKt.TextRange(p87.length()), 0, 4, 0), 0, 2, 0);
                v9_0.updateRememberedValue(v3_4);
            }
            v9_0.endReplaceableGroup();
            String v3_6 = ((androidx.compose.runtime.MutableState) v3_4);
            v9_0.startReplaceableGroup(511388516);
            androidx.compose.ui.Modifier v2_20 = (v9_0.changed(p87) | v9_0.changed(v3_6));
            long v4_7 = v9_0.rememberedValue();
            if ((v2_20 != null) || (v4_7 == v36.getEmpty())) {
                v4_7 = new com.yunke.helper.compose.components.FunctionStartIndexKt$a(p87, v3_6, 0);
                v9_0.updateRememberedValue(v4_7);
            }
            v9_0.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.LaunchedEffect(p87, ((kotlin.jvm.functions.Function2) v4_7), v9_0, (v17_2 | 64));
            v9_0.startReplaceableGroup(-492369756);
            androidx.compose.ui.Modifier v2_23 = v9_0.rememberedValue();
            if (v2_23 == v36.getEmpty()) {
                v2_23 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
                v9_0.updateRememberedValue(v2_23);
            }
            v9_0.endReplaceableGroup();
            androidx.compose.ui.Modifier v2_25 = ((androidx.compose.runtime.MutableState) v2_23);
            com.yunke.helper.compose.theme.AppDimensions v42 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v4_13 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.ui.Modifier v6_4 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11_3, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v42.Ne())), v4_13.G0(), 0, 2, 0);
            v9_0.startReplaceableGroup(1157296644);
            int v12_5 = v9_0.changed(v15_3);
            long v13_4 = v9_0.rememberedValue();
            if ((v12_5 != 0) || (v13_4 == v36.getEmpty())) {
                v13_4 = new com.yunke.helper.compose.components.FunctionStartIndexKt$b(v15_3);
                v9_0.updateRememberedValue(v13_4);
            }
            v9_0.endReplaceableGroup();
            String v0_23 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(v6_4, ((kotlin.jvm.functions.Function1) v13_4)), v42.Xe(), v42.af(), v42.Xe(), v42.af());
            v9_0.startReplaceableGroup(-483455358);
            androidx.compose.ui.Modifier v6_8 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v41 = androidx.compose.ui.Alignment.Companion;
            int v12_9 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v6_8.getTop(), v41.getStart(), v9_0, 0);
            v9_0.startReplaceableGroup(-1323940314);
            long v13_12 = ((androidx.compose.ui.unit.Density) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.compose.components.FunctionStartIndexKt$e v14_7 = ((androidx.compose.ui.unit.LayoutDirection) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function1 v5_7 = ((androidx.compose.ui.platform.ViewConfiguration) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v44 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.MutableState v19_2 = v0_23;
            String v0_24 = v44.getConstructor();
            String v1_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v19_2);
            if (v9_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_0.startReusableNode();
            if (!v9_0.getInserting()) {
                v9_0.useNode();
            } else {
                v9_0.createNode(v0_24);
            }
            v9_0.disableReusing();
            String v0_25 = androidx.compose.runtime.Updater.constructor-impl(v9_0);
            androidx.compose.runtime.MutableState v45 = v2_25;
            androidx.compose.runtime.Updater.set-impl(v0_25, v12_9, v44.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_25, v13_12, v44.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_25, v14_7, v44.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_25, v5_7, v44.getSetViewConfiguration());
            v9_0.enableReusing();
            v1_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_0)), v9_0, Integer.valueOf(0));
            v9_0.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ScopeUpdateScope v30_1 = v9_0;
            String v9_5 = v10_3;
            androidx.compose.runtime.MutableState v47 = v15_3;
            kotlin.jvm.functions.Function1 v5_8 = v11_3;
            androidx.compose.ui.focus.FocusRequester v49_0 = v20_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(v9_5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.compose.theme.ViewStyles.a.b().i(), v30_1, (v40 & 14), 0, 65534);
            String v48_1 = v9_5;
            String v9_6 = v30_1;
            androidx.compose.ui.Modifier v10_5 = androidx.compose.ui.Modifier.Companion;
            long v11_8 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v10_5, 0, 1, 0), 0, v42.Se(), 0, 0, 13, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v42.rf())), v4_13.Q3(), 0, 2, 0), v42.Se());
            v9_6.startReplaceableGroup(733328855);
            long v13_19 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v41.getTopStart(), 0, v9_6, 0);
            v9_6.startReplaceableGroup(-1323940314);
            int v15_8 = ((androidx.compose.ui.unit.Density) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_20 = ((androidx.compose.ui.unit.LayoutDirection) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            String v0_32 = ((androidx.compose.ui.platform.ViewConfiguration) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            com.yunke.helper.compose.components.FunctionStartIndexKt$e v14_12 = v44.getConstructor();
            long v11_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_8);
            if (v9_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_6.startReusableNode();
            if (!v9_6.getInserting()) {
                v9_6.useNode();
            } else {
                v9_6.createNode(v14_12);
            }
            v9_6.disableReusing();
            com.yunke.helper.compose.components.FunctionStartIndexKt$e v14_14 = androidx.compose.runtime.Updater.constructor-impl(v9_6);
            androidx.compose.runtime.Updater.set-impl(v14_14, v13_19, v44.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_14, v15_8, v44.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_14, v12_20, v44.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_14, v0_32, v44.getSetViewConfiguration());
            v9_6.enableReusing();
            v11_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_6)), v9_6, Integer.valueOf(0));
            v9_6.startReplaceableGroup(2058660585);
            String v0_37 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v10_5, 0, 1, 0);
            String v1_14 = v41.getCenterVertically();
            v9_6.startReplaceableGroup(693286680);
            String v1_15 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v6_8.getStart(), v1_14, v9_6, 48);
            v9_6.startReplaceableGroup(-1323940314);
            int v12_24 = ((androidx.compose.ui.unit.Density) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.compose.components.FunctionStartIndexKt$e v14_19 = ((androidx.compose.ui.unit.LayoutDirection) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_11 = ((androidx.compose.ui.platform.ViewConfiguration) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier v2_33 = v44.getConstructor();
            String v0_38 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_37);
            if (v9_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_6.startReusableNode();
            if (!v9_6.getInserting()) {
                v9_6.useNode();
            } else {
                v9_6.createNode(v2_33);
            }
            v9_6.disableReusing();
            androidx.compose.ui.Modifier v2_34 = androidx.compose.runtime.Updater.constructor-impl(v9_6);
            androidx.compose.runtime.Updater.set-impl(v2_34, v1_15, v44.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v2_34, v12_24, v44.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v2_34, v14_19, v44.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v2_34, v15_11, v44.getSetViewConfiguration());
            v9_6.enableReusing();
            v0_38.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_6)), v9_6, Integer.valueOf(0));
            v9_6.startReplaceableGroup(2058660585);
            String v1_22 = androidx.compose.foundation.layout.SizeKt.wrapContentWidth$default(v10_5, 0, 0, 3, 0);
            androidx.compose.ui.Modifier v2_37 = v41.getCenterVertically();
            v9_6.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v2_38 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v6_8.getStart(), v2_37, v9_6, 48);
            v9_6.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v6_13 = ((androidx.compose.ui.unit.Density) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v11_15 = ((androidx.compose.ui.unit.LayoutDirection) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_28 = ((androidx.compose.ui.platform.ViewConfiguration) v9_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v13_22 = v44.getConstructor();
            String v1_23 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_22);
            if (v9_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_6.startReusableNode();
            if (!v9_6.getInserting()) {
                v9_6.useNode();
            } else {
                v9_6.createNode(v13_22);
            }
            v9_6.disableReusing();
            long v13_23 = androidx.compose.runtime.Updater.constructor-impl(v9_6);
            androidx.compose.runtime.Updater.set-impl(v13_23, v2_38, v44.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_23, v6_13, v44.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_23, v11_15, v44.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_23, v12_28, v44.getSetViewConfiguration());
            v9_6.enableReusing();
            v1_23.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_6)), v9_6, Integer.valueOf(0));
            v9_6.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v2_44 = v10_5;
            androidx.compose.runtime.ScopeUpdateScope v30_2 = v9_6;
            androidx.compose.material3.TextKt.Text--4IGK_g(v34, 0, v4_13.O3(), v42.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v30_2, (((v40 >> 3) & 14) | 3456), 0, 131058);
            String v9_8 = v30_2;
            androidx.compose.ui.Modifier v10_9 = ((androidx.compose.ui.unit.Density) v9_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            v9_8.startReplaceableGroup(-492369756);
            long v11_18 = v9_8.rememberedValue();
            if (v11_18 == v36.getEmpty()) {
                v11_18 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.unit.Dp.box-impl(v42.Se()), 0, 2, 0);
                v9_8.updateRememberedValue(v11_18);
            }
            v9_8.endReplaceableGroup();
            long v11_21 = ((androidx.compose.runtime.MutableState) v11_18);
            int v12_32 = androidx.compose.foundation.layout.SizeKt.widthIn-VpY3zN4(v2_44, v42.Se(), v42.sf());
            v9_8.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v6_18 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v41.getTopStart(), 0, v9_8, 0);
            v9_8.startReplaceableGroup(-1323940314);
            String v1_31 = ((androidx.compose.ui.unit.Density) v9_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v13_30 = ((androidx.compose.ui.unit.LayoutDirection) v9_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.compose.components.FunctionStartIndexKt$e v14_31 = ((androidx.compose.ui.platform.ViewConfiguration) v9_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_16 = v44.getConstructor();
            int v12_33 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_32);
            if (v9_8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_8.startReusableNode();
            if (!v9_8.getInserting()) {
                v9_8.useNode();
            } else {
                v9_8.createNode(v15_16);
            }
            String v0_53;
            v9_8.disableReusing();
            int v15_17 = androidx.compose.runtime.Updater.constructor-impl(v9_8);
            androidx.compose.runtime.Updater.set-impl(v15_17, v6_18, v44.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_17, v1_31, v44.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_17, v13_30, v44.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_17, v14_31, v44.getSetViewConfiguration());
            v9_8.enableReusing();
            v12_33.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_8)), v9_8, Integer.valueOf(0));
            v9_8.startReplaceableGroup(2058660585);
            if (com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex$lambda$5(v3_6).getText().length() != 0) {
                v0_53 = com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex$lambda$5(v3_6).getText();
            } else {
                v0_53 = " ";
            }
            int v29_3 = new androidx.compose.ui.text.TextStyle;
            String v1_33 = androidx.compose.ui.text.style.TextAlign.Companion;
            v29_3(0, v42.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(v1_33.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, 0, 4177917, 0);
            int v12_34 = androidx.compose.ui.draw.AlphaKt.alpha(v2_44, 0);
            v9_8.startReplaceableGroup(511388516);
            androidx.compose.ui.Modifier v6_23 = (v9_8.changed(v11_21) | v9_8.changed(v10_9));
            long v13_32 = v9_8.rememberedValue();
            if ((v6_23 != null) || (v13_32 == v36.getEmpty())) {
                v13_32 = new com.yunke.helper.compose.components.FunctionStartIndexKt$c(v10_9, v11_21);
                v9_8.updateRememberedValue(v13_32);
            }
            v9_8.endReplaceableGroup();
            androidx.compose.ui.Modifier v6_25 = v11_21;
            androidx.compose.runtime.ScopeUpdateScope v30_3 = v9_8;
            androidx.compose.material3.TextKt.Text--4IGK_g(v0_53, androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(v12_34, ((kotlin.jvm.functions.Function1) v13_32)), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v29_3, v30_3, 0, 0, 65532);
            String v9_10 = v30_3;
            String v0_54 = com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex$lambda$5(v3_6);
            androidx.compose.ui.Modifier v10_11 = v49_0;
            long v11_26 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.ui.focus.FocusRequesterModifierKt.focusRequester(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v2_44, com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex$lambda$21$lambda$20$lambda$19$lambda$18$lambda$13(v6_25)), v10_11), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)), 0, 2, 0);
            com.yunke.helper.compose.components.FunctionStartIndexKt$e v14_34 = new androidx.compose.ui.text.TextStyle;
            v14_34(v4_13.I0(), v42.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(v1_33.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, 0, 4177916, 0);
            int v15_24 = new androidx.compose.foundation.text.KeyboardOptions(0, 0, androidx.compose.ui.text.input.KeyboardType.Companion.getNumberPassword-PjHm6EE(), androidx.compose.ui.text.input.ImeAction.Companion.getDone-eUduSuo(), 3, 0);
            long v13_37 = (com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex$lambda$9(v45) ^ 1);
            com.yunke.helper.compose.theme.AppColors v85_1 = v4_13;
            androidx.compose.ui.Modifier v86_1 = v5_8;
            String v1_39 = new androidx.compose.ui.graphics.SolidColor(v85_1.I0(), 0);
            v9_10.startReplaceableGroup(511388516);
            long v4_16 = (v9_10.changed(v3_6) | v9_10.changed(p88));
            kotlin.jvm.functions.Function1 v5_10 = v9_10.rememberedValue();
            if ((v4_16 != 0) || (v5_10 == v36.getEmpty())) {
                v5_10 = new com.yunke.helper.compose.components.FunctionStartIndexKt$d(p88, v3_6);
                v9_10.updateRememberedValue(v5_10);
            }
            v9_10.endReplaceableGroup();
            int v25_7 = v9_10;
            androidx.compose.ui.focus.FocusRequester v49_1 = v10_11;
            androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(v0_54, ((kotlin.jvm.functions.Function1) v5_10), v11_26, 0, v13_37, v14_34, v15_24, 0, 1, 0, 0, 0, 0, 0, v1_39, 0, v25_7, 102236160, 24576, 48776);
            v30_0 = v25_7;
            v30_0.endReplaceableGroup();
            v30_0.endNode();
            v30_0.endReplaceableGroup();
            v30_0.endReplaceableGroup();
            String v9_1 = v35;
            androidx.compose.material3.TextKt.Text--4IGK_g(v9_1, 0, v85_1.O3(), v42.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v30_0, (((v40 >> 6) & 14) | 3456), 0, 131058);
            String v0_0 = v9_1;
            String v9_2 = v30_0;
            v9_2.endReplaceableGroup();
            v9_2.endNode();
            v9_2.endReplaceableGroup();
            v9_2.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v2_44, 1065353216, 0, 2, 0), v9_2, 0);
            long v4_0 = v42.yg();
            int v25_0 = v85_1.I0();
            com.yunke.helper.compose.components.FunctionStartIndexKt$e v14_1 = new com.yunke.helper.compose.components.FunctionStartIndexKt$e;
            v14_1(v39, v45, v49_1, v38_1, v37_1, v3_6, v47);
            androidx.compose.material3.TextKt.Text--4IGK_g("修改", androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v2_44, 0, 0, 0, v14_1, 7, 0), v25_0, v4_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v30_0, 3462, 0, 131056);
            v30_0.endReplaceableGroup();
            v30_0.endNode();
            v30_0.endReplaceableGroup();
            v30_0.endReplaceableGroup();
            v30_0.endReplaceableGroup();
            v30_0.endNode();
            v30_0.endReplaceableGroup();
            v30_0.endReplaceableGroup();
            v30_0.endReplaceableGroup();
            v30_0.endNode();
            v30_0.endReplaceableGroup();
            v30_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v6_0 = v86_1;
            v3_0 = v0_0;
            v2_0 = v34;
            v1_3 = v48_1;
        }
        String v9_4 = v30_0.endRestartGroup();
        if (v9_4 != null) {
            v9_4.updateScope(new com.yunke.helper.compose.components.FunctionStartIndexKt$f(v1_3, v2_0, v3_0, p87, p88, v6_0, p91, p92));
            return;
        } else {
            return;
        }
    }

    private static final void FunctionStartIndex$lambda$10(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final float FunctionStartIndex$lambda$2(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).floatValue();
    }

    private static final float FunctionStartIndex$lambda$21$lambda$20$lambda$19$lambda$18$lambda$13(androidx.compose.runtime.MutableState p0)
    {
        return ((androidx.compose.ui.unit.Dp) p0.getValue()).unbox-impl();
    }

    private static final void FunctionStartIndex$lambda$21$lambda$20$lambda$19$lambda$18$lambda$14(androidx.compose.runtime.MutableState p0, float p1)
    {
        p0.setValue(androidx.compose.ui.unit.Dp.box-impl(p1));
        return;
    }

    private static final void FunctionStartIndex$lambda$3(androidx.compose.runtime.MutableState p0, float p1)
    {
        p0.setValue(Float.valueOf(p1));
        return;
    }

    private static final androidx.compose.ui.text.input.TextFieldValue FunctionStartIndex$lambda$5(androidx.compose.runtime.MutableState p0)
    {
        return ((androidx.compose.ui.text.input.TextFieldValue) p0.getValue());
    }

    private static final void FunctionStartIndex$lambda$6(androidx.compose.runtime.MutableState p0, androidx.compose.ui.text.input.TextFieldValue p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final boolean FunctionStartIndex$lambda$9(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void FunctionStartIndexPreview(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.Composer v7 = p10.startRestartGroup(1811323075);
        if ((p11 == 0) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1811323075, p11, -1, "com.yunke.helper.compose.components.FunctionStartIndexPreview (FunctionStartIndex.kt:218)");
            }
            v7.startReplaceableGroup(-492369756);
            boolean v10_3 = v7.rememberedValue();
            Object v0_1 = androidx.compose.runtime.Composer.Companion;
            if (v10_3 == v0_1.getEmpty()) {
                v10_3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("5", 0, 2, 0);
                v7.updateRememberedValue(v10_3);
            }
            v7.endReplaceableGroup();
            boolean v10_5 = ((androidx.compose.runtime.MutableState) v10_3);
            String v4 = com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndexPreview$lambda$23(v10_5);
            v7.startReplaceableGroup(1157296644);
            int v1_4 = v7.changed(v10_5);
            int v2_1 = v7.rememberedValue();
            if ((v1_4 != 0) || (v2_1 == v0_1.getEmpty())) {
                v2_1 = new com.yunke.helper.compose.components.FunctionStartIndexKt$g(v10_5);
                v7.updateRememberedValue(v2_1);
            }
            v7.endReplaceableGroup();
            com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex(0, 0, 0, v4, ((kotlin.jvm.functions.Function1) v2_1), 0, v7, 0, 39);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v10_8 = v7.endRestartGroup();
        if (v10_8) {
            v10_8.updateScope(new com.yunke.helper.compose.components.FunctionStartIndexKt$h(p11));
            return;
        } else {
            return;
        }
    }

    private static final String FunctionStartIndexPreview$lambda$23(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final void FunctionStartIndexPreview$lambda$24(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    public static final synthetic void access$FunctionStartIndex$lambda$10(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex$lambda$10(p0, p1);
        return;
    }

    public static final synthetic float access$FunctionStartIndex$lambda$2(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex$lambda$2(p0);
    }

    public static final synthetic void access$FunctionStartIndex$lambda$21$lambda$20$lambda$19$lambda$18$lambda$14(androidx.compose.runtime.MutableState p0, float p1)
    {
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex$lambda$21$lambda$20$lambda$19$lambda$18$lambda$14(p0, p1);
        return;
    }

    public static final synthetic void access$FunctionStartIndex$lambda$3(androidx.compose.runtime.MutableState p0, float p1)
    {
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex$lambda$3(p0, p1);
        return;
    }

    public static final synthetic androidx.compose.ui.text.input.TextFieldValue access$FunctionStartIndex$lambda$5(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex$lambda$5(p0);
    }

    public static final synthetic void access$FunctionStartIndex$lambda$6(androidx.compose.runtime.MutableState p0, androidx.compose.ui.text.input.TextFieldValue p1)
    {
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex$lambda$6(p0, p1);
        return;
    }

    public static final synthetic void access$FunctionStartIndexPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndexPreview(p0, p1);
        return;
    }

    public static final synthetic void access$FunctionStartIndexPreview$lambda$24(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndexPreview$lambda$24(p0, p1);
        return;
    }

    public static final synthetic void access$findScrollViewAndScroll(android.view.View p0, float p1)
    {
        com.yunke.helper.compose.components.FunctionStartIndexKt.findScrollViewAndScroll(p0, p1);
        return;
    }

    private static final void findScrollViewAndScroll(android.view.View p2, float p3)
    {
        android.view.ViewParent v0_0 = p2.getParent();
        while (v0_0 != null) {
            if (!(v0_0 instanceof android.widget.ScrollView)) {
                v0_0 = v0_0.getParent();
            } else {
                int v2_3 = p2.getContext().getResources().getDisplayMetrics().density;
                ((android.widget.ScrollView) v0_0).smoothScrollTo(0, kotlin.ranges.RangesKt.coerceAtLeast(((int) ((p3 * v2_3) - (((float) 300) * v2_3))), 0));
                return;
            }
        }
        return;
    }
}
