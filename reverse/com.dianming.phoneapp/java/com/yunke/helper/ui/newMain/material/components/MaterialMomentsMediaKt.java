package com.yunke.helper.ui.newMain.material.components;
public final class MaterialMomentsMediaKt {

    private static final void MaterialMomentsImageGrid(java.util.List p29, kotlin.jvm.functions.Function1 p30, androidx.compose.runtime.Composer p31, int p32)
    {
        androidx.compose.runtime.Composer v7 = p31.startRestartGroup(1832840113);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1832840113, p32, -1, "com.yunke.helper.ui.newMain.material.components.MaterialMomentsImageGrid (MaterialMomentsMedia.kt:125)");
        }
        int v3_3 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.Rb());
        v7.startReplaceableGroup(-483455358);
        int v10_4 = 6;
        int v3_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v3_3, androidx.compose.ui.Alignment.Companion.getStart(), v7, 6);
        int v11_1 = -1323940314;
        v7.startReplaceableGroup(-1323940314);
        androidx.compose.ui.Modifier v5_22 = ((androidx.compose.ui.unit.Density) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v6_19 = ((androidx.compose.ui.unit.LayoutDirection) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v8_7 = ((androidx.compose.ui.platform.ViewConfiguration) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v9_9 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v12_4 = v9_9.getConstructor();
        String v4_20 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
        if (v7.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v7.startReusableNode();
        if (!v7.getInserting()) {
            v7.useNode();
        } else {
            v7.createNode(v12_4);
        }
        v7.disableReusing();
        int v12_5 = androidx.compose.runtime.Updater.constructor-impl(v7);
        androidx.compose.runtime.Updater.set-impl(v12_5, v3_4, v9_9.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v12_5, v5_22, v9_9.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v12_5, v6_19, v9_9.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v12_5, v8_7, v9_9.getSetViewConfiguration());
        v7.enableReusing();
        int v12_0 = 0;
        v4_20.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7)), v7, Integer.valueOf(0));
        int v3_12 = 2058660585;
        v7.startReplaceableGroup(2058660585);
        v7.startReplaceableGroup(-1350010248);
        int v13_8 = 3;
        java.util.Iterator v14 = kotlin.collections.CollectionsKt.chunked(p29, 3).iterator();
        while (v14.hasNext()) {
            java.util.List v15_1 = ((java.util.List) v14.next());
            int v8_0 = 0;
            String v4_5 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0);
            int v31_1 = v13_8;
            int v9_1 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.Rb());
            v7.startReplaceableGroup(693286680);
            int v9_2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v9_1, androidx.compose.ui.Alignment.Companion.getTop(), v7, v10_4);
            v7.startReplaceableGroup(v11_1);
            int v13_6 = ((androidx.compose.ui.unit.Density) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_2 = ((androidx.compose.ui.unit.LayoutDirection) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v5_4 = ((androidx.compose.ui.platform.ViewConfiguration) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v18_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v6_1 = v18_0.getConstructor();
            String v4_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_5);
            if (v7.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7.startReusableNode();
            if (!v7.getInserting()) {
                v7.useNode();
            } else {
                v7.createNode(v6_1);
            }
            v7.disableReusing();
            int v6_2 = androidx.compose.runtime.Updater.constructor-impl(v7);
            androidx.compose.runtime.Updater.set-impl(v6_2, v9_2, v18_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_2, v13_6, v18_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_2, v10_2, v18_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_2, v5_4, v18_0.getSetViewConfiguration());
            v7.enableReusing();
            v4_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7)), v7, Integer.valueOf(v12_0));
            v7.startReplaceableGroup(v3_12);
            androidx.compose.foundation.layout.RowScopeInstance v21 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            v7.startReplaceableGroup(-633227448);
            int v10_3 = v15_1.iterator();
            while (v10_3.hasNext()) {
                String v4_17 = ((com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel) v10_3.next());
                v7.startReplaceableGroup(511388516);
                androidx.compose.ui.Modifier v5_11 = (v7.changed(v4_17) | v7.changed(p30));
                int v6_7 = v7.rememberedValue();
                if ((v5_11 != null) || (v6_7 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v6_7 = new com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt$MaterialMomentsImageGrid$1$1$1$1$onClick$1$1(p30, v4_17);
                    v7.updateRememberedValue(v6_7);
                }
                v7.endReplaceableGroup();
                androidx.compose.ui.Modifier$Companion v22_1 = androidx.compose.ui.Modifier.Companion;
                int v9_6 = v22_1;
                androidx.compose.ui.Modifier v5_18 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.AspectRatioKt.aspectRatio$default(androidx.compose.foundation.layout.RowScope.weight$default(v21, v22_1, 1065353216, 0, 2, 0), 1065353216, v12_0, 2, v8_0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.Mb())), com.yunke.helper.compose.theme.AppColors.a.b2(), 0, 2, 0), 0, 0, 0, ((kotlin.jvm.functions.Function0) v6_7), 7, 0);
                v7.startReplaceableGroup(733328855);
                int v6_13 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), v12_0, v7, v12_0);
                v7.startReplaceableGroup(-1323940314);
                int v13_12 = ((androidx.compose.ui.unit.Density) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v11_9 = ((androidx.compose.ui.unit.LayoutDirection) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v18_2 = v12_0;
                int v12_3 = ((androidx.compose.ui.platform.ViewConfiguration) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.ui.Modifier$Companion v22_4 = androidx.compose.ui.node.ComposeUiNode.Companion;
                int v8_1 = v22_4.getConstructor();
                androidx.compose.ui.Modifier v5_20 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_18);
                if (v7.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v7.startReusableNode();
                if (!v7.getInserting()) {
                    v7.useNode();
                } else {
                    v7.createNode(v8_1);
                }
                int v23_4;
                v7.disableReusing();
                int v8_2 = androidx.compose.runtime.Updater.constructor-impl(v7);
                androidx.compose.runtime.Updater.set-impl(v8_2, v6_13, v22_4.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v8_2, v13_12, v22_4.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v8_2, v11_9, v22_4.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v8_2, v12_3, v22_4.getSetViewConfiguration());
                v7.enableReusing();
                v5_20.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7)), v7, Integer.valueOf(v18_2));
                v3_12 = 2058660585;
                v7.startReplaceableGroup(2058660585);
                v7.startReplaceableGroup(-633226808);
                if (v4_17.d().length() <= 0) {
                    int v19 = 1;
                    v23_4 = 0;
                } else {
                    v23_4 = 0;
                    com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialNetImage(v4_17.d(), androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v9_6, 0, 1, 0), 0, v7, 48, 4);
                }
                v7.endReplaceableGroup();
                v7.endReplaceableGroup();
                v7.endNode();
                v7.endReplaceableGroup();
                v7.endReplaceableGroup();
                v12_0 = v18_2;
                v8_0 = v23_4;
            }
            int v18_1 = v12_0;
            v7.endReplaceableGroup();
            v7.startReplaceableGroup(411936622);
            int v13_7 = (3 - v15_1.size());
            String v4_14 = v18_1;
            while (v4_14 < v13_7) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(v21, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v7, v18_1);
                v4_14++;
            }
            int v6_4 = v18_1;
            v7.endReplaceableGroup();
            v7.endReplaceableGroup();
            v7.endNode();
            v7.endReplaceableGroup();
            v7.endReplaceableGroup();
            v13_8 = v31_1;
            v12_0 = v6_4;
            v10_4 = 6;
            v11_1 = -1323940314;
        }
        v7.endReplaceableGroup();
        v7.endReplaceableGroup();
        v7.endNode();
        v7.endReplaceableGroup();
        v7.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        int v3_1 = v7.endRestartGroup();
        if (v3_1 != 0) {
            v3_1.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt$MaterialMomentsImageGrid$2(p29, p30, p32));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialMomentsMedia(String p41, java.util.List p42, com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p43, androidx.compose.ui.Modifier p44, kotlin.jvm.functions.Function1 p45, androidx.compose.runtime.Composer p46, int p47, int p48)
    {
        androidx.compose.runtime.Composer v5_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "images");
        androidx.compose.ui.Modifier v4_1 = p46.startRestartGroup(-1125558876);
        if ((p48 & 8) == 0) {
            v5_1 = p44;
        } else {
            v5_1 = androidx.compose.ui.Modifier.Companion;
        }
        int v7_2;
        if ((p48 & 16) == 0) {
            v7_2 = p45;
        } else {
            v7_2 = com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt$MaterialMomentsMedia$1.a;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1125558876, p47, -1, "com.yunke.helper.ui.newMain.material.components.MaterialMomentsMedia (MaterialMomentsMedia.kt:50)");
        }
        com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt$MaterialMomentsMedia$3 v0_4 = (p47 >> 9);
        v4_1.startReplaceableGroup(-483455358);
        androidx.compose.runtime.ScopeUpdateScope v8_15 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v4_1, 0);
        v4_1.startReplaceableGroup(-1323940314);
        float v9_13 = ((androidx.compose.ui.unit.Density) v4_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        long v11_6 = ((androidx.compose.ui.unit.LayoutDirection) v4_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v12_5 = ((androidx.compose.ui.platform.ViewConfiguration) v4_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v13_4 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v14_2 = v13_4.getConstructor();
        int v15_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_1);
        if (v4_1.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v4_1.startReusableNode();
        if (!v4_1.getInserting()) {
            v4_1.useNode();
        } else {
            v4_1.createNode(v14_2);
        }
        androidx.compose.ui.Modifier v4_0;
        int v7_0;
        String v1_0;
        v4_1.disableReusing();
        int v14_3 = androidx.compose.runtime.Updater.constructor-impl(v4_1);
        androidx.compose.runtime.Updater.set-impl(v14_3, v8_15, v13_4.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v14_3, v9_13, v13_4.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v14_3, v11_6, v13_4.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v14_3, v12_5, v13_4.getSetViewConfiguration());
        v4_1.enableReusing();
        v15_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_1)), v4_1, Integer.valueOf(0));
        v4_1.startReplaceableGroup(2058660585);
        v4_1.startReplaceableGroup(-1042472305);
        if (p41.length() <= 0) {
            v1_0 = v7_2;
            v7_0 = v4_1;
            v4_0 = 1;
        } else {
            androidx.compose.runtime.ScopeUpdateScope v8_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            v1_0 = v7_2;
            androidx.compose.runtime.Composer v28_3 = v4_1;
            v4_0 = 1;
            androidx.compose.material.TextKt.Text--4IGK_g(p41, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.compose.theme.AppColors.a.y1(), v8_1.d9(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v8_1.e9(), 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3866620, 0), v28_3, ((p47 & 14) | 48), 0, 65532);
            v7_0 = v28_3;
        }
        v7_0.endReplaceableGroup();
        if (p43 == null) {
            if (p42.size() != v4_0) {
                if (p42.size() <= v4_0) {
                    v7_0.startReplaceableGroup(-1042471103);
                    v7_0.endReplaceableGroup();
                } else {
                    v7_0.startReplaceableGroup(-1042471304);
                    v7_0.startReplaceableGroup(-1042471286);
                    if (p41.length() > 0) {
                        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 14))), v7_0, 6);
                    }
                    v7_0.endReplaceableGroup();
                    com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt.MaterialMomentsImageGrid(kotlin.collections.CollectionsKt.take(p42, 9), v1_0, v7_0, ((v0_4 & 112) | 8));
                    v7_0.endReplaceableGroup();
                }
            } else {
                v7_0.startReplaceableGroup(-1042471524);
                v7_0.startReplaceableGroup(-1042471506);
                if (p41.length() > 0) {
                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 14))), v7_0, 6);
                }
                v7_0.endReplaceableGroup();
                com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt.MaterialMomentsSingleImage(((com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel) p42.get(0)), v1_0, v7_0, (v0_4 & 112));
                v7_0.endReplaceableGroup();
            }
        } else {
            v7_0.startReplaceableGroup(-1042471735);
            v7_0.startReplaceableGroup(-1042471717);
            if (p41.length() > 0) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 14))), v7_0, 6);
            }
            v7_0.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt.MaterialMomentsVideo(p43, v1_0, v7_0, ((v0_4 & 112) | ((p47 >> 6) & 14)));
            v7_0.endReplaceableGroup();
        }
        v7_0.endReplaceableGroup();
        v7_0.endNode();
        v7_0.endReplaceableGroup();
        v7_0.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v8_12 = v7_0.endRestartGroup();
        if (v8_12 != null) {
            v8_12.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt$MaterialMomentsMedia$3(p41, p42, p43, v5_1, v1_0, p47, p48));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialMomentsMediaPreview(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.Composer v6 = p10.startRestartGroup(-870786873);
        if ((p11 == 0) && (v6.getSkipping())) {
            v6.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-870786873, p11, -1, "com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaPreview (MaterialMomentsMedia.kt:194)");
            }
            boolean v10_5 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)));
            int v0_7 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)));
            v6.startReplaceableGroup(-483455358);
            int v0_8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v0_7, androidx.compose.ui.Alignment.Companion.getStart(), v6, 6);
            v6.startReplaceableGroup(-1323940314);
            String v1_19 = ((androidx.compose.ui.unit.Density) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            java.util.ArrayList v2_9 = ((androidx.compose.ui.unit.LayoutDirection) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v3_9 = ((androidx.compose.ui.platform.ViewConfiguration) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v4_5 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v5_3 = v4_5.getConstructor();
            boolean v10_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_5);
            if (v6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6.startReusableNode();
            if (!v6.getInserting()) {
                v6.useNode();
            } else {
                v6.createNode(v5_3);
            }
            v6.disableReusing();
            int v5_4 = androidx.compose.runtime.Updater.constructor-impl(v6);
            androidx.compose.runtime.Updater.set-impl(v5_4, v0_8, v4_5.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_4, v1_19, v4_5.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_4, v2_9, v4_5.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_4, v3_9, v4_5.getSetViewConfiguration());
            v6.enableReusing();
            int v9 = 0;
            v10_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6)), v6, Integer.valueOf(0));
            v6.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt.MaterialMomentsMedia("国庆活动开始啦：全场满 10,000 减 1,500，老客户额外 95 折，活动到 10 月 8 日截止。转发给客户或自己发朋友圈都可以～", kotlin.collections.CollectionsKt.emptyList(), new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(0, 1, 0), 0, 0, v6, 438, 24);
            com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt.MaterialMomentsMedia("发票开具说明：下单后可在订单详情里自助申请电子发票，抬头类型支持个人 / 企业。", kotlin.collections.CollectionsKt.emptyList(), 0, 0, 0, v6, 438, 24);
            com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt.MaterialMomentsMedia("", kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(0, 1, 0)), 0, 0, 0, v6, 438, 24);
            java.util.ArrayList v2_3 = new java.util.ArrayList(3);
            int v3_2 = 0;
            while (v3_2 < 3) {
                v2_3.add(new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(0, 1, 0));
                v3_2++;
            }
            com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt.MaterialMomentsMedia("Q4 促销季正式开启！全场满 10,000 减 1,500，需要的同学私我～", v2_3, 0, 0, 0, v6, 454, 24);
            java.util.ArrayList v2_5 = new java.util.ArrayList(4);
            while (v9 < 4) {
                v2_5.add(new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(0, 1, 0));
                v9++;
            }
            com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt.MaterialMomentsMedia("最多 9 张，一行 3 格自适应换行。", v2_5, 0, 0, 0, v6, 454, 24);
            v6.endReplaceableGroup();
            v6.endNode();
            v6.endReplaceableGroup();
            v6.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v10_4 = v6.endRestartGroup();
        if (v10_4) {
            v10_4.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt$MaterialMomentsMediaPreview$2(p11));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialMomentsSingleImage(com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p12, kotlin.jvm.functions.Function1 p13, androidx.compose.runtime.Composer p14, int p15)
    {
        boolean v14_2;
        androidx.compose.runtime.Composer v4 = p14.startRestartGroup(673029465);
        if ((p15 & 14) != 0) {
            v14_2 = p15;
        } else {
            boolean v14_1;
            if (!v4.changed(p12)) {
                v14_1 = 2;
            } else {
                v14_1 = 4;
            }
            v14_2 = (v14_1 | p15);
        }
        if ((p15 & 112) == 0) {
            float v1_9;
            if (!v4.changedInstance(p13)) {
                v1_9 = 16;
            } else {
                v1_9 = 32;
            }
            v14_2 |= v1_9;
        }
        if (((v14_2 & 91) == 18) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(673029465, v14_2, -1, "com.yunke.helper.ui.newMain.material.components.MaterialMomentsSingleImage (MaterialMomentsMedia.kt:92)");
            }
            v4.startReplaceableGroup(511388516);
            boolean v14_10 = (v4.changed(p12) | v4.changed(p13));
            float v0_6 = v4.rememberedValue();
            if ((v14_10) || (v0_6 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v0_6 = new com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt$MaterialMomentsSingleImage$onClick$1$1(p13, p12);
                v4.updateRememberedValue(v0_6);
            }
            v4.endReplaceableGroup();
            boolean v14_13 = androidx.compose.ui.Modifier.Companion;
            float v0_8 = com.yunke.helper.compose.theme.AppDimensions.a;
            float v1_16 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.ui.draw.ClipKt.clip(v14_13, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_8.Mb())), 0, 0, 0, ((kotlin.jvm.functions.Function0) v0_6), 7, 0);
            v4.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v2_12 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v4, 0);
            v4.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v5_7 = ((androidx.compose.ui.unit.Density) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v6_5 = ((androidx.compose.ui.unit.LayoutDirection) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v7_3 = ((androidx.compose.ui.platform.ViewConfiguration) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_4 = v8_2.getConstructor();
            float v1_17 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_16);
            if (v4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4.startReusableNode();
            if (!v4.getInserting()) {
                v4.useNode();
            } else {
                v4.createNode(v9_4);
            }
            v4.disableReusing();
            int v9_0 = androidx.compose.runtime.Updater.constructor-impl(v4);
            androidx.compose.runtime.Updater.set-impl(v9_0, v2_12, v8_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_0, v5_7, v8_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_0, v6_5, v8_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_0, v7_3, v8_2.getSetViewConfiguration());
            v4.enableReusing();
            v1_17.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4)), v4, Integer.valueOf(0));
            v4.startReplaceableGroup(2058660585);
            if (p12.d().length() <= 0) {
                v4.startReplaceableGroup(-420389070);
                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v14_13, v0_8.dc(), v0_8.ac()), com.yunke.helper.compose.theme.AppColors.a.b2(), 0, 2, 0), v4, 0);
                v4.endReplaceableGroup();
            } else {
                v4.startReplaceableGroup(-420389407);
                com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialNetImage(p12.d(), androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v14_13, v0_8.cc(), v0_8.bc()), 0, v4, 48, 4);
                v4.endReplaceableGroup();
            }
            v4.endReplaceableGroup();
            v4.endNode();
            v4.endReplaceableGroup();
            v4.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v14_6 = v4.endRestartGroup();
        if (v14_6) {
            v14_6.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt$MaterialMomentsSingleImage$2(p12, p13, p15));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialMomentsVideo(com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p19, kotlin.jvm.functions.Function1 p20, androidx.compose.runtime.Composer p21, int p22)
    {
        String v4_3;
        androidx.compose.runtime.Composer v7 = p21.startRestartGroup(-2144041391);
        if ((p22 & 14) != 0) {
            v4_3 = p22;
        } else {
            String v4_2;
            if (!v7.changed(p19)) {
                v4_2 = 2;
            } else {
                v4_2 = 4;
            }
            v4_3 = (v4_2 | p22);
        }
        if ((p22 & 112) == 0) {
            androidx.compose.ui.Modifier v5_9;
            if (!v7.changedInstance(p20)) {
                v5_9 = 16;
            } else {
                v5_9 = 32;
            }
            v4_3 |= v5_9;
        }
        if (((v4_3 & 91) == 18) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2144041391, v4_3, -1, "com.yunke.helper.ui.newMain.material.components.MaterialMomentsVideo (MaterialMomentsMedia.kt:167)");
            }
            v7.startReplaceableGroup(511388516);
            boolean v3_5 = (v7.changed(p19) | v7.changed(p20));
            String v4_13 = v7.rememberedValue();
            if ((v3_5) || (v4_13 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v4_13 = new com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt$MaterialMomentsVideo$onClick$1$1(p20, p19);
                v7.updateRememberedValue(v4_13);
            }
            v7.endReplaceableGroup();
            boolean v3_8 = androidx.compose.ui.Modifier.Companion;
            String v4_15 = com.yunke.helper.compose.theme.AppDimensions.a;
            String v4_20 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v3_8, v4_15.hc(), v4_15.gc()), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v4_15.Mb())), com.yunke.helper.compose.theme.AppColors.a.C2(), 0, 2, 0), 0, 0, 0, ((kotlin.jvm.functions.Function0) v4_13), 7, 0);
            androidx.compose.ui.Modifier v5_17 = androidx.compose.ui.Alignment.Companion.getCenter();
            v7.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v5_18 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_17, 0, v7, 6);
            v7.startReplaceableGroup(-1323940314);
            int v6_1 = ((androidx.compose.ui.unit.Density) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_2 = ((androidx.compose.ui.unit.LayoutDirection) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_0 = v11_0.getConstructor();
            String v4_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_20);
            if (v7.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7.startReusableNode();
            if (!v7.getInserting()) {
                v7.useNode();
            } else {
                v7.createNode(v12_0);
            }
            v7.disableReusing();
            int v12_1 = androidx.compose.runtime.Updater.constructor-impl(v7);
            androidx.compose.runtime.Updater.set-impl(v12_1, v5_18, v11_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v6_1, v11_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v8_2, v11_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v9_2, v11_0.getSetViewConfiguration());
            v7.enableReusing();
            v4_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7)), v7, Integer.valueOf(0));
            v7.startReplaceableGroup(2058660585);
            v7.startReplaceableGroup(-531038672);
            if (p19.d().length() > 0) {
                com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialNetImage(p19.d(), androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_8, 0, 1, 0), 0, v7, 432, 0);
            }
            v7.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.PlayButton(0, v7, 0, 1);
            v7.endReplaceableGroup();
            v7.endNode();
            v7.endReplaceableGroup();
            v7.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v3_1 = v7.endRestartGroup();
        if (v3_1) {
            v3_1.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt$MaterialMomentsVideo$2(p19, p20, p22));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$MaterialMomentsImageGrid(java.util.List p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt.MaterialMomentsImageGrid(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$MaterialMomentsMediaPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt.MaterialMomentsMediaPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialMomentsSingleImage(com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt.MaterialMomentsSingleImage(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$MaterialMomentsVideo(com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt.MaterialMomentsVideo(p0, p1, p2, p3);
        return;
    }
}
