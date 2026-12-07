package com.yunke.helper.ui.newMain.material.components;
public final class MediaViewerKt {
    private static final long ViewerBlack = 0;
    private static final float ZOOM_DOUBLE_TAP = 16416;
    private static final float ZOOM_MAX = 16544;

    static MediaViewerKt()
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.ViewerBlack = com.yunke.helper.compose.theme.AppColors.a.D2();
        return;
    }

    public static final void MediaImageViewer(com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p4, kotlin.jvm.functions.Function0 p5, androidx.compose.runtime.Composer p6, int p7)
    {
        int v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "image");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onDismiss");
        androidx.compose.runtime.ScopeUpdateScope v6_2 = p6.startRestartGroup(2040599146);
        if ((p7 & 14) != 0) {
            v1_2 = p7;
        } else {
            int v1_1;
            if (!v6_2.changed(p4)) {
                v1_1 = 2;
            } else {
                v1_1 = 4;
            }
            v1_2 = (v1_1 | p7);
        }
        if ((p7 & 112) == 0) {
            int v2_2;
            if (!v6_2.changedInstance(p5)) {
                v2_2 = 16;
            } else {
                v2_2 = 32;
            }
            v1_2 |= v2_2;
        }
        if (((v1_2 & 91) == 18) && (v6_2.getSkipping())) {
            v6_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2040599146, v1_2, -1, "com.yunke.helper.ui.newMain.material.components.MediaImageViewer (MediaViewer.kt:70)");
            }
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt.ViewerDialog(p5, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v6_2, -1047394453, 1, new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$MediaImageViewer$1(p4, p5, v1_2)), v6_2, (((v1_2 >> 3) & 14) | 48));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v6_1 = v6_2.endRestartGroup();
        if (v6_1 != null) {
            v6_1.updateScope(new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$MediaImageViewer$2(p4, p5, p7));
            return;
        } else {
            return;
        }
    }

    public static final void MediaImageViewerPager(java.util.List p7, kotlin.jvm.functions.Function0 p8, int p9, androidx.compose.runtime.Composer p10, int p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "images");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "onDismiss");
        androidx.compose.runtime.Composer v10_1 = p10.startRestartGroup(-1552696938);
        if ((p12 & 4) != 0) {
            p9 = 0;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1552696938, p11, -1, "com.yunke.helper.ui.newMain.material.components.MediaImageViewerPager (MediaViewer.kt:93)");
        }
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.ViewerDialog(p8, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v10_1, -2110655563, 1, new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$MediaImageViewerPager$1(p9, p11, p7, p8)), v10_1, (((p11 >> 3) & 14) | 48));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v9_7 = v10_1.endRestartGroup();
        if (v9_7 != null) {
            v9_7.updateScope(new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$MediaImageViewerPager$2(p7, p8, p9, p11, p12));
            return;
        } else {
            return;
        }
    }

    private static final void MediaImageViewerPagerPreview(androidx.compose.runtime.Composer p7, int p8)
    {
        androidx.compose.runtime.Composer v4 = p7.startRestartGroup(-1650075277);
        if ((p8 == 0) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1650075277, p8, -1, "com.yunke.helper.ui.newMain.material.components.MediaImageViewerPagerPreview (MediaViewer.kt:358)");
            }
            java.util.ArrayList v1_2 = new java.util.ArrayList(3);
            int v0_1 = 0;
            while (v0_1 < 3) {
                int v3_2 = new StringBuilder();
                v3_2.append("https://placeholder.img/avatar_demo_");
                v3_2.append(v0_1);
                v3_2.append(".png");
                v1_2.add(new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(v3_2.toString()));
                v0_1++;
            }
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt.MediaImageViewerPager(v1_2, com.yunke.helper.ui.newMain.material.components.MediaViewerKt$MediaImageViewerPagerPreview$2.a, 0, v4, 56, 4);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v7_4 = v4.endRestartGroup();
        if (v7_4) {
            v7_4.updateScope(new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$MediaImageViewerPagerPreview$3(p8));
            return;
        } else {
            return;
        }
    }

    private static final void MediaImageViewerPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-2037871256);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2037871256, p4, -1, "com.yunke.helper.ui.newMain.material.components.MediaImageViewerPreview (MediaViewer.kt:348)");
            }
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt.MediaImageViewer(new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel("https://placeholder.img/avatar_demo.png"), com.yunke.helper.ui.newMain.material.components.MediaViewerKt$MediaImageViewerPreview$1.a, v3_1, 54);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$MediaImageViewerPreview$2(p4));
            return;
        } else {
            return;
        }
    }

    public static final void MediaVideoViewer(com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p4, kotlin.jvm.functions.Function0 p5, androidx.compose.runtime.Composer p6, int p7)
    {
        int v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "video");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onDismiss");
        androidx.compose.runtime.ScopeUpdateScope v6_2 = p6.startRestartGroup(-1656719990);
        if ((p7 & 14) != 0) {
            v1_2 = p7;
        } else {
            int v1_1;
            if (!v6_2.changed(p4)) {
                v1_1 = 2;
            } else {
                v1_1 = 4;
            }
            v1_2 = (v1_1 | p7);
        }
        if ((p7 & 112) == 0) {
            int v2_2;
            if (!v6_2.changedInstance(p5)) {
                v2_2 = 16;
            } else {
                v2_2 = 32;
            }
            v1_2 |= v2_2;
        }
        if (((v1_2 & 91) == 18) && (v6_2.getSkipping())) {
            v6_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1656719990, v1_2, -1, "com.yunke.helper.ui.newMain.material.components.MediaVideoViewer (MediaViewer.kt:81)");
            }
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt.ViewerDialog(p5, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v6_2, -449746293, 1, new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$MediaVideoViewer$1(p4, v1_2)), v6_2, (((v1_2 >> 3) & 14) | 48));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v6_1 = v6_2.endRestartGroup();
        if (v6_1 != null) {
            v6_1.updateScope(new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$MediaVideoViewer$2(p4, p5, p7));
            return;
        } else {
            return;
        }
    }

    private static final void VideoContent(com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p32, androidx.compose.runtime.Composer p33, int p34)
    {
        boolean v1_5;
        int v8_2 = p33.startRestartGroup(-1867882325);
        if ((p34 & 14) != 0) {
            v1_5 = p34;
        } else {
            boolean v1_2;
            if (!v8_2.changed(p32)) {
                v1_2 = 2;
            } else {
                v1_2 = 4;
            }
            v1_5 = (v1_2 | p34);
        }
        if (((v1_5 & 11) == 2) && (v8_2.getSkipping())) {
            v8_2.skipToGroupEnd();
            com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v0_2 = p32;
            androidx.compose.runtime.Composer v4_4 = v8_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1867882325, v1_5, -1, "com.yunke.helper.ui.newMain.material.components.VideoContent (MediaViewer.kt:214)");
            }
            com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v0_6 = ((android.content.Context) v8_2.consume(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()));
            v8_2.startReplaceableGroup(-492369756);
            androidx.compose.runtime.Composer v4_11 = v8_2.rememberedValue();
            androidx.compose.ui.Modifier v10_0 = androidx.compose.runtime.Composer.Companion;
            if (v4_11 == v10_0.getEmpty()) {
                v4_11 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Float.valueOf(1071877689), 0, 2, 0);
                v8_2.updateRememberedValue(v4_11);
            }
            v8_2.endReplaceableGroup();
            int v5_7 = ((androidx.compose.runtime.MutableState) v4_11);
            v8_2.startReplaceableGroup(-492369756);
            androidx.compose.runtime.Composer v4_14 = v8_2.rememberedValue();
            if (v4_14 == v10_0.getEmpty()) {
                v4_14 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
                v8_2.updateRememberedValue(v4_14);
            }
            v8_2.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$3 v14_4 = ((androidx.compose.runtime.MutableState) v4_14);
            v8_2.startReplaceableGroup(-492369756);
            androidx.compose.runtime.Composer v4_16 = v8_2.rememberedValue();
            if (v4_16 == v10_0.getEmpty()) {
                v4_16 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Long.valueOf(0), 0, 2, 0);
                v8_2.updateRememberedValue(v4_16);
            }
            v8_2.endReplaceableGroup();
            int v16_2 = ((androidx.compose.runtime.MutableState) v4_16);
            v8_2.startReplaceableGroup(-492369756);
            androidx.compose.runtime.Composer v4_18 = v8_2.rememberedValue();
            if (v4_18 == v10_0.getEmpty()) {
                v4_18 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Long.valueOf(0), 0, 2, 0);
                v8_2.updateRememberedValue(v4_18);
            }
            v8_2.endReplaceableGroup();
            androidx.compose.runtime.Composer v4_20 = ((androidx.compose.runtime.MutableState) v4_18);
            v8_2.startReplaceableGroup(-492369756);
            int v6_1 = v8_2.rememberedValue();
            if (v6_1 == v10_0.getEmpty()) {
                v6_1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
                v8_2.updateRememberedValue(v6_1);
            }
            v8_2.endReplaceableGroup();
            int v15_1 = ((androidx.compose.runtime.MutableState) v6_1);
            v8_2.startReplaceableGroup(-492369756);
            Object v2_0 = v8_2.rememberedValue();
            if (v2_0 == v10_0.getEmpty()) {
                v2_0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Float.valueOf(0), 0, 2, 0);
                v8_2.updateRememberedValue(v2_0);
            }
            v8_2.endReplaceableGroup();
            androidx.compose.runtime.MutableState v24_1 = ((androidx.compose.runtime.MutableState) v2_0);
            int v13_0 = (v1_5 & 14);
            v8_2.startReplaceableGroup(1157296644);
            Object v2_2 = v8_2.changed(p32);
            int v6_3 = v8_2.rememberedValue();
            if ((v2_2 != null) || (v6_3 == v10_0.getEmpty())) {
                v6_3 = new android.media.MediaPlayer();
                v8_2.updateRememberedValue(v6_3);
            }
            v8_2.endReplaceableGroup();
            Object v2_5 = ((android.media.MediaPlayer) v6_3);
            v8_2.startReplaceableGroup(1157296644);
            boolean v1_3 = v8_2.changed(p32);
            int v6_5 = v8_2.rememberedValue();
            if ((v1_3) || (v6_5 == v10_0.getEmpty())) {
                v6_5 = new android.view.TextureView(v0_6);
                v8_2.updateRememberedValue(v6_5);
            }
            v8_2.endReplaceableGroup();
            boolean v1_7 = ((android.view.TextureView) v6_5);
            int v6_7 = v14_4;
            v0_2 = p32;
            androidx.compose.runtime.MutableState v23 = v4_20;
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$3 v14_1 = v6_7;
            androidx.compose.runtime.EffectsKt.DisposableEffect(p32, new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$1(v1_7, v2_5, p32, v4_20, v5_7, v6_7), v8_2, v13_0);
            int v13_1 = v2_5;
            androidx.compose.runtime.EffectsKt.LaunchedEffect(Boolean.valueOf(com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$15(v14_1)), Boolean.valueOf(com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$24(v15_1)), new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$2(v13_1, v14_1, v15_1, v16_2, 0), v8_2, 512);
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$2$1 v3_4 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.runtime.Composer v4_2 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_4, 0, 1, 0);
            v8_2.startReplaceableGroup(-483455358);
            androidx.compose.runtime.Composer v17_1 = androidx.compose.ui.Alignment.Companion;
            int v6_13 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v17_1.getStart(), v8_2, 0);
            v8_2.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function1 v9_4 = ((androidx.compose.ui.unit.Density) v8_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            Object v2_12 = ((androidx.compose.ui.unit.LayoutDirection) v8_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) v8_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v31 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_4 = v31.getConstructor();
            androidx.compose.runtime.Composer v4_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_2);
            if (v8_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8_2.startReusableNode();
            if (!v8_2.getInserting()) {
                v8_2.useNode();
            } else {
                v8_2.createNode(v12_4);
            }
            v8_2.disableReusing();
            int v12_5 = androidx.compose.runtime.Updater.constructor-impl(v8_2);
            androidx.compose.runtime.MutableState v26_0 = v3_4;
            androidx.compose.runtime.Updater.set-impl(v12_5, v6_13, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_5, v9_4, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_5, v2_12, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_5, v11_2, v31.getSetViewConfiguration());
            v8_2.enableReusing();
            v4_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_2)), v8_2, Integer.valueOf(0));
            v8_2.startReplaceableGroup(2058660585);
            androidx.compose.runtime.MutableState v25_2 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$2$1 v3_9 = v17_1.getCenter();
            int v11_3 = v26_0;
            androidx.compose.runtime.Composer v4_6 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.ColumnScope.weight$default(v25_2, v26_0, 1065353216, 0, 2, 0), 0, 1, 0);
            v8_2.startReplaceableGroup(733328855);
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$2$1 v3_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_9, 0, v8_2, 6);
            v8_2.startReplaceableGroup(-1323940314);
            int v6_20 = ((androidx.compose.ui.unit.Density) v8_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function1 v9_9 = ((androidx.compose.ui.unit.LayoutDirection) v8_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_9 = ((androidx.compose.ui.platform.ViewConfiguration) v8_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            Object v2_19 = v31.getConstructor();
            androidx.compose.runtime.Composer v4_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_6);
            if (v8_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8_2.startReusableNode();
            if (!v8_2.getInserting()) {
                v8_2.useNode();
            } else {
                v8_2.createNode(v2_19);
            }
            int v12_11;
            v8_2.disableReusing();
            Object v2_20 = androidx.compose.runtime.Updater.constructor-impl(v8_2);
            androidx.compose.foundation.layout.ColumnScopeInstance v21_2 = v5_7;
            androidx.compose.runtime.Updater.set-impl(v2_20, v3_10, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v2_20, v6_20, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v2_20, v9_9, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v2_20, v12_9, v31.getSetViewConfiguration());
            v8_2.enableReusing();
            v4_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_2)), v8_2, Integer.valueOf(0));
            v8_2.startReplaceableGroup(2058660585);
            v4_4 = v8_2;
            int v8_0 = v24_1;
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$1$1(v1_7), androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(androidx.compose.foundation.layout.AspectRatioKt.aspectRatio$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11_3, 0, 1, 0), com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$12(v21_2), 0, 2, 0), kotlin.Unit.INSTANCE, new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$1$2(v13_1, v14_1, 0)), 0, v4_4, 0, 4);
            v4_4.endReplaceableGroup();
            v4_4.endNode();
            v4_4.endReplaceableGroup();
            v4_4.endReplaceableGroup();
            if (!com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$24(v15_1)) {
                if (com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$21(v23) <= 0) {
                    v12_11 = 0;
                } else {
                    v12_11 = (((float) com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$18(v16_2)) / ((float) com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$21(v23)));
                }
            } else {
                v12_11 = com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$27(v8_0);
            }
            boolean v1_18 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v11_3, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 24)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)));
            v4_4.startReplaceableGroup(511388516);
            Object v2_35 = (v4_4.changed(v15_1) | v4_4.changed(v8_0));
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$2$1 v3_23 = v4_4.rememberedValue();
            if ((v2_35 != null) || (v3_23 == v10_0.getEmpty())) {
                v3_23 = new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$2$1(v15_1, v8_0);
                v4_4.updateRememberedValue(v3_23);
            }
            v4_4.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v9_13 = ((kotlin.jvm.functions.Function1) v3_23);
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$3 v14_2 = new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$3$3;
            v14_2(v25_2, v13_1, v23, v8_0, v16_2, v15_1);
            androidx.compose.material3.SliderKt.Slider(v12_11, v9_13, v1_18, 0, 0, 0, v14_2, 0, 0, v4_4, 384, 440);
            v4_4.endReplaceableGroup();
            v4_4.endNode();
            v4_4.endReplaceableGroup();
            v4_4.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_20 = v4_4.endRestartGroup();
        if (v1_20) {
            v1_20.updateScope(new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$4(v0_2, p34));
            return;
        } else {
            return;
        }
    }

    private static final float VideoContent$lambda$12(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).floatValue();
    }

    private static final void VideoContent$lambda$13(androidx.compose.runtime.MutableState p0, float p1)
    {
        p0.setValue(Float.valueOf(p1));
        return;
    }

    private static final boolean VideoContent$lambda$15(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void VideoContent$lambda$16(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final long VideoContent$lambda$18(androidx.compose.runtime.MutableState p2)
    {
        return ((Number) p2.getValue()).longValue();
    }

    private static final void VideoContent$lambda$19(androidx.compose.runtime.MutableState p0, long p1)
    {
        p0.setValue(Long.valueOf(p1));
        return;
    }

    private static final long VideoContent$lambda$21(androidx.compose.runtime.MutableState p2)
    {
        return ((Number) p2.getValue()).longValue();
    }

    private static final void VideoContent$lambda$22(androidx.compose.runtime.MutableState p0, long p1)
    {
        p0.setValue(Long.valueOf(p1));
        return;
    }

    private static final boolean VideoContent$lambda$24(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void VideoContent$lambda$25(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final float VideoContent$lambda$27(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).floatValue();
    }

    private static final void VideoContent$lambda$28(androidx.compose.runtime.MutableState p0, float p1)
    {
        p0.setValue(Float.valueOf(p1));
        return;
    }

    private static final void ViewerDialog(kotlin.jvm.functions.Function0 p17, kotlin.jvm.functions.Function3 p18, androidx.compose.runtime.Composer p19, int p20)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ViewerDialog$2 v2_2;
        androidx.compose.runtime.Composer v3 = p19.startRestartGroup(-509577766);
        if ((p20 & 14) != 0) {
            v2_2 = p20;
        } else {
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ViewerDialog$2 v2_1;
            if (!v3.changedInstance(p17)) {
                v2_1 = 2;
            } else {
                v2_1 = 4;
            }
            v2_2 = (v2_1 | p20);
        }
        if ((p20 & 112) == 0) {
            int v4_2;
            if (!v3.changedInstance(p18)) {
                v4_2 = 16;
            } else {
                v4_2 = 32;
            }
            v2_2 |= v4_2;
        }
        if (((v2_2 & 91) == 18) && (v3.getSkipping())) {
            v3.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-509577766, v2_2, -1, "com.yunke.helper.ui.newMain.material.components.ViewerDialog (MediaViewer.kt:113)");
            }
            androidx.compose.runtime.ScopeUpdateScope v1_1 = new androidx.compose.ui.window.DialogProperties;
            v1_1(0, 0, 0, 0, 0, 23, 0);
            androidx.compose.ui.window.AndroidDialog_androidKt.Dialog(p17, v1_1, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v3, 562558705, 1, new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ViewerDialog$1(p18, v2_2)), v3, ((v2_2 & 14) | 432), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_3 = v3.endRestartGroup();
        if (v1_3 != null) {
            v1_3.updateScope(new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ViewerDialog$2(p17, p18, p20));
            return;
        } else {
            return;
        }
    }

    private static final void ZoomableImage(com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p17, kotlin.jvm.functions.Function0 p18, androidx.compose.runtime.Composer p19, int p20)
    {
        String v2_1;
        androidx.compose.runtime.Composer v11 = p19.startRestartGroup(1492911923);
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$3$3$1 v3_7 = 4;
        if ((p20 & 14) != 0) {
            v2_1 = p20;
        } else {
            String v2_4;
            if (!v11.changed(p17)) {
                v2_4 = 2;
            } else {
                v2_4 = 4;
            }
            v2_1 = (v2_4 | p20);
        }
        if ((p20 & 112) == 0) {
            int v6_13;
            if (!v11.changedInstance(p18)) {
                v6_13 = 16;
            } else {
                v6_13 = 32;
            }
            v2_1 |= v6_13;
        }
        if (((v2_1 & 91) == 18) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1492911923, v2_1, -1, "com.yunke.helper.ui.newMain.material.components.ZoomableImage (MediaViewer.kt:143)");
            }
            v11.startReplaceableGroup(-492369756);
            String v2_16 = v11.rememberedValue();
            int v6_18 = androidx.compose.runtime.Composer.Companion;
            if (v2_16 == v6_18.getEmpty()) {
                v2_16 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Float.valueOf(1065353216), 0, 2, 0);
                v11.updateRememberedValue(v2_16);
            }
            v11.endReplaceableGroup();
            String v2_18 = ((androidx.compose.runtime.MutableState) v2_16);
            v11.startReplaceableGroup(-492369756);
            boolean v1_17 = v11.rememberedValue();
            if (v1_17 == v6_18.getEmpty()) {
                v1_17 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.geometry.Offset.box-impl(androidx.compose.ui.geometry.Offset.Companion.getZero-F1C5BW0()), 0, 2, 0);
                v11.updateRememberedValue(v1_17);
            }
            boolean v1_22;
            v11.endReplaceableGroup();
            androidx.compose.runtime.MutableState v4_1 = ((androidx.compose.runtime.MutableState) v1_17);
            if (com.yunke.helper.ui.newMain.material.components.MediaViewerKt.ZoomableImage$lambda$1(v2_18) <= 1065353216) {
                v1_22 = 0;
            } else {
                v1_22 = 1;
            }
            androidx.compose.ui.Modifier v9_10 = androidx.compose.ui.Alignment.Companion.getCenter();
            int v12_10 = androidx.compose.ui.draw.ClipKt.clipToBounds(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0));
            int v6_23 = new Object[] {Boolean.valueOf(v1_22), v2_18, v4_1, p18});
            v11.startReplaceableGroup(-568225417);
            kotlin.jvm.functions.Function2 v14_3 = 0;
            int v15 = 0;
            while (v14_3 < v3_7) {
                v15 |= v11.changed(v6_23[v14_3]);
                v14_3++;
                v3_7 = 4;
            }
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$3$3$1 v3_1;
            String v2_0;
            boolean v1_0;
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$3$3$1 v3_0 = v11.rememberedValue();
            if ((v15 == 0) && (v3_0 != androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v2_0 = v1_22;
                v1_0 = v3_0;
                v3_1 = v2_18;
            } else {
                v3_1 = v2_18;
                v2_0 = v1_22;
                v1_0 = new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$1$1(v2_0, v3_1, v4_1, p18, 0);
                v11.updateRememberedValue(v1_0);
            }
            v11.endReplaceableGroup();
            boolean v1_3 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(v12_10, kotlin.Unit.INSTANCE, ((kotlin.jvm.functions.Function2) v1_0));
            int v6_3 = Boolean.valueOf(v2_0);
            int v12_0 = Boolean.valueOf(v2_0);
            v11.startReplaceableGroup(1618982084);
            int v12_3 = ((v11.changed(v12_0) | v11.changed(v3_1)) | v11.changed(v4_1));
            int v13_3 = v11.rememberedValue();
            if ((v12_3 != 0) || (v13_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v13_3 = new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$2$1(v2_0, v3_1, v4_1, 0);
                v11.updateRememberedValue(v13_3);
            }
            v11.endReplaceableGroup();
            boolean v1_4 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(v1_3, v6_3, ((kotlin.jvm.functions.Function2) v13_3));
            v11.startReplaceableGroup(733328855);
            String v2_6 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v9_10, 0, v11, 6);
            v11.startReplaceableGroup(-1323940314);
            int v6_7 = ((androidx.compose.ui.unit.Density) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v9_2 = ((androidx.compose.ui.unit.LayoutDirection) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function1 v10_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_6 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_6 = v12_6.getConstructor();
            boolean v1_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_4);
            if (v11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11.startReusableNode();
            if (!v11.getInserting()) {
                v11.useNode();
            } else {
                v11.createNode(v13_6);
            }
            v11.disableReusing();
            int v13_7 = androidx.compose.runtime.Updater.constructor-impl(v11);
            androidx.compose.runtime.Updater.set-impl(v13_7, v2_6, v12_6.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_7, v6_7, v12_6.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_7, v9_2, v12_6.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_7, v10_2, v12_6.getSetViewConfiguration());
            v11.enableReusing();
            v1_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11)), v11, Integer.valueOf(0));
            v11.startReplaceableGroup(2058660585);
            String v2_12 = p17.d();
            boolean v1_8 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.Alignment.Companion.getCenter());
            v11.startReplaceableGroup(511388516);
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$3$2 v8_3 = (v11.changed(v3_1) | v11.changed(v4_1));
            androidx.compose.ui.Modifier v9_4 = v11.rememberedValue();
            if ((v8_3 != null) || (v9_4 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v9_4 = new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$3$1$1(v3_1, v4_1);
                v11.updateRememberedValue(v9_4);
            }
            v11.endReplaceableGroup();
            androidx.compose.ui.Modifier v9_7 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(v1_8, ((kotlin.jvm.functions.Function1) v9_4));
            v11.startReplaceableGroup(511388516);
            boolean v1_10 = (v11.changed(v2_12) | v11.changed(p17));
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$3$3$1 v3_3 = v11.rememberedValue();
            if ((v1_10) || (v3_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_3 = new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$3$3$1(v2_12, p17);
                v11.updateRememberedValue(v3_3);
            }
            v11.endReplaceableGroup();
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$3$2.a, v9_7, ((kotlin.jvm.functions.Function1) v3_3), v11, 6, 0);
            v11.endReplaceableGroup();
            v11.endNode();
            v11.endReplaceableGroup();
            v11.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_14 = v11.endRestartGroup();
        if (v1_14) {
            v1_14.updateScope(new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$ZoomableImage$4(p17, p18, p20));
            return;
        } else {
            return;
        }
    }

    private static final float ZoomableImage$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).floatValue();
    }

    private static final void ZoomableImage$lambda$2(androidx.compose.runtime.MutableState p0, float p1)
    {
        p0.setValue(Float.valueOf(p1));
        return;
    }

    private static final long ZoomableImage$lambda$4(androidx.compose.runtime.MutableState p2)
    {
        return ((androidx.compose.ui.geometry.Offset) p2.getValue()).unbox-impl();
    }

    private static final void ZoomableImage$lambda$5(androidx.compose.runtime.MutableState p0, long p1)
    {
        p0.setValue(androidx.compose.ui.geometry.Offset.box-impl(p1));
        return;
    }

    public static final synthetic void access$MediaImageViewerPagerPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.MediaImageViewerPagerPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MediaImageViewerPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.MediaImageViewerPreview(p0, p1);
        return;
    }

    public static final synthetic void access$VideoContent(com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent(p0, p1, p2);
        return;
    }

    public static final synthetic void access$VideoContent$lambda$13(androidx.compose.runtime.MutableState p0, float p1)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$13(p0, p1);
        return;
    }

    public static final synthetic boolean access$VideoContent$lambda$15(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$15(p0);
    }

    public static final synthetic void access$VideoContent$lambda$16(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$16(p0, p1);
        return;
    }

    public static final synthetic void access$VideoContent$lambda$19(androidx.compose.runtime.MutableState p0, long p1)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$19(p0, p1);
        return;
    }

    public static final synthetic long access$VideoContent$lambda$21(androidx.compose.runtime.MutableState p2)
    {
        return com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$21(p2);
    }

    public static final synthetic void access$VideoContent$lambda$22(androidx.compose.runtime.MutableState p0, long p1)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$22(p0, p1);
        return;
    }

    public static final synthetic boolean access$VideoContent$lambda$24(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$24(p0);
    }

    public static final synthetic void access$VideoContent$lambda$25(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$25(p0, p1);
        return;
    }

    public static final synthetic float access$VideoContent$lambda$27(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$27(p0);
    }

    public static final synthetic void access$VideoContent$lambda$28(androidx.compose.runtime.MutableState p0, float p1)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.VideoContent$lambda$28(p0, p1);
        return;
    }

    public static final synthetic void access$ViewerDialog(kotlin.jvm.functions.Function0 p0, kotlin.jvm.functions.Function3 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.ViewerDialog(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$ZoomableImage(com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.ZoomableImage(p0, p1, p2, p3);
        return;
    }

    public static final synthetic float access$ZoomableImage$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MediaViewerKt.ZoomableImage$lambda$1(p0);
    }

    public static final synthetic void access$ZoomableImage$lambda$2(androidx.compose.runtime.MutableState p0, float p1)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.ZoomableImage$lambda$2(p0, p1);
        return;
    }

    public static final synthetic long access$ZoomableImage$lambda$4(androidx.compose.runtime.MutableState p2)
    {
        return com.yunke.helper.ui.newMain.material.components.MediaViewerKt.ZoomableImage$lambda$4(p2);
    }

    public static final synthetic void access$ZoomableImage$lambda$5(androidx.compose.runtime.MutableState p0, long p1)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.ZoomableImage$lambda$5(p0, p1);
        return;
    }

    public static final synthetic long access$getViewerBlack$p()
    {
        return com.yunke.helper.ui.newMain.material.components.MediaViewerKt.ViewerBlack;
    }
}
