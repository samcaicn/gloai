package com.yunke.helper.ui.newMain.aiHosting.screen;
public final class HostingLogSectionKt {
    private static final androidx.compose.ui.text.TextStyle ContentInfoRowTextStyle;
    private static final androidx.compose.ui.graphics.Brush HostingLogCardTopBrush;
    private static final androidx.compose.foundation.shape.RoundedCornerShape HostingLogInnerShape;
    private static final androidx.compose.ui.text.TextStyle LogActionTextStyle;
    private static final androidx.compose.ui.text.TextStyle LogCardTitleTextStyle;
    private static final androidx.compose.ui.text.TextStyle LogDateBigStyle;
    private static final androidx.compose.ui.text.TextStyle LogDateSmallSemiBoldStyle;
    private static final androidx.compose.ui.text.TextStyle LogDateSmallStyle;
    private static final androidx.compose.ui.text.TextStyle LogEmptyTextStyle;
    private static final androidx.compose.ui.text.TextStyle LogInfoMediumBlackStyle;
    private static final androidx.compose.ui.text.TextStyle LogInfoRowMediumTextStyle;
    private static final androidx.compose.ui.text.TextStyle LogInfoRowTextStyle;
    private static final androidx.compose.ui.text.TextStyle LogSentTextStyle;
    private static final androidx.compose.ui.text.TextStyle LogTimeTextStyle;
    private static final long LogTitleLineHeight;
    private static final androidx.compose.ui.text.TextStyle LogTitleTextStyle;
    private static final androidx.compose.ui.text.TextStyle MsgTitleTextStyle;
    private static final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSns PreviewMomentSnsSecond;

