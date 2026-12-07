package com.yunke.helper.ui.newMain.screen;
public final class MaterialRecommendSectionKt {
    public static final String MATERIAL_RECOMMEND_EMPTY_KEY = "recommend_empty";
    public static final String MATERIAL_RECOMMEND_FILLER_KEY = "recommend_scroll_filler";
    public static final String MATERIAL_RECOMMEND_PINNED_KEY = "recommend_pinned";
    private static final androidx.compose.ui.graphics.Brush MaterialChipSelectedTextBrush;
    private static final float RecommendStickyPanelH;

    static MaterialRecommendSectionKt()
    {
        com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.RecommendStickyPanelH = androidx.compose.ui.unit.Dp.constructor-impl(((float) 20));
        androidx.compose.ui.graphics.Brush v0_6 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.MaterialChipSelectedTextBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v0_6.E1()), androidx.compose.ui.graphics.Color.box-impl(v0_6.D1())})), 0, 0, 0, 14, 0);
        return;
    }

    private static final void FilterChipsRow(com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p64, kotlin.jvm.functions.Function1 p65, androidx.compose.runtime.Composer p66, int p67)
    {
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter[] v5_8;
        com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$FilterChipsRow$2 v4_4 = p66.startRestartGroup(-1065477363);
        if ((p67 & 14) != 0) {
            v5_8 = p67;
        } else {
            com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter[] v5_7;
            if (!v4_4.changed(p64)) {
                v5_7 = 2;
            } else {
                v5_7 = 4;
            }
            v5_8 = (v5_7 | p67);
        }
        if ((p67 & 112) == 0) {
            int v6_3;
            if (!v4_4.changedInstance(p65)) {
                v6_3 = 16;
            } else {
                v6_3 = 32;
            }
            v5_8 |= v6_3;
        }
        if (((v5_8 & 91) == 18) && (v4_4.getSkipping())) {
            v4_4.skipToGroupEnd();
            com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$FilterChipsRow$2 v25_0 = v4_4;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1065477363, v5_8, -1, "com.yunke.helper.ui.newMain.screen.FilterChipsRow (MaterialRecommendSection.kt:360)");
            }
            int v6_10 = 1;
            int v7_13 = 0;
            boolean v3_5 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0);
            com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter[] v5_12 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)));
            v4_4.startReplaceableGroup(693286680);
            com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter[] v5_13 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v5_12, androidx.compose.ui.Alignment.Companion.getTop(), v4_4, 6);
            v4_4.startReplaceableGroup(-1323940314);
            int v10_4 = ((androidx.compose.ui.unit.Density) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.foundation.layout.RowScopeInstance v11_7 = ((androidx.compose.ui.unit.LayoutDirection) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_14 = ((androidx.compose.ui.platform.ViewConfiguration) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_12 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v14_10 = v13_12.getConstructor();
            boolean v3_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_5);
            if (v4_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_4.startReusableNode();
            if (!v4_4.getInserting()) {
                v4_4.useNode();
            } else {
                v4_4.createNode(v14_10);
            }
            v4_4.disableReusing();
            int v14_11 = androidx.compose.runtime.Updater.constructor-impl(v4_4);
            androidx.compose.runtime.Updater.set-impl(v14_11, v5_13, v13_12.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_11, v10_4, v13_12.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_11, v11_7, v13_12.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_11, v12_14, v13_12.getSetViewConfiguration());
            v4_4.enableReusing();
            int v10_0 = 0;
            v3_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_4)), v4_4, Integer.valueOf(0));
            v4_4.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v11_1 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            v4_4.startReplaceableGroup(665844118);
            com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter[] v5_6 = com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.values();
            int v12_0 = v5_6.length;
            int v13_0 = 0;
            while (v13_0 < v12_0) {
                long v17_0;
                int v14_0 = v5_6[v13_0];
                if (v14_0 != p64) {
                    v17_0 = v10_0;
                } else {
                    v17_0 = v6_10;
                }
                int v13_5;
                int v16_2;
                int v29 = v12_0;
                int v30 = v13_0;
                int v6_0 = v14_0;
                androidx.compose.foundation.layout.RowScopeInstance v31 = v11_1;
                androidx.compose.foundation.layout.RowScopeInstance v11_2 = com.yunke.helper.compose.theme.AppDimensions.a;
                int v12_5 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.RowScope.weight$default(v11_1, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v11_2.z9()), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50)), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0);
                int v14_5 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 4602678819172646912));
                if (v17_0 == 0) {
                    v16_2 = 50;
                    v13_5 = new androidx.compose.ui.graphics.SolidColor(com.yunke.helper.compose.theme.AppColors.a.B1(), v7_13);
                } else {
                    int v15_3 = com.yunke.helper.compose.theme.AppColors.a;
                    v16_2 = 50;
                    v13_5 = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v15_3.E1()), androidx.compose.ui.graphics.Color.box-impl(v15_3.D1())})), 0, 0, 0, 14, 0);
                }
                int v20_2 = androidx.compose.foundation.BorderKt.border-ziNgDLE(v12_5, v14_5, v13_5, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(v16_2));
                v4_4.startReplaceableGroup(511388516);
                int v8_4 = (v4_4.changed(p65) | v4_4.changed(v6_0));
                int v9_1 = v4_4.rememberedValue();
                if ((v8_4 != 0) || (v9_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v9_1 = new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$FilterChipsRow$1$1$1$1(p65, v6_0);
                    v4_4.updateRememberedValue(v9_1);
                }
                v4_4.endReplaceableGroup();
                int v8_7 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v20_2, 0, 0, 0, ((kotlin.jvm.functions.Function0) v9_1), 7, 0);
                int v9_4 = androidx.compose.ui.Alignment.Companion.getCenter();
                v4_4.startReplaceableGroup(733328855);
                int v9_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v9_4, v10_0, v4_4, 6);
                v4_4.startReplaceableGroup(-1323940314);
                int v14_8 = ((androidx.compose.ui.unit.Density) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v15_7 = ((androidx.compose.ui.unit.LayoutDirection) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v7_3 = ((androidx.compose.ui.platform.ViewConfiguration) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v18_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
                int v12_8 = v18_3.getConstructor();
                int v8_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_7);
                if (v4_4.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v4_4.startReusableNode();
                if (!v4_4.getInserting()) {
                    v4_4.useNode();
                } else {
                    v4_4.createNode(v12_8);
                }
                androidx.compose.ui.text.TextStyle v24_3;
                v4_4.disableReusing();
                int v12_9 = androidx.compose.runtime.Updater.constructor-impl(v4_4);
                androidx.compose.runtime.Updater.set-impl(v12_9, v9_5, v18_3.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v12_9, v14_8, v18_3.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v12_9, v15_7, v18_3.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v12_9, v7_3, v18_3.getSetViewConfiguration());
                v4_4.enableReusing();
                v8_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_4)), v4_4, Integer.valueOf(v10_0));
                v4_4.startReplaceableGroup(2058660585);
                int v6_6 = v6_0.c();
                if (v17_0 == 0) {
                    v24_3 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.compose.theme.AppColors.a.C1(), v11_2.xg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(v10_0), 0, 0, 0, 3932156, 0);
                } else {
                    v24_3 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.MaterialChipSelectedTextBrush, 0, v11_2.xg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(v10_0), 0, 0, 0, 0, 32505850, 0);
                }
                com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$FilterChipsRow$2 v25_2 = v4_4;
                com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter[] v37_1 = v5_6;
                int v35_2 = v10_0;
                androidx.compose.material.TextKt.Text--4IGK_g(v6_6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24_3, v25_2, 0, 0, 65534);
                v25_2.endReplaceableGroup();
                v25_2.endNode();
                v25_2.endReplaceableGroup();
                v25_2.endReplaceableGroup();
                v13_0 = (v30 + 1);
                v4_4 = v25_2;
                v12_0 = v29;
                v11_1 = v31;
                v6_10 = 1;
                v7_13 = 0;
                v10_0 = v35_2;
                int v9 = 6;
                v5_6 = v37_1;
            }
            v25_0 = v4_4;
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            v25_0.endNode();
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v3_2 = v25_0.endRestartGroup();
        if (v3_2) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$FilterChipsRow$2(p64, p65, p67));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialRecommendEmptyPreview(androidx.compose.runtime.Composer p21, int p22)
    {
        androidx.compose.runtime.Composer v11 = p21.startRestartGroup(-1357779278);
        if ((p22 == 0) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1357779278, p22, -1, "com.yunke.helper.ui.newMain.screen.MaterialRecommendEmptyPreview (MaterialRecommendSection.kt:600)");
            }
            v11.startReplaceableGroup(-492369756);
            boolean v1_4 = v11.rememberedValue();
            if (v1_4 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                int v4_1 = new androidx.paging.PagingConfig;
                v4_1(8, 0, 0, 8, 0, 0, 50, 0);
                v1_4 = new androidx.paging.Pager(v4_1, 0, com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendEmptyPreview$pagingItems$1$1.a, 2, 0).getFlow();
                v11.updateRememberedValue(v1_4);
            }
            v11.endReplaceableGroup();
            boolean v1_6 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(((kotlinx.coroutines.flow.Flow) v1_4), 0, v11, 8, 1);
            androidx.compose.ui.Modifier v2_9 = androidx.compose.ui.Modifier.Companion;
            int v6_3 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v2_9, 0, 1, 0);
            v11.startReplaceableGroup(733328855);
            int v7_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v11, 0);
            v11.startReplaceableGroup(-1323940314);
            int v9_4 = ((androidx.compose.ui.unit.Density) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendEmptyPreview$1$1 v10_4 = ((androidx.compose.ui.unit.LayoutDirection) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_4 = ((androidx.compose.ui.platform.ViewConfiguration) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v14_1 = v13_2.getConstructor();
            int v6_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_3);
            if (v11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11.startReusableNode();
            if (!v11.getInserting()) {
                v11.useNode();
            } else {
                v11.createNode(v14_1);
            }
            v11.disableReusing();
            androidx.compose.runtime.Composer v14_2 = androidx.compose.runtime.Updater.constructor-impl(v11);
            androidx.compose.runtime.Updater.set-impl(v14_2, v7_10, v13_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_2, v9_4, v13_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_2, v10_4, v13_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_2, v12_4, v13_2.getSetViewConfiguration());
            v11.enableReusing();
            v6_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11)), v11, Integer.valueOf(0));
            v11.startReplaceableGroup(2058660585);
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v2_9, 0, 1, 0), 0, 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendEmptyPreview$1$1(v1_6), v11, 6, 254);
            v11.endReplaceableGroup();
            v11.endNode();
            v11.endReplaceableGroup();
            v11.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_2 = v11.endRestartGroup();
        if (v1_2) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendEmptyPreview$2(p22));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialRecommendRow(com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel p62, boolean p63, kotlin.jvm.functions.Function0 p64, androidx.compose.runtime.Composer p65, int p66)
    {
        androidx.compose.ui.graphics.painter.Painter v5_0;
        androidx.compose.runtime.Composer v12_1 = p65.startRestartGroup(-1310024651);
        if ((p66 & 14) != 0) {
            v5_0 = p66;
        } else {
            androidx.compose.ui.graphics.painter.Painter v5_2;
            if (!v12_1.changed(p62)) {
                v5_2 = 2;
            } else {
                v5_2 = 4;
            }
            v5_0 = (v5_2 | p66);
        }
        if ((p66 & 112) == 0) {
            androidx.compose.ui.Modifier v7_8;
            if (!v12_1.changed(p63)) {
                v7_8 = 16;
            } else {
                v7_8 = 32;
            }
            v5_0 |= v7_8;
        }
        if ((p66 & 896) == 0) {
            androidx.compose.ui.Modifier v7_20;
            if (!v12_1.changedInstance(p64)) {
                v7_20 = 128;
            } else {
                v7_20 = 256;
            }
            v5_0 |= v7_20;
        }
        if (((v5_0 & 731) == 146) && (v12_1.getSkipping())) {
            v12_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1310024651, v5_0, -1, "com.yunke.helper.ui.newMain.screen.MaterialRecommendRow (MaterialRecommendSection.kt:417)");
            }
            androidx.compose.ui.Modifier$Companion v4_7;
            androidx.compose.ui.Modifier$Companion v4_6 = p62.m();
            if (v4_6 == null) {
                v4_7 = p62.n();
            } else {
                v4_7 = v4_6.m();
                if (v4_7 == null) {
                }
            }
            androidx.compose.ui.graphics.painter.Painter v5_17;
            androidx.compose.ui.graphics.painter.Painter v5_16 = p62.m();
            if (v5_16 == null) {
                v5_17 = p62.i();
            } else {
                v5_17 = v5_16.i();
                if (v5_17 == null) {
                }
            }
            com.yunke.helper.ui.newMain.material.model.MaterialChgTag v30 = v5_17;
            v12_1.startReplaceableGroup(511388516);
            androidx.compose.ui.graphics.painter.Painter v5_20 = (v12_1.changed(p62) | v12_1.changed(p64));
            androidx.compose.ui.Modifier v7_30 = v12_1.rememberedValue();
            if ((v5_20 != null) || (v7_30 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v7_30 = new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendRow$onClickRemembered$1$1(p64);
                v12_1.updateRememberedValue(v7_30);
            }
            v12_1.endReplaceableGroup();
            int v17_3 = ((kotlin.jvm.functions.Function0) v7_30);
            com.yunke.helper.compose.theme.AppDimensions v31 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v20_1 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v31.yd());
            androidx.compose.ui.graphics.painter.Painter v5_25 = androidx.compose.ui.Modifier.Companion;
            int v28_0 = com.yunke.helper.compose.theme.AppColors.a;
            int v10_0 = v20_1;
            androidx.compose.ui.Modifier v7_1 = androidx.compose.ui.graphics.Color.Companion;
            int v6_0 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v5_25, 0, 1, 0), v31.xd()), v31.kb(), v20_1, 0, v28_0.U1(), v28_0.U1(), 4, 0), v10_0), v7_1.getWhite-0d7_KjU(), 0, 2, 0), v31.zd(), v7_1.getWhite-0d7_KjU(), v10_0), 0, 0, 0, v17_3, 7, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 13)), 0, 2, 0);
            androidx.compose.ui.Modifier v7_3 = androidx.compose.ui.Alignment.Companion;
            int v8_0 = v7_3.getCenterVertically();
            v12_1.startReplaceableGroup(693286680);
            int v10_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v8_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v10_4.getStart(), v8_0, v12_1, 48);
            v12_1.startReplaceableGroup(-1323940314);
            int v14_4 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier$Companion v15_3 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_5 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_3 = v16_1.getConstructor();
            int v6_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_0);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v13_3);
            }
            v12_1.disableReusing();
            int v13_4 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v13_4, v8_1, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_4, v14_4, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_4, v15_3, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_4, v11_5, v16_1.getSetViewConfiguration());
            v12_1.enableReusing();
            v6_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            int v21_2 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            int v22_2 = v5_25;
            androidx.compose.ui.graphics.painter.Painter v5_3 = androidx.compose.foundation.layout.RowScope.weight$default(v21_2, v22_2, 1065353216, 0, 2, 0);
            int v8_7 = v22_2;
            androidx.compose.ui.Modifier v7_6 = v7_3.getCenterVertically();
            v12_1.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v7_7 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v10_4.getStart(), v7_6, v12_1, 48);
            v12_1.startReplaceableGroup(-1323940314);
            int v9_8 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_8 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_8 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_5 = v16_1.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v5_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_3);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v13_5);
            }
            v12_1.disableReusing();
            int v13_6 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v13_6, v7_7, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_6, v9_8, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_6, v10_8, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_6, v11_8, v16_1.getSetViewConfiguration());
            v12_1.enableReusing();
            v5_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            int v22_3 = v8_7;
            int v16_2 = v4_7;
            androidx.compose.ui.Modifier$Companion v4_0 = v21_2;
            androidx.compose.ui.Modifier$Companion v15_5 = v22_3;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231623, v12_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v8_7, v31.vd(), v31.ud()), 0, 0, 0, 0, v12_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v15_5, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), v12_1, 6);
            androidx.compose.runtime.Composer v26_2 = v12_1;
            androidx.compose.ui.Modifier$Companion v4_2 = v22_3;
            androidx.compose.material.TextKt.Text--4IGK_g(v16_2, v4_0.weight(v15_5, 1065353216, 0), 0, 0, 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(v28_0.g2(), v31.fc(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932156, 0), v26_2, 196608, 3120, 55260);
            v12_1 = v26_2;
            v12_1.startReplaceableGroup(-261140615);
            if (v30 != null) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_2, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), v12_1, 6);
                com.yunke.helper.ui.newMain.material.components.MaterialChgTagChipKt.MaterialChgTagChip-KmRG4DE(v30, v31.lb(), v12_1, 48, 0);
            }
            boolean v0_3;
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            if (!p63) {
                v0_3 = 2131231621;
            } else {
                v0_3 = 2131231622;
            }
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v0_3, v12_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v4_2, v31.td()), 0, 0, 0, 0, v12_1, 440, 120);
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_6 = v12_1.endRestartGroup();
        if (v0_6) {
            v0_6.updateScope(new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendRow$2(p62, p63, p64, p66));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialRecommendSectionPreview(androidx.compose.runtime.Composer p21, int p22)
    {
        androidx.compose.runtime.Composer v11 = p21.startRestartGroup(1029459546);
        if ((p22 == 0) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1029459546, p22, -1, "com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionPreview (MaterialRecommendSection.kt:575)");
            }
            v11.startReplaceableGroup(-492369756);
            boolean v1_4 = v11.rememberedValue();
            if (v1_4 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                int v4_1 = new androidx.paging.PagingConfig;
                v4_1(8, 0, 0, 8, 0, 0, 50, 0);
                v1_4 = new androidx.paging.Pager(v4_1, 0, com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendSectionPreview$pagingItems$1$1.a, 2, 0).getFlow();
                v11.updateRememberedValue(v1_4);
            }
            v11.endReplaceableGroup();
            boolean v1_6 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(((kotlinx.coroutines.flow.Flow) v1_4), 0, v11, 8, 1);
            androidx.compose.ui.Modifier v2_9 = androidx.compose.ui.Modifier.Companion;
            int v6_3 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v2_9, 0, 1, 0);
            v11.startReplaceableGroup(733328855);
            int v7_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v11, 0);
            v11.startReplaceableGroup(-1323940314);
            int v9_4 = ((androidx.compose.ui.unit.Density) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendSectionPreview$1$1 v10_4 = ((androidx.compose.ui.unit.LayoutDirection) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_4 = ((androidx.compose.ui.platform.ViewConfiguration) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v14_1 = v13_2.getConstructor();
            int v6_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_3);
            if (v11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11.startReusableNode();
            if (!v11.getInserting()) {
                v11.useNode();
            } else {
                v11.createNode(v14_1);
            }
            v11.disableReusing();
            androidx.compose.runtime.Composer v14_2 = androidx.compose.runtime.Updater.constructor-impl(v11);
            androidx.compose.runtime.Updater.set-impl(v14_2, v7_10, v13_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_2, v9_4, v13_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_2, v10_4, v13_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_2, v12_4, v13_2.getSetViewConfiguration());
            v11.enableReusing();
            v6_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11)), v11, Integer.valueOf(0));
            v11.startReplaceableGroup(2058660585);
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v2_9, 0, 1, 0), 0, 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendSectionPreview$1$1(v1_6), v11, 6, 254);
            v11.endReplaceableGroup();
            v11.endNode();
            v11.endReplaceableGroup();
            v11.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_2 = v11.endRestartGroup();
        if (v1_2) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendSectionPreview$2(p22));
            return;
        } else {
            return;
        }
    }

    private static final void RecommendEmptyContent(androidx.compose.runtime.Composer p44, int p45)
    {
        androidx.compose.runtime.Composer v23_0;
        int v9_1 = p44.startRestartGroup(-1697739190);
        if ((p45 == 0) && (v9_1.getSkipping())) {
            v9_1.skipToGroupEnd();
            v23_0 = v9_1;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1697739190, p45, -1, "com.yunke.helper.ui.newMain.screen.RecommendEmptyContent (MaterialRecommendSection.kt:276)");
            }
            boolean v1_7 = androidx.compose.ui.Alignment.Companion.getCenterHorizontally();
            v9_1.startReplaceableGroup(-483455358);
            androidx.compose.ui.Modifier$Companion v12 = androidx.compose.ui.Modifier.Companion;
            boolean v1_8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v1_7, v9_1, 48);
            v9_1.startReplaceableGroup(-1323940314);
            String v2_14 = ((androidx.compose.ui.unit.Density) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v3_7 = ((androidx.compose.ui.unit.LayoutDirection) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v4_3 = ((androidx.compose.ui.platform.ViewConfiguration) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v5_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v6_2 = v5_1.getConstructor();
            int v7_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12);
            if (v9_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_1.startReusableNode();
            if (!v9_1.getInserting()) {
                v9_1.useNode();
            } else {
                v9_1.createNode(v6_2);
            }
            v9_1.disableReusing();
            long v6_3 = androidx.compose.runtime.Updater.constructor-impl(v9_1);
            androidx.compose.runtime.Updater.set-impl(v6_3, v1_8, v5_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_3, v2_14, v5_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_3, v3_7, v5_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_3, v4_3, v5_1.getSetViewConfiguration());
            v9_1.enableReusing();
            v7_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_1)), v9_1, Integer.valueOf(0));
            v9_1.startReplaceableGroup(2058660585);
            boolean v1_16 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231514, v9_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v12, v1_16.d8(), v1_16.b8()), 0, 0, 0, 0, v9_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12, v1_16.c8()), v9_1, 6);
            v23_0 = v9_1;
            androidx.compose.material.TextKt.Text--4IGK_g("当前暂无营销素材～", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.compose.theme.AppColors.a.S0(), v1_16.xg(), 0, 0, int v21, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932156, 0), v23_0, 6, 0, 65534);
            v23_0.endReplaceableGroup();
            v23_0.endNode();
            v23_0.endReplaceableGroup();
            v23_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_6 = v23_0.endRestartGroup();
        if (v1_6) {
            v1_6.updateScope(new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$RecommendEmptyContent$2(p45));
            return;
        } else {
            return;
        }
    }

    private static final void RecommendExpandedCard(com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel p25, boolean p26, kotlin.jvm.functions.Function0 p27, kotlin.jvm.functions.Function1 p28, kotlin.jvm.functions.Function1 p29, kotlin.jvm.functions.Function2 p30, kotlin.jvm.functions.Function1 p31, androidx.compose.runtime.Composer p32, int p33)
    {
        kotlin.jvm.functions.Function0 v3_0;
        int v4_0;
        boolean v1_7 = p32.startRestartGroup(-1118908164);
        if ((p33 & 14) != 0) {
            v3_0 = p25;
            v4_0 = p33;
        } else {
            int v4_4;
            v3_0 = p25;
            if (!v1_7.changed(p25)) {
                v4_4 = 2;
            } else {
                v4_4 = 4;
            }
            v4_0 = (v4_4 | p33);
        }
        if ((p33 & 112) == 0) {
            com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$RecommendExpandedCard$onRowMediaClick$1$1 v5_7;
            if (!v1_7.changed(p26)) {
                v5_7 = 16;
            } else {
                v5_7 = 32;
            }
            v4_0 |= v5_7;
        }
        if ((p33 & 896) == 0) {
            com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$RecommendExpandedCard$onRowMediaClick$1$1 v5_10;
            if (!v1_7.changedInstance(p27)) {
                v5_10 = 128;
            } else {
                v5_10 = 256;
            }
            v4_0 |= v5_10;
        }
        if ((p33 & 7168) == 0) {
            com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$RecommendExpandedCard$onRowMediaClick$1$1 v5_13;
            if (!v1_7.changedInstance(p28)) {
                v5_13 = 1024;
            } else {
                v5_13 = 2048;
            }
            v4_0 |= v5_13;
        }
        if ((p33 & 57344) == 0) {
            int v11_3;
            if (!v1_7.changedInstance(p29)) {
                v11_3 = 8192;
            } else {
                v11_3 = 16384;
            }
            v4_0 |= v11_3;
        }
        if ((458752 & p33) == 0) {
            int v11_7;
            if (!v1_7.changedInstance(p30)) {
                v11_7 = 65536;
            } else {
                v11_7 = 131072;
            }
            v4_0 |= v11_7;
        }
        if ((3670016 & p33) == 0) {
            int v11_11;
            if (!v1_7.changedInstance(p31)) {
                v11_11 = 524288;
            } else {
                v11_11 = 1048576;
            }
            v4_0 |= v11_11;
        }
        if (((2995931 & v4_0) == 599186) && (v1_7.getSkipping())) {
            v1_7.skipToGroupEnd();
            com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$RecommendExpandedCard$onRowMediaClick$1$1 v0_12 = v1_7;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1118908164, v4_0, -1, "com.yunke.helper.ui.newMain.screen.RecommendExpandedCard (MaterialRecommendSection.kt:309)");
            }
            String v9_3 = v3_0.m();
            if ((!p26) || (v9_3 == null)) {
                v0_12 = v1_7;
                v0_12.startReplaceableGroup(1833391016);
                boolean v1_0 = (v4_0 << 3);
                com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialCard(v3_0.n(), v3_0.i(), v3_0.l(), p27, p28, 0, 0, 0, 0, 0, p29, v3_0.k(), v0_12, (((v1_0 & 7168) | 512) | (v1_0 & 57344)), (((v4_0 >> 12) & 14) | 64), 992);
                v0_12.endReplaceableGroup();
            } else {
                v1_7.startReplaceableGroup(1833390238);
                v1_7.startReplaceableGroup(1618982084);
                com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$RecommendExpandedCard$onRowMediaClick$1$1 v0_4 = ((v1_7.changed(v9_3) | v1_7.changed(p30)) | v1_7.changed(p31));
                com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$RecommendExpandedCard$onRowMediaClick$1$1 v5_2 = v1_7.rememberedValue();
                if ((v0_4 != null) || (v5_2 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    if (v9_3.n() == null) {
                        v5_2 = new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$RecommendExpandedCard$onRowMediaClick$1$1(v9_3, p30);
                    } else {
                        v5_2 = p31;
                    }
                    v1_7.updateRememberedValue(v5_2);
                }
                v1_7.endReplaceableGroup();
                boolean v17_1 = v1_7;
                com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialMomentsCard(v9_3, p28, 0, 0, 0, 0, ((kotlin.jvm.functions.Function1) v5_2), p27, v17_1, (((v4_0 >> 6) & 112) | ((v4_0 << 15) & 29360128)), 60);
                v0_12 = v17_1;
                v0_12.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        String v9_0 = v0_12.endRestartGroup();
        if (v9_0 != null) {
            v9_0.updateScope(new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$RecommendExpandedCard$1(v3_0, p26, p27, p28, p29, p30, p31, p33));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$FilterChipsRow(com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.FilterChipsRow(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$MaterialRecommendEmptyPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.MaterialRecommendEmptyPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialRecommendRow(com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel p0, boolean p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.MaterialRecommendRow(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$MaterialRecommendSectionPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.MaterialRecommendSectionPreview(p0, p1);
        return;
    }

    public static final synthetic void access$RecommendEmptyContent(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.RecommendEmptyContent(p0, p1);
        return;
    }

    public static final synthetic void access$RecommendExpandedCard(com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel p0, boolean p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function2 p5, kotlin.jvm.functions.Function1 p6, androidx.compose.runtime.Composer p7, int p8)
    {
        com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.RecommendExpandedCard(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static final synthetic float access$getRecommendStickyPanelH$p()
    {
        return com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.RecommendStickyPanelH;
    }

    public static final synthetic java.util.List access$previewRows()
    {
        return com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.previewRows();
    }

    public static final void materialRecommendSection(androidx.compose.foundation.lazy.LazyListScope p16, androidx.paging.compose.LazyPagingItems p17, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p18, kotlin.jvm.functions.Function1 p19, String p20, kotlin.jvm.functions.Function1 p21, kotlin.jvm.functions.Function2 p22, kotlin.jvm.functions.Function1 p23, kotlin.jvm.functions.Function1 p24, kotlin.jvm.functions.Function1 p25, kotlin.jvm.functions.Function1 p26, kotlin.jvm.functions.Function2 p27, kotlin.jvm.functions.Function1 p28, boolean p29, boolean p30, int p31, int p32, boolean p33)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "pagingItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "filter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "onSelectFilter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "onToggleExpand");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "onCardAction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "onCardDownload");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "onCardShare");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onCardForward");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "onMessageMediaClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "onImagesClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "onVideoClick");
        p16.stickyHeader("recommend_pinned", "recommendPinned", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1467860733, 1, new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$8(p33, p18, p19)));
        if (p29) {
            p16.item("recommend_empty", "recommendEmpty", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1287943061, 1, new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$9(p30, p31)));
        }
        String v2_10 = kotlin.ranges.RangesKt.until(0, p17.getItemCount());
        String v3_20 = new java.util.ArrayList();
        String v2_11 = v2_10.iterator();
        while (v2_11.hasNext()) {
            String v9_4 = ((com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel) p17.peek(((kotlin.collections.IntIterator) v2_11).nextInt()));
            if (v9_4 != null) {
                v3_20.add(v9_4);
            }
        }
        int v14_1;
        String v2_12 = com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$10.a;
        int v15 = v3_20.size();
        if (v2_12 == null) {
            v14_1 = 0;
        } else {
            v14_1 = new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$$inlined$items$1(v2_12, v3_20);
        }
        p16.items(v15, v14_1, new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$$inlined$items$2(com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$11.a, v3_20), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-632812321, 1, new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$$inlined$items$3(v3_20, p21, p22, p23, p24, p25, p20, p18, p26, p27, p28)));
        com.yunke.helper.compose.components.PagingComponentsKt.pagingAppendFooter(p16, p17.getLoadState().getAppend(), v3_20.size(), new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$13(p17));
        p16.item("recommend_scroll_filler", "recommendFiller", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1334352486, 1, new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$14(p32)));
        return;
    }

    public static synthetic void materialRecommendSection$default(androidx.compose.foundation.lazy.LazyListScope p20, androidx.paging.compose.LazyPagingItems p21, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p22, kotlin.jvm.functions.Function1 p23, String p24, kotlin.jvm.functions.Function1 p25, kotlin.jvm.functions.Function2 p26, kotlin.jvm.functions.Function1 p27, kotlin.jvm.functions.Function1 p28, kotlin.jvm.functions.Function1 p29, kotlin.jvm.functions.Function1 p30, kotlin.jvm.functions.Function2 p31, kotlin.jvm.functions.Function1 p32, boolean p33, boolean p34, int p35, int p36, boolean p37, int p38, Object p39)
    {
        kotlin.jvm.functions.Function2 v8;
        if ((p38 & 32) == 0) {
            v8 = p26;
        } else {
            v8 = com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$1.a;
        }
        kotlin.jvm.functions.Function1 v9;
        if ((p38 & 64) == 0) {
            v9 = p27;
        } else {
            v9 = com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$2.a;
        }
        kotlin.jvm.functions.Function1 v10;
        if ((p38 & 128) == 0) {
            v10 = p28;
        } else {
            v10 = com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$3.a;
        }
        kotlin.jvm.functions.Function1 v11;
        if ((p38 & 256) == 0) {
            v11 = p29;
        } else {
            v11 = com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$4.a;
        }
        kotlin.jvm.functions.Function1 v12;
        if ((p38 & 512) == 0) {
            v12 = p30;
        } else {
            v12 = com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$5.a;
        }
        kotlin.jvm.functions.Function2 v13;
        if ((p38 & 1024) == 0) {
            v13 = p31;
        } else {
            v13 = com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$6.a;
        }
        kotlin.jvm.functions.Function1 v14;
        if ((p38 & 2048) == 0) {
            v14 = p32;
        } else {
            v14 = com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$materialRecommendSection$7.a;
        }
        boolean v15;
        if ((p38 & 4096) == 0) {
            v15 = p33;
        } else {
            v15 = 0;
        }
        boolean v16;
        if ((p38 & 8192) == 0) {
            v16 = p34;
        } else {
            v16 = 0;
        }
        int v17;
        if ((p38 & 16384) == 0) {
            v17 = p35;
        } else {
            v17 = 0;
        }
        int v18;
        if ((32768 & p38) == 0) {
            v18 = p36;
        } else {
            v18 = 0;
        }
        kotlin.jvm.functions.Function1 v5;
        androidx.paging.compose.LazyPagingItems v3;
        androidx.compose.foundation.lazy.LazyListScope v2_1;
        String v6;
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter v4;
        boolean v19;
        kotlin.jvm.functions.Function1 v7;
        if ((p38 & 65536) == 0) {
            v19 = p37;
            v2_1 = p20;
            v3 = p21;
            v4 = p22;
            v5 = p23;
            v6 = p24;
            v7 = p25;
        } else {
            v19 = 0;
            v3 = p21;
            v4 = p22;
            v5 = p23;
            v6 = p24;
            v7 = p25;
            v2_1 = p20;
        }
        com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.materialRecommendSection(v2_1, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19);
        return;
    }

    private static final java.util.List previewRows()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel v3_0 = com.yunke.helper.ui.newMain.material.model.MaterialChgTag.a;
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel v5_8 = com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c;
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel v6_2 = v5_8;
        int v9_1 = v6_2;
        java.util.List v0_3 = new com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel("rec_1", "产品报价标准话术", v3_0, 0, 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(v5_8, "您好，这款产品目前报价 1280 元，批发 10 台以上可以再谈～", 0, 0, 0, 0, 0, 124, 0), new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(v6_2, "价单稍后发您微信，您留意查收～", 0, 0, 0, 0, 0, 124, 0)})), 24, 0);
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel v10_3 = new com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel("rec_2", "产品功能演示话术", com.yunke.helper.ui.newMain.material.model.MaterialChgTag.b, 0, 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(v9_1, "给您发一份产品功能演示文档，看完基本就了解了～", 0, 0, 0, 0, 0, 124, 0), new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.f, 0, 0, "产品功能演示.ppt", "7.33MB", 0, 0, 102, 0)})), 24, 0);
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel v6_9 = new java.util.ArrayList(3);
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel v2_0 = 0;
        while (v2_0 < 3) {
            v6_9.add(new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(0, 1, 0));
            v2_0++;
        }
        new com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel("rec_3", "Q4 促销朋友圈图文", v3_0, 0, new com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel("Q4 促销朋友圈图文", v3_0, 0, "国庆活动开始啦：全场满 10,000 减 1,500，老客户额外 95 折，活动到 10 月 8 日截止～", v6_9, 0, 36, 0), 0, 40, 0);
        int v14_15 = com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c;
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel v2_6 = v14_15;
        new com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel("rec_4", "新加好友欢迎语", 0, 0, 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(v14_15, "你好呀，我是 XX，很高兴认识你～", 0, 0, 0, 0, 0, 124, 0), new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.g, 0, 0, 0, 0, 0, 0, 126, 0)})), 24, 0);
        int v16_1 = com.yunke.helper.ui.newMain.material.model.MaterialChgTag.b;
        new com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel("rec_5", "产品架构讲解话术", v16_1, 0, 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.d, 0, 0, 0, 0, 0, 0, 126, 0), new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(v2_6, "这是我们产品的整体架构图，左边是数据采集层，右边是分析层～", 0, 0, 0, 0, 0, 124, 0)})), 24, 0);
        int v21_6 = 0;
        new com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel("rec_6", "单图生活圈素材", 0, 0, new com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel("单图生活圈素材", 0, "09-30", 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(0, 1, 0)), 0, 42, 0), 0, 40, 0);
        int v15_5 = v16_1;
        new com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel("rec_7", "产品发布会·视频物料", v15_5, 0, new com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel("产品发布会·视频物料", v15_5, 0, "产品发布会高光片段，发圈直接带这条视频～", 0, new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(0, 1, 0), 20, v21_6), 0, 40, v21_6);
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel v7_3 = new com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel;
        v7_3("rec_8", "售后服务话术", 0, 0, 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(v2_6, "收到，您把订单号发我，这边帮您查一下售后进度～", 0, 0, 0, 0, 0, 124, 0)), 24, 0);
        com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel v1 = v10_3;
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialRecommendRowUiModel[] {v0_3, v7_3}));
    }
}
