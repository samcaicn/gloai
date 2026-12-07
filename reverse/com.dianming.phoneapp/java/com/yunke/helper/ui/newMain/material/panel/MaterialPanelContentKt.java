package com.yunke.helper.ui.newMain.material.panel;
public final class MaterialPanelContentKt {
    private static final kotlin.jvm.functions.Function1 DefaultCopy;
    private static final kotlin.jvm.functions.Function2 DefaultForward;
    private static final float PANEL_EXPANDED_BAND_HEIGHT_DP;
    private static final float PANEL_EXPANDED_BAND_RADIUS_DP;
    private static final float PANEL_EXPANDED_BAND_STROKE_DP;
    private static final float PANEL_EXPANDED_BAND_VISIBLE_DP;
    private static final androidx.compose.ui.graphics.Brush PanelChipSelectedBrush;
    private static final androidx.compose.ui.graphics.Brush PanelEmptyCardBrush;
    private static final androidx.compose.ui.graphics.Brush PanelExpandedBandBg;
    private static final androidx.compose.ui.graphics.Brush PanelExpandedBodyBg;
    private static final androidx.compose.foundation.shape.RoundedCornerShape PanelExpandedBodyShape;
    private static final androidx.compose.foundation.shape.RoundedCornerShape PanelExpandedCardShape;
    private static final androidx.compose.ui.graphics.Brush PanelIndicatorBrush;
    private static final androidx.compose.ui.graphics.Brush PanelTitleBrush;
    private static final kotlin.jvm.functions.Function0 noOp;