    static HostingLogSectionKt()
    {
        com.yunke.helper.compose.theme.AppColors v7 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogCardTopBrush = androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(androidx.compose.ui.graphics.Color.copy-wmQWz5c$default(v7.z(), 1064682127, 0, 0, 0, 14, 0)), androidx.compose.ui.graphics.Color.box-impl(androidx.compose.ui.graphics.Color.copy-wmQWz5c$default(v7.G0(), 1064682127, 0, 0, 0, 14, 0))})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSns v0_6 = com.yunke.helper.compose.theme.AppDimensions.a;
        String v1_5 = androidx.compose.ui.text.font.FontWeight.Companion;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogCardTitleTextStyle = new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.getHostingHomeTitleBrush(), 0, v0_6.Z1(), v1_5.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554418, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogTimeTextStyle = new androidx.compose.ui.text.TextStyle(v7.O3(), v0_6.U1(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194300, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogTitleLineHeight = androidx.compose.ui.unit.TextUnitKt.getSp(20);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogTitleTextStyle = new androidx.compose.ui.text.TextStyle(0, v0_6.i2(), v1_5.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194297, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.MsgTitleTextStyle = new androidx.compose.ui.text.TextStyle(0, v0_6.t1(), v1_5.getNormal(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194297, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogInfoMediumBlackStyle = new androidx.compose.ui.text.TextStyle(v7.O3(), v0_6.t1(), v1_5.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932152, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogInfoRowTextStyle = new androidx.compose.ui.text.TextStyle(v7.F(), v0_6.t1(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194300, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.ContentInfoRowTextStyle = new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.getHostingHomeTitleBrush(), 0, v0_6.t1(), v1_5.getNormal(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554418, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogInfoRowMediumTextStyle = new androidx.compose.ui.text.TextStyle(v7.F(), v0_6.t1(), v1_5.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194296, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogActionTextStyle = new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.getHostingHomeStatusBrush(), 0, v0_6.t1(), v1_5.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554418, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogSentTextStyle = new androidx.compose.ui.text.TextStyle(v7.G(), v0_6.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194300, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogEmptyTextStyle = new androidx.compose.ui.text.TextStyle(v7.B(), v0_6.xg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194300, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogDateBigStyle = new androidx.compose.ui.text.TextStyle(v7.O3(), v0_6.y1(), v1_5.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.unit.TextUnitKt.getSp(18), 0, 0, 0, 0, 0, 4128760, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogDateSmallStyle = new androidx.compose.ui.text.TextStyle(v7.O3(), v0_6.E1(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194300, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogDateSmallSemiBoldStyle = new androidx.compose.ui.text.TextStyle(v7.O3(), v0_6.E1(), v1_5.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194296, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogInnerShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_6.T1());
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.PreviewMomentSnsSecond = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSns(0, "半亩方塘", "转需！2026 秋招内推汇总", "AI智能回复：已转发，感谢分享～");
        return;
    }

    private static final void HostingLogActionText(String p26, kotlin.jvm.functions.Function0 p27, androidx.compose.runtime.Composer p28, int p29, int p30)
    {
        int v3_3;
        long v2_3 = p28.startRestartGroup(-1178376463);
        if ((p30 & 1) == 0) {
            if ((p29 & 14) != 0) {
                v3_3 = p29;
            } else {
                int v3_2;
                if (!v2_3.changed(p26)) {
                    v3_2 = 2;
                } else {
                    v3_2 = 4;
                }
                v3_3 = (p29 | v3_2);
            }
        } else {
            v3_3 = (p29 | 6);
        }
        int v5_0;
        long v4_1 = (p30 & 2);
        if (v4_1 == 0) {
            if ((p29 & 112) != 0) {
                v5_0 = p27;
            } else {
                int v6_1;
                v5_0 = p27;
                if (!v2_3.changedInstance(p27)) {
                    v6_1 = 16;
                } else {
                    v6_1 = 32;
                }
                v3_3 |= v6_1;
            }
        } else {
            v3_3 |= 48;
        }
        if (((v3_3 & 91) == 18) && (v2_3.getSkipping())) {
            v2_3.skipToGroupEnd();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogActionText$1 v21 = v2_3;
        } else {
            long v4_2;
            if (v4_1 == 0) {
                v4_2 = v5_0;
            } else {
                v4_2 = 0;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1178376463, v3_3, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogActionText (HostingLogSection.kt:1107)");
            }
            boolean v1_7;
            v2_3.startReplaceableGroup(-1697666035);
            if (v4_2 == 0) {
                v1_7 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.ui.Modifier.Companion, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 3)), 1, 0);
            } else {
                v1_7 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.ui.Modifier.Companion, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 3)), 1, 0), v4_2, v2_3, ((v3_3 & 112) | 6));
            }
            v2_3.endReplaceableGroup();
            v21 = v2_3;
            int v25 = v4_2;
            androidx.compose.material.TextKt.Text--4IGK_g(p26, v1_7, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getStart-e0LSkKk()), 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogActionTextStyle, v21, (v3_3 & 14), 1572864, 65020);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v5_0 = v25;
        }
        boolean v1_2 = v21.endRestartGroup();
        if (v1_2) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogActionText$1(p26, v5_0, p29, p30));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogAutoGreetingPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-298886425);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-298886425, p4, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogAutoGreetingPreview (HostingLogSection.kt:1423)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTypePreviewCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewRowsOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.e), v3_1, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogAutoGreetingPreview$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogContent(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p55, kotlin.jvm.functions.Function1 p56, androidx.compose.runtime.Composer p57, int p58)
    {
        androidx.compose.ui.graphics.painter.Painter v4_67;
        float v11_10 = p57.startRestartGroup(-565982248);
        if ((p58 & 14) != 0) {
            v4_67 = p58;
        } else {
            androidx.compose.ui.graphics.painter.Painter v4_43;
            if (!v11_10.changed(p55)) {
                v4_43 = 2;
            } else {
                v4_43 = 4;
            }
            v4_67 = (v4_43 | p58);
        }
        if ((p58 & 112) == 0) {
            int v5_57;
            if (!v11_10.changedInstance(p56)) {
                v5_57 = 16;
            } else {
                v5_57 = 32;
            }
            v4_67 |= v5_57;
        }
        if (((v4_67 & 91) == 18) && (v11_10.getSkipping())) {
            v11_10.skipToGroupEnd();
            float v25_4 = v11_10;
            kotlin.Unit v0_34 = v25_4.endRestartGroup();
            if (v0_34 != null) {
                v0_34.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$14(p55, p56, p58));
                return;
            }
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-565982248, v4_67, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogContent (HostingLogSection.kt:602)");
            }
            int v3_96 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogInnerShape;
            switch (com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$WhenMappings.a[p55.R().ordinal()]) {
                case 1:
                    androidx.compose.ui.graphics.painter.Painter v4_87 = v3_96;
                    int v3 = 8;
                    v11_10.startReplaceableGroup(1950663899);
                    if ((p55.H().length() != 0) || ((p55.G().length() != 0) || ((p55.P().length() != 0) || (p55.d0().length() != 0)))) {
                        int v9_24 = androidx.compose.ui.Modifier.Companion;
                        int v7_20 = com.yunke.helper.compose.theme.AppDimensions.a;
                        androidx.compose.ui.graphics.painter.Painter v4_90 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v9_24, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.E(), v4_87), v7_20.R1(), v7_20.S1());
                        v11_10.startReplaceableGroup(-483455358);
                        androidx.compose.foundation.layout.Arrangement v29_0 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
                        androidx.compose.foundation.layout.Arrangement v30_0 = androidx.compose.ui.Alignment.Companion;
                        int v7_24 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v29_0.getTop(), v30_0.getStart(), v11_10, 0);
                        v11_10.startReplaceableGroup(-1323940314);
                        int v10_17 = ((androidx.compose.ui.unit.Density) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                        int v12_14 = ((androidx.compose.ui.unit.LayoutDirection) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                        int v13_17 = ((androidx.compose.ui.platform.ViewConfiguration) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                        androidx.compose.ui.Alignment$Companion v31_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
                        int v14_4 = v31_0.getConstructor();
                        androidx.compose.ui.graphics.painter.Painter v4_91 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_90);
                        if (v11_10.getApplier() == null) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        v11_10.startReusableNode();
                        if (!v11_10.getInserting()) {
                            v11_10.useNode();
                        } else {
                            v11_10.createNode(v14_4);
                        }
                        kotlin.Unit v0_25;
                        v11_10.disableReusing();
                        int v14_5 = androidx.compose.runtime.Updater.constructor-impl(v11_10);
                        androidx.compose.runtime.Updater.set-impl(v14_5, v7_24, v31_0.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.set-impl(v14_5, v10_17, v31_0.getSetDensity());
                        androidx.compose.runtime.Updater.set-impl(v14_5, v12_14, v31_0.getSetLayoutDirection());
                        androidx.compose.runtime.Updater.set-impl(v14_5, v13_17, v31_0.getSetViewConfiguration());
                        v11_10.enableReusing();
                        v4_91.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_10)), v11_10, Integer.valueOf(0));
                        v11_10.startReplaceableGroup(2058660585);
                        v11_10.startReplaceableGroup(-1271157736);
                        if (p55.H().length() <= 0) {
                            v0_25 = v9_24;
                        } else {
                            float v25_5 = v11_10;
                            v0_25 = v9_24;
                            androidx.compose.material.TextKt.Text--4IGK_g(p55.H(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogInfoMediumBlackStyle, v25_5, 0, 1572864, 65534);
                            v11_10 = v25_5;
                            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_25, androidx.compose.ui.unit.Dp.constructor-impl(((float) 3))), v11_10, 6);
                        }
                        v11_10.endReplaceableGroup();
                        v11_10.startReplaceableGroup(-1271157457);
                        if (p55.G().length() > 0) {
                            float v25_6 = v11_10;
                            androidx.compose.material.TextKt.Text--4IGK_g(p55.G(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogInfoRowTextStyle, v25_6, 0, 1572864, 65534);
                            v11_10 = v25_6;
                            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_25, androidx.compose.ui.unit.Dp.constructor-impl(((float) 5))), v11_10, 6);
                        }
                        v11_10.endReplaceableGroup();
                        v11_10.startReplaceableGroup(1950665119);
                        if ((p55.P().length() <= 0) && (p55.d0().length() <= 0)) {
                            v25_4 = v11_10;
                        } else {
                            int v3_49 = v30_0.getCenterVertically();
                            v11_10.startReplaceableGroup(693286680);
                            int v3_50 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v29_0.getStart(), v3_49, v11_10, 48);
                            v11_10.startReplaceableGroup(-1323940314);
                            androidx.compose.ui.graphics.painter.Painter v4_104 = ((androidx.compose.ui.unit.Density) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                            int v5_45 = ((androidx.compose.ui.unit.LayoutDirection) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                            androidx.compose.ui.Modifier v6_61 = ((androidx.compose.ui.platform.ViewConfiguration) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                            int v7_30 = v31_0.getConstructor();
                            int v8_28 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_25);
                            if (v11_10.getApplier() == null) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            v11_10.startReusableNode();
                            if (!v11_10.getInserting()) {
                                v11_10.useNode();
                            } else {
                                v11_10.createNode(v7_30);
                            }
                            v11_10.disableReusing();
                            int v7_31 = androidx.compose.runtime.Updater.constructor-impl(v11_10);
                            androidx.compose.runtime.Updater.set-impl(v7_31, v3_50, v31_0.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.set-impl(v7_31, v4_104, v31_0.getSetDensity());
                            androidx.compose.runtime.Updater.set-impl(v7_31, v5_45, v31_0.getSetLayoutDirection());
                            androidx.compose.runtime.Updater.set-impl(v7_31, v6_61, v31_0.getSetViewConfiguration());
                            v11_10.enableReusing();
                            v8_28.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_10)), v11_10, Integer.valueOf(0));
                            v11_10.startReplaceableGroup(2058660585);
                            v11_10.startReplaceableGroup(733328855);
                            int v3_58 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v30_0.getTopStart(), 0, v11_10, 0);
                            v11_10.startReplaceableGroup(-1323940314);
                            androidx.compose.ui.graphics.painter.Painter v4_108 = ((androidx.compose.ui.unit.Density) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                            int v5_49 = ((androidx.compose.ui.unit.LayoutDirection) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                            androidx.compose.ui.Modifier v6_67 = ((androidx.compose.ui.platform.ViewConfiguration) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                            int v7_32 = v31_0.getConstructor();
                            int v8_29 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_25);
                            if (v11_10.getApplier() == null) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            v11_10.startReusableNode();
                            if (!v11_10.getInserting()) {
                                v11_10.useNode();
                            } else {
                                v11_10.createNode(v7_32);
                            }
                            v11_10.disableReusing();
                            int v7_33 = androidx.compose.runtime.Updater.constructor-impl(v11_10);
                            androidx.compose.runtime.Updater.set-impl(v7_33, v3_58, v31_0.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.set-impl(v7_33, v4_108, v31_0.getSetDensity());
                            androidx.compose.runtime.Updater.set-impl(v7_33, v5_49, v31_0.getSetLayoutDirection());
                            androidx.compose.runtime.Updater.set-impl(v7_33, v6_67, v31_0.getSetViewConfiguration());
                            v11_10.enableReusing();
                            v8_29.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_10)), v11_10, Integer.valueOf(0));
                            v11_10.startReplaceableGroup(2058660585);
                            androidx.compose.ui.graphics.painter.Painter v4_110 = p55.P();
                            if (v4_110.length() == 0) {
                                v4_110 = p55.d0();
                            }
                            com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialNetImage(v4_110, androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_25, androidx.compose.ui.unit.Dp.constructor-impl(((float) 46))), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 2)))), 0, v11_10, 0, 4);
                            v11_10.startReplaceableGroup(1701030968);
                            if ((p55.P().length() == 0) && (p55.d0().length() > 0)) {
                                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231294, v11_10, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v0_25, v30_0.getTopEnd()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 14))), 0, 0, 0, 0, v11_10, 56, 120);
                            }
                            v11_10.endReplaceableGroup();
                            v11_10.endReplaceableGroup();
                            v11_10.endNode();
                            v11_10.endReplaceableGroup();
                            v11_10.endReplaceableGroup();
                            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_25, androidx.compose.ui.unit.Dp.constructor-impl(((float) 8))), v11_10, 6);
                            v11_10.startReplaceableGroup(-1271155846);
                            if (p55.O() <= 0) {
                                v25_4 = v11_10;
                            } else {
                                kotlin.Unit v0_29 = p55.O();
                                int v3_72 = new StringBuilder();
                                v3_72.append("共");
                                v3_72.append(v0_29);
                                v3_72.append("张图片");
                                v25_4 = v11_10;
                                androidx.compose.material.TextKt.Text--4IGK_g(v3_72.toString(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogInfoRowTextStyle, v25_4, 0, 1572864, 65534);
                            }
                            v25_4.endReplaceableGroup();
                            v25_4.endReplaceableGroup();
                            v25_4.endNode();
                            v25_4.endReplaceableGroup();
                            v25_4.endReplaceableGroup();
                        }
                        v25_4.endReplaceableGroup();
                        v25_4.endReplaceableGroup();
                        v25_4.endNode();
                        v25_4.endReplaceableGroup();
                        v25_4.endReplaceableGroup();
                        v25_4.endReplaceableGroup();
                    } else {
                        v11_10.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        kotlin.Unit v0_32 = v11_10.endRestartGroup();
                        if (v0_32 != null) {
                            v0_32.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$1(p55, p56, p58));
                            return;
                        }
                    }
                case 2:
                case 3:
                    kotlin.Unit v0_20;
                    androidx.compose.ui.graphics.painter.Painter v4_84 = v3_96;
                    v11_10.startReplaceableGroup(1950666837);
                    if (p55.V().length() <= 0) {
                        v0_20 = p55.F();
                    } else {
                        v0_20 = p55.V();
                    }
                    if (v0_20.length() != 0) {
                        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogInnerBlock(v4_84, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11_10, -961090520, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$4(p55, v0_20)), v11_10, 54);
                        v11_10.endReplaceableGroup();
                        v25_4 = v11_10;
                    } else {
                        v11_10.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        kotlin.Unit v0_24 = v11_10.endRestartGroup();
                        if (v0_24 != null) {
                            v0_24.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$3(p55, p56, p58));
                            return;
                        }
                    }
                case 4:
                    androidx.compose.ui.graphics.painter.Painter v4_168 = v3_96;
                    androidx.compose.ui.Modifier v6 = 5;
                    v11_10.startReplaceableGroup(1950668697);
                    androidx.compose.foundation.layout.Arrangement v29_2 = p55.U();
                    if (v29_2 != null) {
                        int v12_40 = v29_2.k();
                        v11_10.startReplaceableGroup(511388516);
                        int v13_39 = (v11_10.changed(v12_40) | v11_10.changed(p56));
                        int v5_123 = v11_10.rememberedValue();
                        if ((v13_39 != 0) || (v5_123 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                            if (v12_40.length() <= 0) {
                                v5_123 = 0;
                            } else {
                                v5_123 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$onCustomerCardClick$1$1(p56, v12_40);
                            }
                            v11_10.updateRememberedValue(v5_123);
                        }
                        v11_10.endReplaceableGroup();
                        int v5_126 = ((kotlin.jvm.functions.Function0) v5_123);
                        int v12_41 = androidx.compose.ui.Modifier.Companion;
                        androidx.compose.ui.Modifier v6_140 = com.yunke.helper.compose.theme.AppDimensions.a;
                        androidx.compose.ui.graphics.painter.Painter v4_172 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v12_41, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.E(), v4_168), v6_140.R1(), v6_140.S1());
                        v11_10.startReplaceableGroup(-483455358);
                        androidx.compose.foundation.layout.Arrangement v30_2 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
                        androidx.compose.ui.Alignment$Companion v31_2 = androidx.compose.ui.Alignment.Companion;
                        androidx.compose.ui.Modifier v6_144 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v30_2.getTop(), v31_2.getStart(), v11_10, 0);
                        v11_10.startReplaceableGroup(-1323940314);
                        int v7_0 = ((androidx.compose.ui.unit.Density) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                        int v13_2 = ((androidx.compose.ui.unit.LayoutDirection) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                        int v8_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                        int v32_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
                        int v3_0 = v32_0.getConstructor();
                        androidx.compose.ui.graphics.painter.Painter v4_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_172);
                        if (v11_10.getApplier() == null) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        v11_10.startReusableNode();
                        if (!v11_10.getInserting()) {
                            v11_10.useNode();
                        } else {
                            v11_10.createNode(v3_0);
                        }
                        androidx.compose.ui.Modifier v6_4;
                        v11_10.disableReusing();
                        int v3_1 = androidx.compose.runtime.Updater.constructor-impl(v11_10);
                        androidx.compose.runtime.Updater.set-impl(v3_1, v6_144, v32_0.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.set-impl(v3_1, v7_0, v32_0.getSetDensity());
                        androidx.compose.runtime.Updater.set-impl(v3_1, v13_2, v32_0.getSetLayoutDirection());
                        androidx.compose.runtime.Updater.set-impl(v3_1, v8_2, v32_0.getSetViewConfiguration());
                        v11_10.enableReusing();
                        v4_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_10)), v11_10, Integer.valueOf(0));
                        v11_10.startReplaceableGroup(2058660585);
                        v11_10.startReplaceableGroup(-1271152415);
                        int v3_5 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v12_41, 0, 1, 0);
                        if (v5_126 == 0) {
                            v6_4 = 0;
                        } else {
                            v6_4 = 0;
                            v3_5 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v3_5, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 2)), 1, 0), v5_126, v11_10, 0);
                        }
                        v11_10.endReplaceableGroup();
                        v11_10.startReplaceableGroup(-483455358);
                        androidx.compose.ui.graphics.painter.Painter v4_8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v30_2.getTop(), v31_2.getStart(), v11_10, v6_4);
                        v11_10.startReplaceableGroup(-1323940314);
                        int v5_3 = ((androidx.compose.ui.unit.Density) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                        androidx.compose.ui.Modifier v6_9 = ((androidx.compose.ui.unit.LayoutDirection) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                        int v8_5 = ((androidx.compose.ui.platform.ViewConfiguration) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                        int v9_1 = v32_0.getConstructor();
                        int v3_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_5);
                        if (v11_10.getApplier() == null) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        v11_10.startReusableNode();
                        if (!v11_10.getInserting()) {
                            v11_10.useNode();
                        } else {
                            v11_10.createNode(v9_1);
                        }
                        v11_10.disableReusing();
                        int v9_2 = androidx.compose.runtime.Updater.constructor-impl(v11_10);
                        androidx.compose.runtime.Updater.set-impl(v9_2, v4_8, v32_0.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.set-impl(v9_2, v5_3, v32_0.getSetDensity());
                        androidx.compose.runtime.Updater.set-impl(v9_2, v6_9, v32_0.getSetLayoutDirection());
                        androidx.compose.runtime.Updater.set-impl(v9_2, v8_5, v32_0.getSetViewConfiguration());
                        v11_10.enableReusing();
                        v3_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_10)), v11_10, Integer.valueOf(0));
                        v11_10.startReplaceableGroup(2058660585);
                        int v3_8 = v31_2.getCenterVertically();
                        v11_10.startReplaceableGroup(693286680);
                        int v3_9 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v30_2.getStart(), v3_8, v11_10, 48);
                        v11_10.startReplaceableGroup(-1323940314);
                        androidx.compose.ui.graphics.painter.Painter v4_22 = ((androidx.compose.ui.unit.Density) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                        androidx.compose.ui.Modifier v6_14 = ((androidx.compose.ui.unit.LayoutDirection) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                        int v8_8 = ((androidx.compose.ui.platform.ViewConfiguration) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                        int v9_3 = v32_0.getConstructor();
                        int v5_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_41);
                        if (v11_10.getApplier() == null) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        v11_10.startReusableNode();
                        if (!v11_10.getInserting()) {
                            v11_10.useNode();
                        } else {
                            v11_10.createNode(v9_3);
                        }
                        v11_10.disableReusing();
                        int v9_4 = androidx.compose.runtime.Updater.constructor-impl(v11_10);
                        androidx.compose.runtime.Updater.set-impl(v9_4, v3_9, v32_0.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.set-impl(v9_4, v4_22, v32_0.getSetDensity());
                        androidx.compose.runtime.Updater.set-impl(v9_4, v6_14, v32_0.getSetLayoutDirection());
                        androidx.compose.runtime.Updater.set-impl(v9_4, v8_8, v32_0.getSetViewConfiguration());
                        v11_10.enableReusing();
                        v5_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_10)), v11_10, Integer.valueOf(0));
                        v11_10.startReplaceableGroup(2058660585);
                        int v15_0 = v12_41;
                        androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231282, v11_10, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v12_41, androidx.compose.ui.unit.Dp.constructor-impl(((float) 30))), 0, 0, 0, 0, v11_10, 440, 120);
                        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v15_0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10))), v11_10, 6);
                        v11_10.startReplaceableGroup(-483455358);
                        androidx.compose.ui.graphics.painter.Painter v4_34 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v30_2.getTop(), v31_2.getStart(), v11_10, 0);
                        v11_10.startReplaceableGroup(-1323940314);
                        int v5_14 = ((androidx.compose.ui.unit.Density) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                        androidx.compose.ui.Modifier v6_22 = ((androidx.compose.ui.unit.LayoutDirection) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                        int v7_6 = ((androidx.compose.ui.platform.ViewConfiguration) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                        int v8_10 = v32_0.getConstructor();
                        int v9_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v15_0);
                        if (v11_10.getApplier() == null) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        v11_10.startReusableNode();
                        if (!v11_10.getInserting()) {
                            v11_10.useNode();
                        } else {
                            v11_10.createNode(v8_10);
                        }
                        kotlin.Unit v0_1;
                        androidx.compose.ui.text.TextStyle v35_0;
                        v11_10.disableReusing();
                        int v8_11 = androidx.compose.runtime.Updater.constructor-impl(v11_10);
                        androidx.compose.runtime.Updater.set-impl(v8_11, v4_34, v32_0.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.set-impl(v8_11, v5_14, v32_0.getSetDensity());
                        androidx.compose.runtime.Updater.set-impl(v8_11, v6_22, v32_0.getSetLayoutDirection());
                        androidx.compose.runtime.Updater.set-impl(v8_11, v7_6, v32_0.getSetViewConfiguration());
                        v11_10.enableReusing();
                        v9_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_10)), v11_10, Integer.valueOf(0));
                        v11_10.startReplaceableGroup(2058660585);
                        androidx.compose.ui.text.TextStyle v24_0 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogInfoMediumBlackStyle;
                        float v25_0 = v11_10;
                        int v38 = 0;
                        int v3_16 = v15_0;
                        androidx.compose.material.TextKt.Text--4IGK_g(v29_2.m(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24_0, v25_0, 0, 1572864, 65534);
                        androidx.compose.ui.text.TextStyle v34_0 = v24_0;
                        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_16, androidx.compose.ui.unit.Dp.constructor-impl(((float) 2))), v25_0, 6);
                        androidx.compose.ui.text.TextStyle v24_1 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogInfoRowTextStyle;
                        androidx.compose.material.TextKt.Text--4IGK_g(v29_2.i(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24_1, v25_0, 0, 1572864, 65534);
                        float v11_3 = v25_0;
                        v11_3.endReplaceableGroup();
                        v11_3.endNode();
                        v11_3.endReplaceableGroup();
                        v11_3.endReplaceableGroup();
                        v11_3.endReplaceableGroup();
                        v11_3.endNode();
                        v11_3.endReplaceableGroup();
                        v11_3.endReplaceableGroup();
                        v11_3.startReplaceableGroup(1701036351);
                        if (v29_2.l().length() <= 0) {
                            v35_0 = v24_1;
                            v0_1 = 693286680;
                        } else {
                            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_16, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), v11_3, 6);
                            int v5_20 = v31_2.getCenterVertically();
                            v11_3.startReplaceableGroup(693286680);
                            int v5_21 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v30_2.getStart(), v5_20, v11_3, 48);
                            v11_3.startReplaceableGroup(-1323940314);
                            androidx.compose.ui.Modifier v6_33 = ((androidx.compose.ui.unit.Density) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                            int v7_9 = ((androidx.compose.ui.unit.LayoutDirection) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                            int v8_15 = ((androidx.compose.ui.platform.ViewConfiguration) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                            int v9_7 = v32_0.getConstructor();
                            int v10_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_16);
                            if (v11_3.getApplier() == null) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            v11_3.startReusableNode();
                            if (!v11_3.getInserting()) {
                                v11_3.useNode();
                            } else {
                                v11_3.createNode(v9_7);
                            }
                            v11_3.disableReusing();
                            int v9_8 = androidx.compose.runtime.Updater.constructor-impl(v11_3);
                            androidx.compose.runtime.Updater.set-impl(v9_8, v5_21, v32_0.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.set-impl(v9_8, v6_33, v32_0.getSetDensity());
                            androidx.compose.runtime.Updater.set-impl(v9_8, v7_9, v32_0.getSetLayoutDirection());
                            androidx.compose.runtime.Updater.set-impl(v9_8, v8_15, v32_0.getSetViewConfiguration());
                            v11_3.enableReusing();
                            v10_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_3)), v11_3, Integer.valueOf(0));
                            v11_3.startReplaceableGroup(2058660585);
                            StringBuilder v46_2 = v3_16;
                            v3_16 = v46_2;
                            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231287, v11_3, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v46_2, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)), 0, 11, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), 0, 0, 0, 0, v11_3, 440, 120);
                            float v25_1 = v11_3;
                            v0_1 = 693286680;
                            androidx.compose.material.TextKt.Text--4IGK_g(v29_2.l(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24_1, v25_1, 0, 1572864, 65534);
                            v35_0 = v24_1;
                            v11_3 = v25_1;
                            v11_3.endReplaceableGroup();
                            v11_3.endNode();
                            v11_3.endReplaceableGroup();
                            v11_3.endReplaceableGroup();
                        }
                        v11_3.endReplaceableGroup();
                        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_16, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), v11_3, 6);
                        androidx.compose.ui.graphics.painter.Painter v4_68 = v31_2.getCenterVertically();
                        int v5_31 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_16, 0, 1, 0);
                        v11_3.startReplaceableGroup(v0_1);
                        kotlin.Unit v0_3 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v30_2.getStart(), v4_68, v11_3, 48);
                        v11_3.startReplaceableGroup(-1323940314);
                        androidx.compose.ui.graphics.painter.Painter v4_71 = ((androidx.compose.ui.unit.Density) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                        androidx.compose.ui.Modifier v6_44 = ((androidx.compose.ui.unit.LayoutDirection) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                        int v7_15 = ((androidx.compose.ui.platform.ViewConfiguration) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                        int v8_18 = v32_0.getConstructor();
                        int v5_32 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_31);
                        if (v11_3.getApplier() == null) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        v11_3.startReusableNode();
                        if (!v11_3.getInserting()) {
                            v11_3.useNode();
                        } else {
                            v11_3.createNode(v8_18);
                        }
                        v11_3.disableReusing();
                        int v8_19 = androidx.compose.runtime.Updater.constructor-impl(v11_3);
                        androidx.compose.runtime.Updater.set-impl(v8_19, v0_3, v32_0.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.set-impl(v8_19, v4_71, v32_0.getSetDensity());
                        androidx.compose.runtime.Updater.set-impl(v8_19, v6_44, v32_0.getSetLayoutDirection());
                        androidx.compose.runtime.Updater.set-impl(v8_19, v7_15, v32_0.getSetViewConfiguration());
                        v11_3.enableReusing();
                        v5_32.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_3)), v11_3, Integer.valueOf(0));
                        v11_3.startReplaceableGroup(2058660585);
                        StringBuilder v46_3 = v3_16;
                        androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231283, v11_3, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v46_3, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)), 0, 11, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 11))), 0, 0, 0, 0, v11_3, 440, 120);
                        float v25_2 = v11_3;
                        androidx.compose.material.TextKt.Text--4IGK_g(v29_2.j(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v34_0, v25_2, 0, 1572864, 65534);
                        float v11_6 = v25_2;
                        androidx.compose.ui.text.TextStyle v24_3 = v46_3;
                        int v3_23 = v24_3;
                        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v24_3, 1065353216, 0, 2, 0), v11_6, 0);
                        v25_4 = v11_6;
                        androidx.compose.material.TextKt.Text--4IGK_g("点击进入", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v35_0, v25_4, 6, 1572864, 65534);
                        float v11_8 = v25_4;
                        androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231281, v11_8, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v3_23, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), 0, 0, 0, 0, v11_8, 440, 120);
                        v11_8.endReplaceableGroup();
                        v11_8.endNode();
                        v11_8.endReplaceableGroup();
                        v11_8.endReplaceableGroup();
                        v11_8.endReplaceableGroup();
                        v11_8.endNode();
                        v11_8.endReplaceableGroup();
                        v11_8.endReplaceableGroup();
                        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogProfileResults(v29_2.n(), v11_8, 8);
                        v11_8.endReplaceableGroup();
                        v11_8.endNode();
                        v11_8.endReplaceableGroup();
                        v11_8.endReplaceableGroup();
                        v11_8.endReplaceableGroup();
                    } else {
                        v11_10.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        int v3_26 = v11_10.endRestartGroup();
                        if (v3_26 != 0) {
                            v3_26.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$profile$1(p55, p56, p58));
                            return;
                        }
                    }
                case 5:
                    v11_10.startReplaceableGroup(1950673533);
                    androidx.compose.foundation.layout.Arrangement v29_1 = p55.W();
                    if (v29_1 != null) {
                        androidx.compose.ui.graphics.painter.Painter v4_101 = androidx.compose.ui.Modifier.Companion;
                        androidx.compose.foundation.layout.Arrangement v30_1 = com.yunke.helper.compose.theme.AppColors.a;
                        int v5_50 = com.yunke.helper.compose.theme.AppDimensions.a;
                        int v3_66 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_101, 0, 1, 0), v30_1.E(), v3_96), v5_50.R1(), v5_50.S1());
                        v11_10.startReplaceableGroup(-483455358);
                        androidx.compose.ui.Alignment$Companion v31_1 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
                        int v32_2 = androidx.compose.ui.Alignment.Companion;
                        int v5_66 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v31_1.getTop(), v32_2.getStart(), v11_10, 0);
                        v11_10.startReplaceableGroup(-1323940314);
                        androidx.compose.ui.Modifier v6_80 = ((androidx.compose.ui.unit.Density) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                        int v7_39 = ((androidx.compose.ui.unit.LayoutDirection) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                        int v10_29 = ((androidx.compose.ui.platform.ViewConfiguration) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                        int v33 = androidx.compose.ui.node.ComposeUiNode.Companion;
                        int v12_20 = v33.getConstructor();
                        int v3_78 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_66);
                        if (v11_10.getApplier() == null) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        v11_10.startReusableNode();
                        if (!v11_10.getInserting()) {
                            v11_10.useNode();
                        } else {
                            v11_10.createNode(v12_20);
                        }
                        v11_10.disableReusing();
                        int v12_21 = androidx.compose.runtime.Updater.constructor-impl(v11_10);
                        androidx.compose.runtime.Updater.set-impl(v12_21, v5_66, v33.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.set-impl(v12_21, v6_80, v33.getSetDensity());
                        androidx.compose.runtime.Updater.set-impl(v12_21, v7_39, v33.getSetLayoutDirection());
                        androidx.compose.runtime.Updater.set-impl(v12_21, v10_29, v33.getSetViewConfiguration());
                        v11_10.enableReusing();
                        v3_78.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_10)), v11_10, Integer.valueOf(0));
                        v11_10.startReplaceableGroup(2058660585);
                        int v3_79 = v32_2.getTop();
                        v11_10.startReplaceableGroup(693286680);
                        int v3_80 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v31_1.getStart(), v3_79, v11_10, 48);
                        v11_10.startReplaceableGroup(-1323940314);
                        androidx.compose.ui.Modifier v6_86 = ((androidx.compose.ui.unit.Density) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                        int v10_32 = ((androidx.compose.ui.unit.LayoutDirection) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                        int v12_24 = ((androidx.compose.ui.platform.ViewConfiguration) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                        int v13_25 = v33.getConstructor();
                        int v5_75 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_101);
                        if (v11_10.getApplier() == null) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        v11_10.startReusableNode();
                        if (!v11_10.getInserting()) {
                            v11_10.useNode();
                        } else {
                            v11_10.createNode(v13_25);
                        }
                        v11_10.disableReusing();
                        int v13_26 = androidx.compose.runtime.Updater.constructor-impl(v11_10);
                        androidx.compose.runtime.Updater.set-impl(v13_26, v3_80, v33.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.set-impl(v13_26, v6_86, v33.getSetDensity());
                        androidx.compose.runtime.Updater.set-impl(v13_26, v10_32, v33.getSetLayoutDirection());
                        androidx.compose.runtime.Updater.set-impl(v13_26, v12_24, v33.getSetViewConfiguration());
                        v11_10.enableReusing();
                        v5_75.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_10)), v11_10, Integer.valueOf(0));
                        v11_10.startReplaceableGroup(2058660585);
                        int v14_7 = v4_101;
                        androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231282, v11_10, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v4_101, androidx.compose.ui.unit.Dp.constructor-impl(((float) 30))), 0, 0, 0, 0, v11_10, 440, 120);
                        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v14_7, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10))), v11_10, 6);
                        v11_10.startReplaceableGroup(-483455358);
                        int v3_95 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v31_1.getTop(), v32_2.getStart(), v11_10, 0);
                        v11_10.startReplaceableGroup(-1323940314);
                        int v5_85 = ((androidx.compose.ui.unit.Density) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                        androidx.compose.ui.Modifier v6_92 = ((androidx.compose.ui.unit.LayoutDirection) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                        int v7_45 = ((androidx.compose.ui.platform.ViewConfiguration) v11_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                        int v8_35 = v33.getConstructor();
                        int v9_34 = androidx.compose.ui.layout.LayoutKt.materializerOf(v14_7);
                        if (v11_10.getApplier() == null) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        v11_10.startReusableNode();
                        if (!v11_10.getInserting()) {
                            v11_10.useNode();
                        } else {
                            v11_10.createNode(v8_35);
                        }
                        androidx.compose.ui.graphics.painter.Painter v4_131;
                        int v3_104;
                        v11_10.disableReusing();
                        int v8_36 = androidx.compose.runtime.Updater.constructor-impl(v11_10);
                        androidx.compose.runtime.Updater.set-impl(v8_36, v3_95, v33.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.set-impl(v8_36, v5_85, v33.getSetDensity());
                        androidx.compose.runtime.Updater.set-impl(v8_36, v6_92, v33.getSetLayoutDirection());
                        androidx.compose.runtime.Updater.set-impl(v8_36, v7_45, v33.getSetViewConfiguration());
                        v11_10.enableReusing();
                        v9_34.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_10)), v11_10, Integer.valueOf(0));
                        v11_10.startReplaceableGroup(2058660585);
                        float v25_7 = v11_10;
                        androidx.compose.ui.unit.Density v42 = -1323940314;
                        int v43 = 6;
                        int v44 = 4;
                        int v50_2 = v14_7;
                        androidx.compose.material.TextKt.Text--4IGK_g(v29_1.h(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogInfoMediumBlackStyle, v25_7, 0, 1572864, 65534);
                        float v11_14 = v25_7;
                        v11_14.startReplaceableGroup(-900783977);
                        if (v29_1.g().length() <= 0) {
                            v4_131 = v11_14;
                            v3_104 = v50_2;
                        } else {
                            int v5_91 = v50_2;
                            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v5_91, androidx.compose.ui.unit.Dp.constructor-impl(((float) 2))), v11_14, 6);
                            float v25_8 = v11_14;
                            v3_104 = v5_91;
                            androidx.compose.material.TextKt.Text--4IGK_g(v29_1.g(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogInfoRowTextStyle, v25_8, 0, 1572864, 65534);
                            v4_131 = v25_8;
                        }
                        int v15_19;
                        int v3_105;
                        int v5_95;
                        v4_131.endReplaceableGroup();
                        v4_131.startReplaceableGroup(-900783660);
                        if (!v29_1.j()) {
                            v5_95 = v3_104;
                            v3_105 = 0;
                            v15_19 = 1;
                        } else {
                            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_104, androidx.compose.ui.unit.Dp.constructor-impl(((float) 5))), v4_131, 6);
                            int v5_98 = v32_2.getCenterVertically();
                            v4_131.startReplaceableGroup(693286680);
                            int v5_99 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v31_1.getStart(), v5_98, v4_131, 48);
                            v4_131.startReplaceableGroup(-1323940314);
                            int v7_49 = ((androidx.compose.ui.unit.Density) v4_131.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                            int v8_43 = ((androidx.compose.ui.unit.LayoutDirection) v4_131.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                            int v9_38 = ((androidx.compose.ui.platform.ViewConfiguration) v4_131.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                            int v10_42 = v33.getConstructor();
                            float v11_16 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_104);
                            if (v4_131.getApplier() == null) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            v4_131.startReusableNode();
                            if (!v4_131.getInserting()) {
                                v4_131.useNode();
                            } else {
                                v4_131.createNode(v10_42);
                            }
                            v4_131.disableReusing();
                            int v10_43 = androidx.compose.runtime.Updater.constructor-impl(v4_131);
                            androidx.compose.runtime.Updater.set-impl(v10_43, v5_99, v33.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.set-impl(v10_43, v7_49, v33.getSetDensity());
                            androidx.compose.runtime.Updater.set-impl(v10_43, v8_43, v33.getSetLayoutDirection());
                            androidx.compose.runtime.Updater.set-impl(v10_43, v9_38, v33.getSetViewConfiguration());
                            v4_131.enableReusing();
                            v11_16.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_131)), v4_131, Integer.valueOf(0));
                            v4_131.startReplaceableGroup(2058660585);
                            int v5_107 = v3_104;
                            v3_105 = 0;
                            int v50_4 = v5_107;
                            float v11_18 = v4_131;
                            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231290, v4_131, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v5_107, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)), 0, 11, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), 0, 0, 0, 0, v11_18, 440, 120);
                            float v25_9 = v11_18;
                            androidx.compose.material.TextKt.Text--4IGK_g("AI点赞", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogActionTextStyle, v25_9, 6, 1572864, 65534);
                            v4_131 = v25_9;
                            v4_131.endReplaceableGroup();
                            v4_131.endNode();
                            v4_131.endReplaceableGroup();
                            v4_131.endReplaceableGroup();
                            int v5_111 = ((float) 2);
                            v5_95 = v50_4;
                            v15_19 = 1;
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v5_95, androidx.compose.ui.unit.Dp.constructor-impl(v5_111), androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)), androidx.compose.ui.unit.Dp.constructor-impl(v5_111), 0, 8, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4602678819172646912))), 0, 1, 0), v30_1.H(), 0, 2, 0), v4_131, 0);
                        }
                        v4_131.endReplaceableGroup();
                        v4_131.startReplaceableGroup(1701041194);
                        if (v29_1.i().length() <= 0) {
                            v11_10 = v4_131;
                        } else {
                            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v5_95, androidx.compose.ui.unit.Dp.constructor-impl(((float) 5))), v4_131, 6);
                            androidx.compose.ui.Modifier v6_120 = v32_2.getTop();
                            v4_131.startReplaceableGroup(693286680);
                            androidx.compose.ui.Modifier v6_121 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v31_1.getStart(), v6_120, v4_131, 48);
                            v4_131.startReplaceableGroup(-1323940314);
                            int v7_66 = ((androidx.compose.ui.unit.Density) v4_131.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                            int v8_52 = ((androidx.compose.ui.unit.LayoutDirection) v4_131.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                            int v9_44 = ((androidx.compose.ui.platform.ViewConfiguration) v4_131.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                            int v10_48 = v33.getConstructor();
                            float v11_20 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_95);
                            if (v4_131.getApplier() == null) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            v4_131.startReusableNode();
                            if (!v4_131.getInserting()) {
                                v4_131.useNode();
                            } else {
                                v4_131.createNode(v10_48);
                            }
                            v4_131.disableReusing();
                            int v10_49 = androidx.compose.runtime.Updater.constructor-impl(v4_131);
                            androidx.compose.runtime.Updater.set-impl(v10_49, v6_121, v33.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.set-impl(v10_49, v7_66, v33.getSetDensity());
                            androidx.compose.runtime.Updater.set-impl(v10_49, v8_52, v33.getSetLayoutDirection());
                            androidx.compose.runtime.Updater.set-impl(v10_49, v9_44, v33.getSetViewConfiguration());
                            v4_131.enableReusing();
                            v11_20.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_131)), v4_131, Integer.valueOf(v3_105));
                            v4_131.startReplaceableGroup(2058660585);
                            int v14_12 = v5_95;
                            v11_10 = v4_131;
                            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231292, v4_131, v3_105), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v5_95, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 3)), 0, 0, 13, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), 0, 0, 0, 0, v11_10, 440, 120);
                            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v14_12, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), v11_10, 6);
                            androidx.compose.ui.graphics.painter.Painter v4_151 = v29_1.i();
                            v11_10.startReplaceableGroup(1157296644);
                            androidx.compose.ui.graphics.painter.Painter v4_152 = v11_10.changed(v4_151);
                            int v5_118 = v11_10.rememberedValue();
                            if ((v4_152 != null) || (v5_118 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                                androidx.compose.ui.graphics.painter.Painter v4_159;
                                androidx.compose.ui.graphics.painter.Painter v4_155 = kotlin.text.StringsKt.indexOf$default(v29_1.i(), "：", 0, 0, 6, 0);
                                if (v4_155 < null) {
                                    v4_159 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(v29_1.i(), v3_105, 2, 0));
                                } else {
                                    androidx.compose.ui.graphics.painter.Painter v4_160 = (v4_155 + v15_19);
                                    androidx.compose.ui.Modifier v6_135 = v29_1.i().substring(v3_105, v4_160);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_135, "this as java.lang.String…ing(startIndex, endIndex)");
                                    int v5_121 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(v6_135, v15_19);
                                    androidx.compose.ui.graphics.painter.Painter v4_161 = v29_1.i().substring(v4_160);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_161, "this as java.lang.String).substring(startIndex)");
                                    v4_159 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan[] {v5_121, new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(v4_161, v3_105, 2, 0)}));
                                }
                                v5_118 = v4_159;
                                v11_10.updateRememberedValue(v5_118);
                            }
                            v11_10.endReplaceableGroup();
                            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTitleText(((java.util.List) v5_118), com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.MsgTitleTextStyle, v11_10, 56, v3_105);
                            v11_10.endReplaceableGroup();
                            v11_10.endNode();
                            v11_10.endReplaceableGroup();
                            v11_10.endReplaceableGroup();
                        }
                        v11_10.endReplaceableGroup();
                        v11_10.endReplaceableGroup();
                        v11_10.endNode();
                        v11_10.endReplaceableGroup();
                        v11_10.endReplaceableGroup();
                        v11_10.endReplaceableGroup();
                        v11_10.endNode();
                        v11_10.endReplaceableGroup();
                        v11_10.endReplaceableGroup();
                        v11_10.endReplaceableGroup();
                        v11_10.endNode();
                        v11_10.endReplaceableGroup();
                        v11_10.endReplaceableGroup();
                        v11_10.endReplaceableGroup();
                    } else {
                        v11_10.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        int v3_110 = v11_10.endRestartGroup();
                        if (v3_110 != 0) {
                            v3_110.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$sns$1(p55, p56, p58));
                            return;
                        }
                    }
                case 6:
                case 7:
                    v11_10.startReplaceableGroup(1950677829);
                    if (!p55.S().isEmpty()) {
                        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogInnerBlock(v3_96, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11_10, 1813226181, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$8(p55)), v11_10, 54);
                        v11_10.endReplaceableGroup();
                    } else {
                        v11_10.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        int v3_33 = v11_10.endRestartGroup();
                        if (v3_33 != 0) {
                            v3_33.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$7(p55, p56, p58));
                            return;
                        }
                    }
                case 8:
                    v11_10.startReplaceableGroup(1950680046);
                    if ((p55.b0().length() != 0) || ((!p55.c0().isEmpty()) || (!p55.a0().isEmpty()))) {
                        v11_10.startReplaceableGroup(1950680312);
                        if (p55.b0().length() > 0) {
                            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogInnerBlock(v3_96, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11_10, 1752271990, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$10(p55)), v11_10, 54);
                            if ((!p55.c0().isEmpty()) || (!p55.a0().isEmpty())) {
                                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppDimensions.a.wf()), v11_10, 6);
                            }
                        }
                        v11_10.endReplaceableGroup();
                        if ((!p55.c0().isEmpty()) || (!p55.a0().isEmpty())) {
                            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogInnerBlock(v3_96, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11_10, -1594205577, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$11(p55)), v11_10, 54);
                        }
                        v11_10.endReplaceableGroup();
                    } else {
                        v11_10.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        int v3_19 = v11_10.endRestartGroup();
                        if (v3_19 != 0) {
                            v3_19.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$9(p55, p56, p58));
                            return;
                        }
                    }
                case 9:
                    v11_10.startReplaceableGroup(1950684453);
                    if (!p55.E().isEmpty()) {
                        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogInnerBlock(v3_96, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11_10, -2063852413, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$13(p55)), v11_10, 54);
                        v11_10.endReplaceableGroup();
                    } else {
                        v11_10.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        int v3_108 = v11_10.endRestartGroup();
                        if (v3_108 != 0) {
                            v3_108.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContent$12(p55, p56, p58));
                            return;
                        }
                    }
                case 10:
                case 11:
                    v11_10.startReplaceableGroup(1950684693);
                    v11_10.endReplaceableGroup();
                    break;
                default:
                    v11_10.startReplaceableGroup(1950684703);
                    v11_10.endReplaceableGroup();
            }
            if (!androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            } else {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        return;
    }

    private static final void HostingLogContentPublishPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-1108404683);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1108404683, p4, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogContentPublishPreview (HostingLogSection.kt:1399)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTypePreviewCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewRowsOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.a), v3_1, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogContentPublishPreview$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogCustomerWakeupPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-1695811684);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1695811684, p4, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogCustomerWakeupPreview (HostingLogSection.kt:1429)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTypePreviewCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewRowsOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.i), v3_1, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogCustomerWakeupPreview$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogDateBox(String p35, String p36, String p37, String p38, androidx.compose.runtime.Composer p39, int p40)
    {
        String v2_2;
        int v13_6 = p39.startRestartGroup(1978223216);
        if ((p40 & 14) != 0) {
            v2_2 = p40;
        } else {
            String v2_1;
            if (!v13_6.changed(p35)) {
                v2_1 = 2;
            } else {
                v2_1 = 4;
            }
            v2_2 = (v2_1 | p40);
        }
        String v4_1;
        if ((p40 & 112) != 0) {
            v4_1 = p36;
        } else {
            String v6_2;
            v4_1 = p36;
            if (!v13_6.changed(p36)) {
                v6_2 = 16;
            } else {
                v6_2 = 32;
            }
            v2_2 |= v6_2;
        }
        if ((p40 & 896) == 0) {
            int v7_9;
            if (!v13_6.changed(p37)) {
                v7_9 = 128;
            } else {
                v7_9 = 256;
            }
            v2_2 |= v7_9;
        }
        if ((p40 & 7168) == 0) {
            long v8_8;
            if (!v13_6.changed(p38)) {
                v8_8 = 1024;
            } else {
                v8_8 = 2048;
            }
            v2_2 |= v8_8;
        }
        if (((v2_2 & 5851) == 1170) && (v13_6.getSkipping())) {
            v13_6.skipToGroupEnd();
            int v27_0 = v13_6;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1978223216, v2_2, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogDateBox (HostingLogSection.kt:378)");
            }
            int v0_12 = androidx.compose.ui.Modifier.Companion;
            long v8_15 = com.yunke.helper.compose.theme.AppDimensions.a;
            Integer v3_12 = androidx.compose.foundation.layout.SizeKt.widthIn-VpY3zN4$default(v0_12, v8_15.z1(), 0, 2, 0);
            androidx.compose.ui.Alignment$Companion v31 = androidx.compose.ui.Alignment.Companion;
            kotlin.jvm.functions.Function2 v9_17 = v31.getCenter();
            v13_6.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function2 v9_18 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v9_17, 0, v13_6, 6);
            v13_6.startReplaceableGroup(-1323940314);
            int v14_13 = ((androidx.compose.ui.unit.Density) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v15_10 = ((androidx.compose.ui.unit.LayoutDirection) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_16 = ((androidx.compose.ui.platform.ViewConfiguration) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v32 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v11_9 = v32.getConstructor();
            Integer v3_14 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_12);
            if (v13_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_6.startReusableNode();
            if (!v13_6.getInserting()) {
                v13_6.useNode();
            } else {
                v13_6.createNode(v11_9);
            }
            v13_6.disableReusing();
            androidx.compose.runtime.Composer v11_0 = androidx.compose.runtime.Updater.constructor-impl(v13_6);
            androidx.compose.runtime.Updater.set-impl(v11_0, v9_18, v32.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_0, v14_13, v32.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_0, v15_10, v32.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_0, v12_16, v32.getSetViewConfiguration());
            v13_6.enableReusing();
            v3_14.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_6)), v13_6, Integer.valueOf(0));
            v13_6.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function2 v9_5 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            long v10_3 = androidx.compose.ui.draw.ClipKt.clipToBounds(v9_5.matchParentSize(v0_12));
            v13_6.startReplaceableGroup(733328855);
            androidx.compose.runtime.Composer v11_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v31.getTopStart(), 0, v13_6, 0);
            v13_6.startReplaceableGroup(-1323940314);
            int v14_2 = ((androidx.compose.ui.unit.Density) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v15_2 = ((androidx.compose.ui.unit.LayoutDirection) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_4 = ((androidx.compose.ui.platform.ViewConfiguration) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            Integer v3_1 = v32.getConstructor();
            long v10_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_3);
            if (v13_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_6.startReusableNode();
            if (!v13_6.getInserting()) {
                v13_6.useNode();
            } else {
                v13_6.createNode(v3_1);
            }
            v13_6.disableReusing();
            Integer v3_2 = androidx.compose.runtime.Updater.constructor-impl(v13_6);
            String v33 = v2_2;
            androidx.compose.runtime.Updater.set-impl(v3_2, v11_3, v32.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_2, v14_2, v32.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_2, v15_2, v32.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_2, v12_4, v32.getSetViewConfiguration());
            v13_6.enableReusing();
            v10_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_6)), v13_6, Integer.valueOf(0));
            v13_6.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230865, v13_6, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v9_5.align(v0_12, v31.getCenter()), v8_15.B1(), v8_15.A1()), 0, 0, 0, 0, v13_6, 56, 120);
            v13_6.endReplaceableGroup();
            v13_6.endNode();
            v13_6.endReplaceableGroup();
            v13_6.endReplaceableGroup();
            if (p37.length() <= 0) {
                v13_6.startReplaceableGroup(1214551264);
                v27_0 = v13_6;
                androidx.compose.material.TextKt.Text--4IGK_g(p38, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogDateBigStyle, v27_0, ((v33 >> 9) & 14), 1575936, 57342);
                v27_0.endReplaceableGroup();
            } else {
                v13_6.startReplaceableGroup(1214550460);
                String v6_7 = v31.getCenterHorizontally();
                v13_6.startReplaceableGroup(-483455358);
                androidx.compose.foundation.layout.Arrangement v34 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
                String v6_8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v34.getTop(), v6_7, v13_6, 48);
                v13_6.startReplaceableGroup(-1323940314);
                int v7_6 = ((androidx.compose.ui.unit.Density) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                kotlin.jvm.functions.Function2 v9_10 = ((androidx.compose.ui.unit.LayoutDirection) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                long v10_9 = ((androidx.compose.ui.platform.ViewConfiguration) v13_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.runtime.Composer v11_5 = v32.getConstructor();
                int v12_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_12);
                if (v13_6.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v13_6.startReusableNode();
                if (!v13_6.getInserting()) {
                    v13_6.useNode();
                } else {
                    v13_6.createNode(v11_5);
                }
                v13_6.disableReusing();
                androidx.compose.runtime.Composer v11_6 = androidx.compose.runtime.Updater.constructor-impl(v13_6);
                androidx.compose.runtime.Updater.set-impl(v11_6, v6_8, v32.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v11_6, v7_6, v32.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v11_6, v9_10, v32.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v11_6, v10_9, v32.getSetViewConfiguration());
                v13_6.enableReusing();
                v12_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_6)), v13_6, Integer.valueOf(0));
                v13_6.startReplaceableGroup(2058660585);
                int v27_1 = v13_6;
                androidx.compose.material.TextKt.Text--4IGK_g(p37, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogDateBigStyle, v27_1, ((v33 >> 6) & 14), 1572864, 65534);
                int v13_2 = v27_1;
                String v6_19 = v31.getBottom();
                v13_2.startReplaceableGroup(693286680);
                String v2_15 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v34.getStart(), v6_19, v13_2, 48);
                v13_2.startReplaceableGroup(-1323940314);
                Integer v3_9 = ((androidx.compose.ui.unit.Density) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                String v6_22 = ((androidx.compose.ui.unit.LayoutDirection) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v7_16 = ((androidx.compose.ui.platform.ViewConfiguration) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                long v8_5 = v32.getConstructor();
                int v0_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_12);
                if (v13_2.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v13_2.startReusableNode();
                if (!v13_2.getInserting()) {
                    v13_2.useNode();
                } else {
                    v13_2.createNode(v8_5);
                }
                v13_2.disableReusing();
                long v8_6 = androidx.compose.runtime.Updater.constructor-impl(v13_2);
                androidx.compose.runtime.Updater.set-impl(v8_6, v2_15, v32.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v8_6, v3_9, v32.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v8_6, v6_22, v32.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v8_6, v7_16, v32.getSetViewConfiguration());
                v13_2.enableReusing();
                v0_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_2)), v13_2, Integer.valueOf(0));
                v13_2.startReplaceableGroup(2058660585);
                v13_2.startReplaceableGroup(1473735566);
                if (p35.length() <= 0) {
                    v27_0 = v13_2;
                } else {
                    int v0_7 = new StringBuilder();
                    v0_7.append(p35);
                    v0_7.append("年");
                    v27_0 = v13_2;
                    androidx.compose.material.TextKt.Text--4IGK_g(v0_7.toString(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogDateSmallStyle, v27_0, 0, 1572864, 65534);
                }
                v27_0.endReplaceableGroup();
                androidx.compose.material.TextKt.Text--4IGK_g(v4_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogDateSmallSemiBoldStyle, v27_0, ((v33 >> 3) & 14), 1572864, 65534);
                androidx.compose.material.TextKt.Text--4IGK_g("月", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogDateSmallStyle, v27_0, 6, 1572864, 65534);
                int v13_5 = v27_0;
                v13_5.endReplaceableGroup();
                v13_5.endNode();
                v13_5.endReplaceableGroup();
                v13_5.endReplaceableGroup();
                v13_5.endReplaceableGroup();
                v13_5.endNode();
                v13_5.endReplaceableGroup();
                v13_5.endReplaceableGroup();
                v13_5.endReplaceableGroup();
            }
            v27_0.endReplaceableGroup();
            v27_0.endNode();
            v27_0.endReplaceableGroup();
            v27_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        String v6_26 = v27_0.endRestartGroup();
        if (v6_26 != null) {
            v6_26.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogDateBox$2(p35, p36, p37, p38, p40));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogDateHeader(String p27, String p28, String p29, String p30, boolean p31, androidx.compose.runtime.Composer p32, int p33)
    {
        String v4_0;
        androidx.compose.runtime.Composer v11 = p32.startRestartGroup(-372547494);
        if ((p33 & 14) != 0) {
            v4_0 = p33;
        } else {
            String v4_2;
            if (!v11.changed(p27)) {
                v4_2 = 2;
            } else {
                v4_2 = 4;
            }
            v4_0 = (v4_2 | p33);
        }
        if ((p33 & 112) == 0) {
            String v7_7;
            if (!v11.changed(p28)) {
                v7_7 = 16;
            } else {
                v7_7 = 32;
            }
            v4_0 |= v7_7;
        }
        if ((p33 & 896) == 0) {
            String v7_10;
            if (!v11.changed(p29)) {
                v7_10 = 128;
            } else {
                v7_10 = 256;
            }
            v4_0 |= v7_10;
        }
        if ((p33 & 7168) == 0) {
            String v7_13;
            if (!v11.changed(p30)) {
                v7_13 = 1024;
            } else {
                v7_13 = 2048;
            }
            v4_0 |= v7_13;
        }
        if ((57344 & p33) == 0) {
            String v7_17;
            if (!v11.changed(p31)) {
                v7_17 = 8192;
            } else {
                v7_17 = 16384;
            }
            v4_0 |= v7_17;
        }
        if (((46811 & v4_0) == 9362) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-372547494, v4_0, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogDateHeader (HostingLogSection.kt:342)");
            }
            int v2_8;
            androidx.compose.ui.Modifier$Companion v14 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v19 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v20_3 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14, 0, 1, 0), v19.w1(), 0, 2, 0), com.yunke.helper.compose.theme.AppColors.a.G0(), 0, 2, 0), v19.Y1(), 0, 2, 0);
            if (!p31) {
                v2_8 = ((float) 10);
            } else {
                v2_8 = ((float) 4);
            }
            boolean v0_0 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v20_3, 0, androidx.compose.ui.unit.Dp.constructor-impl(v2_8), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 5, 0);
            v11.startReplaceableGroup(693286680);
            int v2_3 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), androidx.compose.ui.Alignment.Companion.getTop(), v11, 0);
            v11.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v3_5 = ((androidx.compose.ui.unit.Density) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_2 = ((androidx.compose.ui.unit.LayoutDirection) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.foundation.layout.RowScopeInstance v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            String v7_1 = v15_0.getConstructor();
            boolean v0_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_0);
            if (v11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11.startReusableNode();
            if (!v11.getInserting()) {
                v11.useNode();
            } else {
                v11.createNode(v7_1);
            }
            v11.disableReusing();
            String v7_2 = androidx.compose.runtime.Updater.constructor-impl(v11);
            androidx.compose.runtime.Updater.set-impl(v7_2, v2_3, v15_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_2, v3_5, v15_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_2, v12_2, v15_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_2, v13_2, v15_0.getSetViewConfiguration());
            v11.enableReusing();
            v0_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11)), v11, Integer.valueOf(0));
            v11.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v13_3 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogDateLine(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.RowScope.weight$default(v13_3, v14, 1065353216, 0, 2, 0), 0, v19.D1(), 0, 0, 13, 0), v11, 0, 0);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v14, v19.C1()), v11, 6);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogDateBox(p27, p28, p29, p30, v11, (v4_0 & 8190));
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v14, v19.C1()), v11, 6);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogDateLine(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.RowScope.weight$default(v13_3, v14, 1065353216, 0, 2, 0), 0, v19.D1(), 0, 0, 13, 0), v11, 0, 0);
            v11.endReplaceableGroup();
            v11.endNode();
            v11.endReplaceableGroup();
            v11.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        String v7_5 = v11.endRestartGroup();
        if (v7_5 != null) {
            v7_5.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogDateHeader$2(p27, p28, p29, p30, p31, p33));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogDateLine(androidx.compose.ui.Modifier p7, androidx.compose.runtime.Composer p8, int p9, int p10)
    {
        int v3_2;
        androidx.compose.runtime.ScopeUpdateScope v8_1 = p8.startRestartGroup(-258541044);
        int v1_2 = (p10 & 1);
        if (v1_2 == 0) {
            if ((p9 & 14) != 0) {
                v3_2 = p9;
            } else {
                int v3_1;
                if (!v8_1.changed(p7)) {
                    v3_1 = 2;
                } else {
                    v3_1 = 4;
                }
                v3_2 = (v3_1 | p9);
            }
        } else {
            v3_2 = (p9 | 6);
        }
        if (((v3_2 & 11) == 2) && (v8_1.getSkipping())) {
            v8_1.skipToGroupEnd();
        } else {
            if (v1_2 != 0) {
                p7 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-258541044, p9, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogDateLine (HostingLogSection.kt:444)");
            }
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(p7, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4602678819172646912))), com.yunke.helper.compose.theme.AppColors.a.A(), 0, 2, 0), v8_1, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v8_2 = v8_1.endRestartGroup();
        if (v8_2 != null) {
            v8_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogDateLine$1(p7, p9, p10));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogEmptyPreview(androidx.compose.runtime.Composer p21, int p22)
    {
        androidx.compose.runtime.Composer v11 = p21.startRestartGroup(-336276676);
        if ((p22 == 0) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-336276676, p22, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogEmptyPreview (HostingLogSection.kt:1493)");
            }
            v11.startReplaceableGroup(-492369756);
            boolean v1_4 = v11.rememberedValue();
            if (v1_4 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                int v4_1 = new androidx.paging.PagingConfig;
                v4_1(16, 0, 0, 16, 0, 0, 50, 0);
                v1_4 = new androidx.paging.Pager(v4_1, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogEmptyPreview$items$1$1.a, 2, 0).getFlow();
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
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogEmptyPreview$1$1 v10_4 = ((androidx.compose.ui.unit.LayoutDirection) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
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
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v2_9, 0, 1, 0), 0, 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogEmptyPreview$1$1(v1_6), v11, 6, 254);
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
            v1_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogEmptyPreview$2(p22));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogEntries(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p17, kotlin.jvm.functions.Function1 p18, kotlin.jvm.functions.Function1 p19, kotlin.jvm.functions.Function0 p20, kotlin.jvm.functions.Function0 p21, androidx.compose.runtime.Composer p22, int p23)
    {
        kotlin.jvm.functions.Function0 v8_1;
        androidx.compose.runtime.ScopeUpdateScope v7_2 = p22.startRestartGroup(87805844);
        if ((p23 & 14) != 0) {
            v8_1 = p23;
        } else {
            kotlin.jvm.functions.Function0 v8_4;
            if (!v7_2.changed(p17)) {
                v8_4 = 2;
            } else {
                v8_4 = 4;
            }
            v8_1 = (v8_4 | p23);
        }
        if ((p23 & 112) == 0) {
            int v10_11;
            if (!v7_2.changedInstance(p18)) {
                v10_11 = 16;
            } else {
                v10_11 = 32;
            }
            v8_1 |= v10_11;
        }
        if ((p23 & 896) == 0) {
            int v10_14;
            if (!v7_2.changedInstance(p19)) {
                v10_14 = 128;
            } else {
                v10_14 = 256;
            }
            v8_1 |= v10_14;
        }
        if ((p23 & 7168) == 0) {
            int v10_17;
            if (!v7_2.changedInstance(p20)) {
                v10_17 = 1024;
            } else {
                v10_17 = 2048;
            }
            v8_1 |= v10_17;
        }
        if ((57344 & p23) == 0) {
            int v10_21;
            if (!v7_2.changedInstance(p21)) {
                v10_21 = 8192;
            } else {
                v10_21 = 16384;
            }
            v8_1 |= v10_21;
        }
        if (((46811 & v8_1) == 9362) && (v7_2.getSkipping())) {
            v7_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(87805844, v8_1, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogEntries (HostingLogSection.kt:1129)");
            }
            String v0_41 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 14)));
            v7_2.startReplaceableGroup(693286680);
            String v0_42 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v0_41, androidx.compose.ui.Alignment.Companion.getTop(), v7_2, 6);
            v7_2.startReplaceableGroup(-1323940314);
            int v11_9 = ((androidx.compose.ui.unit.Density) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v13_2 = ((androidx.compose.ui.unit.LayoutDirection) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v14_2 = ((androidx.compose.ui.platform.ViewConfiguration) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v15 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v12_0 = v15.getConstructor();
            int v10_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
            if (v7_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7_2.startReusableNode();
            if (!v7_2.getInserting()) {
                v7_2.useNode();
            } else {
                v7_2.createNode(v12_0);
            }
            v7_2.disableReusing();
            androidx.compose.runtime.Composer v12_1 = androidx.compose.runtime.Updater.constructor-impl(v7_2);
            androidx.compose.runtime.Updater.set-impl(v12_1, v0_42, v15.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v11_9, v15.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v13_2, v15.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v14_2, v15.getSetViewConfiguration());
            v7_2.enableReusing();
            v10_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7_2)), v7_2, Integer.valueOf(0));
            v7_2.startReplaceableGroup(2058660585);
            String v0_8 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$WhenMappings.a[p17.R().ordinal()];
            if (v0_8 == 4) {
                v7_2.startReplaceableGroup(731895443);
                if (p17.e0()) {
                    com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogActionText("更多画像分析记录", p20, v7_2, (((v8_1 >> 6) & 112) | 6), 0);
                }
                v7_2.endReplaceableGroup();
            } else {
                if (v0_8 == 5) {
                    v7_2.startReplaceableGroup(731895640);
                    if (p17.e0()) {
                        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogActionText("更多互动记录", p21, v7_2, (((v8_1 >> 9) & 112) | 6), 0);
                    }
                    v7_2.endReplaceableGroup();
                } else {
                    if (v0_8 == 6) {
                        v7_2.startReplaceableGroup(731895001);
                        if (p17.N().length() > 0) {
                            v7_2.startReplaceableGroup(511388516);
                            String v0_23 = (v7_2.changed(p18) | v7_2.changed(p17));
                            kotlin.jvm.functions.Function0 v8_8 = v7_2.rememberedValue();
                            if ((v0_23 != null) || (v8_8 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                                v8_8 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogEntries$1$1$1(p18, p17);
                                v7_2.updateRememberedValue(v8_8);
                            }
                            v7_2.endReplaceableGroup();
                            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogActionText("进入对话", ((kotlin.jvm.functions.Function0) v8_8), v7_2, 6, 0);
                        }
                        v7_2.endReplaceableGroup();
                    } else {
                        if (v0_8 == 9) {
                            v7_2.startReplaceableGroup(731895219);
                            if (!p17.E().isEmpty()) {
                                v7_2.startReplaceableGroup(511388516);
                                String v0_31 = (v7_2.changed(p19) | v7_2.changed(p17));
                                kotlin.jvm.functions.Function0 v8_12 = v7_2.rememberedValue();
                                if ((v0_31 != null) || (v8_12 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                                    v8_12 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogEntries$1$2$1(p19, p17);
                                    v7_2.updateRememberedValue(v8_12);
                                }
                                v7_2.endReplaceableGroup();
                                com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogActionText("去查看", ((kotlin.jvm.functions.Function0) v8_12), v7_2, 6, 0);
                            }
                            v7_2.endReplaceableGroup();
                        } else {
                            v7_2.startReplaceableGroup(731895896);
                            v7_2.endReplaceableGroup();
                        }
                    }
                }
            }
            v7_2.endReplaceableGroup();
            v7_2.endNode();
            v7_2.endReplaceableGroup();
            v7_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v7_0 = v7_2.endRestartGroup();
        if (v7_0 != null) {
            v7_0.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogEntries$2(p17, p18, p19, p20, p21, p23));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogExtensionGuestPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(89792440);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(89792440, p4, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogExtensionGuestPreview (HostingLogSection.kt:1447)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTypePreviewCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewRowsOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.h), v3_1, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogExtensionGuestPreview$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogImageAnalysisPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-1023333050);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1023333050, p4, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogImageAnalysisPreview (HostingLogSection.kt:1411)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTypePreviewCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewRowsOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.c), v3_1, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogImageAnalysisPreview$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogInnerBlock(androidx.compose.foundation.shape.RoundedCornerShape p10, kotlin.jvm.functions.Function2 p11, androidx.compose.runtime.Composer p12, int p13)
    {
        int v1_1;
        androidx.compose.runtime.ScopeUpdateScope v12_2 = p12.startRestartGroup(1290723435);
        if ((p13 & 14) != 0) {
            v1_1 = p13;
        } else {
            int v1_0;
            if (!v12_2.changed(p10)) {
                v1_0 = 2;
            } else {
                v1_0 = 4;
            }
            v1_1 = (v1_0 | p13);
        }
        if ((p13 & 112) == 0) {
            androidx.compose.runtime.SkippableUpdater v2_7;
            if (!v12_2.changedInstance(p11)) {
                v2_7 = 16;
            } else {
                v2_7 = 32;
            }
            v1_1 |= v2_7;
        }
        if (((v1_1 & 91) == 18) && (v12_2.getSkipping())) {
            v12_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1290723435, v1_1, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogInnerBlock (HostingLogSection.kt:1086)");
            }
            androidx.compose.runtime.SkippableUpdater v2_15 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v0_11 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.E(), p10), v2_15.R1(), v2_15.S1());
            v12_2.startReplaceableGroup(-483455358);
            androidx.compose.runtime.SkippableUpdater v2_20 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v12_2, 0);
            v12_2.startReplaceableGroup(-1323940314);
            Integer v3_10 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v5_2 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v7 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v8_0 = v7.getConstructor();
            boolean v0_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_11);
            if (v12_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_2.startReusableNode();
            if (!v12_2.getInserting()) {
                v12_2.useNode();
            } else {
                v12_2.createNode(v8_0);
            }
            v12_2.disableReusing();
            androidx.compose.runtime.Composer v8_1 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
            androidx.compose.runtime.Updater.set-impl(v8_1, v2_20, v7.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_1, v3_10, v7.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_1, v5_2, v7.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_1, v6_2, v7.getSetViewConfiguration());
            v12_2.enableReusing();
            v0_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
            v12_2.startReplaceableGroup(2058660585);
            p11.invoke(v12_2, Integer.valueOf(((v1_1 >> 3) & 14)));
            v12_2.endReplaceableGroup();
            v12_2.endNode();
            v12_2.endReplaceableGroup();
            v12_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v12_1 = v12_2.endRestartGroup();
        if (v12_1 != null) {
            v12_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogInnerBlock$2(p10, p11, p13));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogMessageReplyPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(299208194);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(299208194, p4, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogMessageReplyPreview (HostingLogSection.kt:1405)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTypePreviewCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewRowsOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.b), v3_1, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogMessageReplyPreview$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogMomentPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(1316695007);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1316695007, p4, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogMomentPreview (HostingLogSection.kt:1417)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTypePreviewCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewRowsOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.d), v3_1, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogMomentPreview$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogProfileResults(java.util.List p29, androidx.compose.runtime.Composer p30, int p31)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogProfileResults$3 v3_3 = p30.startRestartGroup(-558998936);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-558998936, p31, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogProfileResults (HostingLogSection.kt:1043)");
        }
        if (!p29.isEmpty()) {
            androidx.compose.runtime.ScopeUpdateScope v2_9 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.E2());
            int v4_7 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.ui.Modifier.Companion, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)), 0, 0, 13, 0);
            v3_3.startReplaceableGroup(-483455358);
            androidx.compose.runtime.ScopeUpdateScope v2_10 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v2_9, androidx.compose.ui.Alignment.Companion.getStart(), v3_3, 6);
            v3_3.startReplaceableGroup(-1323940314);
            long v5_15 = ((androidx.compose.ui.unit.Density) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.text.AnnotatedString v6_6 = ((androidx.compose.ui.unit.LayoutDirection) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v7_4 = ((androidx.compose.ui.platform.ViewConfiguration) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v8_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_2 = v8_1.getConstructor();
            int v4_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_7);
            if (v3_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_3.startReusableNode();
            if (!v3_3.getInserting()) {
                v3_3.useNode();
            } else {
                v3_3.createNode(v9_2);
            }
            v3_3.disableReusing();
            int v9_3 = androidx.compose.runtime.Updater.constructor-impl(v3_3);
            androidx.compose.runtime.Updater.set-impl(v9_3, v2_10, v8_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_3, v5_15, v8_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_3, v6_6, v8_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_3, v7_4, v8_1.getSetViewConfiguration());
            v3_3.enableReusing();
            v4_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_3)), v3_3, Integer.valueOf(0));
            v3_3.startReplaceableGroup(2058660585);
            v3_3.startReplaceableGroup(-1396530794);
            androidx.compose.runtime.ScopeUpdateScope v2_1 = p29.iterator();
            while (v2_1.hasNext()) {
                int v4_2 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfileResult) v2_1.next());
                v3_3.startReplaceableGroup(1157296644);
                long v5_2 = v3_3.changed(v4_2);
                androidx.compose.ui.text.AnnotatedString v6_0 = v3_3.rememberedValue();
                if ((v5_2 != 0) || (v6_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v6_0 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$buildProfileSectionText(v4_2);
                    v3_3.updateRememberedValue(v6_0);
                }
                v3_3.endReplaceableGroup();
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogProfileResults$1 v25_1 = v3_3;
                androidx.compose.material.TextKt.Text-IbK3jfQ(((androidx.compose.ui.text.AnnotatedString) v6_0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogInfoRowTextStyle, v25_1, 0, 12582912, 131070);
                v3_3 = v25_1;
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogProfileResults$1 v25_0 = v3_3;
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            v25_0.endNode();
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            androidx.compose.runtime.ScopeUpdateScope v2_3 = v25_0.endRestartGroup();
            if (v2_3 != null) {
                v2_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogProfileResults$3(p29, p31));
                return;
            }
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            androidx.compose.runtime.ScopeUpdateScope v2_7 = v3_3.endRestartGroup();
            if (v2_7 != null) {
                v2_7.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogProfileResults$1(p29, p31));
                return;
            }
        }
        return;
    }

    private static final void HostingLogRow(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p36, kotlin.jvm.functions.Function1 p37, kotlin.jvm.functions.Function1 p38, kotlin.jvm.functions.Function0 p39, kotlin.jvm.functions.Function0 p40, kotlin.jvm.functions.Function1 p41, androidx.compose.runtime.Composer p42, int p43)
    {
        kotlin.jvm.functions.Function1 v2_0;
        int v5_14 = p42.startRestartGroup(435225131);
        if ((p43 & 14) != 0) {
            v2_0 = p43;
        } else {
            kotlin.jvm.functions.Function1 v2_2;
            if (!v5_14.changed(p36)) {
                v2_2 = 2;
            } else {
                v2_2 = 4;
            }
            v2_0 = (v2_2 | p43);
        }
        kotlin.jvm.functions.Function0 v4_1;
        if ((p43 & 112) != 0) {
            v4_1 = p37;
        } else {
            int v6_1;
            v4_1 = p37;
            if (!v5_14.changedInstance(p37)) {
                v6_1 = 16;
            } else {
                v6_1 = 32;
            }
            v2_0 |= v6_1;
        }
        int v6_3;
        if ((p43 & 896) != 0) {
            v6_3 = p38;
        } else {
            int v9_3;
            v6_3 = p38;
            if (!v5_14.changedInstance(p38)) {
                v9_3 = 128;
            } else {
                v9_3 = 256;
            }
            v2_0 |= v9_3;
        }
        if ((p43 & 7168) == 0) {
            int v10_8;
            if (!v5_14.changedInstance(p39)) {
                v10_8 = 1024;
            } else {
                v10_8 = 2048;
            }
            v2_0 |= v10_8;
        }
        if ((57344 & p43) == 0) {
            int v11_16;
            if (!v5_14.changedInstance(p40)) {
                v11_16 = 8192;
            } else {
                v11_16 = 16384;
            }
            v2_0 |= v11_16;
        }
        if ((458752 & p43) == 0) {
            int v11_20;
            if (!v5_14.changedInstance(p41)) {
                v11_20 = 65536;
            } else {
                v11_20 = 131072;
            }
            v2_0 |= v11_20;
        }
        if (((374491 & v2_0) == 74898) && (v5_14.getSkipping())) {
            v5_14.skipToGroupEnd();
            int v9_0 = v5_14;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(435225131, v2_0, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogRow (HostingLogSection.kt:460)");
            }
            kotlin.jvm.functions.Function0 v1_9 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v19 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v11_0 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_9, 0, 1, 0), v19.w1(), 0, 2, 0), com.yunke.helper.compose.theme.AppColors.a.G0(), 0, 2, 0);
            int v34 = (v2_0 & 14);
            v5_14.startReplaceableGroup(1157296644);
            androidx.compose.ui.unit.LayoutDirection v12_1 = v5_14.changed(p36);
            androidx.compose.runtime.Composer v14_0 = v5_14.rememberedValue();
            if ((v12_1 != null) || (v14_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v14_0 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogRow$1$1(p36);
                v5_14.updateRememberedValue(v14_0);
            }
            v5_14.endReplaceableGroup();
            int v11_1 = androidx.compose.ui.draw.DrawModifierKt.drawWithCache(v11_0, ((kotlin.jvm.functions.Function1) v14_0));
            v5_14.startReplaceableGroup(693286680);
            int v20_0 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v21_0 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.unit.LayoutDirection v12_6 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v20_0.getStart(), v21_0.getTop(), v5_14, 0);
            v5_14.startReplaceableGroup(-1323940314);
            long v13_2 = ((androidx.compose.ui.unit.Density) v5_14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v3_2 = ((androidx.compose.ui.unit.LayoutDirection) v5_14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.Composer v14_7 = ((androidx.compose.ui.platform.ViewConfiguration) v5_14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v22_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v15_1 = v22_0.getConstructor();
            int v11_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_1);
            if (v5_14.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_14.startReusableNode();
            if (!v5_14.getInserting()) {
                v5_14.useNode();
            } else {
                v5_14.createNode(v15_1);
            }
            v5_14.disableReusing();
            int v15_2 = androidx.compose.runtime.Updater.constructor-impl(v5_14);
            kotlin.jvm.functions.Function1 v35 = v2_0;
            androidx.compose.runtime.Updater.set-impl(v15_2, v12_6, v22_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_2, v13_2, v22_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_2, v3_2, v22_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_2, v14_7, v22_0.getSetViewConfiguration());
            v5_14.enableReusing();
            v11_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_14)), v5_14, Integer.valueOf(0));
            v5_14.startReplaceableGroup(2058660585);
            int v11_4 = androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v1_9, v19.O1());
            v5_14.startReplaceableGroup(733328855);
            androidx.compose.ui.unit.LayoutDirection v12_9 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v21_0.getTopStart(), 0, v5_14, 0);
            v5_14.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.Composer v14_10 = ((androidx.compose.ui.unit.Density) v5_14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_5 = ((androidx.compose.ui.unit.LayoutDirection) v5_14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v13_7 = ((androidx.compose.ui.platform.ViewConfiguration) v5_14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function1 v2_10 = v22_0.getConstructor();
            int v11_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_4);
            if (v5_14.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_14.startReusableNode();
            if (!v5_14.getInserting()) {
                v5_14.useNode();
            } else {
                v5_14.createNode(v2_10);
            }
            kotlin.jvm.functions.Function0 v3_10;
            kotlin.jvm.functions.Function1 v2_17;
            int v5_0;
            v5_14.disableReusing();
            kotlin.jvm.functions.Function1 v2_11 = androidx.compose.runtime.Updater.constructor-impl(v5_14);
            androidx.compose.runtime.Updater.set-impl(v2_11, v12_9, v22_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v2_11, v14_10, v22_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v2_11, v15_5, v22_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v2_11, v13_7, v22_0.getSetViewConfiguration());
            v5_14.enableReusing();
            v11_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_14)), v5_14, Integer.valueOf(0));
            v5_14.startReplaceableGroup(2058660585);
            v5_14.startReplaceableGroup(-59840710);
            if (!p36.f0()) {
                v9_0 = v5_14;
                v3_10 = 0;
                v2_17 = 0;
                v5_0 = -1323940314;
            } else {
                v3_10 = 0;
                int v16_0 = v5_14;
                v2_17 = 0;
                v5_0 = -1323940314;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231291, v5_14, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.OffsetKt.offset-VpY3zN4(v1_9, v19.K1(), v19.L1()), v19.J1()), 0, 0, 0, 0, v16_0, 440, 120);
                v9_0 = v16_0;
            }
            v9_0.endReplaceableGroup();
            v9_0.endReplaceableGroup();
            v9_0.endNode();
            v9_0.endReplaceableGroup();
            v9_0.endReplaceableGroup();
            int v10_3 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v1_9, 1065353216, 0, 2, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 3)), v19.Q1(), v19.P1(), 1, 0);
            v9_0.startReplaceableGroup(-483455358);
            int v11_11 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v20_0.getTop(), v21_0.getStart(), v9_0, v3_10);
            v9_0.startReplaceableGroup(v5_0);
            int v5_3 = ((androidx.compose.ui.unit.Density) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v12_14 = ((androidx.compose.ui.unit.LayoutDirection) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v13_13 = ((androidx.compose.ui.platform.ViewConfiguration) v9_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v14_13 = v22_0.getConstructor();
            int v10_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_3);
            if (v9_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_0.startReusableNode();
            if (!v9_0.getInserting()) {
                v9_0.useNode();
            } else {
                v9_0.createNode(v14_13);
            }
            v9_0.disableReusing();
            androidx.compose.runtime.Composer v14_14 = androidx.compose.runtime.Updater.constructor-impl(v9_0);
            androidx.compose.runtime.Updater.set-impl(v14_14, v11_11, v22_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_14, v5_3, v22_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_14, v12_14, v22_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_14, v13_13, v22_0.getSetViewConfiguration());
            v9_0.enableReusing();
            v10_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_0)), v9_0, Integer.valueOf(v3_10));
            v9_0.startReplaceableGroup(2058660585);
            v9_0.startReplaceableGroup(137363372);
            if (p36.f0()) {
                int v30_1 = v9_0;
                androidx.compose.material.TextKt.Text--4IGK_g(p36.Y(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogTimeTextStyle, v30_1, 0, 1572864, 65534);
                v9_0 = v30_1;
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_9, androidx.compose.ui.unit.Dp.constructor-impl(((float) 2))), v9_0, 6);
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTitleText(p36.Z(), v2_17, v9_0, 8, 2);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_9, androidx.compose.ui.unit.Dp.constructor-impl(((float) 5))), v9_0, 6);
            }
            v9_0.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogContent(p36, p41, v9_0, (v34 | ((v35 >> 12) & 112)));
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogEntries(p36, v4_1, v6_3, p39, p40, v9_0, (v35 & 65534));
            v9_0.endReplaceableGroup();
            v9_0.endNode();
            v9_0.endReplaceableGroup();
            v9_0.endReplaceableGroup();
            v9_0.endReplaceableGroup();
            v9_0.endNode();
            v9_0.endReplaceableGroup();
            v9_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        int v9_7 = v9_0.endRestartGroup();
        if (v9_7 != 0) {
            v9_7.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogRow$3(p36, p37, p38, p39, p40, p41, p43));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogSectionPreview(androidx.compose.runtime.Composer p21, int p22)
    {
        androidx.compose.runtime.Composer v11 = p21.startRestartGroup(1454334676);
        if ((p22 == 0) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1454334676, p22, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionPreview (HostingLogSection.kt:1467)");
            }
            v11.startReplaceableGroup(-492369756);
            boolean v1_4 = v11.rememberedValue();
            if (v1_4 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                int v4_1 = new androidx.paging.PagingConfig;
                v4_1(16, 0, 0, 16, 0, 0, 50, 0);
                v1_4 = new androidx.paging.Pager(v4_1, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogSectionPreview$items$1$1.a, 2, 0).getFlow();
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
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogSectionPreview$1$1 v10_4 = ((androidx.compose.ui.unit.LayoutDirection) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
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
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v2_9, 0, 1, 0), 0, 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogSectionPreview$1$1(v1_6), v11, 6, 254);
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
            v1_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogSectionPreview$2(p22));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogSocialMediaPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-2103771546);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2103771546, p4, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSocialMediaPreview (HostingLogSection.kt:1453)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTypePreviewCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewRowsOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.j), v3_1, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogSocialMediaPreview$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogTitleRow(androidx.compose.runtime.Composer p33, int p34)
    {
        androidx.compose.runtime.Composer v23;
        androidx.compose.runtime.Composer v9_2 = p33.startRestartGroup(-1541372043);
        if ((p34 == 0) && (v9_2.getSkipping())) {
            v9_2.skipToGroupEnd();
            v23 = v9_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1541372043, p34, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogTitleRow (HostingLogSection.kt:291)");
            }
            float v1_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v27 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.graphics.painter.Painter v2_14 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_1, 0, 1, 0), v27.w1(), 0, 2, 0), com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogCardTopBrush, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(v27.v1(), v27.v1(), 0, 0, 12, 0), 0, 4, 0), v27.Y1(), v27.Y1(), v27.Y1(), androidx.compose.ui.unit.Dp.constructor-impl(((float) 6)));
            androidx.compose.ui.Alignment$Companion v28 = androidx.compose.ui.Alignment.Companion;
            int v3_13 = v28.getCenterVertically();
            v9_2.startReplaceableGroup(693286680);
            int v3_14 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v3_13, v9_2, 48);
            v9_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v4_12 = ((androidx.compose.ui.unit.Density) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v5_9 = ((androidx.compose.ui.unit.LayoutDirection) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_7 = ((androidx.compose.ui.platform.ViewConfiguration) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_5 = v8_2.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v2_16 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_14);
            if (v9_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_2.startReusableNode();
            if (!v9_2.getInserting()) {
                v9_2.useNode();
            } else {
                v9_2.createNode(v10_5);
            }
            v9_2.disableReusing();
            int v10_0 = androidx.compose.runtime.Updater.constructor-impl(v9_2);
            androidx.compose.runtime.Updater.set-impl(v10_0, v3_14, v8_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_0, v4_12, v8_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_0, v5_9, v8_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_0, v7_7, v8_2.getSetViewConfiguration());
            v9_2.enableReusing();
            v2_16.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_2)), v9_2, Integer.valueOf(0));
            v9_2.startReplaceableGroup(2058660585);
            v23 = v9_2;
            androidx.compose.material.TextKt.Text--4IGK_g("工作日志", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogCardTitleTextStyle, v23, 6, 1572864, 65534);
            androidx.compose.runtime.Composer v9_1 = v23;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v1_1, v27.V1()), v9_1, 6);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231274, v9_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE.align(v1_1, v28.getTop()), v27.X1(), v27.W1()), 0, 0, 0, 0, v9_1, 56, 120);
            v23.endReplaceableGroup();
            v23.endNode();
            v23.endReplaceableGroup();
            v23.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_6 = v23.endRestartGroup();
        if (v0_6) {
            v0_6.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogTitleRow$2(p34));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogTitleText(java.util.List p31, androidx.compose.ui.text.TextStyle p32, androidx.compose.runtime.Composer p33, int p34, int p35)
    {
        androidx.compose.ui.text.TextStyle v5_0;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogTitleText$2 v4_4 = p33.startRestartGroup(-329610952);
        if ((p35 & 2) == 0) {
            v5_0 = p32;
        } else {
            v5_0 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogTitleTextStyle;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-329610952, p34, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogTitleText (HostingLogSection.kt:572)");
        }
        if (!p31.isEmpty()) {
            v4_4.startReplaceableGroup(1157296644);
            androidx.compose.runtime.ScopeUpdateScope v3_4 = v4_4.changed(p31);
            androidx.compose.ui.text.AnnotatedString v6_2 = v4_4.rememberedValue();
            if ((v3_4 != null) || (v6_2 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                androidx.compose.runtime.ScopeUpdateScope v3_9 = new androidx.compose.ui.text.AnnotatedString$Builder(0, 1, 0);
                androidx.compose.ui.text.AnnotatedString v6_4 = p31.iterator();
                while (v6_4.hasNext()) {
                    androidx.compose.ui.graphics.Brush v9_1;
                    kotlin.Unit v7_6 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan) v6_4.next());
                    if (!v7_6.e()) {
                        v9_1 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.getHostingHomeTitleBrush();
                    } else {
                        v9_1 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.getHostingHomeStatusBrush();
                    }
                    int v8_1 = v3_9.pushStyle(new androidx.compose.ui.text.SpanStyle(v9_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131070, 0));
                    try {
                        v3_9.append(v7_6.f());
                        v3_9.pop(v8_1);
                    } catch (Throwable v0_1) {
                        v3_9.pop(v8_1);
                        throw v0_1;
                    }
                }
                v6_2 = v3_9.toAnnotatedString();
                v4_4.updateRememberedValue(v6_2);
            }
            v4_4.endReplaceableGroup();
            int v25_1 = v5_0;
            int v26_1 = v4_4;
            androidx.compose.material.TextKt.Text-IbK3jfQ(((androidx.compose.ui.text.AnnotatedString) v6_2), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_1, v26_1, 0, ((p34 << 18) & 29360128), 131070);
            androidx.compose.ui.text.TextStyle v5_3 = v25_1;
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            androidx.compose.runtime.ScopeUpdateScope v3_12 = v26_1.endRestartGroup();
            if (v3_12 != null) {
                v3_12.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogTitleText$2(p31, v5_3, p34, p35));
                return;
            }
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            androidx.compose.runtime.ScopeUpdateScope v3_1 = v4_4.endRestartGroup();
            if (v3_1 != null) {
                v3_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogTitleText$1(p31, v5_0, p34, p35));
                return;
            }
        }
        return;
    }

    private static final void HostingLogTypePreviewCard(java.util.List p13, androidx.compose.runtime.Composer p14, int p15)
    {
        androidx.compose.runtime.Composer v10 = p14.startRestartGroup(21471911);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(21471911, p15, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogTypePreviewCard (HostingLogSection.kt:1352)");
        }
        androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), 0, 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogTypePreviewCard$1(p13), v10, 6, 254);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v14_2 = v10.endRestartGroup();
        if (v14_2 != null) {
            v14_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogTypePreviewCard$2(p13, p15));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogUnknownPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-1946728135);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1946728135, p4, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogUnknownPreview (HostingLogSection.kt:1459)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTypePreviewCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewRowsOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.k), v3_1, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogUnknownPreview$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogVideoCommentPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(231671107);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(231671107, p4, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogVideoCommentPreview (HostingLogSection.kt:1435)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTypePreviewCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewRowsOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.g), v3_1, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogVideoCommentPreview$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void HostingLogWechatGrowthPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-660212372);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-660212372, p4, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogWechatGrowthPreview (HostingLogSection.kt:1441)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTypePreviewCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewRowsOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.f), v3_1, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogWechatGrowthPreview$1(p4));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$HostingLogActionText(String p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogActionText(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$HostingLogAutoGreetingPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogAutoGreetingPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingLogContent(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogContent(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$HostingLogContentPublishPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogContentPublishPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingLogCustomerWakeupPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogCustomerWakeupPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingLogDateBox(String p0, String p1, String p2, String p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogDateBox(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$HostingLogDateHeader(String p0, String p1, String p2, String p3, boolean p4, androidx.compose.runtime.Composer p5, int p6)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogDateHeader(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$HostingLogDateLine(androidx.compose.ui.Modifier p0, androidx.compose.runtime.Composer p1, int p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogDateLine(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$HostingLogEmptyPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogEmptyPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingLogEntries(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p0, kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4, androidx.compose.runtime.Composer p5, int p6)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogEntries(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$HostingLogExtensionGuestPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogExtensionGuestPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingLogImageAnalysisPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogImageAnalysisPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingLogInnerBlock(androidx.compose.foundation.shape.RoundedCornerShape p0, kotlin.jvm.functions.Function2 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogInnerBlock(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$HostingLogMessageReplyPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogMessageReplyPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingLogMomentPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogMomentPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingLogProfileResults(java.util.List p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogProfileResults(p0, p1, p2);
        return;
    }

    public static final synthetic void access$HostingLogRow(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p0, kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function1 p5, androidx.compose.runtime.Composer p6, int p7)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogRow(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final synthetic void access$HostingLogSectionPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogSectionPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingLogSocialMediaPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogSocialMediaPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingLogTitleRow(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTitleRow(p0, p1);
        return;
    }

    public static final synthetic void access$HostingLogTitleText(java.util.List p0, androidx.compose.ui.text.TextStyle p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTitleText(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$HostingLogTypePreviewCard(java.util.List p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogTypePreviewCard(p0, p1, p2);
        return;
    }

    public static final synthetic void access$HostingLogUnknownPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogUnknownPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingLogVideoCommentPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogVideoCommentPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingLogWechatGrowthPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.HostingLogWechatGrowthPreview(p0, p1);
        return;
    }

    public static final synthetic androidx.compose.ui.text.AnnotatedString access$buildProfileSectionText(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfileResult p0)
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.buildProfileSectionText(p0);
    }

    public static final synthetic androidx.compose.ui.text.TextStyle access$getContentInfoRowTextStyle$p()
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.ContentInfoRowTextStyle;
    }

    public static final synthetic androidx.compose.ui.text.TextStyle access$getLogEmptyTextStyle$p()
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogEmptyTextStyle;
    }

    public static final synthetic androidx.compose.ui.text.TextStyle access$getLogInfoMediumBlackStyle$p()
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogInfoMediumBlackStyle;
    }

    public static final synthetic androidx.compose.ui.text.TextStyle access$getLogInfoRowTextStyle$p()
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogInfoRowTextStyle;
    }

    public static final synthetic androidx.compose.ui.text.TextStyle access$getLogSentTextStyle$p()
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogSentTextStyle;
    }

    public static final synthetic long access$getLogTitleLineHeight$p()
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.LogTitleLineHeight;
    }

    public static final synthetic androidx.compose.ui.text.TextStyle access$getMsgTitleTextStyle$p()
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.MsgTitleTextStyle;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSns access$getPreviewMomentSnsSecond$p()
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.PreviewMomentSnsSecond;
    }

    public static final synthetic java.util.List access$previewLogRows()
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows();
    }

    public static final synthetic java.util.List access$previewLogRows$span3(String p0, String p1, String p2)
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$span3(p0, p1, p2);
    }

    private static final androidx.compose.ui.text.AnnotatedString buildProfileSectionText(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfileResult p26)
    {
        androidx.compose.ui.text.AnnotatedString$Builder v1_1 = new androidx.compose.ui.text.AnnotatedString$Builder(0, 1, 0);
        if (p26.f().length() <= 0) {
            if (p26.e().length() > 0) {
                v1_1.append(p26.e());
            }
        } else {
            int v2_3 = v1_1.pushStyle(new androidx.compose.ui.text.SpanStyle(com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.getHostingHomeStatusBrush(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131070, 0));
            try {
                v1_1.append("• ");
                v1_1.pop(v2_3);
                int v2_4 = v1_1.pushStyle(new androidx.compose.ui.text.SpanStyle(com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.getHostingHomeStatusBrush(), 0, 0, androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131062, 0));
                try {
                    v1_1.append(p26.f());
                    v1_1.pop(v2_4);
                } catch (String v0_12) {
                    v1_1.pop(v2_4);
                    throw v0_12;
                }
                if (p26.e().length() > 0) {
                    v1_1.append("\n");
                    v1_1.append(p26.e());
                }
            } catch (String v0_7) {
                v1_1.pop(v2_4);
                throw v0_7;
            }
        }
        return v1_1.toAnnotatedString();
    }

    private static synthetic void getContentInfoRowTextStyle$annotations()
    {
        return;
    }

    private static synthetic void getLogActionTextStyle$annotations()
    {
        return;
    }

    private static synthetic void getLogCardTitleTextStyle$annotations()
    {
        return;
    }

    public static final void hostingLogSection(androidx.compose.foundation.lazy.LazyListScope p11, androidx.paging.compose.LazyPagingItems p12, kotlin.jvm.functions.Function1 p13, kotlin.jvm.functions.Function1 p14, kotlin.jvm.functions.Function0 p15, kotlin.jvm.functions.Function0 p16, kotlin.jvm.functions.Function1 p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "items");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "onFindFriend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "onLookExtension");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "onAnalysisMore");
        kotlin.jvm.functions.Function0 v6 = p16;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "onSnsMore");
        kotlin.jvm.functions.Function1 v7 = p17;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "onProfileClick");
        p11.item("log_header", "logHeader", com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt.INSTANCE.getLambda-1$ui_yxz_dRelease());
        String v0_6 = p12.getItemCount();
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v1_1 = 0;
        int v8 = 0;
        while (v8 < v0_6) {
            com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v2_3 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p12.peek(v8));
            if (v2_3 != null) {
                if ((v1_1 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1.J(), v2_3.J()))) {
                    com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v1_6 = v2_3.Q();
                    String v3_2 = new StringBuilder();
                    v3_2.append("log_date_");
                    v3_2.append(v1_6);
                    p11.item(v3_2.toString(), "logDate", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1741932669, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$hostingLogSection$1(v2_3, v8)));
                }
                p11.item(v2_3.Q(), "logRow", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1753418530, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$hostingLogSection$2(v2_3, p13, p14, p15, v6, v7)));
                v1_1 = v2_3;
            }
            v8++;
            v6 = p16;
            v7 = p17;
        }
        String v13_2 = p12.getLoadState().getRefresh();
        if ((v0_6 != null) || ((v13_2 instanceof androidx.paging.LoadState$Loading))) {
            com.yunke.helper.compose.components.PagingComponentsKt.pagingAppendFooter(p11, p12.getLoadState().getAppend(), v0_6, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$hostingLogSection$3(p12));
            p11.item("log_card_end", "logEnd", com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt.INSTANCE.getLambda-3$ui_yxz_dRelease());
            return;
        } else {
            p11.item("log_empty", "logEmpty", com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt.INSTANCE.getLambda-2$ui_yxz_dRelease());
            return;
        }
    }

    private static final java.util.List previewLogRows()
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind v6 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.a;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v8 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p1", "09:12", "2026-11-02", "", "11", "02", v6, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$1.a);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p2", "10:05", "2026-11-02", "", "11", "02", com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.g, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$2.a);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v16_1 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.c;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v18 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p3", "11:30", "2026-11-02", "", "11", "02", v16_1, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$3.a);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p4", "11:30", "2026-11-02", "", "11", "02", v16_1, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$4.a);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind v25_0 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.d;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p5", "14:20", "2026-11-02", "", "11", "02", v25_0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$5.a);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p6", "14:20", "2026-11-02", "", "11", "02", v25_0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$6.a);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p7", "15:40", "2026-11-02", "", "11", "02", com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.e, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$7.a);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p8", "16:15", "2026-11-02", "", "11", "02", com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.i, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$8.a);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p9", "17:00", "2026-11-02", "", "11", "02", com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.b, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$9.a);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind v25_4 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.f;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p10", "18:30", "2026-11-02", "", "11", "02", v25_4, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$10.a);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind v32 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.h;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p11", "19:45", "2026-11-02", "", "11", "02", v32, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$11.a);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v34_1 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p12", "20:10", "2026-11-02", "", "11", "02", com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.j, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$12.a);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v35_2 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row$default("p13", "20:30", "2026-11-02", "", "11", "02", com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.k, 0, 128, 0);
        java.util.List v0_1 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p14", "09:05", "2026-10-30", "", "10", "30", v6, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$13.a);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p15", "10:50", "2026-10-30", "", "10", "30", v32, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$14.a);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v10 = v18;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v21 = v0_1;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v19 = v34_1;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v20 = v35_2;
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel[] {v8, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row("p16", "21:00", "2025-12-28", "2025", "12", "28", v25_4, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$15.a)}));
    }

    private static final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel previewLogRows$row(String p32, String p33, String p34, String p35, String p36, String p37, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind p38, kotlin.jvm.functions.Function1 p39)
    {
        String v6;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v0_1;
        if (p35.length() != 0) {
            com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v0_5 = new StringBuilder();
            v6 = p35;
            v0_5.append(p35);
            v0_5.append("年");
            v0_1 = v0_5.toString();
        } else {
            v0_1 = "";
            v6 = p35;
        }
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v1_1 = new StringBuilder();
        v1_1.append(v0_1);
        v1_1.append(p36);
        v1_1.append("月");
        v1_1.append(p37);
        v1_1.append("日");
        return ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) p39.invoke(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel(p32, p33, p34, v1_1.toString(), v6, p36, p37, p38, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268435200, 0)));
    }

    static synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel previewLogRows$row$default(String p9, String p10, String p11, String p12, String p13, String p14, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind p15, kotlin.jvm.functions.Function1 p16, int p17, Object p18)
    {
        kotlin.jvm.functions.Function1 v8;
        if ((p17 & 128) == 0) {
            v8 = p16;
        } else {
            v8 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$previewLogRows$row$1.a;
        }
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows$row(p9, p10, p11, p12, p13, p14, p15, v8);
    }

    private static final java.util.List previewLogRows$span3(String p5, String p6, String p7)
    {
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan[] {new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(p5, 0, 2, 0), new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(p6, 1), new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(p7, 0, 2, 0)}));
    }

    private static final java.util.List previewRowsOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind p4)
    {
        java.util.Iterator v0_0 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.previewLogRows();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v0_1 = v0_0.iterator();
        while (v0_1.hasNext()) {
            Object v2_0 = v0_1.next();
            if (((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel) v2_0).R() == p4) {
                v1_1.add(v2_0);
            }
        }
        return v1_1;
    }
}
