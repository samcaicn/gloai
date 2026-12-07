package com.yunke.helper.ui.newMain.material.components;
public final class MaterialVoiceRecordSheetKt {
    private static final int MAX_VOICE_DURATION_SECONDS = 60;
    private static final float SHEET_ASPECT_RATIO = 1061821171;
    private static final long TIMER_TICK_MS = 50;
    private static final int WAVE_BAR_COUNT = 38;
    private static final long WAVE_TICK_MS = 100;

    public static final void MaterialVoiceRecordSheet(kotlin.jvm.functions.Function2 p78, kotlin.jvm.functions.Function0 p79, kotlin.jvm.functions.Function1 p80, androidx.compose.runtime.Composer p81, int p82)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onMicClick$1 v4_1;
        kotlin.jvm.functions.Function2 v1_0 = p78;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p78, "onSave");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p79, "onCancel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p80, "onToast");
        int v3_1 = p81.startRestartGroup(941475922);
        if ((p82 & 14) != 0) {
            v4_1 = p82;
        } else {
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onMicClick$1 v4_3;
            if (!v3_1.changedInstance(p78)) {
                v4_3 = 2;
            } else {
                v4_3 = 4;
            }
            v4_1 = (v4_3 | p82);
        }
        if ((p82 & 112) == 0) {
            androidx.compose.ui.platform.ViewConfiguration v6_6;
            if (!v3_1.changedInstance(p79)) {
                v6_6 = 16;
            } else {
                v6_6 = 32;
            }
            v4_1 |= v6_6;
        }
        if ((p82 & 896) == 0) {
            androidx.compose.ui.platform.ViewConfiguration v6_11;
            if (!v3_1.changedInstance(p80)) {
                v6_11 = 128;
            } else {
                v6_11 = 256;
            }
            v4_1 |= v6_11;
        }
        if (((v4_1 & 731) == 146) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
            int v15_3 = v3_1;
            kotlin.jvm.functions.Function1 v7_13 = p80;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(941475922, v4_1, -1, "com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheet (MaterialVoiceRecordSheet.kt:89)");
            }
            String v9_13 = ((android.content.Context) v3_1.consume(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()));
            v3_1.startReplaceableGroup(-492369756);
            androidx.compose.ui.platform.ViewConfiguration v6_16 = v3_1.rememberedValue();
            androidx.compose.ui.graphics.painter.Painter v8_27 = androidx.compose.runtime.Composer.Companion;
            if (v6_16 == v8_27.getEmpty()) {
                int v11_15 = v9_13.getExternalFilesDir(0);
                int v13_16 = System.currentTimeMillis();
                int v15_10 = new StringBuilder();
                v15_10.append("recorded_audio");
                v15_10.append(v13_16);
                v15_10.append(".3gp");
                v6_16 = new java.io.File(v11_15, v15_10.toString());
                v3_1.updateRememberedValue(v6_16);
            }
            v3_1.endReplaceableGroup();
            int v15_12 = ((java.io.File) v6_16);
            v3_1.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onResetClick$1 v5_25 = v3_1.rememberedValue();
            if (v5_25 == v8_27.getEmpty()) {
                v5_25 = new com.yunke.helper.utils.AudioRecorderHelper(v15_12, 60);
                v3_1.updateRememberedValue(v5_25);
            }
            v3_1.endReplaceableGroup();
            int v11_0 = ((com.yunke.helper.utils.AudioRecorderHelper) v5_25);
            v3_1.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onResetClick$1 v5_0 = v3_1.rememberedValue();
            if (v5_0 == v8_27.getEmpty()) {
                v5_0 = new com.yunke.helper.utils.AudioPlayerHelper();
                v3_1.updateRememberedValue(v5_0);
            }
            v3_1.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onResetClick$1 v5_2 = ((com.yunke.helper.utils.AudioPlayerHelper) v5_0);
            v3_1.startReplaceableGroup(-492369756);
            androidx.compose.ui.platform.ViewConfiguration v6_1 = v3_1.rememberedValue();
            if (v6_1 == v8_27.getEmpty()) {
                v6_1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(com.yunke.helper.ui.newMain.material.components.VoicePhase.a, 0, 2, 0);
                v3_1.updateRememberedValue(v6_1);
            }
            int v14_1;
            v3_1.endReplaceableGroup();
            androidx.compose.ui.platform.ViewConfiguration v6_3 = ((androidx.compose.runtime.MutableState) v6_1);
            v3_1.startReplaceableGroup(-492369756);
            int v13_2 = v3_1.rememberedValue();
            if (v13_2 != v8_27.getEmpty()) {
                v14_1 = 2;
            } else {
                v14_1 = 2;
                v13_2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Long.valueOf(0), 0, 2, 0);
                v3_1.updateRememberedValue(v13_2);
            }
            v3_1.endReplaceableGroup();
            int v13_4 = ((androidx.compose.runtime.MutableState) v13_2);
            v3_1.startReplaceableGroup(-492369756);
            androidx.compose.ui.Modifier$Companion v2_1 = v3_1.rememberedValue();
            if (v2_1 == v8_27.getEmpty()) {
                v2_1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, v14_1, 0);
                v3_1.updateRememberedValue(v2_1);
            }
            v3_1.endReplaceableGroup();
            androidx.compose.foundation.layout.ColumnScopeInstance v19_1 = ((androidx.compose.runtime.MutableState) v2_1);
            v3_1.startReplaceableGroup(-492369756);
            androidx.compose.ui.Modifier$Companion v2_4 = v3_1.rememberedValue();
            if (v2_4 != v8_27.getEmpty()) {
                int v14 = 0;
            } else {
                v2_4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Float.valueOf(0), 0, 2, 0);
                v3_1.updateRememberedValue(v2_4);
            }
            int v14_5;
            v3_1.endReplaceableGroup();
            androidx.compose.ui.Modifier$Companion v2_6 = ((androidx.compose.runtime.MutableState) v2_4);
            v3_1.startReplaceableGroup(-492369756);
            int v12_5 = v3_1.rememberedValue();
            if (v12_5 != v8_27.getEmpty()) {
                v14_5 = 2;
            } else {
                v14_5 = 2;
                v12_5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$randomBars(), 0, 2, 0);
                v3_1.updateRememberedValue(v12_5);
            }
            v3_1.endReplaceableGroup();
            int v21_1 = ((androidx.compose.runtime.MutableState) v12_5);
            v3_1.startReplaceableGroup(-492369756);
            int v12_8 = v3_1.rememberedValue();
            if (v12_8 == v8_27.getEmpty()) {
                androidx.compose.ui.Modifier v0_3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, v14_5, 0);
                v3_1.updateRememberedValue(v0_3);
                v12_8 = v0_3;
            }
            v3_1.endReplaceableGroup();
            int v12_10 = ((androidx.compose.runtime.MutableState) v12_8);
            v3_1.startReplaceableGroup(-492369756);
            androidx.compose.ui.Modifier v0_5 = v3_1.rememberedValue();
            if (v0_5 == v8_27.getEmpty()) {
                v0_5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Long.valueOf(0), 0, 2, 0);
                v3_1.updateRememberedValue(v0_5);
            }
            int v14_15;
            v3_1.endReplaceableGroup();
            androidx.compose.ui.Modifier v0_7 = ((androidx.compose.runtime.MutableState) v0_5);
            androidx.compose.runtime.EffectsKt.DisposableEffect(v11_0, new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$1(v11_0, v6_3, v0_7, v13_4), v3_1, 8);
            androidx.compose.runtime.EffectsKt.DisposableEffect(v5_2, new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$2(v5_2, v2_6), v3_1, 8);
            androidx.compose.runtime.EffectsKt.DisposableEffect(kotlin.Unit.INSTANCE, new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$3(v11_0, v5_2, v15_12, v12_10), v3_1, 6);
            kotlin.jvm.functions.Function2 v1_7 = com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$4(v6_3);
            v3_1.startReplaceableGroup(1618982084);
            int v14_14 = ((v3_1.changed(v6_3) | v3_1.changed(v13_4)) | v3_1.changed(v0_7));
            kotlin.jvm.functions.Function1 v7_2 = v3_1.rememberedValue();
            if ((v14_14 == 0) && (v7_2 != v8_27.getEmpty())) {
                v14_15 = 0;
            } else {
                v14_15 = 0;
                v7_2 = new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$4$1(v6_3, v0_7, v13_4, 0);
                v3_1.updateRememberedValue(v7_2);
            }
            v3_1.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.LaunchedEffect(v1_7, ((kotlin.jvm.functions.Function2) v7_2), v3_1, 64);
            androidx.compose.ui.Modifier$Companion v20_0 = v2_6;
            int v18_0 = v6_3;
            int v16_5 = v19_1;
            int v17_1 = v20_0;
            androidx.compose.foundation.layout.ColumnScopeInstance v19_2 = v21_1;
            androidx.compose.runtime.EffectsKt.LaunchedEffect(com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$4(v6_3), Boolean.valueOf(com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$10(v19_1)), new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$5(v11_0, v18_0, v19_1, v20_0, v21_1, 0), v3_1, 512);
            int v15_0 = v13_4;
            int v13_5 = v15_12;
            kotlin.jvm.functions.Function2 v1_10 = v5_2;
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onResetClick$1 v5_3 = v12_10;
            kotlin.jvm.functions.Function1 v7_7 = v14_15;
            int v12_11 = v18_0;
            androidx.compose.ui.graphics.painter.Painter v8_3 = new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onMicClick$1(v9_13, p80, v11_0, v12_11, v13_5, v0_7, v15_0);
            androidx.compose.ui.platform.ViewConfiguration v6_8 = v15_0;
            int v15_1 = v13_5;
            int v14_17 = v1_10;
            String v9_0 = new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onPlayClick$1(v14_17, v15_1, v16_5, v17_1, v19_2);
            int v13_9 = new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onResetClick$1(v14_17, v15_1, v16_5, v17_1, v6_8, v19_2, v12_11);
            androidx.compose.runtime.MutableState v34 = v19_2;
            int v18_3 = v4_1;
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onMicClick$1 v4_4 = v16_5;
            v1_0 = p78;
            int v15_2 = v3_1;
            int v3_2 = v12_11;
            androidx.compose.ui.Modifier v0_11 = new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onSaveClick$1(p78, v15_1, v3_2, v4_4, v5_3, v6_8);
            androidx.compose.ui.Modifier$Companion v2_9 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v35 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v11_3 = androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.AspectRatioKt.aspectRatio$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_9, 0, 1, v7_7), 1061821171, 0, 2, v7_7), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(v35.L9(), v35.L9(), 0, 0, 12, 0));
            v15_2.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v36 = androidx.compose.ui.Alignment.Companion;
            int v12_16 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v36.getTopStart(), 0, v15_2, 0);
            v15_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v10_4 = ((androidx.compose.ui.unit.Density) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_22 = ((androidx.compose.ui.unit.LayoutDirection) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function1 v7_10 = ((androidx.compose.ui.platform.ViewConfiguration) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v37 = androidx.compose.ui.node.ComposeUiNode.Companion;
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onResetClick$1 v5_6 = v37.getConstructor();
            int v11_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_3);
            if (v15_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_2.startReusableNode();
            if (!v15_2.getInserting()) {
                v15_2.useNode();
            } else {
                v15_2.createNode(v5_6);
            }
            v15_2.disableReusing();
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onResetClick$1 v5_7 = androidx.compose.runtime.Updater.constructor-impl(v15_2);
            androidx.compose.runtime.MutableState v39 = v3_2;
            androidx.compose.runtime.Updater.set-impl(v5_7, v12_16, v37.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_7, v10_4, v37.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_7, v14_22, v37.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_7, v7_10, v37.getSetViewConfiguration());
            v15_2.enableReusing();
            v11_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_2)), v15_2, Integer.valueOf(0));
            v15_2.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onResetClick$1 v5_9 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onMicClick$1 v41 = v8_3;
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onPlayClick$1 v42 = v9_0;
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onResetClick$1 v43 = v13_9;
            v7_13 = p80;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230926, v15_2, 0), 0, v5_9.matchParentSize(v2_9), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillBounds(), 0, 0, v15_2, 24632, 104);
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onResetClick$1 v5_11 = androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(v5_9.matchParentSize(v2_9));
            androidx.compose.ui.graphics.painter.Painter v8_6 = v36.getCenterHorizontally();
            v15_2.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.Arrangement v44 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.graphics.painter.Painter v8_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v44.getTop(), v8_6, v15_2, 48);
            v15_2.startReplaceableGroup(-1323940314);
            String v9_6 = ((androidx.compose.ui.unit.Density) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_9 = ((androidx.compose.ui.unit.LayoutDirection) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_20 = ((androidx.compose.ui.platform.ViewConfiguration) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_11 = v37.getConstructor();
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onResetClick$1 v5_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_11);
            if (v15_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_2.startReusableNode();
            if (!v15_2.getInserting()) {
                v15_2.useNode();
            } else {
                v15_2.createNode(v13_11);
            }
            v15_2.disableReusing();
            int v13_12 = androidx.compose.runtime.Updater.constructor-impl(v15_2);
            androidx.compose.runtime.Updater.set-impl(v13_12, v8_7, v37.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_12, v9_6, v37.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_12, v11_9, v37.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_12, v12_20, v37.getSetViewConfiguration());
            v15_2.enableReusing();
            v5_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_2)), v15_2, Integer.valueOf(0));
            v15_2.startReplaceableGroup(2058660585);
            androidx.compose.ui.graphics.painter.Painter v8_13 = v36.getCenterVertically();
            String v9_10 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_9, 0, 1, 0), v35.pe(), v35.qe());
            v15_2.startReplaceableGroup(693286680);
            androidx.compose.ui.graphics.painter.Painter v8_15 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v44.getStart(), v8_13, v15_2, 48);
            v15_2.startReplaceableGroup(-1323940314);
            int v12_26 = ((androidx.compose.ui.unit.Density) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_15 = ((androidx.compose.ui.unit.LayoutDirection) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_30 = ((androidx.compose.ui.platform.ViewConfiguration) v15_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier v10_9 = v37.getConstructor();
            String v9_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_10);
            if (v15_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_2.startReusableNode();
            if (!v15_2.getInserting()) {
                v15_2.useNode();
            } else {
                v15_2.createNode(v10_9);
            }
            v15_2.disableReusing();
            androidx.compose.ui.Modifier v10_10 = androidx.compose.runtime.Updater.constructor-impl(v15_2);
            androidx.compose.runtime.Updater.set-impl(v10_10, v8_15, v37.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_10, v12_26, v37.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_10, v13_15, v37.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_10, v14_30, v37.getSetViewConfiguration());
            v15_2.enableReusing();
            v9_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_2)), v15_2, Integer.valueOf(0));
            v15_2.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppColors v45 = com.yunke.helper.compose.theme.AppColors.a;
            int v29_0 = v15_2;
            androidx.compose.material3.TextKt.Text--4IGK_g("取消", com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v2_9, p79, v15_2, ((v18_3 & 112) | 6)), v45.a2(), v35.re(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v29_0, 3462, 0, 131056);
            int v15_5 = v29_0;
            androidx.compose.ui.Modifier$Companion v20_5 = v2_9;
            androidx.compose.ui.graphics.painter.Painter v8_26 = v20_5;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v20_5, 1065353216, 0, 2, 0), v15_5, 0);
            androidx.compose.ui.Modifier$Companion v2_16 = androidx.compose.ui.text.font.FontWeight.Companion;
            androidx.compose.ui.Modifier v0_13 = v8_26;
            int v29_2 = v15_5;
            androidx.compose.material3.TextKt.Text--4IGK_g("保存", com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v8_26, v0_11, v15_5, 6), v45.E2(), v35.re(), 0, v2_16.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v29_2, 200070, 0, 131024);
            int v15_7 = v29_2;
            v15_7.endReplaceableGroup();
            v15_7.endNode();
            v15_7.endReplaceableGroup();
            v15_7.endReplaceableGroup();
            androidx.compose.ui.graphics.painter.Painter v8_30 = com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.formatHhMmCs(com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$7(v6_8));
            androidx.compose.ui.text.TextStyle v28_2 = new androidx.compose.ui.text.TextStyle;
            v28_2(v45.y1(), v35.te(), v2_16.getBold(), 0, 0, 0, "tnum", v35.se(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3931960, 0);
            androidx.compose.material3.TextKt.Text--4IGK_g(v8_30, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v0_13, 0, v35.ue(), 0, 0, 13, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v28_2, v29_2, 48, 0, 65532);
            v15_3 = v29_2;
            androidx.compose.foundation.layout.ColumnScopeInstance v19_13 = v0_13;
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.VoiceWaveform(com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$16(v34), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v19_13, 0, v35.we(), 0, 0, 13, 0), v15_3, 56, 0);
            androidx.compose.ui.Modifier$Companion v20_10 = v19_13;
            androidx.compose.ui.Modifier$Companion v2_20 = v20_10;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.ColumnScope.weight$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, v20_10, 1065353216, 0, 2, 0), v15_3, 0);
            if (com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$4(v39) != com.yunke.helper.ui.newMain.material.components.VoicePhase.c) {
                androidx.compose.ui.Modifier v0_19;
                v15_3.startReplaceableGroup(-435420074);
                int v3_12 = com.yunke.helper.ui.newMain.material.components.VoicePhase.b;
                if (com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$4(v39) != v3_12) {
                    v0_19 = 2131231645;
                } else {
                    v0_19 = 2131231649;
                }
                androidx.compose.ui.Modifier v0_21;
                androidx.compose.ui.graphics.painter.Painter v8_31 = androidx.compose.ui.res.PainterResources_androidKt.painterResource(v0_19, v15_3, 0);
                if (com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$4(v39) != v3_12) {
                    v0_21 = "开始录音";
                } else {
                    v0_21 = "结束录音";
                }
                androidx.compose.foundation.ImageKt.Image(v8_31, v0_21, com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_20, v35.me()), v41, v15_3, 6), 0, 0, 0, 0, v15_3, 8, 120);
                v15_3.endReplaceableGroup();
            } else {
                v15_3.startReplaceableGroup(-435421918);
                androidx.compose.ui.Modifier v0_25 = v36.getCenterVertically();
                v15_3.startReplaceableGroup(693286680);
                androidx.compose.ui.Modifier v0_26 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v44.getStart(), v0_25, v15_3, 48);
                v15_3.startReplaceableGroup(-1323940314);
                int v3_17 = ((androidx.compose.ui.unit.Density) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onResetClick$1 v5_21 = ((androidx.compose.ui.unit.LayoutDirection) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                androidx.compose.ui.platform.ViewConfiguration v6_21 = ((androidx.compose.ui.platform.ViewConfiguration) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.ui.graphics.painter.Painter v8_32 = v37.getConstructor();
                String v9_20 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_20);
                if (v15_3.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v15_3.startReusableNode();
                if (!v15_3.getInserting()) {
                    v15_3.useNode();
                } else {
                    v15_3.createNode(v8_32);
                }
                androidx.compose.ui.Modifier v0_38;
                v15_3.disableReusing();
                androidx.compose.ui.graphics.painter.Painter v8_33 = androidx.compose.runtime.Updater.constructor-impl(v15_3);
                androidx.compose.runtime.Updater.set-impl(v8_33, v0_26, v37.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v8_33, v3_17, v37.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v8_33, v5_21, v37.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v8_33, v6_21, v37.getSetViewConfiguration());
                v15_3.enableReusing();
                v9_20.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_3)), v15_3, Integer.valueOf(0));
                v15_3.startReplaceableGroup(2058660585);
                com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onResetClick$1 v5_24 = v43;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231648, v15_3, 0), "重新录制", com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_20, v35.ne()), v5_24, v15_3, 6), 0, 0, 0, 0, v15_3, 56, 120);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v2_20, v35.le()), v15_3, 6);
                if (!com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$10(v4_4)) {
                    v0_38 = 2131231647;
                } else {
                    v0_38 = 2131231646;
                }
                androidx.compose.ui.Modifier v0_40;
                androidx.compose.ui.graphics.painter.Painter v8_35 = androidx.compose.ui.res.PainterResources_androidKt.painterResource(v0_38, v15_3, 0);
                if (!com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$10(v4_4)) {
                    v0_40 = "播放";
                } else {
                    v0_40 = "暂停";
                }
                androidx.compose.foundation.ImageKt.Image(v8_35, v0_40, com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_20, v35.me()), v42, v15_3, 6), 0, 0, 0, 0, v15_3, 8, 120);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v2_20, v35.le()), v15_3, 6);
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231644, v15_3, 0), "删除", com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_20, v35.ne()), v5_24, v15_3, 6), 0, 0, 0, 0, v15_3, 56, 120);
                v15_3.endReplaceableGroup();
                v15_3.endNode();
                v15_3.endReplaceableGroup();
                v15_3.endReplaceableGroup();
                v15_3.endReplaceableGroup();
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_20, v35.oe()), v15_3, 6);
            v15_3.endReplaceableGroup();
            v15_3.endNode();
            v15_3.endReplaceableGroup();
            v15_3.endReplaceableGroup();
            v15_3.endReplaceableGroup();
            v15_3.endNode();
            v15_3.endReplaceableGroup();
            v15_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.ui.Modifier v0_51 = v15_3.endRestartGroup();
        if (v0_51 != null) {
            v0_51.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$7(v1_0, p79, v7_13, p82));
            return;
        } else {
            return;
        }
    }

    private static final boolean MaterialVoiceRecordSheet$lambda$10(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void MaterialVoiceRecordSheet$lambda$11(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final float MaterialVoiceRecordSheet$lambda$13(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).floatValue();
    }

    private static final void MaterialVoiceRecordSheet$lambda$14(androidx.compose.runtime.MutableState p0, float p1)
    {
        p0.setValue(Float.valueOf(p1));
        return;
    }

    private static final java.util.List MaterialVoiceRecordSheet$lambda$16(androidx.compose.runtime.MutableState p0)
    {
        return ((java.util.List) p0.getValue());
    }

    private static final void MaterialVoiceRecordSheet$lambda$17(androidx.compose.runtime.MutableState p0, java.util.List p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final boolean MaterialVoiceRecordSheet$lambda$19(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void MaterialVoiceRecordSheet$lambda$20(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final long MaterialVoiceRecordSheet$lambda$22(androidx.compose.runtime.MutableState p2)
    {
        return ((Number) p2.getValue()).longValue();
    }

    private static final void MaterialVoiceRecordSheet$lambda$23(androidx.compose.runtime.MutableState p0, long p1)
    {
        p0.setValue(Long.valueOf(p1));
        return;
    }

    private static final com.yunke.helper.ui.newMain.material.components.VoicePhase MaterialVoiceRecordSheet$lambda$4(androidx.compose.runtime.MutableState p0)
    {
        return ((com.yunke.helper.ui.newMain.material.components.VoicePhase) p0.getValue());
    }

    private static final void MaterialVoiceRecordSheet$lambda$5(androidx.compose.runtime.MutableState p0, com.yunke.helper.ui.newMain.material.components.VoicePhase p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final long MaterialVoiceRecordSheet$lambda$7(androidx.compose.runtime.MutableState p2)
    {
        return ((Number) p2.getValue()).longValue();
    }

    private static final void MaterialVoiceRecordSheet$lambda$8(androidx.compose.runtime.MutableState p0, long p1)
    {
        p0.setValue(Long.valueOf(p1));
        return;
    }

    private static final void MaterialVoiceRecordSheetPreview(androidx.compose.runtime.Composer p4, int p5)
    {
        androidx.compose.runtime.ScopeUpdateScope v4_1 = p4.startRestartGroup(1787210535);
        if ((p5 == 0) && (v4_1.getSkipping())) {
            v4_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1787210535, p5, -1, "com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetPreview (MaterialVoiceRecordSheet.kt:429)");
            }
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet(com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheetPreview$1.a, com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheetPreview$2.a, com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheetPreview$3.a, v4_1, 438);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v4_2 = v4_1.endRestartGroup();
        if (v4_2 != null) {
            v4_2.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheetPreview$4(p5));
            return;
        } else {
            return;
        }
    }

    private static final void VoiceWaveform(java.util.List p10, androidx.compose.ui.Modifier p11, androidx.compose.runtime.Composer p12, int p13, int p14)
    {
        androidx.compose.runtime.ScopeUpdateScope v12_1 = p12.startRestartGroup(1866409812);
        if ((p14 & 2) != 0) {
            p11 = androidx.compose.ui.Modifier.Companion;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1866409812, p13, -1, "com.yunke.helper.ui.newMain.material.components.VoiceWaveform (MaterialVoiceRecordSheet.kt:368)");
        }
        com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$VoiceWaveform$2 v0_1 = com.yunke.helper.compose.theme.AppColors.a;
        androidx.compose.ui.Modifier v1_3 = com.yunke.helper.compose.theme.AppDimensions.a;
        androidx.compose.foundation.CanvasKt.Canvas(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(p11, v1_3.xe(), v1_3.ve()), new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$VoiceWaveform$1(p10, androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v0_1.J1()), androidx.compose.ui.graphics.Color.box-impl(v0_1.F2())})), 0, 0, 0, 14, 0)), v12_1, 0);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v12_2 = v12_1.endRestartGroup();
        if (v12_2 != null) {
            v12_2.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$VoiceWaveform$2(p10, p11, p13, p14));
            return;
        } else {
            return;
        }
    }

    public static final synthetic boolean access$MaterialVoiceRecordSheet$lambda$10(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$10(p0);
    }

    public static final synthetic void access$MaterialVoiceRecordSheet$lambda$11(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$11(p0, p1);
        return;
    }

    public static final synthetic float access$MaterialVoiceRecordSheet$lambda$13(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$13(p0);
    }

    public static final synthetic void access$MaterialVoiceRecordSheet$lambda$14(androidx.compose.runtime.MutableState p0, float p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$14(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialVoiceRecordSheet$lambda$17(androidx.compose.runtime.MutableState p0, java.util.List p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$17(p0, p1);
        return;
    }

    public static final synthetic boolean access$MaterialVoiceRecordSheet$lambda$19(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$19(p0);
    }

    public static final synthetic void access$MaterialVoiceRecordSheet$lambda$20(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$20(p0, p1);
        return;
    }

    public static final synthetic long access$MaterialVoiceRecordSheet$lambda$22(androidx.compose.runtime.MutableState p2)
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$22(p2);
    }

    public static final synthetic void access$MaterialVoiceRecordSheet$lambda$23(androidx.compose.runtime.MutableState p0, long p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$23(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.material.components.VoicePhase access$MaterialVoiceRecordSheet$lambda$4(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$4(p0);
    }

    public static final synthetic void access$MaterialVoiceRecordSheet$lambda$5(androidx.compose.runtime.MutableState p0, com.yunke.helper.ui.newMain.material.components.VoicePhase p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$5(p0, p1);
        return;
    }

    public static final synthetic long access$MaterialVoiceRecordSheet$lambda$7(androidx.compose.runtime.MutableState p2)
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$7(p2);
    }

    public static final synthetic void access$MaterialVoiceRecordSheet$lambda$8(androidx.compose.runtime.MutableState p0, long p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheet$lambda$8(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialVoiceRecordSheetPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.MaterialVoiceRecordSheetPreview(p0, p1);
        return;
    }

    public static final synthetic void access$VoiceWaveform(java.util.List p0, androidx.compose.ui.Modifier p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.VoiceWaveform(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic String access$formatMmSs(long p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.formatMmSs(p0);
    }

    public static final synthetic java.util.List access$randomBars()
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.randomBars();
    }

    public static final synthetic java.util.List access$randomBars(float p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.randomBars(p0);
    }

    private static final String formatHhMmCs(long p9)
    {
        String v9_2 = kotlin.ranges.RangesKt.coerceAtLeast(p9, 0);
        String v9_7 = String.format(java.util.Locale.getDefault(), "%02d:%02d:%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf(((v9_2 / ((long) 60000)) % ((long) 100))), Long.valueOf(((v9_2 / ((long) 1000)) % ((long) 60))), Long.valueOf(((v9_2 / ((long) 10)) % ((long) 100)))}), 3));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "format(locale, format, *args)");
        return v9_7;
    }

    private static final String formatMmSs(long p4)
    {
        String v4_4 = kotlin.ranges.RangesKt.coerceAtLeast(p4, 0);
        String v4_7 = String.format(java.util.Locale.getDefault(), "%02d:%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf((v4_4 / ((long) 60000))), Long.valueOf(((v4_4 / ((long) 1000)) % ((long) 60)))}), 2));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "format(locale, format, *args)");
        return v4_7;
    }

    private static final java.util.List randomBars()
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.randomBars(1065353216);
    }

    private static final java.util.List randomBars(float p5)
    {
        java.util.Iterator v0_2 = new java.util.ArrayList(38);
        int v2_1 = 0;
        while (v2_1 < 38) {
            v0_2.add(Float.valueOf((((kotlin.random.Random.Default.nextFloat() * 1061997773) + 1045220557) * p5)));
            v2_1++;
        }
        java.util.ArrayList v5_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_2, 10));
        java.util.Iterator v0_1 = v0_2.iterator();
        while (v0_1.hasNext()) {
            v5_2.add(Float.valueOf(kotlin.ranges.RangesKt.coerceAtMost(((Number) v0_1.next()).floatValue(), 1065353216)));
        }
        return v5_2;
    }
}