    static MaterialPanelContentKt()
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$noOp$1 v0_0 = androidx.compose.ui.graphics.Brush.Companion;
        int v7_0 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelTitleBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7_0.X3()), androidx.compose.ui.graphics.Color.box-impl(v7_0.A3())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelIndicatorBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7_0.Z1()), androidx.compose.ui.graphics.Color.box-impl(v7_0.Y1())})), 0, 0, 0, 14, 0);
        androidx.compose.ui.graphics.Color$Companion v8 = androidx.compose.ui.graphics.Color.Companion;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelEmptyCardBrush = androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(androidx.compose.ui.graphics.ColorKt.Color(3439329279)), androidx.compose.ui.graphics.Color.box-impl(v8.getWhite-0d7_KjU())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.DefaultForward = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$DefaultForward$1.a;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.DefaultCopy = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$DefaultCopy$1.a;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelChipSelectedBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7_0.S1()), androidx.compose.ui.graphics.Color.box-impl(v7_0.R1())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PANEL_EXPANDED_BAND_HEIGHT_DP = androidx.compose.ui.unit.Dp.constructor-impl(((float) 4631881848006377472));
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PANEL_EXPANDED_BAND_VISIBLE_DP = androidx.compose.ui.unit.Dp.constructor-impl(((float) 4630192998146113536));
        int v7_2 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 13));
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PANEL_EXPANDED_BAND_RADIUS_DP = v7_2;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PANEL_EXPANDED_BAND_STROKE_DP = androidx.compose.ui.unit.Dp.constructor-impl(((float) 4609434218613702656));
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelExpandedBandBg = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(androidx.compose.ui.graphics.ColorKt.Color(4293980671)), androidx.compose.ui.graphics.Color.box-impl(androidx.compose.ui.graphics.ColorKt.Color(4294178047))})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelExpandedBodyBg = androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(androidx.compose.ui.graphics.Color.copy-wmQWz5c$default(v8.getWhite-0d7_KjU(), 1061997773, 0, 0, 0, 14, 0)), androidx.compose.ui.graphics.Color.box-impl(v8.getWhite-0d7_KjU())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$noOp$1 v0_2 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelExpandedCardShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4(v7_2, v7_2, v0_2.fd(), v0_2.fd());
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelExpandedBodyShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(v0_2.fd(), v0_2.fd(), 0, 0, 12, 0);
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.noOp = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$noOp$1.a;
        return;
    }

    public static final void MaterialPanelContent(kotlin.jvm.functions.Function0 p25, androidx.compose.runtime.Composer p26, int p27)
    {
        int v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onClosePanel");
        androidx.compose.runtime.Composer v14 = p26.startRestartGroup(527251905);
        if ((p27 & 14) != 0) {
            v1_0 = p27;
        } else {
            int v1_2;
            if (!v14.changedInstance(p25)) {
                v1_2 = 2;
            } else {
                v1_2 = 4;
            }
            v1_0 = (v1_2 | p27);
        }
        if (((v1_0 & 11) == 2) && (v14.getSkipping())) {
            v14.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(527251905, v1_0, -1, "com.yunke.helper.ui.newMain.material.panel.MaterialPanelContent (MaterialPanelContent.kt:112)");
            }
            boolean v0_8 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a.k(), 0, 0, 0, v14, 8, 7);
            Integer v5_0 = 1;
            androidx.compose.runtime.Composer v7_0 = 0;
            int v8_3 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v2_25 = com.yunke.helper.compose.theme.AppColors.a;
            int v2_3 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v8_3.Tc()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 9)), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4620130267728707584)), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v8_3.Fc()), 0, v2_25.s2(), v2_25.s2(), 4, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v8_3.Fc())), androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v2_25.m2()), androidx.compose.ui.graphics.Color.box-impl(v2_25.l2())})), 0, 0, 0, 14, 0), 0, 0, 6, 0), v8_3.Ec(), v2_25.n2(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v8_3.Fc())), v8_3.od(), v8_3.nd());
            v14.startReplaceableGroup(-483455358);
            boolean v3_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v14, 0);
            v14.startReplaceableGroup(-1323940314);
            int v4_7 = ((androidx.compose.ui.unit.Density) v14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.newMain.material.model.MaterialViewType v10_3 = ((androidx.compose.ui.unit.LayoutDirection) v14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) v14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v12_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v13_0 = v12_0.getConstructor();
            int v2_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_3);
            if (v14.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v14.startReusableNode();
            if (!v14.getInserting()) {
                v14.useNode();
            } else {
                v14.createNode(v13_0);
            }
            v14.disableReusing();
            androidx.compose.runtime.Composer v13_1 = androidx.compose.runtime.Updater.constructor-impl(v14);
            androidx.compose.runtime.Updater.set-impl(v13_1, v3_5, v12_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v4_7, v12_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v10_3, v12_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v11_2, v12_0.getSetViewConfiguration());
            v14.enableReusing();
            v2_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v14)), v14, Integer.valueOf(0));
            v14.startReplaceableGroup(2058660585);
            if (!com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.MaterialPanelContent$lambda$0(v0_8).q()) {
                v14.startReplaceableGroup(1461521794);
                int v2_10 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.MaterialPanelContent$lambda$0(v0_8).x();
                if (v2_10 != 0) {
                    int v2_11 = v2_10.intValue();
                    int v4_11 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.MaterialPanelContent$lambda$0(v0_8).r().iterator();
                    while (v4_11.hasNext()) {
                        com.yunke.helper.ui.newMain.material.model.MaterialViewType v10_5 = v4_11.next();
                        if (((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v10_5).g() == v2_11) {
                            v7_0 = v10_5;
                            break;
                        }
                    }
                    v7_0 = ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v7_0);
                }
                int v4_12 = v7_0;
                if (!com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.MaterialPanelContent$lambda$0(v0_8).u()) {
                    boolean v3_16;
                    v14.startReplaceableGroup(1461522148);
                    int v2_16 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.MaterialPanelContent$lambda$0(v0_8).z();
                    if (com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.MaterialPanelContent$lambda$0(v0_8).x() == null) {
                        v3_16 = 0;
                    } else {
                        v3_16 = 1;
                    }
                    com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelTabHeader(v2_16, v3_16, p25, v14, ((v1_0 << 6) & 896));
                    v14.endReplaceableGroup();
                } else {
                    v14.startReplaceableGroup(1461522087);
                    com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSearchBar(com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.MaterialPanelContent$lambda$0(v0_8), v14, 8);
                    v14.endReplaceableGroup();
                }
                int v2_20 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.MaterialPanelContent$lambda$0(v0_8).u();
                boolean v3_19 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.MaterialPanelContent$lambda$0(v0_8).y();
                if (com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.MaterialPanelContent$lambda$0(v0_8).z() != com.yunke.helper.ui.newMain.material.model.MaterialViewType.i) {
                    v5_0 = 0;
                }
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelBody(v2_20, v3_19, v5_0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.MaterialPanelContent$lambda$0(v0_8).o(), v4_12, com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.MaterialPanelContent$lambda$0(v0_8).w(), p25, v14, (3670016 & (v1_0 << 18)));
                v14.endReplaceableGroup();
            } else {
                v14.startReplaceableGroup(1461521678);
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelFilterCard(com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.MaterialPanelContent$lambda$0(v0_8), v14, 8);
                v14.endReplaceableGroup();
            }
            v14.endReplaceableGroup();
            v14.endNode();
            v14.endReplaceableGroup();
            v14.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_7 = v14.endRestartGroup();
        if (v0_7) {
            v0_7.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$MaterialPanelContent$2(p25, p27));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState MaterialPanelContent$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) p0.getValue());
    }

    public static final void PanelActionItem(int p48, String p49, kotlin.jvm.functions.Function0 p50, androidx.compose.runtime.Composer p51, int p52)
    {
        long v5_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p49, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p50, "onClick");
        androidx.compose.runtime.Composer v12_0 = p51.startRestartGroup(1294530200);
        if ((p52 & 14) != 0) {
            v5_1 = p52;
        } else {
            long v5_5;
            if (!v12_0.changed(p48)) {
                v5_5 = 2;
            } else {
                v5_5 = 4;
            }
            v5_1 = (v5_5 | p52);
        }
        if ((p52 & 112) == 0) {
            int v6_9;
            if (!v12_0.changed(p49)) {
                v6_9 = 16;
            } else {
                v6_9 = 32;
            }
            v5_1 |= v6_9;
        }
        if ((p52 & 896) == 0) {
            int v6_12;
            if (!v12_0.changedInstance(p50)) {
                v6_12 = 128;
            } else {
                v6_12 = 256;
            }
            v5_1 |= v6_12;
        }
        int v15 = v5_1;
        if (((v15 & 731) == 146) && (v12_0.getSkipping())) {
            v12_0.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1294530200, v15, -1, "com.yunke.helper.ui.newMain.material.panel.PanelActionItem (MaterialPanelContent.kt:1017)");
            }
            long v5_11 = androidx.compose.ui.Modifier.Companion;
            v12_0.startReplaceableGroup(1157296644);
            int v4_14 = v12_0.changed(p50);
            int v6_15 = v12_0.rememberedValue();
            if ((v4_14 != 0) || (v6_15 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v6_15 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelActionItem$1$1(p50);
                v12_0.updateRememberedValue(v6_15);
            }
            v12_0.endReplaceableGroup();
            long v10_5 = v12_0;
            int v4_18 = com.yunke.helper.compose.components.ThrottleClickableKt.throttleClickable(v5_11, 500, 0, ((kotlin.jvm.functions.Function0) v6_15), v10_5, 54, 2);
            androidx.compose.runtime.Composer v12_3 = v10_5;
            int v6_19 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            int v8_4 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v7_7 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v8_4.i9());
            v12_3.startReplaceableGroup(693286680);
            int v6_20 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v7_7, v6_19, v12_3, 54);
            v12_3.startReplaceableGroup(-1323940314);
            int v7_11 = ((androidx.compose.ui.unit.Density) v12_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_2 = ((androidx.compose.ui.unit.LayoutDirection) v12_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v10_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_0 = v11_0.getConstructor();
            int v4_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_18);
            if (v12_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_3.startReusableNode();
            if (!v12_3.getInserting()) {
                v12_3.useNode();
            } else {
                v12_3.createNode(v13_0);
            }
            v12_3.disableReusing();
            int v13_1 = androidx.compose.runtime.Updater.constructor-impl(v12_3);
            androidx.compose.runtime.Updater.set-impl(v13_1, v6_20, v11_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v7_11, v11_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v9_2, v11_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v10_2, v11_0.getSetViewConfiguration());
            v12_3.enableReusing();
            v4_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_3)), v12_3, Integer.valueOf(0));
            v12_3.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p48, v12_3, (v15 & 14)), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v5_11, v8_4.h9()), 0, 0, 0, 0, v12_3, 440, 120);
            int v4_5 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.runtime.Composer v22_2 = v12_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(p49, 0, 0, androidx.compose.ui.unit.TextUnitKt.getSp(12), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v4_5.K1()), androidx.compose.ui.graphics.Color.box-impl(v4_5.J1())})), 0, 0, 0, 14, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0), v22_2, (((v15 >> 3) & 14) | 3072), 1572864, 65526);
            v12_0 = v22_2;
            v12_0.endReplaceableGroup();
            v12_0.endNode();
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_3 = v12_0.endRestartGroup();
        if (v2_3) {
            v2_3.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelActionItem$3(p48, p49, p50, p52));
            return;
        } else {
            return;
        }
    }

    private static final void PanelBody(boolean p16, String p17, boolean p18, boolean p19, com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p20, Integer p21, kotlin.jvm.functions.Function0 p22, androidx.compose.runtime.Composer p23, int p24)
    {
        boolean v4_9;
        androidx.compose.runtime.ScopeUpdateScope v9_1 = p23.startRestartGroup(1719611008);
        if ((p24 & 14) != 0) {
            v4_9 = p24;
        } else {
            boolean v4_5;
            if (!v9_1.changed(p16)) {
                v4_5 = 2;
            } else {
                v4_5 = 4;
            }
            v4_9 = (v4_5 | p24);
        }
        if ((p24 & 112) == 0) {
            boolean v5_10;
            if (!v9_1.changed(p17)) {
                v5_10 = 16;
            } else {
                v5_10 = 32;
            }
            v4_9 |= v5_10;
        }
        if ((p24 & 896) == 0) {
            boolean v5_13;
            if (!v9_1.changed(p18)) {
                v5_13 = 128;
            } else {
                v5_13 = 256;
            }
            v4_9 |= v5_13;
        }
        if ((p24 & 7168) == 0) {
            boolean v5_16;
            if (!v9_1.changed(p19)) {
                v5_16 = 1024;
            } else {
                v5_16 = 2048;
            }
            v4_9 |= v5_16;
        }
        kotlin.jvm.functions.Function0 v8_3;
        if ((p24 & 57344) != 0) {
            v8_3 = p20;
        } else {
            int v10_4;
            v8_3 = p20;
            if (!v9_1.changed(p20)) {
                v10_4 = 8192;
            } else {
                v10_4 = 16384;
            }
            v4_9 |= v10_4;
        }
        androidx.compose.runtime.ScopeUpdateScope v11_2;
        if ((p24 & 458752) != 0) {
            v11_2 = p21;
        } else {
            int v12_2;
            v11_2 = p21;
            if (!v9_1.changed(p21)) {
                v12_2 = 65536;
            } else {
                v12_2 = 131072;
            }
            v4_9 |= v12_2;
        }
        kotlin.jvm.functions.Function0 v13_1;
        if ((p24 & 3670016) != 0) {
            v13_1 = p22;
        } else {
            int v14_4;
            v13_1 = p22;
            if (!v9_1.changedInstance(p22)) {
                v14_4 = 524288;
            } else {
                v14_4 = 1048576;
            }
            v4_9 |= v14_4;
        }
        if (((2995931 & v4_9) == 599186) && (v9_1.getSkipping())) {
            v9_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1719611008, v4_9, -1, "com.yunke.helper.ui.newMain.material.panel.PanelBody (MaterialPanelContent.kt:513)");
            }
            if (p16) {
                if (p17 != null) {
                    v9_1.startReplaceableGroup(204921997);
                    com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelListFlow(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a.j(), p17, p18, p19, 0, 0, p22, v9_1, ((((221192 | (v4_9 & 112)) | (v4_9 & 896)) | (v4_9 & 7168)) | (v4_9 & 3670016)));
                    v9_1.endReplaceableGroup();
                } else {
                    v9_1.startReplaceableGroup(204921945);
                    com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSearchHint("可用关键词搜索您想要的营销素材～", v9_1, 6);
                    v9_1.endReplaceableGroup();
                }
            } else {
                v9_1.startReplaceableGroup(204921572);
                androidx.compose.runtime.ScopeUpdateScope v11_0 = v9_1;
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelListFlow(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a.i(), 0, p18, p19, v8_3, v11_2, v13_1, v11_0, ((((57344 & v4_9) | (((v4_9 & 896) | 56) | (v4_9 & 7168))) | (458752 & v4_9)) | (v4_9 & 3670016)));
                v9_1 = v11_0;
                v9_1.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_2 = v9_1.endRestartGroup();
        if (v9_2 != null) {
            v9_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelBody$1(p16, p17, p18, p19, p20, p21, p22, p24));
            return;
        } else {
            return;
        }
    }

    private static final void PanelBodyCard-if577FI(float p24, float p25, androidx.compose.ui.graphics.Brush p26, kotlin.jvm.functions.Function3 p27, androidx.compose.runtime.Composer p28, int p29)
    {
        Integer v2_4;
        float v1_2 = p28.startRestartGroup(-1859829452);
        if ((p29 & 14) != 0) {
            v2_4 = p29;
        } else {
            Integer v2_3;
            if (!v1_2.changed(p24)) {
                v2_3 = 2;
            } else {
                v2_3 = 4;
            }
            v2_4 = (v2_3 | p29);
        }
        androidx.compose.runtime.SkippableUpdater v3_9;
        if ((p29 & 112) != 0) {
            v3_9 = p25;
        } else {
            Integer v6_10;
            v3_9 = p25;
            if (!v1_2.changed(p25)) {
                v6_10 = 16;
            } else {
                v6_10 = 32;
            }
            v2_4 |= v6_10;
        }
        if ((p29 & 896) == 0) {
            Integer v6_13;
            if (!v1_2.changed(p26)) {
                v6_13 = 128;
            } else {
                v6_13 = 256;
            }
            v2_4 |= v6_13;
        }
        if ((p29 & 7168) == 0) {
            Integer v6_16;
            if (!v1_2.changedInstance(p27)) {
                v6_16 = 1024;
            } else {
                v6_16 = 2048;
            }
            v2_4 |= v6_16;
        }
        if (((v2_4 & 5851) == 1170) && (v1_2.getSkipping())) {
            v1_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1859829452, v2_4, -1, "com.yunke.helper.ui.newMain.material.panel.PanelBodyCard (MaterialPanelContent.kt:1046)");
            }
            boolean v0_10 = com.yunke.helper.compose.theme.AppDimensions.a;
            Integer v6_25 = com.yunke.helper.compose.theme.AppColors.a;
            boolean v0_0 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), 0, p24, 0, 0, 13, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4620130267728707584)), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_10.Dc()), 0, v6_25.r2(), v6_25.r2(), 4, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_10.Dc())), p26, 0, 0, 6, 0), 0, 0, 0, v3_9, 7, 0);
            androidx.compose.runtime.SkippableUpdater v3_1 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getCenter();
            Integer v6_1 = androidx.compose.ui.Alignment.Companion.getCenterHorizontally();
            Integer v2_2 = ((v2_4 & 7168) | 432);
            v1_2.startReplaceableGroup(-483455358);
            androidx.compose.runtime.SkippableUpdater v3_2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v3_1, v6_1, v1_2, 54);
            v1_2.startReplaceableGroup(-1323940314);
            Integer v6_5 = ((androidx.compose.ui.unit.Density) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v7_4 = ((androidx.compose.ui.unit.LayoutDirection) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v8_3 = ((androidx.compose.ui.platform.ViewConfiguration) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v9_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v10_1 = v9_1.getConstructor();
            boolean v0_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_0);
            if (v1_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_2.startReusableNode();
            if (!v1_2.getInserting()) {
                v1_2.useNode();
            } else {
                v1_2.createNode(v10_1);
            }
            v1_2.disableReusing();
            androidx.compose.runtime.Composer v10_2 = androidx.compose.runtime.Updater.constructor-impl(v1_2);
            androidx.compose.runtime.Updater.set-impl(v10_2, v3_2, v9_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_2, v6_5, v9_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_2, v7_4, v9_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_2, v8_3, v9_1.getSetViewConfiguration());
            v1_2.enableReusing();
            v0_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_2)), v1_2, Integer.valueOf(0));
            v1_2.startReplaceableGroup(2058660585);
            p27.invoke(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, v1_2, Integer.valueOf((((v2_2 >> 6) & 112) | 6)));
            v1_2.endReplaceableGroup();
            v1_2.endNode();
            v1_2.endReplaceableGroup();
            v1_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        Integer v6_8 = v1_2.endRestartGroup();
        if (v6_8 != null) {
            v6_8.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelBodyCard$1(p24, p25, p26, p27, p29));
            return;
        } else {
            return;
        }
    }

    private static final void PanelBrowseEmpty(androidx.compose.runtime.Composer p7, int p8)
    {
        androidx.compose.runtime.Composer v5 = p7.startRestartGroup(1890126048);
        if ((p8 == 0) && (v5.getSkipping())) {
            v5.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1890126048, p8, -1, "com.yunke.helper.ui.newMain.material.panel.PanelBrowseEmpty (MaterialPanelContent.kt:1098)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelBodyCard-if577FI(com.yunke.helper.compose.theme.AppDimensions.a.Gc(), androidx.compose.ui.unit.Dp.constructor-impl(((float) 18)), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelEmptyCardBrush, com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), v5, 3510);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v7_7 = v5.endRestartGroup();
        if (v7_7 != null) {
            v7_7.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelBrowseEmpty$1(p8));
            return;
        } else {
            return;
        }
    }

    public static final void PanelExpandedCard(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p76, boolean p77, boolean p78, kotlin.jvm.functions.Function0 p79, kotlin.jvm.functions.Function0 p80, kotlin.jvm.functions.Function2 p81, kotlin.jvm.functions.Function1 p82, androidx.compose.runtime.Composer p83, int p84, int p85)
    {
        String v6_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p76, "row");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p79, "onClosePanel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p80, "onToggle");
        androidx.compose.runtime.Composer v12_0 = p83.startRestartGroup(-890105590);
        if ((p85 & 1) == 0) {
            if ((p84 & 14) != 0) {
                v6_0 = p84;
            } else {
                String v6_12;
                if (!v12_0.changed(p76)) {
                    v6_12 = 2;
                } else {
                    v6_12 = 4;
                }
                v6_0 = (v6_12 | p84);
            }
        } else {
            v6_0 = (p84 | 6);
        }
        if ((p85 & 2) == 0) {
            if ((p84 & 112) == 0) {
                kotlin.jvm.functions.Function1 v10_25;
                if (!v12_0.changed(p77)) {
                    v10_25 = 16;
                } else {
                    v10_25 = 32;
                }
                v6_0 |= v10_25;
            }
        } else {
            v6_0 |= 48;
        }
        if ((p85 & 4) == 0) {
            if ((p84 & 896) == 0) {
                kotlin.jvm.functions.Function1 v10_38;
                if (!v12_0.changed(p78)) {
                    v10_38 = 128;
                } else {
                    v10_38 = 256;
                }
                v6_0 |= v10_38;
            }
        } else {
            v6_0 |= 384;
        }
        if ((p85 & 8) == 0) {
            if ((p84 & 7168) == 0) {
                kotlin.jvm.functions.Function1 v10_46;
                if (!v12_0.changedInstance(p79)) {
                    v10_46 = 1024;
                } else {
                    v10_46 = 2048;
                }
                v6_0 |= v10_46;
            }
        } else {
            v6_0 |= 3072;
        }
        if ((p85 & 16) == 0) {
            if ((57344 & p84) == 0) {
                kotlin.jvm.functions.Function1 v10_60;
                if (!v12_0.changedInstance(p80)) {
                    v10_60 = 8192;
                } else {
                    v10_60 = 16384;
                }
                v6_0 |= v10_60;
            }
        } else {
            v6_0 |= 24576;
        }
        int v11_5;
        kotlin.jvm.functions.Function1 v10_64 = (p85 & 32);
        if (v10_64 == null) {
            if ((458752 & p84) != 0) {
                v11_5 = p81;
            } else {
                int v13_42;
                v11_5 = p81;
                if (!v12_0.changedInstance(p81)) {
                    v13_42 = 65536;
                } else {
                    v13_42 = 131072;
                }
                v6_0 |= v13_42;
            }
        } else {
            v6_0 |= 196608;
        }
        androidx.compose.runtime.Composer v14_1;
        int v13_47 = (p85 & 64);
        if (v13_47 == 0) {
            if ((3670016 & p84) != 0) {
                v14_1 = p82;
            } else {
                int v15_35;
                v14_1 = p82;
                if (!v12_0.changedInstance(p82)) {
                    v15_35 = 524288;
                } else {
                    v15_35 = 1048576;
                }
                v6_0 |= v15_35;
            }
        } else {
            v6_0 |= 1572864;
        }
        if (((2995931 & v6_0) == 599186) && (v12_0.getSkipping())) {
            v12_0.skipToGroupEnd();
            kotlin.jvm.functions.Function1 v7_0 = v14_1;
        } else {
            int v9_7;
            if (v10_64 == null) {
                v9_7 = v11_5;
            } else {
                v9_7 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.DefaultForward;
            }
            kotlin.jvm.functions.Function1 v10_5;
            if (v13_47 == 0) {
                v10_5 = v14_1;
            } else {
                v10_5 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.DefaultCopy;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-890105590, v6_0, -1, "com.yunke.helper.ui.newMain.material.panel.PanelExpandedCard (MaterialPanelContent.kt:848)");
            }
            int v0_20 = androidx.compose.ui.Modifier.Companion;
            int v15_2 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_20, 0, 1, 0);
            v12_0.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v34 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v82_1 = v10_5;
            kotlin.jvm.functions.Function1 v7_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v34.getTopStart(), 0, v12_0, 0);
            int v16_1 = v15_2;
            v12_0.startReplaceableGroup(-1323940314);
            int v15_6 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function1 v10_10 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_11 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v35 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_10 = v35.getConstructor();
            androidx.compose.runtime.Composer v14_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v16_1);
            if (v12_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_0.startReusableNode();
            if (!v12_0.getInserting()) {
                v12_0.useNode();
            } else {
                v12_0.createNode(v13_10);
            }
            v12_0.disableReusing();
            int v13_11 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
            androidx.compose.runtime.Updater.set-impl(v13_11, v7_3, v35.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_11, v15_6, v35.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_11, v10_10, v35.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_11, v11_11, v35.getSetViewConfiguration());
            v12_0.enableReusing();
            v14_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
            v12_0.startReplaceableGroup(2058660585);
            int v25_0 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelExpandedCardShape;
            com.yunke.helper.compose.theme.AppColors v36 = com.yunke.helper.compose.theme.AppColors.a;
            kotlin.jvm.functions.Function1 v10_15 = androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_20, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4620130267728707584)), v25_0, 0, v36.r2(), v36.r2(), 4, 0), v25_0);
            v12_0.startReplaceableGroup(733328855);
            int v11_16 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v34.getTopStart(), 0, v12_0, 0);
            v12_0.startReplaceableGroup(-1323940314);
            int v13_17 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v14_7 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_9 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier v2_10 = v35.getConstructor();
            kotlin.jvm.functions.Function1 v10_16 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_15);
            if (v12_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_0.startReusableNode();
            if (!v12_0.getInserting()) {
                v12_0.useNode();
            } else {
                v12_0.createNode(v2_10);
            }
            v12_0.disableReusing();
            androidx.compose.ui.Modifier v2_11 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
            androidx.compose.runtime.Updater.set-impl(v2_11, v11_16, v35.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v2_11, v13_17, v35.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v2_11, v14_7, v35.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v2_11, v15_9, v35.getSetViewConfiguration());
            v12_0.enableReusing();
            v10_16.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
            v12_0.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function0 v3_39 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PANEL_EXPANDED_BAND_HEIGHT_DP;
            long v22_1 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PANEL_EXPANDED_BAND_RADIUS_DP;
            float v37 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PANEL_EXPANDED_BAND_VISIBLE_DP;
            androidx.compose.ui.Modifier v2_19 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BorderKt.border(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_20, 0, 1, 0), v3_39), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelExpandedBandBg, 0, 0, 6, 0), androidx.compose.foundation.BorderStrokeKt.BorderStroke-cXLIe8U(com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PANEL_EXPANDED_BAND_STROKE_DP, androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU()), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(v22_1, v22_1, 0, 0, 12, 0)), p80, v12_0, ((v6_0 >> 9) & 112)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4622663542519103488)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 24)), androidx.compose.ui.unit.Dp.constructor-impl((v3_39 - v37)));
            kotlin.jvm.functions.Function0 v3_42 = v34.getCenterVertically();
            v12_0.startReplaceableGroup(693286680);
            int v11_21 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            kotlin.jvm.functions.Function0 v3_43 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v11_21.getStart(), v3_42, v12_0, 48);
            v12_0.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function1 v10_28 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_21 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.Composer v14_17 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_12 = v35.getConstructor();
            androidx.compose.ui.Modifier v2_20 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_19);
            if (v12_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_0.startReusableNode();
            if (!v12_0.getInserting()) {
                v12_0.useNode();
            } else {
                v12_0.createNode(v15_12);
            }
            v12_0.disableReusing();
            int v15_13 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
            androidx.compose.runtime.Updater.set-impl(v15_13, v3_43, v35.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_13, v10_28, v35.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_13, v13_21, v35.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_13, v14_17, v35.getSetViewConfiguration());
            v12_0.enableReusing();
            v2_20.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
            v12_0.startReplaceableGroup(2058660585);
            String v5_18 = com.yunke.helper.compose.theme.AppDimensions.a;
            kotlin.jvm.functions.Function1 v39 = v82_1;
            com.yunke.helper.compose.theme.AppDimensions v83_1 = v5_18;
            int v38 = v9_7;
            int v41 = v11_21;
            int v16_6 = v12_0;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231623, v12_0, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v0_20, v5_18.u9(), v5_18.t9()), 0, 0, 0, 0, v16_6, 440, 120);
            androidx.compose.runtime.Composer v12_2 = v16_6;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_20, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), v12_2, 6);
            int v9_13 = p76.t();
            int v20_1 = androidx.compose.ui.unit.TextUnitKt.getSp(15);
            int v11_26 = androidx.compose.ui.text.font.FontWeight.Companion.getMedium();
            int v29_1 = new androidx.compose.ui.text.TextStyle;
            v29_1(com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelTitleBrush, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0);
            int v15_16 = v0_20;
            androidx.compose.runtime.Composer v30_1 = v12_2;
            int v0_22 = v15_16;
            androidx.compose.material3.TextKt.Text--4IGK_g(v9_13, androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v15_16, 1065353216, 0, 2, 0), 0, v20_1, 0, v11_26, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, v29_1, v30_1, 199680, 1575984, 55252);
            int v16_10 = v30_1;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231622, v30_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_22, androidx.compose.ui.unit.Dp.constructor-impl(((float) 15))), 0, 0, 0, 0, v16_10, 440, 120);
            androidx.compose.runtime.Composer v12_5 = v16_10;
            v12_5.endReplaceableGroup();
            v12_5.endNode();
            v12_5.endReplaceableGroup();
            v12_5.endReplaceableGroup();
            androidx.compose.runtime.Composer v14_25 = v0_22;
            int v9_16 = v14_25;
            int v0_27 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v14_25, 0, v37, 0, 0, 13, 0), 0, 1, 0), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelExpandedBodyShape), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelExpandedBodyBg, 0, 0, 6, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 14)), 0, 0, 13, 0);
            v12_5.startReplaceableGroup(-483455358);
            kotlin.jvm.functions.Function1 v10_50 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v41.getTop(), v34.getStart(), v12_5, 0);
            v12_5.startReplaceableGroup(-1323940314);
            int v13_32 = ((androidx.compose.ui.unit.Density) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v14_29 = ((androidx.compose.ui.unit.LayoutDirection) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_24 = ((androidx.compose.ui.platform.ViewConfiguration) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function0 v3_52 = v35.getConstructor();
            int v0_29 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_27);
            if (v12_5.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_5.startReusableNode();
            if (!v12_5.getInserting()) {
                v12_5.useNode();
            } else {
                v12_5.createNode(v3_52);
            }
            int v0_31;
            v12_5.disableReusing();
            kotlin.jvm.functions.Function0 v3_53 = androidx.compose.runtime.Updater.constructor-impl(v12_5);
            androidx.compose.runtime.Updater.set-impl(v3_53, v10_50, v35.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_53, v13_32, v35.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_53, v14_29, v35.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_53, v15_24, v35.getSetViewConfiguration());
            v12_5.enableReusing();
            v0_29.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_5)), v12_5, Integer.valueOf(0));
            v12_5.startReplaceableGroup(2058660585);
            if (!p77) {
                v0_31 = 0;
            } else {
                v0_31 = p76.q();
            }
            if ((v0_31 != 0) || (p76.n().isEmpty())) {
                kotlin.jvm.functions.Function0 v3_58 = 0;
            } else {
                v3_58 = 1;
            }
            String v5_20;
            String v6_17;
            int v0_32;
            androidx.compose.ui.Modifier v2_24;
            if (v0_31 == 0) {
                v2_24 = v9_16;
                v0_32 = 2;
                v5_20 = -1323940314;
                v6_17 = 693286680;
                v12_5.startReplaceableGroup(-1892319796);
                int v9_18 = p76.p();
                if (v9_18.isEmpty()) {
                    int v9_19 = p76.q();
                    if (v9_19 != 0) {
                        androidx.compose.runtime.Composer v14_31 = v9_19.l();
                        if (v14_31 != null) {
                            if (kotlin.text.StringsKt.isBlank(v14_31)) {
                                v14_31 = 0;
                            }
                            if (v14_31 != null) {
                                v9_18 = kotlin.collections.CollectionsKt.listOf(com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.textMsg(v14_31));
                                if (v9_18 != 0) {
                                    androidx.compose.runtime.Composer v30_2 = v12_5;
                                    com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialBubbleList(v9_18, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v2_24, v83_1.dd(), 0, 2, 0), 0, 0, 0, 0, 0, v30_2, 56, 124);
                                    if (v3_58 == null) {
                                        v12_0 = v30_2;
                                    } else {
                                        v12_0 = v30_2;
                                        com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialCardTagRow(p76.n(), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v2_24, v83_1.dd(), 0, 2, 0), 0, v83_1.y9(), 0, 0, 13, 0), 0, v12_0, 56, 4);
                                    }
                                    v12_0.endReplaceableGroup();
                                    kotlin.jvm.functions.Function0 v3_0;
                                    if (v3_58 == null) {
                                        v3_0 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 15));
                                    } else {
                                        v3_0 = v83_1.l9();
                                    }
                                    int v13_4;
                                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_24, v3_0), v12_0, 0);
                                    androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v2_24, v83_1.p9(), 0, v0_32, 0), 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4602678819172646912))), v36.c2(), 0, 2, 0), v12_0, 0);
                                    if ((!p77) || (!p78)) {
                                        v13_4 = 0;
                                    } else {
                                        v13_4 = 1;
                                    }
                                    kotlin.jvm.functions.Function0 v3_6;
                                    int v0_6 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_24, 0, 1, 0), v83_1.j9(), v83_1.k9());
                                    if (v13_4 == 0) {
                                        v3_6 = v41.getSpaceBetween();
                                    } else {
                                        v3_6 = v41.getEnd();
                                    }
                                    v12_0.startReplaceableGroup(v6_17);
                                    kotlin.jvm.functions.Function0 v3_7 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v3_6, v34.getTop(), v12_0, 0);
                                    v12_0.startReplaceableGroup(v5_20);
                                    String v5_2 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                                    String v6_4 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                                    int v9_5 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                                    kotlin.jvm.functions.Function1 v10_2 = v35.getConstructor();
                                    int v0_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_6);
                                    if (v12_0.getApplier() == null) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    v12_0.startReusableNode();
                                    if (!v12_0.getInserting()) {
                                        v12_0.useNode();
                                    } else {
                                        v12_0.createNode(v10_2);
                                    }
                                    v12_0.disableReusing();
                                    kotlin.jvm.functions.Function1 v10_3 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
                                    androidx.compose.runtime.Updater.set-impl(v10_3, v3_7, v35.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.set-impl(v10_3, v5_2, v35.getSetDensity());
                                    androidx.compose.runtime.Updater.set-impl(v10_3, v6_4, v35.getSetLayoutDirection());
                                    androidx.compose.runtime.Updater.set-impl(v10_3, v9_5, v35.getSetViewConfiguration());
                                    v12_0.enableReusing();
                                    v0_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
                                    v12_0.startReplaceableGroup(2058660585);
                                    v12_0.startReplaceableGroup(511388516);
                                    kotlin.jvm.functions.Function1 v10_4 = v39;
                                    kotlin.jvm.functions.Function0 v3_14 = (v12_0.changed(v10_4) | v12_0.changed(p76));
                                    String v5_5 = v12_0.rememberedValue();
                                    if ((v3_14 != null) || (v5_5 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                                        v5_5 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelExpandedCard$1$1$2$3$1$1(v10_4, p76);
                                        v12_0.updateRememberedValue(v5_5);
                                    }
                                    v12_0.endReplaceableGroup();
                                    com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelActionItem(2131231633, "复制", ((kotlin.jvm.functions.Function0) v5_5), v12_0, 48);
                                    v12_0.startReplaceableGroup(-922520674);
                                    if (p77) {
                                        v11_5 = v38;
                                    } else {
                                        v12_0.startReplaceableGroup(1618982084);
                                        v11_5 = v38;
                                        kotlin.jvm.functions.Function0 v3_22 = ((v12_0.changed(v11_5) | v12_0.changed(p76)) | v12_0.changed(p79));
                                        String v5_10 = v12_0.rememberedValue();
                                        if ((v3_22 != null) || (v5_10 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                                            v5_10 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelExpandedCard$1$1$2$3$2$1(v11_5, p76, p79);
                                            v12_0.updateRememberedValue(v5_10);
                                        }
                                        v12_0.endReplaceableGroup();
                                        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelActionItem(2131231637, "转发", ((kotlin.jvm.functions.Function0) v5_10), v12_0, 48);
                                    }
                                    v12_0.endReplaceableGroup();
                                    v12_0.startReplaceableGroup(-1892317210);
                                    if (!p78) {
                                        v12_0.startReplaceableGroup(511388516);
                                        int v0_11 = (v12_0.changed(p76) | v12_0.changed(p79));
                                        kotlin.jvm.functions.Function0 v3_28 = v12_0.rememberedValue();
                                        if ((v0_11 != 0) || (v3_28 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                                            v3_28 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelExpandedCard$1$1$2$3$3$1(p76, p79);
                                            v12_0.updateRememberedValue(v3_28);
                                        }
                                        v12_0.endReplaceableGroup();
                                        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelActionItem(2131231639, "朋友圈", ((kotlin.jvm.functions.Function0) v3_28), v12_0, 48);
                                    }
                                    v12_0.endReplaceableGroup();
                                    v12_0.endReplaceableGroup();
                                    v12_0.endNode();
                                    v12_0.endReplaceableGroup();
                                    v12_0.endReplaceableGroup();
                                    v12_0.endReplaceableGroup();
                                    v12_0.endNode();
                                    v12_0.endReplaceableGroup();
                                    v12_0.endReplaceableGroup();
                                    v12_0.endReplaceableGroup();
                                    v12_0.endNode();
                                    v12_0.endReplaceableGroup();
                                    v12_0.endReplaceableGroup();
                                    com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSourceBadge(p76.r(), androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v2_24, v34.getTopEnd()), v12_0, 0, 0);
                                    v12_0.endReplaceableGroup();
                                    v12_0.endNode();
                                    v12_0.endReplaceableGroup();
                                    v12_0.endReplaceableGroup();
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    }
                                    v7_0 = v10_4;
                                    String v6_7 = v11_5;
                                    kotlin.jvm.functions.Function1 v10_6 = v12_0.endRestartGroup();
                                    if (v10_6 != null) {
                                        v10_6.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelExpandedCard$2(p76, p77, p78, p79, p80, v6_7, v7_0, p84, p85));
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    v9_18 = kotlin.collections.CollectionsKt.emptyList();
                }
            } else {
                v12_5.startReplaceableGroup(-1892321323);
                kotlin.jvm.functions.Function1 v10_68 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v9_16, v83_1.dd(), 0, 2, 0);
                v12_5.startReplaceableGroup(-483455358);
                int v13_40 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v41.getTop(), v34.getStart(), v12_5, 0);
                v12_5.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.Composer v14_39 = ((androidx.compose.ui.unit.Density) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v15_29 = ((androidx.compose.ui.unit.LayoutDirection) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v11_42 = ((androidx.compose.ui.platform.ViewConfiguration) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                String v5_21 = v35.getConstructor();
                kotlin.jvm.functions.Function1 v10_69 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_68);
                if (v12_5.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v12_5.startReusableNode();
                if (!v12_5.getInserting()) {
                    v12_5.useNode();
                } else {
                    v12_5.createNode(v5_21);
                }
                androidx.compose.ui.Modifier v82_3;
                v12_5.disableReusing();
                String v5_22 = androidx.compose.runtime.Updater.constructor-impl(v12_5);
                androidx.compose.runtime.Updater.set-impl(v5_22, v13_40, v35.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v5_22, v14_39, v35.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v5_22, v15_29, v35.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v5_22, v11_42, v35.getSetViewConfiguration());
                v12_5.enableReusing();
                v10_69.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_5)), v12_5, Integer.valueOf(0));
                v12_5.startReplaceableGroup(2058660585);
                androidx.compose.ui.Modifier v2_32 = v0_31.k();
                v12_5.startReplaceableGroup(-922524337);
                if (v2_32 != null) {
                    String v5_28 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU(v9_16, v36.e2(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)))), androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 3)));
                    String v6_19 = v34.getCenterVertically();
                    int v11_43 = v41;
                    kotlin.jvm.functions.Function1 v10_75 = v11_43.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)));
                    v12_5.startReplaceableGroup(693286680);
                    String v6_20 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v10_75, v6_19, v12_5, 54);
                    v12_5.startReplaceableGroup(-1323940314);
                    kotlin.jvm.functions.Function1 v10_78 = ((androidx.compose.ui.unit.Density) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                    int v15_32 = ((androidx.compose.ui.unit.LayoutDirection) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                    int v13_46 = ((androidx.compose.ui.platform.ViewConfiguration) v12_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                    androidx.compose.runtime.Composer v14_42 = v35.getConstructor();
                    String v5_29 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_28);
                    if (v12_5.getApplier() == null) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    v12_5.startReusableNode();
                    if (!v12_5.getInserting()) {
                        v12_5.useNode();
                    } else {
                        v12_5.createNode(v14_42);
                    }
                    v12_5.disableReusing();
                    androidx.compose.runtime.Composer v14_43 = androidx.compose.runtime.Updater.constructor-impl(v12_5);
                    v82_3 = v0_31;
                    androidx.compose.runtime.Updater.set-impl(v14_43, v6_20, v35.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.set-impl(v14_43, v10_78, v35.getSetDensity());
                    androidx.compose.runtime.Updater.set-impl(v14_43, v15_32, v35.getSetLayoutDirection());
                    androidx.compose.runtime.Updater.set-impl(v14_43, v13_46, v35.getSetViewConfiguration());
                    v12_5.enableReusing();
                    v5_29.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_5)), v12_5, Integer.valueOf(0));
                    v12_5.startReplaceableGroup(2058660585);
                    androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v9_16, androidx.compose.ui.unit.Dp.constructor-impl(((float) 5))), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), v36.f2(), 0, 2, 0), v12_5, 0);
                    int v0_47 = new StringBuilder();
                    v0_47.append("已发圈 ");
                    v0_47.append(v2_32);
                    androidx.compose.runtime.Composer v30_3 = v12_5;
                    v41 = v11_43;
                    v5_20 = -1323940314;
                    v2_24 = v9_16;
                    v6_17 = 693286680;
                    v0_32 = 2;
                    androidx.compose.material3.TextKt.Text--4IGK_g(v0_47.toString(), 0, v36.f2(), androidx.compose.ui.unit.TextUnitKt.getSp(12), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v30_3, 3456, 0, 131058);
                    v12_5 = v30_3;
                    v12_5.endReplaceableGroup();
                    v12_5.endNode();
                    v12_5.endReplaceableGroup();
                    v12_5.endReplaceableGroup();
                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_24, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), v12_5, 6);
                } else {
                    v82_3 = v0_31;
                    v2_24 = v9_16;
                    v0_32 = 2;
                    v5_20 = -1323940314;
                    v6_17 = 693286680;
                }
                v12_5.endReplaceableGroup();
                androidx.compose.runtime.Composer v14_46 = v12_5;
                com.yunke.helper.ui.newMain.material.components.MaterialMomentsMediaKt.MaterialMomentsMedia(v82_3.l(), v82_3.j(), v82_3.n(), 0, 0, v14_46, 64, 24);
                v12_0 = v14_46;
                v12_0.endReplaceableGroup();
                v12_0.endNode();
                v12_0.endReplaceableGroup();
                v12_0.endReplaceableGroup();
                v12_0.endReplaceableGroup();
            }
        }
    }

    private static final void PanelFilterCard(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState p41, androidx.compose.runtime.Composer p42, int p43)
    {
        androidx.compose.runtime.Composer v11_7 = p42.startRestartGroup(-415834040);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-415834040, p43, -1, "com.yunke.helper.ui.newMain.material.panel.PanelFilterCard (MaterialPanelContent.kt:327)");
        }
        float v6_0 = androidx.compose.ui.Modifier.Companion;
        com.yunke.helper.compose.theme.AppDimensions v28 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.compose.theme.AppColors v29 = com.yunke.helper.compose.theme.AppColors.a;
        int v5_23 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_0, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4620130267728707584)), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v28.Dc()), 0, v29.r2(), v29.r2(), 4, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v28.Dc())), v29.q2(), 0, 2, 0), v28.dd(), v28.Oc(), v28.dd(), 0, 8, 0);
        v11_7.startReplaceableGroup(-483455358);
        androidx.compose.foundation.layout.Arrangement v30 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
        androidx.compose.ui.Alignment$Companion v31 = androidx.compose.ui.Alignment.Companion;
        int v7_22 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v30.getTop(), v31.getStart(), v11_7, 0);
        v11_7.startReplaceableGroup(-1323940314);
        float v8_13 = ((androidx.compose.ui.unit.Density) v11_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v9_10 = ((androidx.compose.ui.unit.LayoutDirection) v11_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.runtime.internal.ComposableLambda v10_10 = ((androidx.compose.ui.platform.ViewConfiguration) v11_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v32 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v15_11 = v32.getConstructor();
        int v5_24 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_23);
        if (v11_7.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v11_7.startReusableNode();
        if (!v11_7.getInserting()) {
            v11_7.useNode();
        } else {
            v11_7.createNode(v15_11);
        }
        v11_7.disableReusing();
        int v15_0 = androidx.compose.runtime.Updater.constructor-impl(v11_7);
        androidx.compose.runtime.Updater.set-impl(v15_0, v7_22, v32.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v15_0, v8_13, v32.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v15_0, v9_10, v32.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v15_0, v10_10, v32.getSetViewConfiguration());
        v11_7.enableReusing();
        v5_24.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_7)), v11_7, Integer.valueOf(0));
        v11_7.startReplaceableGroup(2058660585);
        int v5_0 = v31.getCenterVertically();
        v11_7.startReplaceableGroup(693286680);
        int v5_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v30.getStart(), v5_0, v11_7, 48);
        v11_7.startReplaceableGroup(-1323940314);
        int v7_5 = ((androidx.compose.ui.unit.Density) v11_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        float v8_3 = ((androidx.compose.ui.unit.LayoutDirection) v11_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.runtime.internal.ComposableLambda v10_0 = v32.getConstructor();
        int v15_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_0);
        if (v11_7.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v11_7.startReusableNode();
        if (!v11_7.getInserting()) {
            v11_7.useNode();
        } else {
            v11_7.createNode(v10_0);
        }
        androidx.compose.runtime.Composer v24_1;
        v11_7.disableReusing();
        androidx.compose.runtime.internal.ComposableLambda v10_1 = androidx.compose.runtime.Updater.constructor-impl(v11_7);
        androidx.compose.runtime.Updater.set-impl(v10_1, v5_1, v32.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v10_1, v7_5, v32.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v10_1, v8_3, v32.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v10_1, v9_2, v32.getSetViewConfiguration());
        v11_7.enableReusing();
        v15_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_7)), v11_7, Integer.valueOf(0));
        v11_7.startReplaceableGroup(2058660585);
        androidx.compose.runtime.Composer v24_0 = v11_7;
        int v36 = -483455358;
        int v2_2 = v6_0;
        androidx.compose.material3.TextKt.Text--4IGK_g("来源", androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v6_0, 1065353216, 0, 2, 0), v29.p2(), v28.Nc(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24_0, 3462, 0, 131056);
        androidx.compose.runtime.Composer v11_1 = v24_0;
        androidx.compose.runtime.internal.ComposableLambda v10_3 = v24_0;
        androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231622, v11_1, 0), "收起筛选", com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_2, androidx.compose.ui.unit.Dp.constructor-impl(((float) 17))), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelFilterCard$1$1$1.a, v11_1, 54), 0, 0, 0, 0, v10_3, 56, 120);
        androidx.compose.runtime.Composer v11_3 = v10_3;
        v11_3.endReplaceableGroup();
        v11_3.endNode();
        v11_3.endReplaceableGroup();
        v11_3.endReplaceableGroup();
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_2, v28.Mc()), v11_3, 6);
        com.google.accompanist.flowlayout.FlowKt.FlowRow-07r0xoM(0, 0, 0, v28.Ta(), 0, v28.Wa(), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11_3, -1299487656, 1, new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelFilterCard$1$2(p41)), v11_3, 12782592, 87);
        v11_3.startReplaceableGroup(1653237561);
        if (p41.z() == com.yunke.helper.ui.newMain.material.model.MaterialViewType.j) {
            v24_1 = v11_3;
        } else {
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_2, v28.Lc()), v11_3, 6);
            androidx.compose.runtime.Composer v24_2 = v11_3;
            androidx.compose.material3.TextKt.Text--4IGK_g("分组", 0, v29.p2(), v28.Nc(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24_2, 3462, 0, 131058);
            androidx.compose.runtime.Composer v11_5 = v24_2;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_2, v28.Mc()), v11_5, 6);
            if ((!p41.s()) || (!p41.r().isEmpty())) {
                v11_5.startReplaceableGroup(103811626);
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelFilterCard$1$4$1 v1_10 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.heightIn-VpY3zN4$default(v2_2, 0, v28.Kc(), 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v11_5, 0, 1), 0, 0, 0, 14, 0), 0, 0, 0, v28.Jc(), 7, 0);
                v11_5.startReplaceableGroup(-483455358);
                int v2_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v30.getTop(), v31.getStart(), v11_5, 0);
                v11_5.startReplaceableGroup(-1323940314);
                int v3_29 = ((androidx.compose.ui.unit.Density) v11_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v4_22 = ((androidx.compose.ui.unit.LayoutDirection) v11_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v5_18 = ((androidx.compose.ui.platform.ViewConfiguration) v11_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                float v6_4 = v32.getConstructor();
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelFilterCard$1$4$1 v1_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_10);
                if (v11_5.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v11_5.startReusableNode();
                if (!v11_5.getInserting()) {
                    v11_5.useNode();
                } else {
                    v11_5.createNode(v6_4);
                }
                v11_5.disableReusing();
                float v6_5 = androidx.compose.runtime.Updater.constructor-impl(v11_5);
                androidx.compose.runtime.Updater.set-impl(v6_5, v2_5, v32.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v6_5, v3_29, v32.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v6_5, v4_22, v32.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v6_5, v5_18, v32.getSetViewConfiguration());
                v11_5.enableReusing();
                v1_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_5)), v11_5, Integer.valueOf(0));
                v11_5.startReplaceableGroup(2058660585);
                com.google.accompanist.flowlayout.FlowKt.FlowRow-07r0xoM(0, 0, 0, v28.Ta(), 0, v28.Wa(), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11_5, -1036862013, 1, new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelFilterCard$1$4$1(p41)), v11_5, 12782592, 87);
                v24_1 = v11_5;
                v24_1.endReplaceableGroup();
                v24_1.endNode();
                v24_1.endReplaceableGroup();
                v24_1.endReplaceableGroup();
                v24_1.endReplaceableGroup();
            } else {
                v11_5.startReplaceableGroup(103811266);
                v24_1 = v11_5;
                androidx.compose.material3.TextKt.Text--4IGK_g("加载失败，点击重试", com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v2_2, com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelFilterCard$1$3.a, v11_5, 54), v29.C1(), v28.hd(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24_1, 3462, 0, 131056);
                v24_1.endReplaceableGroup();
            }
        }
        v24_1.endReplaceableGroup();
        v24_1.endReplaceableGroup();
        v24_1.endNode();
        v24_1.endReplaceableGroup();
        v24_1.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelFilterCard$1$4$1 v1_17 = v24_1.endRestartGroup();
        if (v1_17 != null) {
            v1_17.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelFilterCard$2(p41, p43));
            return;
        } else {
            return;
        }
    }

    private static final void PanelFilterChip(String p41, boolean p42, kotlin.jvm.functions.Function0 p43, androidx.compose.runtime.Composer p44, int p45)
    {
        int v6_0;
        int v5_2 = p44.startRestartGroup(31963796);
        if ((p45 & 14) != 0) {
            v6_0 = p45;
        } else {
            int v6_2;
            if (!v5_2.changed(p41)) {
                v6_2 = 2;
            } else {
                v6_2 = 4;
            }
            v6_0 = (v6_2 | p45);
        }
        if ((p45 & 112) == 0) {
            int v7_4;
            if (!v5_2.changed(p42)) {
                v7_4 = 16;
            } else {
                v7_4 = 32;
            }
            v6_0 |= v7_4;
        }
        if ((p45 & 896) == 0) {
            int v7_8;
            if (!v5_2.changedInstance(p43)) {
                v7_8 = 128;
            } else {
                v7_8 = 256;
            }
            v6_0 |= v7_8;
        }
        if (((v6_0 & 731) == 146) && (v5_2.getSkipping())) {
            v5_2.skipToGroupEnd();
            int v21_1 = v5_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(31963796, v6_0, -1, "com.yunke.helper.ui.newMain.material.panel.PanelFilterChip (MaterialPanelContent.kt:418)");
            }
            int v8_4;
            long v4_13 = androidx.compose.ui.Alignment.Companion.getCenter();
            int v7_13 = androidx.compose.ui.Modifier.Companion;
            if (!p42) {
                v8_4 = com.yunke.helper.compose.theme.AppColors.a.o2();
            } else {
                v8_4 = androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU();
            }
            int v8_6 = androidx.compose.foundation.BackgroundKt.background-bw27NRU(v7_13, v8_4, androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape());
            if (p42) {
                v7_13 = androidx.compose.foundation.BorderKt.border(v7_13, new androidx.compose.foundation.BorderStroke(androidx.compose.ui.unit.Dp.constructor-impl(((float) 4602678819172646912)), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelChipSelectedBrush, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape());
            }
            int v8_9 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v7_16 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v8_6.then(v7_13), p43, v5_2, ((v6_0 >> 3) & 112)), v8_9.Ua(), v8_9.Va());
            v5_2.startReplaceableGroup(733328855);
            long v4_14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v4_13, 0, v5_2, 6);
            v5_2.startReplaceableGroup(-1323940314);
            long v9_0 = ((androidx.compose.ui.unit.Density) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_2 = ((androidx.compose.ui.unit.LayoutDirection) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_2 = ((androidx.compose.ui.platform.ViewConfiguration) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v13_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v14_0 = v13_0.getConstructor();
            int v7_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_16);
            if (v5_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_2.startReusableNode();
            if (!v5_2.getInserting()) {
                v5_2.useNode();
            } else {
                v5_2.createNode(v14_0);
            }
            androidx.compose.ui.text.TextStyle v20_1;
            v5_2.disableReusing();
            int v14_1 = androidx.compose.runtime.Updater.constructor-impl(v5_2);
            androidx.compose.runtime.Updater.set-impl(v14_1, v4_14, v13_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_1, v9_0, v13_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_1, v11_2, v13_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_1, v12_2, v13_0.getSetViewConfiguration());
            v5_2.enableReusing();
            v7_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_2)), v5_2, Integer.valueOf(0));
            v5_2.startReplaceableGroup(2058660585);
            int v7_1 = v8_9.wg();
            if (!p42) {
                v20_1 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.compose.theme.AppColors.a.C1(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194302, 0);
            } else {
                v20_1 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelChipSelectedBrush, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0);
            }
            v21_1 = v5_2;
            androidx.compose.material3.TextKt.Text--4IGK_g(p41, 0, 0, v7_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, v20_1, v21_1, ((v6_0 & 14) | 3072), 3072, 57334);
            v21_1.endReplaceableGroup();
            v21_1.endNode();
            v21_1.endReplaceableGroup();
            v21_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_3 = v21_1.endRestartGroup();
        if (v1_3) {
            v1_3.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelFilterChip$2(p41, p42, p43, p45));
            return;
        } else {
            return;
        }
    }

    private static final void PanelGroupHeaderRow(String p29, Integer p30, androidx.compose.runtime.Composer p31, int p32)
    {
        String v4_7;
        int v11_1 = p31.startRestartGroup(436938723);
        if ((p32 & 14) != 0) {
            v4_7 = p32;
        } else {
            String v4_4;
            if (!v11_1.changed(p29)) {
                v4_4 = 2;
            } else {
                v4_4 = 4;
            }
            v4_7 = (v4_4 | p32);
        }
        if ((p32 & 112) == 0) {
            int v5_10;
            if (!v11_1.changed(p30)) {
                v5_10 = 16;
            } else {
                v5_10 = 32;
            }
            v4_7 |= v5_10;
        }
        if (((v4_7 & 91) == 18) && (v11_1.getSkipping())) {
            v11_1.skipToGroupEnd();
            androidx.compose.runtime.Composer v25 = v11_1;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(436938723, p32, -1, "com.yunke.helper.ui.newMain.material.panel.PanelGroupHeaderRow (MaterialPanelContent.kt:635)");
            }
            boolean v3_8 = androidx.compose.ui.Modifier.Companion;
            int v19_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            String v4_17 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_8, 0, 1, 0), 0, 0, 0, v19_1.Pc(), 7, 0);
            int v5_15 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            long v6_6 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v19_1.Qc());
            v11_1.startReplaceableGroup(693286680);
            int v5_16 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v6_6, v5_15, v11_1, 54);
            v11_1.startReplaceableGroup(-1323940314);
            long v6_10 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_7 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v8_4 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_3 = v9_1.getConstructor();
            String v4_19 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_17);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v10_3);
            }
            String v4_5;
            v11_1.disableReusing();
            int v10_0 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v10_0, v5_16, v9_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_0, v6_10, v9_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_0, v7_7, v9_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_0, v8_4, v9_1.getSetViewConfiguration());
            v11_1.enableReusing();
            v4_19.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231638, v11_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v3_8, v19_1.Sc(), v19_1.Rc()), 0, 0, 0, 0, v11_1, 440, 120);
            v25 = v11_1;
            if (p30 == null) {
                v4_5 = p29;
            } else {
                boolean v3_1 = new StringBuilder();
                v3_1.append(p29);
                v3_1.append(" · ");
                v3_1.append(p30);
                v3_1.append("条");
                v4_5 = v3_1.toString();
            }
            androidx.compose.material3.TextKt.Text--4IGK_g(v4_5, 0, com.yunke.helper.compose.theme.AppColors.a.C1(), v19_1.hd(), 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, v25, 3456, 3120, 120818);
            v25.endReplaceableGroup();
            v25.endNode();
            v25.endReplaceableGroup();
            v25.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v3_6 = v25.endRestartGroup();
        if (v3_6) {
            v3_6.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelGroupHeaderRow$2(p29, p30, p32));
            return;
        } else {
            return;
        }
    }

    public static final void PanelHeaderIcon-uFdPcIQ(int p16, float p17, kotlin.jvm.functions.Function0 p18, androidx.compose.runtime.Composer p19, int p20, int p21)
    {
        float v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "onClick");
        androidx.compose.runtime.Composer v12 = p19.startRestartGroup(-458513094);
        if ((p21 & 1) == 0) {
            if ((p20 & 14) != 0) {
                v2_1 = p20;
            } else {
                float v2_5;
                if (!v12.changed(p16)) {
                    v2_5 = 2;
                } else {
                    v2_5 = 4;
                }
                v2_1 = (v2_5 | p20);
            }
        } else {
            v2_1 = (p20 | 6);
        }
        int v6_8;
        androidx.compose.ui.graphics.painter.Painter v5_4 = (p21 & 2);
        if (v5_4 == null) {
            if ((p20 & 112) != 0) {
                v6_8 = p17;
            } else {
                androidx.compose.ui.Modifier v7_3;
                v6_8 = p17;
                if (!v12.changed(p17)) {
                    v7_3 = 16;
                } else {
                    v7_3 = 32;
                }
                v2_1 |= v7_3;
            }
        } else {
            v2_1 |= 48;
        }
        if ((p21 & 4) == 0) {
            if ((p20 & 896) == 0) {
                androidx.compose.ui.Modifier v7_7;
                if (!v12.changedInstance(p18)) {
                    v7_7 = 128;
                } else {
                    v7_7 = 256;
                }
                v2_1 |= v7_7;
            }
        } else {
            v2_1 |= 384;
        }
        if (((v2_1 & 731) == 146) && (v12.getSkipping())) {
            v12.skipToGroupEnd();
            float v2_4 = v6_8;
        } else {
            float v15;
            if (v5_4 == null) {
                v15 = v6_8;
            } else {
                v15 = com.yunke.helper.compose.theme.AppDimensions.a.Vc();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-458513094, v2_1, -1, "com.yunke.helper.ui.newMain.material.panel.PanelHeaderIcon (MaterialPanelContent.kt:294)");
            }
            boolean v0_5 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.graphics.painter.Painter v5_12 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_5, com.yunke.helper.compose.theme.AppDimensions.a.Vc()), p18, v12, (((v2_1 >> 3) & 112) | 6));
            int v6_14 = androidx.compose.ui.Alignment.Companion.getCenter();
            v12.startReplaceableGroup(733328855);
            int v6_15 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_14, 0, v12, 6);
            v12.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v7_14 = ((androidx.compose.ui.unit.Density) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_3 = ((androidx.compose.ui.unit.LayoutDirection) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_1 = ((androidx.compose.ui.platform.ViewConfiguration) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_0 = v11_0.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v5_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_12);
            if (v12.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12.startReusableNode();
            if (!v12.getInserting()) {
                v12.useNode();
            } else {
                v12.createNode(v13_0);
            }
            v12.disableReusing();
            int v13_1 = androidx.compose.runtime.Updater.constructor-impl(v12);
            androidx.compose.runtime.Updater.set-impl(v13_1, v6_15, v11_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v7_14, v11_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v9_3, v11_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v10_1, v11_0.getSetViewConfiguration());
            v12.enableReusing();
            v5_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12)), v12, Integer.valueOf(0));
            v12.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p16, v12, (v2_1 & 14)), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_5, v15), 0, 0, 0, 0, v12, 56, 120);
            v12.endReplaceableGroup();
            v12.endNode();
            v12.endReplaceableGroup();
            v12.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v2_4 = v15;
        }
        int v6_6 = v12.endRestartGroup();
        if (v6_6 != 0) {
            v6_6.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelHeaderIcon$2(p16, v2_4, p18, p20, p21));
            return;
        } else {
            return;
        }
    }

    private static final void PanelList(androidx.paging.compose.LazyPagingItems p22, boolean p23, boolean p24, com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p25, Integer p26, kotlin.jvm.functions.Function0 p27, androidx.compose.runtime.Composer p28, int p29)
    {
        boolean v2_3;
        androidx.paging.compose.LazyPagingItems v1_2 = p28.startRestartGroup(1984526439);
        if ((p29 & 14) != 0) {
            v2_3 = p29;
        } else {
            boolean v2_1;
            if (!v1_2.changed(p22)) {
                v2_1 = 2;
            } else {
                v2_1 = 4;
            }
            v2_3 = (v2_1 | p29);
        }
        if ((p29 & 112) == 0) {
            boolean v3_3;
            if (!v1_2.changed(p23)) {
                v3_3 = 16;
            } else {
                v3_3 = 32;
            }
            v2_3 |= v3_3;
        }
        if ((p29 & 896) == 0) {
            boolean v3_6;
            if (!v1_2.changed(p24)) {
                v3_6 = 128;
            } else {
                v3_6 = 256;
            }
            v2_3 |= v3_6;
        }
        if ((p29 & 7168) == 0) {
            boolean v3_9;
            if (!v1_2.changed(p25)) {
                v3_9 = 1024;
            } else {
                v3_9 = 2048;
            }
            v2_3 |= v3_9;
        }
        if ((57344 & p29) == 0) {
            boolean v3_13;
            if (!v1_2.changed(p26)) {
                v3_13 = 8192;
            } else {
                v3_13 = 16384;
            }
            v2_3 |= v3_13;
        }
        if ((458752 & p29) == 0) {
            boolean v3_17;
            if (!v1_2.changedInstance(p27)) {
                v3_17 = 65536;
            } else {
                v3_17 = 131072;
            }
            v2_3 |= v3_17;
        }
        androidx.compose.runtime.Composer v17_0;
        androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical v12_1 = v2_3;
        if (((374491 & v12_1) == 74898) && (v1_2.getSkipping())) {
            v1_2.skipToGroupEnd();
            v17_0 = v1_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1984526439, v12_1, -1, "com.yunke.helper.ui.newMain.material.panel.PanelList (MaterialPanelContent.kt:592)");
            }
            com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v4_3 = com.yunke.helper.compose.theme.AppDimensions.a;
            v17_0 = v1_2;
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(0, 0, v1_2, 0, 3), androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, v4_3.Yc(), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 5, 0), 0, androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v4_3.bd()), 0, 0, 0, new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelList$1(p25, p22, p26, v12_1, p23, p24, p27), v17_0, 24966, 232);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v8_3 = v17_0.endRestartGroup();
        if (v8_3 != null) {
            v8_3.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelList$2(p22, p23, p24, p25, p26, p27, p29));
            return;
        } else {
            return;
        }
    }

    private static final void PanelListFlow(kotlinx.coroutines.flow.Flow p34, String p35, boolean p36, boolean p37, com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p38, Integer p39, kotlin.jvm.functions.Function0 p40, androidx.compose.runtime.Composer p41, int p42)
    {
        androidx.compose.runtime.Composer v15_3 = p41.startRestartGroup(-108241628);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-108241628, p42, -1, "com.yunke.helper.ui.newMain.material.panel.PanelListFlow (MaterialPanelContent.kt:548)");
        }
        String v9_0 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(p34, 0, v15_3, 8, 1);
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelListFlow$2 v0_19 = v9_0.getLoadState().getRefresh();
        boolean v4_1 = androidx.compose.ui.Modifier.Companion;
        Integer v6_3 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v4_1, 0, 1, 0);
        v15_3.startReplaceableGroup(733328855);
        androidx.compose.ui.Modifier v10_5 = androidx.compose.ui.Alignment.Companion;
        long v11_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v10_5.getTopStart(), 0, v15_3, 0);
        v15_3.startReplaceableGroup(-1323940314);
        kotlin.jvm.functions.Function0 v14_3 = ((androidx.compose.ui.unit.Density) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        long v13_6 = ((androidx.compose.ui.unit.LayoutDirection) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        kotlin.jvm.functions.Function2 v12_8 = ((androidx.compose.ui.platform.ViewConfiguration) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v17_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
        kotlin.jvm.functions.Function0 v7_4 = v17_2.getConstructor();
        Integer v6_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_3);
        if (v15_3.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v15_3.startReusableNode();
        if (!v15_3.getInserting()) {
            v15_3.useNode();
        } else {
            v15_3.createNode(v7_4);
        }
        androidx.compose.runtime.Composer v30_0;
        v15_3.disableReusing();
        kotlin.jvm.functions.Function0 v7_5 = androidx.compose.runtime.Updater.constructor-impl(v15_3);
        androidx.compose.runtime.Updater.set-impl(v7_5, v11_5, v17_2.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v7_5, v14_3, v17_2.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v7_5, v13_6, v17_2.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v7_5, v12_8, v17_2.getSetViewConfiguration());
        v15_3.enableReusing();
        v6_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_3)), v15_3, Integer.valueOf(0));
        v15_3.startReplaceableGroup(2058660585);
        if ((!(v0_19 instanceof androidx.paging.LoadState$Loading)) || (v9_0.getItemCount() != 0)) {
            if ((!(v0_19 instanceof androidx.paging.LoadState$Error)) || (v9_0.getItemCount() != 0)) {
                if (v9_0.getItemCount() != 0) {
                    v15_3.startReplaceableGroup(1373070930);
                    kotlinx.coroutines.flow.Flow v1_0 = (p42 >> 3);
                    com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelList(v9_0, p36, p37, p38, p39, p40, v15_3, (((((androidx.paging.compose.LazyPagingItems.$stable | (v1_0 & 112)) | (v1_0 & 896)) | (v1_0 & 7168)) | (57344 & v1_0)) | (v1_0 & 458752)));
                    v30_0 = v15_3;
                    v30_0.endReplaceableGroup();
                } else {
                    v15_3.startReplaceableGroup(1373070612);
                    if (p35 == null) {
                        v15_3.startReplaceableGroup(1373070790);
                        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelBrowseEmpty(v15_3, 0);
                        v15_3.endReplaceableGroup();
                    } else {
                        v15_3.startReplaceableGroup(1373070640);
                        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSearchHint("暂无搜索内容，换个关键词试试～", v15_3, 6);
                        v15_3.endReplaceableGroup();
                    }
                    v15_3.endReplaceableGroup();
                    v30_0 = v15_3;
                }
            } else {
                v15_3.startReplaceableGroup(1373070167);
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelListFlow$2 v0_16 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v4_1, 0, 1, 0);
                String v2_7 = v10_5.getCenter();
                v15_3.startReplaceableGroup(733328855);
                String v2_8 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_7, 0, v15_3, 6);
                v15_3.startReplaceableGroup(-1323940314);
                com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v5_5 = ((androidx.compose.ui.unit.Density) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                Integer v6_2 = ((androidx.compose.ui.unit.LayoutDirection) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                androidx.compose.ui.Modifier v10_3 = ((androidx.compose.ui.platform.ViewConfiguration) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                long v11_1 = v17_2.getConstructor();
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelListFlow$2 v0_17 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_16);
                if (v15_3.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v15_3.startReusableNode();
                if (!v15_3.getInserting()) {
                    v15_3.useNode();
                } else {
                    v15_3.createNode(v11_1);
                }
                v15_3.disableReusing();
                long v11_2 = androidx.compose.runtime.Updater.constructor-impl(v15_3);
                androidx.compose.runtime.Updater.set-impl(v11_2, v2_8, v17_2.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v11_2, v5_5, v17_2.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v11_2, v6_2, v17_2.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v11_2, v10_3, v17_2.getSetViewConfiguration());
                v15_3.enableReusing();
                v0_17.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_3)), v15_3, Integer.valueOf(0));
                v15_3.startReplaceableGroup(2058660585);
                v30_0 = v15_3;
                androidx.compose.material3.TextKt.Text--4IGK_g("网络异常,稍后重试", com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v4_1, new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelListFlow$1$2$1(v9_0), v15_3, 6), com.yunke.helper.compose.theme.AppColors.a.a2(), androidx.compose.ui.unit.TextUnitKt.getSp(13), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v30_0, 3462, 0, 131056);
                androidx.compose.runtime.Composer v15_1 = v30_0;
                v15_1.endReplaceableGroup();
                v15_1.endNode();
                v15_1.endReplaceableGroup();
                v15_1.endReplaceableGroup();
                v15_1.endReplaceableGroup();
            }
        } else {
            v15_3.startReplaceableGroup(1373069881);
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelListFlow$2 v0_26 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v4_1, 0, 1, 0);
            String v2_14 = v10_5.getCenter();
            v15_3.startReplaceableGroup(733328855);
            String v2_15 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_14, 0, v15_3, 6);
            v15_3.startReplaceableGroup(-1323940314);
            boolean v4_7 = ((androidx.compose.ui.unit.Density) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v5_10 = ((androidx.compose.ui.unit.LayoutDirection) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            Integer v6_6 = ((androidx.compose.ui.platform.ViewConfiguration) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function0 v7_1 = v17_2.getConstructor();
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelListFlow$2 v0_27 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_26);
            if (v15_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_3.startReusableNode();
            if (!v15_3.getInserting()) {
                v15_3.useNode();
            } else {
                v15_3.createNode(v7_1);
            }
            v15_3.disableReusing();
            kotlin.jvm.functions.Function0 v7_2 = androidx.compose.runtime.Updater.constructor-impl(v15_3);
            androidx.compose.runtime.Updater.set-impl(v7_2, v2_15, v17_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_2, v4_7, v17_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_2, v5_10, v17_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_2, v6_6, v17_2.getSetViewConfiguration());
            v15_3.enableReusing();
            v0_27.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_3)), v15_3, Integer.valueOf(0));
            v15_3.startReplaceableGroup(2058660585);
            int v16_4 = v15_3;
            androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(0, com.yunke.helper.compose.theme.AppColors.a.I0(), androidx.compose.ui.unit.Dp.constructor-impl(((float) 2)), 0, 0, v16_4, 432, 25);
            v15_3 = v16_4;
            v15_3.endReplaceableGroup();
            v15_3.endNode();
            v15_3.endReplaceableGroup();
            v15_3.endReplaceableGroup();
            v15_3.endReplaceableGroup();
        }
        v30_0.endReplaceableGroup();
        v30_0.endNode();
        v30_0.endReplaceableGroup();
        v30_0.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        String v9_6 = v30_0.endRestartGroup();
        if (v9_6 != null) {
            v9_6.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelListFlow$2(p34, p35, p36, p37, p38, p39, p40, p42));
            return;
        } else {
            return;
        }
    }

    private static final void PanelPreviewShell(kotlin.jvm.functions.Function2 p17, androidx.compose.runtime.Composer p18, int p19)
    {
        int v4_2;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelPreviewShell$2 v3_3 = p18.startRestartGroup(369106701);
        if ((p19 & 14) != 0) {
            v4_2 = p19;
        } else {
            int v4_1;
            if (!v3_3.changedInstance(p17)) {
                v4_1 = 2;
            } else {
                v4_1 = 4;
            }
            v4_2 = (v4_1 | p19);
        }
        if (((v4_2 & 11) == 2) && (v3_3.getSkipping())) {
            v3_3.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(369106701, v4_2, -1, "com.yunke.helper.ui.newMain.material.panel.PanelPreviewShell (MaterialPanelContent.kt:1138)");
            }
            androidx.compose.runtime.SkippableUpdater v5_16 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v2_12 = com.yunke.helper.compose.theme.AppColors.a;
            boolean v2_0 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 357))), v5_16.Tc()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4620130267728707584)), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v5_16.Fc()), 0, v2_12.s2(), v2_12.s2(), 4, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v5_16.Fc())), androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v2_12.m2()), androidx.compose.ui.graphics.Color.box-impl(v2_12.l2())})), 0, 0, 0, 14, 0), 0, 0, 6, 0), v5_16.Ec(), v2_12.n2(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v5_16.Fc())), v5_16.od(), v5_16.nd());
            v3_3.startReplaceableGroup(-483455358);
            androidx.compose.runtime.SkippableUpdater v5_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v3_3, 0);
            v3_3.startReplaceableGroup(-1323940314);
            Integer v6_6 = ((androidx.compose.ui.unit.Density) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v8_2 = ((androidx.compose.ui.unit.LayoutDirection) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v10_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v11_0 = v10_0.getConstructor();
            boolean v2_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_0);
            if (v3_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_3.startReusableNode();
            if (!v3_3.getInserting()) {
                v3_3.useNode();
            } else {
                v3_3.createNode(v11_0);
            }
            v3_3.disableReusing();
            androidx.compose.runtime.Composer v11_1 = androidx.compose.runtime.Updater.constructor-impl(v3_3);
            androidx.compose.runtime.Updater.set-impl(v11_1, v5_4, v10_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v6_6, v10_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_2, v10_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_2, v10_0.getSetViewConfiguration());
            v3_3.enableReusing();
            v2_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_3)), v3_3, Integer.valueOf(0));
            v3_3.startReplaceableGroup(2058660585);
            p17.invoke(v3_3, Integer.valueOf((v4_2 & 14)));
            v3_3.endReplaceableGroup();
            v3_3.endNode();
            v3_3.endReplaceableGroup();
            v3_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_6 = v3_3.endRestartGroup();
        if (v2_6) {
            v2_6.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelPreviewShell$2(p17, p19));
            return;
        } else {
            return;
        }
    }

    private static final void PanelRowBtn(int p12, kotlin.jvm.functions.Function0 p13, androidx.compose.runtime.Composer p14, int p15)
    {
        boolean v14_2;
        androidx.compose.runtime.Composer v6_1 = p14.startRestartGroup(-1956794512);
        if ((p15 & 14) != 0) {
            v14_2 = p15;
        } else {
            boolean v14_1;
            if (!v6_1.changed(p12)) {
                v14_1 = 2;
            } else {
                v14_1 = 4;
            }
            v14_2 = (v14_1 | p15);
        }
        if ((p15 & 112) == 0) {
            androidx.compose.ui.graphics.painter.Painter v1_4;
            if (!v6_1.changedInstance(p13)) {
                v1_4 = 16;
            } else {
                v1_4 = 32;
            }
            v14_2 |= v1_4;
        }
        if (((v14_2 & 91) == 18) && (v6_1.getSkipping())) {
            v6_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1956794512, v14_2, -1, "com.yunke.helper.ui.newMain.material.panel.PanelRowBtn (MaterialPanelContent.kt:774)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelRowBtn$3 v0_3 = androidx.compose.ui.Modifier.Companion;
            int v9_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.graphics.painter.Painter v1_11 = androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_3, v9_1.ad()), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape());
            v6_1.startReplaceableGroup(1157296644);
            int v2_10 = v6_1.changed(p13);
            androidx.compose.ui.Modifier v3_2 = v6_1.rememberedValue();
            if ((v2_10 != 0) || (v3_2 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_2 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelRowBtn$1$1(p13);
                v6_1.updateRememberedValue(v3_2);
            }
            v6_1.endReplaceableGroup();
            androidx.compose.ui.graphics.painter.Painter v1_12 = com.yunke.helper.compose.components.ThrottleClickableKt.throttleClickable(v1_11, 500, 0, ((kotlin.jvm.functions.Function0) v3_2), v6_1, 48, 2);
            int v2_15 = androidx.compose.ui.Alignment.Companion.getCenter();
            v6_1.startReplaceableGroup(733328855);
            int v2_16 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_15, 0, v6_1, 6);
            v6_1.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v3_9 = ((androidx.compose.ui.unit.Density) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v5_5 = ((androidx.compose.ui.unit.LayoutDirection) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_4 = ((androidx.compose.ui.platform.ViewConfiguration) v6_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v8_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_2 = v8_2.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v1_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_12);
            if (v6_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6_1.startReusableNode();
            if (!v6_1.getInserting()) {
                v6_1.useNode();
            } else {
                v6_1.createNode(v10_2);
            }
            v6_1.disableReusing();
            int v10_0 = androidx.compose.runtime.Updater.constructor-impl(v6_1);
            androidx.compose.runtime.Updater.set-impl(v10_0, v2_16, v8_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_0, v3_9, v8_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_0, v5_5, v8_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_0, v7_4, v8_2.getSetViewConfiguration());
            v6_1.enableReusing();
            v1_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_1)), v6_1, Integer.valueOf(0));
            v6_1.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v8_0 = v6_1;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p12, v6_1, (v14_2 & 14)), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_3, v9_1.ad()), 0, 0, 0, 0, v8_0, 440, 120);
            v6_1 = v8_0;
            v6_1.endReplaceableGroup();
            v6_1.endNode();
            v6_1.endReplaceableGroup();
            v6_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v14_6 = v6_1.endRestartGroup();
        if (v14_6) {
            v14_6.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelRowBtn$3(p12, p13, p15));
            return;
        } else {
            return;
        }
    }

    private static final void PanelRowItem(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p17, boolean p18, boolean p19, kotlin.jvm.functions.Function0 p20, androidx.compose.runtime.Composer p21, int p22)
    {
        boolean v2_2;
        androidx.compose.runtime.ScopeUpdateScope v7_6 = p21.startRestartGroup(1106882905);
        if ((p22 & 14) != 0) {
            v2_2 = p22;
        } else {
            boolean v2_1;
            if (!v7_6.changed(p17)) {
                v2_1 = 2;
            } else {
                v2_1 = 4;
            }
            v2_2 = (v2_1 | p22);
        }
        if ((p22 & 112) == 0) {
            kotlin.jvm.functions.Function0 v3_10;
            if (!v7_6.changed(p18)) {
                v3_10 = 16;
            } else {
                v3_10 = 32;
            }
            v2_2 |= v3_10;
        }
        if ((p22 & 896) == 0) {
            kotlin.jvm.functions.Function0 v3_14;
            if (!v7_6.changed(p19)) {
                v3_14 = 128;
            } else {
                v3_14 = 256;
            }
            v2_2 |= v3_14;
        }
        if ((p22 & 7168) == 0) {
            kotlin.jvm.functions.Function0 v3_17;
            if (!v7_6.changedInstance(p20)) {
                v3_17 = 1024;
            } else {
                v3_17 = 2048;
            }
            v2_2 |= v3_17;
        }
        androidx.compose.runtime.ScopeUpdateScope v6_1;
        int v13 = v2_2;
        if (((v13 & 5851) == 1170) && (v7_6.getSkipping())) {
            v7_6.skipToGroupEnd();
            v6_1 = v7_6;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1106882905, v13, -1, "com.yunke.helper.ui.newMain.material.panel.PanelRowItem (MaterialPanelContent.kt:668)");
            }
            androidx.compose.runtime.ScopeUpdateScope v6_4 = v7_6;
            boolean v1_8 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a.k(), 0, 0, 0, v6_4, 8, 7);
            v6_4.startReplaceableGroup(-492369756);
            boolean v2_14 = v6_4.rememberedValue();
            kotlin.jvm.functions.Function0 v3_21 = androidx.compose.runtime.Composer.Companion;
            if (v2_14 == v3_21.getEmpty()) {
                v2_14 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelRowItem$isExpanded$2$1(p17, v1_8));
                v6_4.updateRememberedValue(v2_14);
            }
            v6_4.endReplaceableGroup();
            boolean v2_17 = ((androidx.compose.runtime.State) v2_14);
            boolean v1_9 = p17.m();
            v6_4.startReplaceableGroup(1157296644);
            boolean v1_10 = v6_4.changed(v1_9);
            kotlin.jvm.functions.Function0 v4_4 = v6_4.rememberedValue();
            if ((v1_10) || (v4_4 == v3_21.getEmpty())) {
                v4_4 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelRowItem$onToggle$1$1(p17);
                v6_4.updateRememberedValue(v4_4);
            }
            v6_4.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v4_6 = ((kotlin.jvm.functions.Function0) v4_4);
            boolean v1_1 = androidx.compose.animation.AnimationModifierKt.animateContentSize$default(androidx.compose.ui.Modifier.Companion, 0, 0, 3, 0);
            v6_4.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function0 v3_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v6_4, 0);
            v6_4.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ScopeUpdateScope v7_3 = ((androidx.compose.ui.unit.Density) v6_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_2 = ((androidx.compose.ui.unit.LayoutDirection) v6_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v14_2 = ((androidx.compose.ui.platform.ViewConfiguration) v6_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v15 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v5_2 = v15.getConstructor();
            boolean v1_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_1);
            if (v6_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6_4.startReusableNode();
            if (!v6_4.getInserting()) {
                v6_4.useNode();
            } else {
                v6_4.createNode(v5_2);
            }
            v6_4.disableReusing();
            int v5_3 = androidx.compose.runtime.Updater.constructor-impl(v6_4);
            androidx.compose.runtime.Updater.set-impl(v5_3, v3_4, v15.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_3, v7_3, v15.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_3, v8_2, v15.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_3, v14_2, v15.getSetViewConfiguration());
            v6_4.enableReusing();
            v1_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_4)), v6_4, Integer.valueOf(0));
            v6_4.startReplaceableGroup(2058660585);
            if (!com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelRowItem$lambda$25(v2_17)) {
                v6_4.startReplaceableGroup(352916871);
                androidx.compose.runtime.ScopeUpdateScope v7_4 = v6_4;
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSlimRow(p17, p18, p19, p20, v4_6, 0, 0, v7_4, (v13 & 8190), 96);
                v6_1 = v7_4;
                v6_1.endReplaceableGroup();
            } else {
                v6_4.startReplaceableGroup(352916604);
                androidx.compose.runtime.ScopeUpdateScope v7_5 = v6_4;
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelExpandedCard(p17, p18, p19, p20, v4_6, 0, 0, v7_5, (v13 & 8190), 96);
                v6_1 = v7_5;
                v6_1.endReplaceableGroup();
            }
            v6_1.endReplaceableGroup();
            v6_1.endNode();
            v6_1.endReplaceableGroup();
            v6_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v6_3 = v6_1.endRestartGroup();
        if (v6_3 != null) {
            v6_3.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelRowItem$2(p17, p18, p19, p20, p22));
            return;
        } else {
            return;
        }
    }

    private static final boolean PanelRowItem$lambda$25(androidx.compose.runtime.State p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void PanelSearchBar(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState p54, androidx.compose.runtime.Composer p55, int p56)
    {
        androidx.compose.runtime.Composer v6_2 = p55.startRestartGroup(-944243279);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-944243279, p56, -1, "com.yunke.helper.ui.newMain.material.panel.PanelSearchBar (MaterialPanelContent.kt:455)");
        }
        v6_2.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSearchBar$3 v2_1 = v6_2.rememberedValue();
        androidx.compose.runtime.Composer$Companion v23 = androidx.compose.runtime.Composer.Companion;
        if (v2_1 == v23.getEmpty()) {
            v2_1 = new androidx.compose.ui.focus.FocusRequester();
            v6_2.updateRememberedValue(v2_1);
        }
        v6_2.endReplaceableGroup();
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSearchBar$3 v2_4 = ((androidx.compose.ui.focus.FocusRequester) v2_1);
        androidx.compose.foundation.text.KeyboardOptions v9_3 = ((androidx.compose.ui.focus.FocusManager) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalFocusManager()));
        androidx.compose.foundation.text.KeyboardActions v10_8 = ((com.yunke.helper.floating.PanelWindowHandle) v6_2.consume(com.yunke.helper.floating.PanelWindowHandleKt.getLocalFloatingPanelWindow()));
        int v12_3 = androidx.compose.ui.Modifier.Companion;
        int v20_2 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v3_19 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v12_3, 0, 1, 0), com.yunke.helper.compose.theme.AppDimensions.a.jd()), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50)), v20_2.G0(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 13)), 0, 0, 0, 14, 0);
        Object v4_18 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
        kotlin.jvm.functions.Function2 v5_10 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)));
        v6_2.startReplaceableGroup(693286680);
        Object v4_19 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v5_10, v4_18, v6_2, 54);
        v6_2.startReplaceableGroup(-1323940314);
        kotlin.jvm.functions.Function2 v5_14 = ((androidx.compose.ui.unit.Density) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v7_12 = ((androidx.compose.ui.unit.LayoutDirection) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.text.TextStyle v8_2 = ((androidx.compose.ui.platform.ViewConfiguration) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v15_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v11_0 = v15_0.getConstructor();
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v3_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_19);
        if (v6_2.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v6_2.startReusableNode();
        if (!v6_2.getInserting()) {
            v6_2.useNode();
        } else {
            v6_2.createNode(v11_0);
        }
        v6_2.disableReusing();
        int v11_1 = androidx.compose.runtime.Updater.constructor-impl(v6_2);
        androidx.compose.runtime.Updater.set-impl(v11_1, v4_19, v15_0.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v11_1, v5_14, v15_0.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v11_1, v7_12, v15_0.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v11_1, v8_2, v15_0.getSetViewConfiguration());
        v6_2.enableReusing();
        v3_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_2)), v6_2, Integer.valueOf(0));
        v6_2.startReplaceableGroup(2058660585);
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelHeaderIcon-uFdPcIQ(2131231631, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4623367229960880128)), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSearchBar$1$1.a, v6_2, 432, 0);
        androidx.compose.runtime.Composer v19_1 = v6_2;
        androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(p54.t(), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSearchBar$1$4.a, androidx.compose.ui.focus.FocusChangedModifierKt.onFocusChanged(androidx.compose.ui.focus.FocusRequesterModifierKt.focusRequester(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v12_3, 1065353216, 0, 2, 0), 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 0, 11, 0), v2_4), new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSearchBar$1$2(v10_8)), 0, 0, new androidx.compose.ui.text.TextStyle(v20_2.y1(), androidx.compose.ui.unit.TextUnitKt.getSp(13), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194300, 0), new androidx.compose.foundation.text.KeyboardOptions(0, 0, 0, androidx.compose.ui.text.input.ImeAction.Companion.getSearch-eUduSuo(), 7, 0), new androidx.compose.foundation.text.KeyboardActions(int v14_1, int v15_3, int v16_4, 0, new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSearchBar$1$3(v9_3), 0, 47, 0), 1, 0, 0, 0, 0, 0, new androidx.compose.ui.graphics.SolidColor(v20_2.I0(), 0), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v6_2, 478308639, 1, new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSearchBar$1$5(p54)), v19_1, 102236208, 221184, 15896);
        androidx.compose.runtime.Composer v6_1 = v19_1;
        v6_1.endReplaceableGroup();
        v6_1.endNode();
        v6_1.endReplaceableGroup();
        v6_1.endReplaceableGroup();
        v6_1.startReplaceableGroup(1157296644);
        Object v4_11 = v6_1.changed(v2_4);
        kotlin.jvm.functions.Function2 v5_6 = v6_1.rememberedValue();
        if ((v4_11 != null) || (v5_6 == v23.getEmpty())) {
            v5_6 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSearchBar$2$1(v2_4, 0);
            v6_1.updateRememberedValue(v5_6);
        }
        v6_1.endReplaceableGroup();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(kotlin.Unit.INSTANCE, ((kotlin.jvm.functions.Function2) v5_6), v6_1, 70);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v0_4 = v6_1.endRestartGroup();
        if (v0_4 != null) {
            v0_4.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSearchBar$3(p54, p56));
            return;
        } else {
            return;
        }
    }

    private static final void PanelSearchHint(String p8, androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.ScopeUpdateScope v9_2;
        androidx.compose.runtime.Composer v5 = p9.startRestartGroup(-1287153881);
        if ((p10 & 14) != 0) {
            v9_2 = p10;
        } else {
            androidx.compose.runtime.ScopeUpdateScope v9_1;
            if (!v5.changed(p8)) {
                v9_1 = 2;
            } else {
                v9_1 = 4;
            }
            v9_2 = (v9_1 | p10);
        }
        if (((v9_2 & 11) == 2) && (v5.getSkipping())) {
            v5.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1287153881, v9_2, -1, "com.yunke.helper.ui.newMain.material.panel.PanelSearchHint (MaterialPanelContent.kt:1073)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelBodyCard-if577FI(com.yunke.helper.compose.theme.AppDimensions.a.kd(), androidx.compose.ui.unit.Dp.constructor-impl(((float) 41)), new androidx.compose.ui.graphics.SolidColor(com.yunke.helper.compose.theme.AppColors.a.q2(), 0), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5, 1063903359, 1, new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSearchHint$1(p8, v9_2)), v5, 3510);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_6 = v5.endRestartGroup();
        if (v9_6 != null) {
            v9_6.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSearchHint$2(p8, p10));
            return;
        } else {
            return;
        }
    }

    public static final void PanelSlimRow(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p70, boolean p71, boolean p72, kotlin.jvm.functions.Function0 p73, kotlin.jvm.functions.Function0 p74, kotlin.jvm.functions.Function2 p75, kotlin.jvm.functions.Function1 p76, androidx.compose.runtime.Composer p77, int p78, int p79)
    {
        kotlin.jvm.functions.Function0 v7_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p70, "row");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p73, "onClosePanel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p74, "onToggle");
        int v6_2 = p77.startRestartGroup(-791605182);
        if ((p79 & 1) == 0) {
            if ((p78 & 14) != 0) {
                v7_0 = p78;
            } else {
                kotlin.jvm.functions.Function0 v7_8;
                if (!v6_2.changed(p70)) {
                    v7_8 = 2;
                } else {
                    v7_8 = 4;
                }
                v7_0 = (v7_8 | p78);
            }
        } else {
            v7_0 = (p78 | 6);
        }
        if ((p79 & 2) == 0) {
            if ((p78 & 112) == 0) {
                kotlin.jvm.functions.Function2 v9_5;
                if (!v6_2.changed(p71)) {
                    v9_5 = 16;
                } else {
                    v9_5 = 32;
                }
                v7_0 |= v9_5;
            }
        } else {
            v7_0 |= 48;
        }
        if ((p79 & 4) == 0) {
            if ((p78 & 896) == 0) {
                kotlin.jvm.functions.Function2 v9_10;
                if (!v6_2.changed(p72)) {
                    v9_10 = 128;
                } else {
                    v9_10 = 256;
                }
                v7_0 |= v9_10;
            }
        } else {
            v7_0 |= 384;
        }
        if ((p79 & 8) == 0) {
            if ((p78 & 7168) == 0) {
                kotlin.jvm.functions.Function2 v9_15;
                if (!v6_2.changedInstance(p73)) {
                    v9_15 = 1024;
                } else {
                    v9_15 = 2048;
                }
                v7_0 |= v9_15;
            }
        } else {
            v7_0 |= 3072;
        }
        if ((p79 & 16) == 0) {
            if ((57344 & p78) == 0) {
                kotlin.jvm.functions.Function2 v9_20;
                if (!v6_2.changedInstance(p74)) {
                    v9_20 = 8192;
                } else {
                    v9_20 = 16384;
                }
                v7_0 |= v9_20;
            }
        } else {
            v7_0 |= 24576;
        }
        kotlin.jvm.functions.Function3 v10_13;
        kotlin.jvm.functions.Function2 v9_22 = (p79 & 32);
        if (v9_22 == null) {
            if ((458752 & p78) != 0) {
                v10_13 = p75;
            } else {
                kotlin.jvm.functions.Function2 v11_23;
                v10_13 = p75;
                if (!v6_2.changedInstance(p75)) {
                    v11_23 = 65536;
                } else {
                    v11_23 = 131072;
                }
                v7_0 |= v11_23;
            }
        } else {
            v7_0 |= 196608;
        }
        com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v12_1;
        kotlin.jvm.functions.Function2 v11_24 = (p79 & 64);
        if (v11_24 == null) {
            if ((3670016 & p78) != 0) {
                v12_1 = p76;
            } else {
                int v13_33;
                v12_1 = p76;
                if (!v6_2.changedInstance(p76)) {
                    v13_33 = 524288;
                } else {
                    v13_33 = 1048576;
                }
                v7_0 |= v13_33;
            }
        } else {
            v7_0 |= 1572864;
        }
        if (((2995931 & v7_0) == 599186) && (v6_2.getSkipping())) {
            v6_2.skipToGroupEnd();
            kotlin.jvm.functions.Function2 v9_0 = v6_2;
            int v6_0 = v10_13;
            kotlin.jvm.functions.Function0 v7_1 = v12_1;
            com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v12_2 = p70;
        } else {
            kotlin.jvm.functions.Function2 v9_1;
            if (v9_22 == null) {
                v9_1 = v10_13;
            } else {
                v9_1 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.DefaultForward;
            }
            kotlin.jvm.functions.Function3 v10_0;
            if (v11_24 == null) {
                v10_0 = v12_1;
            } else {
                v10_0 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.DefaultCopy;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-791605182, v7_0, -1, "com.yunke.helper.ui.newMain.material.panel.PanelSlimRow (MaterialPanelContent.kt:701)");
            }
            v6_2.startReplaceableGroup(733328855);
            com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v12_4 = androidx.compose.ui.Modifier.Companion;
            int v0_3 = androidx.compose.ui.Alignment.Companion;
            kotlin.jvm.functions.Function2 v11_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v0_3.getTopStart(), 0, v6_2, 0);
            v6_2.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.Composer v15_2 = ((androidx.compose.ui.unit.Density) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_6 = ((androidx.compose.ui.unit.LayoutDirection) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v14_4 = ((androidx.compose.ui.platform.ViewConfiguration) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v34 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Alignment$Companion v77_1 = v0_3;
            int v0_4 = v34.getConstructor();
            androidx.compose.ui.Modifier v2_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_4);
            if (v6_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6_2.startReusableNode();
            if (!v6_2.getInserting()) {
                v6_2.useNode();
            } else {
                v6_2.createNode(v0_4);
            }
            v6_2.disableReusing();
            int v0_5 = androidx.compose.runtime.Updater.constructor-impl(v6_2);
            androidx.compose.runtime.Updater.set-impl(v0_5, v11_3, v34.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_5, v15_2, v34.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_5, v13_6, v34.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_5, v14_4, v34.getSetViewConfiguration());
            v6_2.enableReusing();
            v2_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_2)), v6_2, Integer.valueOf(0));
            v6_2.startReplaceableGroup(2058660585);
            int v0_11 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v1_2 = com.yunke.helper.compose.theme.AppColors.a;
            kotlin.jvm.functions.Function0 v7_9 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v12_4, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4620130267728707584)), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_11.fd()), 0, v1_2.r2(), v1_2.r2(), 4, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_11.fd())), v1_2.q2(), 0, 2, 0), p74, v6_2, ((v7_0 >> 9) & 112)), v0_11.dd(), v0_11.ed(), v0_11.dd(), v0_11.cd());
            kotlin.jvm.functions.Function2 v11_8 = v77_1.getCenterVertically();
            int v13_11 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.platform.ViewConfiguration v14_11 = v13_11.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)));
            v6_2.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier$Companion v3_8 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v14_11, v11_8, v6_2, 54);
            v6_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.platform.ViewConfiguration v14_14 = ((androidx.compose.ui.unit.Density) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function2 v11_12 = ((androidx.compose.ui.unit.LayoutDirection) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.Composer v15_9 = ((androidx.compose.ui.platform.ViewConfiguration) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            com.yunke.helper.compose.theme.AppDimensions v35 = v0_11;
            int v0_12 = v34.getConstructor();
            kotlin.jvm.functions.Function0 v7_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_9);
            if (v6_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6_2.startReusableNode();
            if (!v6_2.getInserting()) {
                v6_2.useNode();
            } else {
                v6_2.createNode(v0_12);
            }
            v6_2.disableReusing();
            int v0_13 = androidx.compose.runtime.Updater.constructor-impl(v6_2);
            com.yunke.helper.compose.theme.AppColors v36 = v1_2;
            androidx.compose.runtime.Updater.set-impl(v0_13, v3_8, v34.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_13, v14_14, v34.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_13, v11_12, v34.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_13, v15_9, v34.getSetViewConfiguration());
            v6_2.enableReusing();
            v7_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_2)), v6_2, Integer.valueOf(0));
            v6_2.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function0 v7_11 = v13_11;
            kotlin.jvm.functions.Function2 v11_14 = androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v12_4, 1065353216, 0, 2, 0);
            v6_2.startReplaceableGroup(-483455358);
            int v13_15 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v7_11.getTop(), v77_1.getStart(), v6_2, 0);
            v6_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.platform.ViewConfiguration v14_19 = ((androidx.compose.ui.unit.Density) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v15_13 = ((androidx.compose.ui.unit.LayoutDirection) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v1_11 = ((androidx.compose.ui.platform.ViewConfiguration) v6_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier$Companion v3_10 = v34.getConstructor();
            kotlin.jvm.functions.Function2 v11_15 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_14);
            if (v6_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6_2.startReusableNode();
            if (!v6_2.getInserting()) {
                v6_2.useNode();
            } else {
                v6_2.createNode(v3_10);
            }
            int v1_15;
            v6_2.disableReusing();
            androidx.compose.ui.Modifier$Companion v3_11 = androidx.compose.runtime.Updater.constructor-impl(v6_2);
            androidx.compose.runtime.Updater.set-impl(v3_11, v13_15, v34.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_11, v14_19, v34.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_11, v15_13, v34.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_11, v1_11, v34.getSetViewConfiguration());
            v6_2.enableReusing();
            v11_15.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_2)), v6_2, Integer.valueOf(0));
            v6_2.startReplaceableGroup(2058660585);
            int v0_24 = v9_1;
            int v1_14 = androidx.compose.ui.text.style.TextOverflow.Companion;
            androidx.compose.ui.Modifier$Companion v3_13 = v12_4;
            kotlin.jvm.functions.Function2 v30_1 = v6_2;
            int v6_3 = v10_0;
            androidx.compose.material3.TextKt.Text--4IGK_g(p70.t(), 0, 0, v35.id(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, v1_14.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelTitleBrush, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0), v30_1, 199680, 1575984, 55254);
            v9_0 = v30_1;
            v9_0.startReplaceableGroup(2111755191);
            if (p70.s().length() <= 0) {
                v1_15 = 6;
            } else {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_13, v35.gd()), v9_0, 6);
                kotlin.jvm.functions.Function2 v30_2 = v9_0;
                v1_15 = 6;
                androidx.compose.material3.TextKt.Text--4IGK_g(p70.s(), 0, v36.C1(), v35.hd(), 0, 0, 0, 0, 0, 0, 0, v1_14.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, v30_2, 3456, 3120, 120818);
                v9_0 = v30_2;
            }
            v9_0.endReplaceableGroup();
            v9_0.endReplaceableGroup();
            v9_0.endNode();
            v9_0.endReplaceableGroup();
            v9_0.endReplaceableGroup();
            if (!p71) {
                v12_2 = p70;
                v9_0.startReplaceableGroup(2111756165);
                kotlin.jvm.functions.Function0 v7_12 = v7_11.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)));
                v9_0.startReplaceableGroup(693286680);
                int v1_16 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v7_12, v77_1.getTop(), v9_0, v1_15);
                v9_0.startReplaceableGroup(-1323940314);
                kotlin.jvm.functions.Function0 v7_16 = ((androidx.compose.ui.unit.Density) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v13_26 = ((androidx.compose.ui.unit.LayoutDirection) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                androidx.compose.ui.platform.ViewConfiguration v14_22 = ((androidx.compose.ui.platform.ViewConfiguration) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.runtime.Composer v15_18 = v34.getConstructor();
                kotlin.jvm.functions.Function3 v10_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_13);
                if (v9_0.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v9_0.startReusableNode();
                if (!v9_0.getInserting()) {
                    v9_0.useNode();
                } else {
                    v9_0.createNode(v15_18);
                }
                v9_0.disableReusing();
                androidx.compose.runtime.Composer v15_19 = androidx.compose.runtime.Updater.constructor-impl(v9_0);
                androidx.compose.runtime.Updater.set-impl(v15_19, v1_16, v34.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v15_19, v7_16, v34.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v15_19, v13_26, v34.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v15_19, v14_22, v34.getSetViewConfiguration());
                v9_0.enableReusing();
                v10_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_0)), v9_0, Integer.valueOf(0));
                v9_0.startReplaceableGroup(2058660585);
                v9_0.startReplaceableGroup(1618982084);
                int v1_26 = ((v9_0.changed(v0_24) | v9_0.changed(p70)) | v9_0.changed(p73));
                kotlin.jvm.functions.Function0 v7_20 = v9_0.rememberedValue();
                if ((v1_26 != 0) || (v7_20 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v7_20 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSlimRow$1$1$4$1$1(v0_24, p70, p73);
                    v9_0.updateRememberedValue(v7_20);
                }
                v9_0.endReplaceableGroup();
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelRowBtn(2131231637, ((kotlin.jvm.functions.Function0) v7_20), v9_0, 0);
                v9_0.startReplaceableGroup(511388516);
                int v1_32 = (v9_0.changed(v6_3) | v9_0.changed(p70));
                kotlin.jvm.functions.Function0 v7_24 = v9_0.rememberedValue();
                if ((v1_32 != 0) || (v7_24 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v7_24 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSlimRow$1$1$4$2$1(v6_3, p70);
                    v9_0.updateRememberedValue(v7_24);
                }
                v9_0.endReplaceableGroup();
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelRowBtn(2131231633, ((kotlin.jvm.functions.Function0) v7_24), v9_0, 0);
                v9_0.endReplaceableGroup();
                v9_0.endNode();
                v9_0.endReplaceableGroup();
                v9_0.endReplaceableGroup();
                v9_0.endReplaceableGroup();
            } else {
                v9_0.startReplaceableGroup(2111755833);
                v9_0.startReplaceableGroup(2111755851);
                if (p72) {
                    v12_2 = p70;
                } else {
                    v9_0.startReplaceableGroup(511388516);
                    v12_2 = p70;
                    int v1_39 = (v9_0.changed(p70) | v9_0.changed(p73));
                    kotlin.jvm.functions.Function0 v7_28 = v9_0.rememberedValue();
                    if ((v1_39 != 0) || (v7_28 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                        v7_28 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSlimRow$1$1$2$1(p70, p73);
                        v9_0.updateRememberedValue(v7_28);
                    }
                    v9_0.endReplaceableGroup();
                    com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelRowBtn(2131231639, ((kotlin.jvm.functions.Function0) v7_28), v9_0, 0);
                }
                v9_0.endReplaceableGroup();
                v9_0.startReplaceableGroup(511388516);
                int v1_44 = (v9_0.changed(v6_3) | v9_0.changed(v12_2));
                kotlin.jvm.functions.Function0 v7_32 = v9_0.rememberedValue();
                if ((v1_44 != 0) || (v7_32 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v7_32 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSlimRow$1$1$3$1(v6_3, v12_2);
                    v9_0.updateRememberedValue(v7_32);
                }
                v9_0.endReplaceableGroup();
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelRowBtn(2131231633, ((kotlin.jvm.functions.Function0) v7_32), v9_0, 0);
                v9_0.endReplaceableGroup();
            }
            v9_0.endReplaceableGroup();
            v9_0.endNode();
            v9_0.endReplaceableGroup();
            v9_0.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSourceBadge(v12_2.r(), androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v3_13, v77_1.getTopEnd()), v9_0, 0, 0);
            v9_0.endReplaceableGroup();
            v9_0.endNode();
            v9_0.endReplaceableGroup();
            v9_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v7_1 = v6_3;
            v6_0 = v0_24;
        }
        kotlin.jvm.functions.Function3 v10_10 = v9_0.endRestartGroup();
        if (v10_10 != null) {
            v10_10.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSlimRow$2(v12_2, p71, p72, p73, p74, v6_0, v7_1, p78, p79));
            return;
        } else {
            return;
        }
    }

    public static final void PanelSourceBadge(com.yunke.helper.ui.newMain.material.model.MaterialSource p11, androidx.compose.ui.Modifier p12, androidx.compose.runtime.Composer p13, int p14, int p15)
    {
        boolean v13_3;
        androidx.compose.runtime.Composer v8 = p13.startRestartGroup(-1044410000);
        if ((p15 & 1) == 0) {
            if ((p14 & 14) != 0) {
                v13_3 = p14;
            } else {
                boolean v13_2;
                if (!v8.changed(p11)) {
                    v13_2 = 2;
                } else {
                    v13_2 = 4;
                }
                v13_3 = (v13_2 | p14);
            }
        } else {
            v13_3 = (p14 | 6);
        }
        int v2_0 = (p15 & 2);
        if (v2_0 == 0) {
            if ((p14 & 112) == 0) {
                androidx.compose.ui.Modifier v3_2;
                if (!v8.changed(p12)) {
                    v3_2 = 16;
                } else {
                    v3_2 = 32;
                }
                v13_3 |= v3_2;
            }
        } else {
            v13_3 |= 48;
        }
        if (((v13_3 & 91) == 18) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
            boolean v13_16 = v8.endRestartGroup();
            if (v13_16) {
                v13_16.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSourceBadge$2(p11, p12, p14, p15));
                return;
            }
        } else {
            if (v2_0 != 0) {
                p12 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1044410000, p14, -1, "com.yunke.helper.ui.newMain.material.panel.PanelSourceBadge (MaterialPanelContent.kt:792)");
            }
            if (p11 != null) {
                boolean v13_11;
                boolean v13_10 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$WhenMappings.a[p11.ordinal()];
                if (v13_10 == 1) {
                    v13_11 = 2131231605;
                } else {
                    if (v13_10 != 2) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        v13_11 = 2131231606;
                    }
                }
                boolean v13_12 = com.yunke.helper.compose.theme.AppDimensions.a;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v13_11, v8, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(p12, v13_12.Qa(), v13_12.Pa()), 0, 0, 0, 0, v8, 56, 120);
                if (!androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                } else {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                boolean v13_18 = v8.endRestartGroup();
                if (v13_18) {
                    v13_18.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelSourceBadge$1(p11, p12, p14, p15));
                    return;
                }
            }
        }
        return;
    }

    private static final void PanelTabHeader(com.yunke.helper.ui.newMain.material.model.MaterialViewType p29, boolean p30, kotlin.jvm.functions.Function0 p31, androidx.compose.runtime.Composer p32, int p33)
    {
        int v3_0;
        kotlin.jvm.functions.Function0 v4_5 = p31;
        androidx.compose.runtime.Composer v12 = p32.startRestartGroup(886527921);
        if ((p33 & 14) != 0) {
            v3_0 = p33;
        } else {
            int v3_2;
            if (!v12.changed(p29)) {
                v3_2 = 2;
            } else {
                v3_2 = 4;
            }
            v3_0 = (v3_2 | p33);
        }
        if ((p33 & 112) == 0) {
            androidx.compose.runtime.Composer v5_10;
            if (!v12.changed(p30)) {
                v5_10 = 16;
            } else {
                v5_10 = 32;
            }
            v3_0 |= v5_10;
        }
        if ((p33 & 896) == 0) {
            androidx.compose.runtime.Composer v5_21;
            if (!v12.changedInstance(p31)) {
                v5_21 = 128;
            } else {
                v5_21 = 256;
            }
            v3_0 |= v5_21;
        }
        if (((v3_0 & 731) == 146) && (v12.getSkipping())) {
            v12.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(886527921, v3_0, -1, "com.yunke.helper.ui.newMain.material.panel.PanelTabHeader (MaterialPanelContent.kt:171)");
            }
            int v14_3 = androidx.compose.ui.Modifier.Companion;
            int v9_24 = com.yunke.helper.compose.theme.AppDimensions.a;
            Integer v7_18 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14_3, 0, 1, 0), v9_24.Uc());
            int v10_14 = androidx.compose.ui.Alignment.Companion;
            int v11_15 = v10_14.getCenterVertically();
            v12.startReplaceableGroup(693286680);
            com.yunke.helper.compose.theme.AppColors v15_6 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Modifier v2_50 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v15_6.getStart(), v11_15, v12, 48);
            v12.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function2 v13_20 = ((androidx.compose.ui.unit.Density) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v5_30 = ((androidx.compose.ui.unit.LayoutDirection) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.foundation.shape.RoundedCornerShape v6_26 = ((androidx.compose.ui.platform.ViewConfiguration) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            boolean v19_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_21 = v19_2.getConstructor();
            Integer v7_22 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_18);
            if (v12.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12.startReusableNode();
            if (!v12.getInserting()) {
                v12.useNode();
            } else {
                v12.createNode(v11_21);
            }
            v12.disableReusing();
            int v11_0 = androidx.compose.runtime.Updater.constructor-impl(v12);
            androidx.compose.runtime.Updater.set-impl(v11_0, v2_50, v19_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_0, v13_20, v19_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_0, v5_30, v19_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_0, v6_26, v19_2.getSetViewConfiguration());
            v12.enableReusing();
            v7_22.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12)), v12, Integer.valueOf(0));
            v12.startReplaceableGroup(2058660585);
            androidx.compose.foundation.shape.RoundedCornerShape v6_0 = v15_6;
            Integer v7_0 = androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v14_3, 1065353216, 0, 2, 0);
            v12.startReplaceableGroup(733328855);
            int v11_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v10_14.getTopStart(), 0, v12, 0);
            v12.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function2 v13_4 = ((androidx.compose.ui.unit.Density) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.compose.theme.AppColors v15_4 = ((androidx.compose.ui.unit.LayoutDirection) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.Composer v5_4 = ((androidx.compose.ui.platform.ViewConfiguration) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function0 v4_2 = v19_2.getConstructor();
            Integer v7_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_0);
            if (v12.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12.startReusableNode();
            if (!v12.getInserting()) {
                v12.useNode();
            } else {
                v12.createNode(v4_2);
            }
            v12.disableReusing();
            kotlin.jvm.functions.Function0 v4_3 = androidx.compose.runtime.Updater.constructor-impl(v12);
            androidx.compose.runtime.Updater.set-impl(v4_3, v11_2, v19_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v4_3, v13_4, v19_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v4_3, v15_4, v19_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v4_3, v5_4, v19_2.getSetViewConfiguration());
            v12.enableReusing();
            v7_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12)), v12, Integer.valueOf(0));
            v12.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function0 v4_8 = androidx.compose.foundation.ScrollKt.horizontalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14_3, 0, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v12, 0, 1), 0, 0, 0, 14, 0);
            androidx.compose.runtime.Composer v5_9 = v6_0.spacedBy-0680j_4(v9_24.qd());
            androidx.compose.foundation.shape.RoundedCornerShape v6_1 = v10_14.getCenterVertically();
            v12.startReplaceableGroup(693286680);
            androidx.compose.runtime.Composer v5_11 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v5_9, v6_1, v12, 54);
            v12.startReplaceableGroup(-1323940314);
            androidx.compose.foundation.shape.RoundedCornerShape v6_4 = ((androidx.compose.ui.unit.Density) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            Integer v7_7 = ((androidx.compose.ui.unit.LayoutDirection) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_0 = v19_2.getConstructor();
            kotlin.jvm.functions.Function0 v4_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_8);
            if (v12.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12.startReusableNode();
            if (!v12.getInserting()) {
                v12.useNode();
            } else {
                v12.createNode(v10_0);
            }
            v12.disableReusing();
            int v10_1 = androidx.compose.runtime.Updater.constructor-impl(v12);
            androidx.compose.runtime.Updater.set-impl(v10_1, v5_11, v19_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v6_4, v19_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v7_7, v19_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v9_2, v19_2.getSetViewConfiguration());
            v12.enableReusing();
            v4_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12)), v12, Integer.valueOf(0));
            v12.startReplaceableGroup(2058660585);
            v12.startReplaceableGroup(2045028773);
            kotlin.jvm.functions.Function0 v4_12 = com.yunke.helper.ui.newMain.material.model.MaterialViewType.values();
            androidx.compose.runtime.Composer v5_19 = v4_12.length;
            androidx.compose.foundation.shape.RoundedCornerShape v6_6 = 0;
            while (v6_6 < v5_19) {
                int v10_15;
                Integer v7_20 = v4_12[v6_6];
                int v9_27 = v7_20.c();
                if (p29 != v7_20) {
                    v10_15 = 0;
                } else {
                    v10_15 = 1;
                }
                v12.startReplaceableGroup(1157296644);
                int v11_17 = v12.changed(v7_20);
                kotlin.jvm.functions.Function2 v13_13 = v12.rememberedValue();
                if ((v11_17 != 0) || (v13_13 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v13_13 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelTabHeader$1$1$1$1$1$1(v7_20);
                    v12.updateRememberedValue(v13_13);
                }
                v12.endReplaceableGroup();
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelTabItem(v9_27, v10_15, ((kotlin.jvm.functions.Function0) v13_13), v12, 0);
                v6_6++;
            }
            v12.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v4_13 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.runtime.Composer v5_20 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_13, v5_20.pd()), v12, 6);
            v12.endReplaceableGroup();
            v12.endNode();
            v12.endReplaceableGroup();
            v12.endReplaceableGroup();
            androidx.compose.foundation.shape.RoundedCornerShape v6_9 = androidx.compose.ui.Alignment.Companion;
            com.yunke.helper.compose.theme.AppColors v15_5 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v4_13, v6_9.getCenterEnd()), 0, 1, 0), v5_20.pd()), androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(androidx.compose.ui.graphics.Color.Companion.getTransparent-0d7_KjU()), androidx.compose.ui.graphics.Color.box-impl(v15_5.l2())})), 0, 0, 0, 14, 0), 0, 0, 6, 0), v12, 0);
            v12.endReplaceableGroup();
            v12.endNode();
            v12.endReplaceableGroup();
            v12.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_13, v5_20.Wc()), v12, 6);
            v12.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v2_24 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_9.getTopStart(), 0, v12, 0);
            v12.startReplaceableGroup(-1323940314);
            int v9_12 = ((androidx.compose.ui.unit.Density) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_5 = ((androidx.compose.ui.unit.LayoutDirection) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_9 = ((androidx.compose.ui.platform.ViewConfiguration) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v16_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v14_0 = v16_1.getConstructor();
            kotlin.jvm.functions.Function2 v13_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_13);
            if (v12.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12.startReusableNode();
            if (!v12.getInserting()) {
                v12.useNode();
            } else {
                v12.createNode(v14_0);
            }
            Integer v7_11;
            v12.disableReusing();
            int v14_1 = androidx.compose.runtime.Updater.constructor-impl(v12);
            androidx.compose.runtime.Updater.set-impl(v14_1, v2_24, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_1, v9_12, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_1, v10_5, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_1, v11_9, v16_1.getSetViewConfiguration());
            v12.enableReusing();
            v13_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12)), v12, Integer.valueOf(0));
            v12.startReplaceableGroup(2058660585);
            if (!p30) {
                v7_11 = 2131231635;
            } else {
                v7_11 = 2131231636;
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelHeaderIcon-uFdPcIQ(v7_11, 0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelTabHeader$1$2$1.a, v12, 384, 2);
            v12.startReplaceableGroup(954541368);
            if (p30) {
                androidx.compose.ui.Modifier v2_35 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v4_13, v6_9.getTopEnd()), v5_20.Ic()), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), v15_5.G0(), 0, 2, 0);
                androidx.compose.foundation.shape.RoundedCornerShape v6_12 = v6_9.getCenter();
                v12.startReplaceableGroup(733328855);
                androidx.compose.foundation.shape.RoundedCornerShape v6_13 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_12, 0, v12, 6);
                v12.startReplaceableGroup(-1323940314);
                Integer v7_15 = ((androidx.compose.ui.unit.Density) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v9_22 = ((androidx.compose.ui.unit.LayoutDirection) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v10_10 = ((androidx.compose.ui.platform.ViewConfiguration) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v11_11 = v16_1.getConstructor();
                androidx.compose.ui.Modifier v2_37 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_35);
                if (v12.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v12.startReusableNode();
                if (!v12.getInserting()) {
                    v12.useNode();
                } else {
                    v12.createNode(v11_11);
                }
                v12.disableReusing();
                int v11_12 = androidx.compose.runtime.Updater.constructor-impl(v12);
                androidx.compose.runtime.Updater.set-impl(v11_12, v6_13, v16_1.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v11_12, v7_15, v16_1.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v11_12, v9_22, v16_1.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v11_12, v10_10, v16_1.getSetViewConfiguration());
                v12.enableReusing();
                v2_37.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12)), v12, Integer.valueOf(0));
                v12.startReplaceableGroup(2058660585);
                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v4_13, 0, 1, 0), v5_20.Hc()), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), v15_5.J1(), 0, 2, 0), v12, 0);
                v12.endReplaceableGroup();
                v12.endNode();
                v12.endReplaceableGroup();
                v12.endReplaceableGroup();
            }
            v12.endReplaceableGroup();
            v12.endReplaceableGroup();
            v12.endNode();
            v12.endReplaceableGroup();
            v12.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_13, v5_20.Wc()), v12, 6);
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelHeaderIcon-uFdPcIQ(2131231640, 0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelTabHeader$1$3.a, v12, 384, 2);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_13, v5_20.Wc()), v12, 6);
            v4_5 = p31;
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelHeaderIcon-uFdPcIQ(2131231632, 0, p31, v12, (v3_0 & 896), 2);
            v12.endReplaceableGroup();
            v12.endNode();
            v12.endReplaceableGroup();
            v12.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.ui.Modifier v2_48 = v12.endRestartGroup();
        if (v2_48 != null) {
            v2_48.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelTabHeader$2(p29, p30, v4_5, p33));
            return;
        } else {
            return;
        }
    }

    private static final void PanelTabItem(String p31, boolean p32, kotlin.jvm.functions.Function0 p33, androidx.compose.runtime.Composer p34, int p35)
    {
        androidx.compose.ui.Modifier v6_0;
        androidx.compose.foundation.shape.RoundedCornerShape v5_3 = p34.startRestartGroup(1767576396);
        if ((p35 & 14) != 0) {
            v6_0 = p35;
        } else {
            androidx.compose.ui.Modifier v6_2;
            if (!v5_3.changed(p31)) {
                v6_2 = 2;
            } else {
                v6_2 = 4;
            }
            v6_0 = (v6_2 | p35);
        }
        if ((p35 & 112) == 0) {
            androidx.compose.ui.graphics.Brush v7_6;
            if (!v5_3.changed(p32)) {
                v7_6 = 16;
            } else {
                v7_6 = 32;
            }
            v6_0 |= v7_6;
        }
        if ((p35 & 896) == 0) {
            androidx.compose.ui.graphics.Brush v7_9;
            if (!v5_3.changedInstance(p33)) {
                v7_9 = 128;
            } else {
                v7_9 = 256;
            }
            v6_0 |= v7_9;
        }
        if (((v6_0 & 731) == 146) && (v5_3.getSkipping())) {
            v5_3.skipToGroupEnd();
            boolean v2_2 = p32;
            int v1_2 = v5_3;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1767576396, v6_0, -1, "com.yunke.helper.ui.newMain.material.panel.PanelTabItem (MaterialPanelContent.kt:262)");
            }
            int v4_7 = androidx.compose.ui.Modifier.Companion;
            int v11_0 = 0;
            androidx.compose.ui.graphics.Brush v7_18 = androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v4_7, p33, v5_3, (((v6_0 >> 3) & 112) | 6)), 0, 1, 0);
            androidx.compose.ui.Alignment$Companion v25 = androidx.compose.ui.Alignment.Companion;
            int v9_7 = v25.getCenter();
            v5_3.startReplaceableGroup(733328855);
            androidx.compose.foundation.shape.RoundedCornerShape v8_11 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v9_7, 0, v5_3, 6);
            v5_3.startReplaceableGroup(-1323940314);
            int v9_11 = ((androidx.compose.ui.unit.Density) v5_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v12_5 = ((androidx.compose.ui.unit.LayoutDirection) v5_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.foundation.layout.BoxScopeInstance v13_5 = ((androidx.compose.ui.platform.ViewConfiguration) v5_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function0 v14_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v15_3 = v14_1.getConstructor();
            androidx.compose.ui.graphics.Brush v7_19 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_18);
            if (v5_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_3.startReusableNode();
            if (!v5_3.getInserting()) {
                v5_3.useNode();
            } else {
                v5_3.createNode(v15_3);
            }
            v5_3.disableReusing();
            int v15_0 = androidx.compose.runtime.Updater.constructor-impl(v5_3);
            androidx.compose.runtime.Updater.set-impl(v15_0, v8_11, v14_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_0, v9_11, v14_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_0, v12_5, v14_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_0, v13_5, v14_1.getSetViewConfiguration());
            v5_3.enableReusing();
            v7_19.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_3)), v5_3, Integer.valueOf(0));
            v5_3.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.shape.RoundedCornerShape v8_5 = v4_7;
            int v21 = v5_3;
            int v4_0 = v26.rd();
            if (p32) {
                v11_0 = androidx.compose.ui.text.font.FontWeight.Companion.getMedium();
            }
            int v9_3;
            int v9_2 = com.yunke.helper.compose.theme.AppColors.a;
            if (!p32) {
                v9_3 = v9_2.a2();
            } else {
                v9_3 = v9_2.A3();
            }
            kotlin.jvm.functions.Function0 v29 = v8_5;
            androidx.compose.material3.TextKt.Text--4IGK_g(p31, 0, v9_3, v4_0, 0, v11_0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, v21, ((v6_0 & 14) | 3072), 3072, 122834);
            v1_2 = v21;
            v1_2.startReplaceableGroup(-1635786583);
            v2_2 = p32;
            if (p32) {
                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v29, v25.getBottomCenter()), v26.yb()), v26.xb()), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50)), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelIndicatorBrush, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50), 0, 4, 0), v1_2, 0);
            }
            v1_2.endReplaceableGroup();
            v1_2.endReplaceableGroup();
            v1_2.endNode();
            v1_2.endReplaceableGroup();
            v1_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        int v1_3 = v1_2.endRestartGroup();
        if (v1_3 != 0) {
            v1_3.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelTabItem$2(p31, v2_2, p33, p35));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewEmpty(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(686295174);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(686295174, p4, -1, "com.yunke.helper.ui.newMain.material.panel.PreviewEmpty (MaterialPanelContent.kt:1331)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewStage(com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-14$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PreviewEmpty$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewExpandedChat(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-890446690);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-890446690, p4, -1, "com.yunke.helper.ui.newMain.material.panel.PreviewExpandedChat (MaterialPanelContent.kt:1307)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewStage(com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-10$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PreviewExpandedChat$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewExpandedChatNoKeywords(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(1238655689);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1238655689, p4, -1, "com.yunke.helper.ui.newMain.material.panel.PreviewExpandedChatNoKeywords (MaterialPanelContent.kt:1337)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewStage(com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-15$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PreviewExpandedChatNoKeywords$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewExpandedMoments(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-337739277);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-337739277, p4, -1, "com.yunke.helper.ui.newMain.material.panel.PreviewExpandedMoments (MaterialPanelContent.kt:1313)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewStage(com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-11$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PreviewExpandedMoments$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewList(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-629666229);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-629666229, p4, -1, "com.yunke.helper.ui.newMain.material.panel.PreviewList (MaterialPanelContent.kt:1301)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewStage(com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-9$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PreviewList$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewSearchEmpty(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(1556435262);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1556435262, p4, -1, "com.yunke.helper.ui.newMain.material.panel.PreviewSearchEmpty (MaterialPanelContent.kt:1325)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewStage(com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-13$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PreviewSearchEmpty$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewSearchHint(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-1754207172);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1754207172, p4, -1, "com.yunke.helper.ui.newMain.material.panel.PreviewSearchHint (MaterialPanelContent.kt:1319)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewStage(com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-12$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PreviewSearchHint$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewStage(kotlin.jvm.functions.Function2 p10, androidx.compose.runtime.Composer p11, int p12)
    {
        int v1_1;
        androidx.compose.runtime.ScopeUpdateScope v11_2 = p11.startRestartGroup(1705525255);
        if ((p12 & 14) != 0) {
            v1_1 = p12;
        } else {
            int v1_0;
            if (!v11_2.changedInstance(p10)) {
                v1_0 = 2;
            } else {
                v1_0 = 4;
            }
            v1_1 = (v1_0 | p12);
        }
        if (((v1_1 & 11) == 2) && (v11_2.getSkipping())) {
            v11_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1705525255, v1_1, -1, "com.yunke.helper.ui.newMain.material.panel.PreviewStage (MaterialPanelContent.kt:1125)");
            }
            boolean v0_8 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.graphics.ColorKt.Color(4293783021), 0, 2, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)), 1, 0);
            androidx.compose.runtime.SkippableUpdater v2_11 = androidx.compose.ui.Alignment.Companion.getCenter();
            v11_2.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v2_12 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_11, 0, v11_2, 6);
            v11_2.startReplaceableGroup(-1323940314);
            Integer v3_9 = ((androidx.compose.ui.unit.Density) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v5_4 = ((androidx.compose.ui.unit.LayoutDirection) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v7_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v8_1 = v7_1.getConstructor();
            boolean v0_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_8);
            if (v11_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_2.startReusableNode();
            if (!v11_2.getInserting()) {
                v11_2.useNode();
            } else {
                v11_2.createNode(v8_1);
            }
            v11_2.disableReusing();
            androidx.compose.runtime.Composer v8_2 = androidx.compose.runtime.Updater.constructor-impl(v11_2);
            androidx.compose.runtime.Updater.set-impl(v8_2, v2_12, v7_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_2, v3_9, v7_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_2, v5_4, v7_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_2, v6_2, v7_1.getSetViewConfiguration());
            v11_2.enableReusing();
            v0_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_2)), v11_2, Integer.valueOf(0));
            v11_2.startReplaceableGroup(2058660585);
            p10.invoke(v11_2, Integer.valueOf((v1_1 & 14)));
            v11_2.endReplaceableGroup();
            v11_2.endNode();
            v11_2.endReplaceableGroup();
            v11_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v11_1 = v11_2.endRestartGroup();
        if (v11_1 != null) {
            v11_1.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PreviewStage$2(p10, p12));
            return;
        } else {
            return;
        }
    }

    private static final void StateEmpty(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(1054462237);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1054462237, p4, -1, "com.yunke.helper.ui.newMain.material.panel.StateEmpty (MaterialPanelContent.kt:1290)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelPreviewShell(com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-8$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$StateEmpty$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void StateExpandedChat(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-2068083673);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2068083673, p4, -1, "com.yunke.helper.ui.newMain.material.panel.StateExpandedChat (MaterialPanelContent.kt:1226)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelPreviewShell(com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-3$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$StateExpandedChat$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void StateExpandedChatNoKeywords(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-1632109806);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1632109806, p4, -1, "com.yunke.helper.ui.newMain.material.panel.StateExpandedChatNoKeywords (MaterialPanelContent.kt:1242)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelPreviewShell(com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-4$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$StateExpandedChatNoKeywords$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void StateExpandedMoments(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-2028226102);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2028226102, p4, -1, "com.yunke.helper.ui.newMain.material.panel.StateExpandedMoments (MaterialPanelContent.kt:1258)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelPreviewShell(com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-5$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$StateExpandedMoments$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void StateList(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-479242540);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-479242540, p4, -1, "com.yunke.helper.ui.newMain.material.panel.StateList (MaterialPanelContent.kt:1211)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelPreviewShell(com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-2$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$StateList$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void StateSearchEmpty(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-1945236331);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1945236331, p4, -1, "com.yunke.helper.ui.newMain.material.panel.StateSearchEmpty (MaterialPanelContent.kt:1282)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelPreviewShell(com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-7$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$StateSearchEmpty$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void StateSearchHint(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-620238331);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-620238331, p4, -1, "com.yunke.helper.ui.newMain.material.panel.StateSearchHint (MaterialPanelContent.kt:1274)");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelPreviewShell(com.yunke.helper.ui.newMain.material.panel.ComposableSingletons$MaterialPanelContentKt.INSTANCE.getLambda-6$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$StateSearchHint$1(p4));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$PanelBody(boolean p0, String p1, boolean p2, boolean p3, com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p4, Integer p5, kotlin.jvm.functions.Function0 p6, androidx.compose.runtime.Composer p7, int p8)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelBody(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static final synthetic void access$PanelBodyCard-if577FI(float p0, float p1, androidx.compose.ui.graphics.Brush p2, kotlin.jvm.functions.Function3 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelBodyCard-if577FI(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$PanelBrowseEmpty(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelBrowseEmpty(p0, p1);
        return;
    }

    public static final synthetic void access$PanelFilterCard(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelFilterCard(p0, p1, p2);
        return;
    }

    public static final synthetic void access$PanelFilterChip(String p0, boolean p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelFilterChip(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$PanelGroupHeaderRow(String p0, Integer p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelGroupHeaderRow(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$PanelList(androidx.paging.compose.LazyPagingItems p0, boolean p1, boolean p2, com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p3, Integer p4, kotlin.jvm.functions.Function0 p5, androidx.compose.runtime.Composer p6, int p7)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelList(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final synthetic void access$PanelListFlow(kotlinx.coroutines.flow.Flow p0, String p1, boolean p2, boolean p3, com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p4, Integer p5, kotlin.jvm.functions.Function0 p6, androidx.compose.runtime.Composer p7, int p8)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelListFlow(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static final synthetic void access$PanelPreviewShell(kotlin.jvm.functions.Function2 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelPreviewShell(p0, p1, p2);
        return;
    }

    public static final synthetic void access$PanelRowBtn(int p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelRowBtn(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$PanelRowItem(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p0, boolean p1, boolean p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelRowItem(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$PanelSearchBar(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSearchBar(p0, p1, p2);
        return;
    }

    public static final synthetic void access$PanelSearchHint(String p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSearchHint(p0, p1, p2);
        return;
    }

    public static final synthetic void access$PanelTabHeader(com.yunke.helper.ui.newMain.material.model.MaterialViewType p0, boolean p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelTabHeader(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$PanelTabItem(String p0, boolean p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelTabItem(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$PreviewEmpty(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewEmpty(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewExpandedChat(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewExpandedChat(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewExpandedChatNoKeywords(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewExpandedChatNoKeywords(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewExpandedMoments(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewExpandedMoments(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewList(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewList(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewSearchEmpty(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewSearchEmpty(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewSearchHint(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewSearchHint(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewStage(kotlin.jvm.functions.Function2 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PreviewStage(p0, p1, p2);
        return;
    }

    public static final synthetic void access$StateEmpty(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.StateEmpty(p0, p1);
        return;
    }

    public static final synthetic void access$StateExpandedChat(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.StateExpandedChat(p0, p1);
        return;
    }

    public static final synthetic void access$StateExpandedChatNoKeywords(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.StateExpandedChatNoKeywords(p0, p1);
        return;
    }

    public static final synthetic void access$StateExpandedMoments(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.StateExpandedMoments(p0, p1);
        return;
    }

    public static final synthetic void access$StateList(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.StateList(p0, p1);
        return;
    }

    public static final synthetic void access$StateSearchEmpty(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.StateSearchEmpty(p0, p1);
        return;
    }

    public static final synthetic void access$StateSearchHint(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.StateSearchHint(p0, p1);
        return;
    }

    public static final synthetic kotlin.jvm.functions.Function0 access$getNoOp$p()
    {
        return com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.noOp;
    }

    public static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel access$previewMomentsRow(String p0, com.yunke.helper.ui.newMain.material.model.MaterialSource p1)
    {
        return com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.previewMomentsRow(p0, p1);
    }

    private static final com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel imageMsg(String p10)
    {
        return new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.d, 0, p10, 0, 0, 0, 0, 122, 0);
    }

    private static final com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel previewMomentsRow(String p13, com.yunke.helper.ui.newMain.material.model.MaterialSource p14)
    {
        String v9_2 = new java.util.ArrayList(3);
        String v1_1 = 0;
        while (v1_1 < 3) {
            v9_2.add(new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(""));
            v1_1++;
        }
        return new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel(p13, "国庆活动推广话术", com.yunke.helper.ui.newMain.material.model.MaterialChgTag.a, 0, "#国庆活动", p14, new com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel("国庆活动推广话术", 0, "09-30", "“国庆焕新家正当当时！指定家电国庆专属价，套购满5000减600。旧机回收还能叠加补贴，预约到店更有进店礼。”", v9_2, 0, 34, 0), 0, "国庆焕新家，家电家居一站购，指定家电…", 136, 0);
    }

    private static final com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel previewRow(String p12, com.yunke.helper.ui.newMain.material.model.MaterialSource p13, String p14, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p15, java.util.List p16, java.util.List p17)
    {
        return new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel(p12, "产品功能演示话术", p15, p17, kotlin.collections.CollectionsKt.joinToString$default(p17, "  ", 0, 0, 0, 0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$previewRow$1.a, 30, 0), p13, 0, p16, p14, 64, 0);
    }

    static synthetic com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel previewRow$default(String p6, com.yunke.helper.ui.newMain.material.model.MaterialSource p7, String p8, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p9, java.util.List p10, java.util.List p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p8 = "您好，产品按配置分三档：标准版、专业版与旗舰版，功能覆盖销售全流程";
        }
        if ((p12 & 8) != 0) {
            p9 = 0;
        }
        if ((p12 & 16) != 0) {
            p10 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel[] {com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.textMsg("您好，产品按配置分三档：标准版、专业版与旗舰版，功能覆盖销售全流程，您可以先了解下基础版～"), com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.imageMsg("")}));
        }
        if ((p12 & 32) != 0) {
            p11 = kotlin.collections.CollectionsKt.listOf(new String[] {"产品介绍", "报价"}));
        }
        return com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.previewRow(p6, p7, p8, p9, p10, p11);
    }

    private static final com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel textMsg(String p10)
    {
        return new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c, p10, 0, 0, 0, 0, 0, 124, 0);
    }
}
