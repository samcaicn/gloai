package com.yunke.helper.ui.newMain.screen;
public final class HomeHeaderScreenKt {
    private static final int HOME_TOOL_COLUMNS = 3;
    private static final androidx.compose.ui.graphics.Brush HomeNoticePillTextBrush;
    private static final androidx.compose.ui.graphics.Brush HomePermissionBannerBrush;
    private static final androidx.compose.ui.graphics.Brush HomePermissionBtnBrush;
    private static final androidx.compose.ui.graphics.Brush HomePermissionTextBrush;
    private static final androidx.compose.foundation.shape.RoundedCornerShape HomePillShape;
    private static final androidx.compose.ui.graphics.Brush HomeSegmentBgBrush;
    private static final androidx.compose.ui.graphics.Brush HomeSegmentSelectedTextBrush;
    private static final androidx.compose.ui.graphics.Brush HomeStatNumberBrush;
    private static final androidx.compose.foundation.shape.RoundedCornerShape HomeStatShape;
    private static final androidx.compose.foundation.shape.RoundedCornerShape HomeToolShape;

    static HomeHeaderScreenKt()
    {
        androidx.compose.ui.graphics.Brush v0_0 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeStatShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_0.ig());
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeToolShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_0.Kg());
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomePillShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50);
        androidx.compose.ui.graphics.Brush$Companion v1_0 = androidx.compose.ui.graphics.Brush.Companion;
        androidx.compose.ui.graphics.Brush v0_6 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeNoticePillTextBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v1_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v0_6.Z0()), androidx.compose.ui.graphics.Color.box-impl(v0_6.Y0())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeStatNumberBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v1_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v0_6.q1()), androidx.compose.ui.graphics.Color.box-impl(v0_6.p1())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeSegmentBgBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v1_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v0_6.h1()), androidx.compose.ui.graphics.Color.box-impl(v0_6.g1())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeSegmentSelectedTextBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v1_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v0_6.l1()), androidx.compose.ui.graphics.Color.box-impl(v0_6.k1())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomePermissionBannerBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v1_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v0_6.c1()), androidx.compose.ui.graphics.Color.box-impl(v0_6.b1())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomePermissionTextBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v1_0, new kotlin.Pair[] {kotlin.TuplesKt.to(Float.valueOf(1043878380), androidx.compose.ui.graphics.Color.box-impl(v0_6.X3())), kotlin.TuplesKt.to(Float.valueOf(1065353216), androidx.compose.ui.graphics.Color.box-impl(v0_6.A3()))}), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomePermissionBtnBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v1_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v0_6.e1()), androidx.compose.ui.graphics.Color.box-impl(v0_6.d1())})), 0, 0, 0, 14, 0);
        return;
    }

    public static final void HomeHeaderScreen(com.yunke.helper.ui.newMain.model.HomeHeaderUiState p19, kotlin.jvm.functions.Function1 p20, kotlin.jvm.functions.Function1 p21, kotlin.jvm.functions.Function0 p22, kotlin.jvm.functions.Function2 p23, kotlin.jvm.functions.Function0 p24, kotlin.jvm.functions.Function0 p25, kotlin.jvm.functions.Function0 p26, androidx.compose.runtime.Composer p27, int p28)
    {
        String v6_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "uiState");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "onSegmentChange");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "onToolClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "onAllToolsClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "onStatCardClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "onNoticeClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onPermissionCheckClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "onViewAllClick");
        kotlin.jvm.functions.Function0 v8_1 = p27.startRestartGroup(-753641623);
        if ((p28 & 14) != 0) {
            v6_5 = p28;
        } else {
            String v6_7;
            if (!v8_1.changed(p19)) {
                v6_7 = 2;
            } else {
                v6_7 = 4;
            }
            v6_5 = (v6_7 | p28);
        }
        if ((p28 & 112) == 0) {
            int v10_17;
            if (!v8_1.changedInstance(p20)) {
                v10_17 = 16;
            } else {
                v10_17 = 32;
            }
            v6_5 |= v10_17;
        }
        if ((p28 & 896) == 0) {
            int v10_20;
            if (!v8_1.changedInstance(p21)) {
                v10_20 = 128;
            } else {
                v10_20 = 256;
            }
            v6_5 |= v10_20;
        }
        if ((p28 & 7168) == 0) {
            int v10_23;
            if (!v8_1.changedInstance(p22)) {
                v10_23 = 1024;
            } else {
                v10_23 = 2048;
            }
            v6_5 |= v10_23;
        }
        if ((57344 & p28) == 0) {
            int v10_27;
            if (!v8_1.changedInstance(p23)) {
                v10_27 = 8192;
            } else {
                v10_27 = 16384;
            }
            v6_5 |= v10_27;
        }
        if ((458752 & p28) == 0) {
            int v10_31;
            if (!v8_1.changedInstance(p24)) {
                v10_31 = 65536;
            } else {
                v10_31 = 131072;
            }
            v6_5 |= v10_31;
        }
        if ((3670016 & p28) == 0) {
            int v10_35;
            if (!v8_1.changedInstance(p25)) {
                v10_35 = 524288;
            } else {
                v10_35 = 1048576;
            }
            v6_5 |= v10_35;
        }
        if ((29360128 & p28) == 0) {
            int v10_39;
            if (!v8_1.changedInstance(p26)) {
                v10_39 = 4194304;
            } else {
                v10_39 = 8388608;
            }
            v6_5 |= v10_39;
        }
        if (((23967451 & v6_5) == 4793490) && (v8_1.getSkipping())) {
            v8_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-753641623, v6_5, -1, "com.yunke.helper.ui.newMain.screen.HomeHeaderScreen (HomeHeaderScreen.kt:103)");
            }
            String v5_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v16 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v1_2 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v5_1, 0, 1, 0), v16.q8(), 0, 2, 0);
            v8_1.startReplaceableGroup(-483455358);
            int v9_3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v8_1, 0);
            v8_1.startReplaceableGroup(-1323940314);
            int v10_11 = ((androidx.compose.ui.unit.Density) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_3 = ((androidx.compose.ui.unit.LayoutDirection) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function0 v12_6 = ((androidx.compose.ui.platform.ViewConfiguration) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v17 = androidx.compose.ui.node.ComposeUiNode.Companion;
            boolean v18_0 = v1_2;
            boolean v1_3 = v17.getConstructor();
            int v4_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v18_0);
            if (v8_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8_1.startReusableNode();
            if (!v8_1.getInserting()) {
                v8_1.useNode();
            } else {
                v8_1.createNode(v1_3);
            }
            v8_1.disableReusing();
            boolean v1_4 = androidx.compose.runtime.Updater.constructor-impl(v8_1);
            androidx.compose.runtime.Updater.set-impl(v1_4, v9_3, v17.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v1_4, v10_11, v17.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v1_4, v13_3, v17.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v1_4, v12_6, v17.getSetViewConfiguration());
            v8_1.enableReusing();
            v4_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_1)), v8_1, Integer.valueOf(0));
            v8_1.startReplaceableGroup(2058660585);
            v8_1.startReplaceableGroup(-589136166);
            if (p19.j() > 0) {
                com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeNoticeCard(p19.j(), p24, v8_1, ((v6_5 >> 12) & 112));
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v5_1, v16.Xe()), v8_1, 6);
            }
            v8_1.endReplaceableGroup();
            v8_1.startReplaceableGroup(-589135798);
            if (p19.l()) {
                com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomePermissionBanner(p25, v8_1, ((v6_5 >> 18) & 14));
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v5_1, v16.Xe()), v8_1, 6);
            }
            v8_1.endReplaceableGroup();
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeTitleRow(p19.o(), p20, v8_1, (v6_5 & 112));
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v5_1, v16.Te()), v8_1, 6);
            kotlin.jvm.functions.Function0 v12_7 = v8_1;
            boolean v1_22 = (v6_5 >> 3);
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeStatRow(p19.o(), p19.k(), p19.n(), p23, v12_7, ((v1_22 & 7168) | 576));
            v8_1 = v12_7;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v5_1, v16.Xe()), v8_1, 6);
            kotlin.jvm.functions.Function2 v11_0 = v5_1;
            kotlin.jvm.functions.Function0 v12_8 = v6_5;
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeSectionTitle(2131231520, "快捷工作", "全部工具", p22, v8_1, ((v6_5 & 7168) | 432), 0);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v11_0, v16.Te()), v8_1, 6);
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeToolGrid(p19.p(), p21, v8_1, ((v1_22 & 112) | 8));
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v11_0, v16.Xe()), v8_1, 6);
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeSectionTitle(2131231520, "素材推荐", "查看全部", p26, v8_1, (((v12_8 >> 12) & 7168) | 432), 0);
            v8_1.endReplaceableGroup();
            v8_1.endNode();
            v8_1.endReplaceableGroup();
            v8_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        int v10_14 = v8_1.endRestartGroup();
        if (v10_14 != 0) {
            v10_14.updateScope(new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreen$2(p19, p20, p21, p22, p23, p24, p25, p26, p28));
            return;
        } else {
            return;
        }
    }

    private static final void HomeHeaderScreenPreview(androidx.compose.runtime.Composer p21, int p22)
    {
        androidx.compose.runtime.Composer v10 = p21.startRestartGroup(-560654518);
        if ((p22 == 0) && (v10.getSkipping())) {
            v10.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-560654518, p22, -1, "com.yunke.helper.ui.newMain.screen.HomeHeaderScreenPreview (HomeHeaderScreen.kt:725)");
            }
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$2 v4_2 = new com.yunke.helper.ui.newMain.model.CommonFunctionItem;
            v4_2("话术库", 2131231972, 1, com.yunke.helper.ui.CleanUnreadMessageActivity, 0, 16, 0);
            new com.yunke.helper.ui.newMain.model.CommonFunctionItem("添加客户", 2131231931, 2, com.yunke.helper.ui.CleanUnreadMessageActivity, 0, 16, 0);
            new com.yunke.helper.ui.newMain.model.CommonFunctionItem("自动回复", 2131232142, 3, com.yunke.helper.ui.CleanUnreadMessageActivity, 0, 16, 0);
            new com.yunke.helper.ui.newMain.model.CommonFunctionItem("客户群发", 2131232406, 4, com.yunke.helper.ui.CleanUnreadMessageActivity, 0, 16, 0);
            new com.yunke.helper.ui.newMain.model.CommonFunctionItem("朋友圈互动", 2131232253, 5, com.yunke.helper.ui.CleanUnreadMessageActivity, 0, 16, 0);
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$7 v9_4 = new com.yunke.helper.ui.newMain.model.CommonFunctionItem;
            v9_4("批量点赞", 2131232467, 6, com.yunke.helper.ui.CleanUnreadMessageActivity, 0, 16, 0);
            java.util.List v12_6 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.model.CommonFunctionItem[] {v4_2, v9_4}));
            boolean v1_13 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppColors.a.W3(), 0, 2, 0);
            v10.startReplaceableGroup(-483455358);
            com.yunke.helper.ui.newMain.model.HomeHeaderUiState v2_17 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v10, 0);
            v10.startReplaceableGroup(-1323940314);
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$1 v3_12 = ((androidx.compose.ui.unit.Density) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$3 v5_5 = ((androidx.compose.ui.unit.LayoutDirection) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$4 v6_1 = ((androidx.compose.ui.platform.ViewConfiguration) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$5 v7_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$6 v8_0 = v7_0.getConstructor();
            boolean v1_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_13);
            if (v10.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10.startReusableNode();
            if (!v10.getInserting()) {
                v10.useNode();
            } else {
                v10.createNode(v8_0);
            }
            v10.disableReusing();
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$6 v8_1 = androidx.compose.runtime.Updater.constructor-impl(v10);
            androidx.compose.runtime.Updater.set-impl(v8_1, v2_17, v7_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_1, v3_12, v7_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_1, v5_5, v7_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_1, v6_1, v7_0.getSetViewConfiguration());
            v10.enableReusing();
            v1_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10)), v10, Integer.valueOf(0));
            v10.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.model.HomeHeaderUiState v2_7 = new com.yunke.helper.ui.newMain.model.HomeHeaderUiState;
            v2_7(v12_6, 5, 0, kotlin.collections.CollectionsKt.listOf(new Integer[] {Integer.valueOf(10), Integer.valueOf(3), Integer.valueOf(2)})), kotlin.collections.CollectionsKt.listOf(new Integer[] {Integer.valueOf(8), Integer.valueOf(26), Integer.valueOf(5)})), 1, 0, 68, 0);
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeHeaderScreen(v2_7, com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$1.a, com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$2.a, com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$3.a, com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$4.a, com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$5.a, com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$6.a, com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$1$7.a, v10, 14380464);
            v10.endReplaceableGroup();
            v10.endNode();
            v10.endReplaceableGroup();
            v10.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_10 = v10.endRestartGroup();
        if (v1_10) {
            v1_10.updateScope(new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeHeaderScreenPreview$2(p22));
            return;
        } else {
            return;
        }
    }

    private static final void HomeNoticeCard(int p78, kotlin.jvm.functions.Function0 p79, androidx.compose.runtime.Composer p80, int p81)
    {
        float v3_2;
        androidx.compose.ui.Modifier v2_13 = p80.startRestartGroup(-1259102616);
        if ((p81 & 14) != 0) {
            v3_2 = p81;
        } else {
            float v3_1;
            if (!v2_13.changed(p78)) {
                v3_1 = 2;
            } else {
                v3_1 = 4;
            }
            v3_2 = (v3_1 | p81);
        }
        if ((p81 & 112) == 0) {
            float v4_2;
            if (!v2_13.changedInstance(p79)) {
                v4_2 = 16;
            } else {
                v4_2 = 32;
            }
            v3_2 |= v4_2;
        }
        if (((v3_2 & 91) == 18) && (v2_13.getSkipping())) {
            v2_13.skipToGroupEnd();
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeNoticeCard$2 v16_7 = v2_13;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1259102616, p81, -1, "com.yunke.helper.ui.newMain.screen.HomeNoticeCard (HomeHeaderScreen.kt:173)");
            }
            boolean v1_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v35 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.runtime.Composer v7_9 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_1, 0, 1, 0), v35.k8());
            v2_13.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v36 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.graphics.painter.Painter v9_21 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v36.getTopStart(), 0, v2_13, 0);
            v2_13.startReplaceableGroup(-1323940314);
            int v12_19 = ((androidx.compose.ui.unit.Density) v2_13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_22 = ((androidx.compose.ui.unit.LayoutDirection) v2_13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_19 = ((androidx.compose.ui.platform.ViewConfiguration) v2_13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v37 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v15_16 = v37.getConstructor();
            androidx.compose.runtime.Composer v7_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_9);
            if (v2_13.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_13.startReusableNode();
            if (!v2_13.getInserting()) {
                v2_13.useNode();
            } else {
                v2_13.createNode(v15_16);
            }
            v2_13.disableReusing();
            int v15_17 = androidx.compose.runtime.Updater.constructor-impl(v2_13);
            androidx.compose.runtime.Updater.set-impl(v15_17, v9_21, v37.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_17, v12_19, v37.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_17, v13_22, v37.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_17, v14_19, v37.getSetViewConfiguration());
            v2_13.enableReusing();
            v7_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_13)), v2_13, Integer.valueOf(0));
            v2_13.startReplaceableGroup(2058660585);
            androidx.compose.ui.graphics.painter.Painter v9_3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeNoticeCard$2 v16_1 = v2_13;
            androidx.compose.foundation.layout.BoxScopeInstance v38 = v9_3;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230913, v2_13, 0), 0, v9_3.matchParentSize(v1_1), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillBounds(), 0, 0, v16_1, 24632, 104);
            androidx.compose.ui.graphics.painter.Painter v9_5 = v16_1;
            int v10_2 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_1, 0, 1, 0), v35.m8(), v35.p8(), v35.m8(), v35.p8());
            v9_5.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.Arrangement v39 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Modifier v11_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v39.getTop(), v36.getStart(), v9_5, 0);
            v9_5.startReplaceableGroup(-1323940314);
            int v12_7 = ((androidx.compose.ui.unit.Density) v9_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_4 = ((androidx.compose.ui.unit.LayoutDirection) v9_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_5 = ((androidx.compose.ui.platform.ViewConfiguration) v9_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_2 = v37.getConstructor();
            int v10_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_2);
            if (v9_5.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_5.startReusableNode();
            if (!v9_5.getInserting()) {
                v9_5.useNode();
            } else {
                v9_5.createNode(v15_2);
            }
            v9_5.disableReusing();
            int v15_3 = androidx.compose.runtime.Updater.constructor-impl(v9_5);
            androidx.compose.runtime.Updater.set-impl(v15_3, v11_7, v37.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_3, v12_7, v37.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_3, v13_4, v37.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_3, v14_5, v37.getSetViewConfiguration());
            v9_5.enableReusing();
            v10_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_5)), v9_5, Integer.valueOf(0));
            v9_5.startReplaceableGroup(2058660585);
            float v3_10 = v36.getCenterVertically();
            v9_5.startReplaceableGroup(693286680);
            float v3_11 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v39.getStart(), v3_10, v9_5, 48);
            v9_5.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v11_12 = ((androidx.compose.ui.unit.Density) v9_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_7 = ((androidx.compose.ui.unit.LayoutDirection) v9_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_8 = ((androidx.compose.ui.platform.ViewConfiguration) v9_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_4 = v37.getConstructor();
            androidx.compose.runtime.Composer v7_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_1);
            if (v9_5.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_5.startReusableNode();
            if (!v9_5.getInserting()) {
                v9_5.useNode();
            } else {
                v9_5.createNode(v15_4);
            }
            v9_5.disableReusing();
            int v15_5 = androidx.compose.runtime.Updater.constructor-impl(v9_5);
            androidx.compose.runtime.Updater.set-impl(v15_5, v3_11, v37.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_5, v11_12, v37.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_5, v13_7, v37.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_5, v14_8, v37.getSetViewConfiguration());
            v9_5.enableReusing();
            v7_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_5)), v9_5, Integer.valueOf(0));
            v9_5.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeNoticeCard$2 v16_6 = v9_5;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231517, v9_5, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v1_1, v35.j8(), v35.i8()), 0, 0, 0, 0, v16_6, 440, 120);
            androidx.compose.ui.graphics.painter.Painter v9_7 = v16_6;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v1_1, v35.uf()), v9_7, 6);
            int v10_12 = new androidx.compose.ui.text.AnnotatedString$Builder(0, 1, 0);
            androidx.compose.ui.graphics.Brush v42_0 = com.yunke.helper.compose.theme.AppColors.a;
            int v12_12 = v10_12.pushStyle(new androidx.compose.ui.text.SpanStyle(v42_0.V0(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16382, 0));
            try {
                v10_12.append("即将截止: ");
                v10_12.pop(v12_12);
                int v12_13 = v10_12.pushStyle(new androidx.compose.ui.text.SpanStyle(v42_0.W0(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16382, 0));
                try {
                    v10_12.append(String.valueOf(p78));
                    v10_12.pop(v12_13);
                    int v31_3 = v9_7;
                    androidx.compose.material.TextKt.Text-IbK3jfQ(v10_12.toAnnotatedString(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, v35.o8(), androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v35.o8(), 0, 0, 0, 0, 0, 4128761, 0), v31_3, 0, 3072, 122878);
                    int v15_12 = v31_3;
                    v15_12.endReplaceableGroup();
                    v15_12.endNode();
                    v15_12.endReplaceableGroup();
                    v15_12.endReplaceableGroup();
                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_1, v35.rf()), v15_12, 6);
                    int v10_16 = v1_1;
                    boolean v1_4 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_1, 0, 1, 0), v35.n8()), com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomePillShape), v42_0.X0(), 0, 2, 0), 0, 0, 0, p79, 7, 0), v35.m8(), androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)));
                    androidx.compose.ui.Modifier v2_5 = v36.getCenterVertically();
                    v15_12.startReplaceableGroup(693286680);
                    androidx.compose.ui.Modifier v2_6 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v39.getStart(), v2_5, v15_12, 48);
                    v15_12.startReplaceableGroup(-1323940314);
                    float v3_30 = ((androidx.compose.ui.unit.Density) v15_12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                    float v4_12 = ((androidx.compose.ui.unit.LayoutDirection) v15_12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                    androidx.compose.ui.platform.ViewConfiguration v6_6 = ((androidx.compose.ui.platform.ViewConfiguration) v15_12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                    androidx.compose.runtime.Composer v7_10 = v37.getConstructor();
                    boolean v1_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_4);
                } catch (Throwable v0_2) {
                    v10_16.pop(693286680);
                    throw v0_2;
                }
                if (v15_12.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v15_12.startReusableNode();
                if (!v15_12.getInserting()) {
                    v15_12.useNode();
                } else {
                    v15_12.createNode(v7_10);
                }
                v15_12.disableReusing();
                androidx.compose.runtime.Composer v7_11 = androidx.compose.runtime.Updater.constructor-impl(v15_12);
                androidx.compose.runtime.Updater.set-impl(v7_11, v2_6, v37.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v7_11, v3_30, v37.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v7_11, v4_12, v37.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v7_11, v6_6, v37.getSetViewConfiguration());
                v15_12.enableReusing();
                v1_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_12)), v15_12, Integer.valueOf(0));
                v15_12.startReplaceableGroup(2058660585);
                androidx.compose.ui.graphics.Brush v42_1 = com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeNoticePillTextBrush;
                androidx.compose.ui.text.TextStyle v29_4 = new androidx.compose.ui.text.TextStyle;
                v29_4(v42_1, 0, v35.o8(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554426, 0);
                float v4_13 = v10_16;
                com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeNoticeCard$2 v30_3 = v15_12;
                androidx.compose.material.TextKt.Text--4IGK_g("请您及时处理今日待办任务", androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v10_16, 1065353216, 0, 2, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, v29_4, v30_3, 6, 3120, 55292);
                androidx.compose.ui.text.TextStyle v29_5 = new androidx.compose.ui.text.TextStyle;
                v29_5(v42_1, 0, v35.o8(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554426, 0);
                androidx.compose.material.TextKt.Text--4IGK_g("去完成", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, v29_5, v30_3, 6, 3072, 57342);
                androidx.compose.ui.graphics.painter.Painter v9_25 = v30_3;
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_13, v35.nf()), v9_25, 6);
                v16_7 = v9_25;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231886, v9_25, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v4_13, v35.Ef()), 0, 0, 0, 0, v16_7, 440, 120);
                androidx.compose.ui.graphics.painter.Painter v9_27 = v16_7;
                v9_27.endReplaceableGroup();
                v9_27.endNode();
                v9_27.endReplaceableGroup();
                v9_27.endReplaceableGroup();
                v9_27.endReplaceableGroup();
                v9_27.endNode();
                v9_27.endReplaceableGroup();
                v9_27.endReplaceableGroup();
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231516, v9_27, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.foundation.layout.OffsetKt.offset-VpY3zN4(v38.align(v4_13, v36.getTopEnd()), androidx.compose.ui.unit.Dp.constructor-impl(((float) -15)), androidx.compose.ui.unit.Dp.constructor-impl((- v35.g8()))), v35.h8(), v35.f8()), 0, 0, 0, 0, v16_7, 56, 120);
                v16_7.endReplaceableGroup();
                v16_7.endNode();
                v16_7.endReplaceableGroup();
                v16_7.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } catch (Throwable v0_1) {
                v10_12.pop(v12_13);
                throw v0_1;
            }
        }
        boolean v1_13 = v16_7.endRestartGroup();
        if (v1_13) {
            v1_13.updateScope(new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeNoticeCard$2(p78, p79, p81));
            return;
        } else {
            return;
        }
    }

    private static final void HomePermissionBanner(kotlin.jvm.functions.Function0 p69, androidx.compose.runtime.Composer p70, int p71)
    {
        int v1_4;
        androidx.compose.runtime.Composer v15_3 = p70.startRestartGroup(1956721144);
        if ((p71 & 14) != 0) {
            v1_4 = p71;
        } else {
            int v1_3;
            if (!v15_3.changedInstance(p69)) {
                v1_3 = 2;
            } else {
                v1_3 = 4;
            }
            v1_4 = (v1_3 | p71);
        }
        if (((v1_4 & 11) == 2) && (v15_3.getSkipping())) {
            v15_3.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1956721144, p71, -1, "com.yunke.helper.ui.newMain.screen.HomePermissionBanner (HomeHeaderScreen.kt:324)");
            }
            boolean v0_7 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v33 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v1_26 = androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_7, 0, 1, 0), v33.t8()), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v33.Kg())), com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomePermissionBannerBrush, 0, 0, 6, 0);
            androidx.compose.ui.Alignment$Companion v34 = androidx.compose.ui.Alignment.Companion;
            float v2_31 = v34.getCenterVertically();
            v15_3.startReplaceableGroup(693286680);
            androidx.compose.foundation.layout.Arrangement v35 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            float v2_32 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v35.getStart(), v2_31, v15_3, 48);
            v15_3.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.Composer v6_11 = ((androidx.compose.ui.unit.Density) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.graphics.painter.Painter v8_13 = ((androidx.compose.ui.unit.LayoutDirection) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_9 = ((androidx.compose.ui.platform.ViewConfiguration) v15_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v36 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Modifier v10_8 = v36.getConstructor();
            int v1_28 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_26);
            if (v15_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_3.startReusableNode();
            if (!v15_3.getInserting()) {
                v15_3.useNode();
            } else {
                v15_3.createNode(v10_8);
            }
            v15_3.disableReusing();
            androidx.compose.ui.Modifier v10_9 = androidx.compose.runtime.Updater.constructor-impl(v15_3);
            androidx.compose.runtime.Updater.set-impl(v10_9, v2_32, v36.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_9, v6_11, v36.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_9, v8_13, v36.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_9, v9_9, v36.getSetViewConfiguration());
            v15_3.enableReusing();
            v1_28.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_3)), v15_3, Integer.valueOf(0));
            v15_3.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_7, v33.Af()), v15_3, 6);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231518, v15_3, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_7, v33.I7()), 0, 0, 0, 0, v15_3, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_7, v33.nf()), v15_3, 6);
            int v9_1 = v0_7;
            int v1_7 = v9_1;
            androidx.compose.runtime.Composer v29_0 = v15_3;
            androidx.compose.material.TextKt.Text--4IGK_g("请检查所需权限，还有权限未获取", androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v9_1, 1065353216, 0, 2, 0), 0, v33.xg(), 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomePermissionTextBrush, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0), v29_0, 3078, 1575984, 55284);
            androidx.compose.runtime.Composer v15_1 = v29_0;
            int v9_4 = v1_7;
            boolean v0_5 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v1_7, v33.w8(), v33.u8()), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50)), com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomePermissionBtnBrush, 0, 0, 6, 0), 0, 0, 0, p69, 7, 0);
            int v1_10 = v35.getCenter();
            float v2_17 = v34.getCenterVertically();
            v15_1.startReplaceableGroup(693286680);
            int v1_12 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v1_10, v2_17, v15_1, 54);
            v15_1.startReplaceableGroup(-1323940314);
            float v2_20 = ((androidx.compose.ui.unit.Density) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v3_4 = ((androidx.compose.ui.unit.LayoutDirection) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_3 = ((androidx.compose.ui.platform.ViewConfiguration) v15_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v6_6 = v36.getConstructor();
            boolean v0_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_5);
            if (v15_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v15_1.startReusableNode();
            if (!v15_1.getInserting()) {
                v15_1.useNode();
            } else {
                v15_1.createNode(v6_6);
            }
            v15_1.disableReusing();
            androidx.compose.runtime.Composer v6_7 = androidx.compose.runtime.Updater.constructor-impl(v15_1);
            androidx.compose.runtime.Updater.set-impl(v6_7, v1_12, v36.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_7, v2_20, v36.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_7, v3_4, v36.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_7, v5_3, v36.getSetViewConfiguration());
            v15_1.enableReusing();
            v0_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v15_1)), v15_1, Integer.valueOf(0));
            v15_1.startReplaceableGroup(2058660585);
            int v1_20 = v9_4;
            androidx.compose.runtime.Composer v29_1 = v15_1;
            androidx.compose.material.TextKt.Text--4IGK_g("去检查", 0, androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v33.v8(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v29_1, 3462, 0, 131058);
            v15_3 = v29_1;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v1_20, v33.cf()), v15_3, 6);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231519, v15_3, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v1_20, v33.s8(), v33.r8()), 0, 0, 0, 0, v15_3, 440, 120);
            v15_3.endReplaceableGroup();
            v15_3.endNode();
            v15_3.endReplaceableGroup();
            v15_3.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v1_20, v33.zf()), v15_3, 6);
            v15_3.endReplaceableGroup();
            v15_3.endNode();
            v15_3.endReplaceableGroup();
            v15_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_17 = v15_3.endRestartGroup();
        if (v0_17) {
            v0_17.updateScope(new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomePermissionBanner$2(p69, p71));
            return;
        } else {
            return;
        }
    }

    private static final void HomeSectionTitle(int p68, String p69, String p70, kotlin.jvm.functions.Function0 p71, androidx.compose.runtime.Composer p72, int p73, int p74)
    {
        int v2_0;
        androidx.compose.runtime.Composer v13_1 = p72.startRestartGroup(-881682883);
        if ((p74 & 1) == 0) {
            if ((p73 & 14) != 0) {
                v2_0 = p73;
            } else {
                int v2_2;
                if (!v13_1.changed(p68)) {
                    v2_2 = 2;
                } else {
                    v2_2 = 4;
                }
                v2_0 = (v2_2 | p73);
            }
        } else {
            v2_0 = (p73 | 6);
        }
        androidx.compose.ui.graphics.painter.Painter v6_0;
        if ((p74 & 2) == 0) {
            v6_0 = p69;
            if ((p73 & 112) == 0) {
                int v3_3;
                if (!v13_1.changed(p69)) {
                    v3_3 = 16;
                } else {
                    v3_3 = 32;
                }
                v2_0 |= v3_3;
            }
        } else {
            v2_0 |= 48;
            v6_0 = p69;
        }
        androidx.compose.ui.Modifier$Companion v4_6;
        int v3_4 = (p74 & 4);
        if (v3_4 == 0) {
            if ((p73 & 896) != 0) {
                v4_6 = p70;
            } else {
                int v7_18;
                v4_6 = p70;
                if (!v13_1.changed(p70)) {
                    v7_18 = 128;
                } else {
                    v7_18 = 256;
                }
                v2_0 |= v7_18;
            }
        } else {
            v2_0 |= 384;
        }
        androidx.compose.ui.Modifier v8_14;
        int v7_20 = (p74 & 8);
        if (v7_20 == 0) {
            if ((p73 & 7168) != 0) {
                v8_14 = p71;
            } else {
                int v9_16;
                v8_14 = p71;
                if (!v13_1.changedInstance(p71)) {
                    v9_16 = 1024;
                } else {
                    v9_16 = 2048;
                }
                v2_0 |= v9_16;
            }
        } else {
            v2_0 |= 3072;
        }
        if (((v2_0 & 5851) == 1170) && (v13_1.getSkipping())) {
            v13_1.skipToGroupEnd();
            int v3_5 = v4_6;
            androidx.compose.ui.Modifier$Companion v4_14 = v8_14;
        } else {
            if (v3_4 != 0) {
                v4_6 = 0;
            }
            int v3_6;
            if (v7_20 == 0) {
                v3_6 = v8_14;
            } else {
                v3_6 = 0;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-881682883, v2_0, -1, "com.yunke.helper.ui.newMain.screen.HomeSectionTitle (HomeHeaderScreen.kt:587)");
            }
            float v0_18 = androidx.compose.ui.Modifier.Companion;
            int v10_10 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_18, 0, 1, 0);
            androidx.compose.ui.Alignment$Companion v31 = androidx.compose.ui.Alignment.Companion;
            int v11_4 = v31.getCenterVertically();
            v13_1.startReplaceableGroup(693286680);
            androidx.compose.foundation.layout.Arrangement v32 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v11_5 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v32.getStart(), v11_4, v13_1, 48);
            v13_1.startReplaceableGroup(-1323940314);
            int v7_0 = ((androidx.compose.ui.unit.Density) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v8_2 = ((androidx.compose.ui.unit.LayoutDirection) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v33 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_0 = v33.getConstructor();
            int v10_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_10);
            if (v13_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_1.startReusableNode();
            if (!v13_1.getInserting()) {
                v13_1.useNode();
            } else {
                v13_1.createNode(v12_0);
            }
            int v5_2;
            v13_1.disableReusing();
            int v12_1 = androidx.compose.runtime.Updater.constructor-impl(v13_1);
            androidx.compose.runtime.Updater.set-impl(v12_1, v11_5, v33.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v7_0, v33.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v8_2, v33.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v9_2, v33.getSetViewConfiguration());
            v13_1.enableReusing();
            v10_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_1)), v13_1, Integer.valueOf(0));
            v13_1.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppDimensions v35 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v26_0 = new androidx.compose.ui.text.TextStyle;
            v26_0(com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.getTaskTitleBrush(), 0, v35.J8(), androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 0, 32505842, 0);
            androidx.compose.runtime.Composer v27_0 = v13_1;
            int v37 = 48;
            int v38 = -1323940314;
            String v41_1 = v2_0;
            int v70_1 = v4_6;
            androidx.compose.material.TextKt.Text--4IGK_g(v6_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, v26_0, v27_0, ((v2_0 >> 3) & 14), 3120, 55294);
            v13_1 = v27_0;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p68, v13_1, (v41_1 & 14)), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v0_18, v35.Z7(), v35.Y7()), 0, 0, 0, 0, v13_1, 440, 120);
            int v15_2 = v0_18;
            androidx.compose.ui.graphics.painter.Painter v6_3 = v15_2;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v15_2, 1065353216, 0, 2, 0), v13_1, 0);
            v13_1.startReplaceableGroup(2093336838);
            if ((v70_1 == 0) || (v3_6 == 0)) {
                v5_2 = v70_1;
            } else {
                v13_1.startReplaceableGroup(1157296644);
                float v0_4 = v13_1.changed(v3_6);
                int v7_9 = v13_1.rememberedValue();
                if ((v0_4 != 0) || (v7_9 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v7_9 = new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeSectionTitle$1$onAllClickRemembered$1$1(v3_6);
                    v13_1.updateRememberedValue(v7_9);
                }
                v13_1.endReplaceableGroup();
                float v0_9 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.ui.draw.ClipKt.clip(v6_3, com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomePillShape), 0, 0, 0, ((kotlin.jvm.functions.Function0) v7_9), 7, 0), 0, v35.nf(), 1, 0);
                androidx.compose.ui.Modifier$Companion v4_1 = v31.getCenterVertically();
                v13_1.startReplaceableGroup(693286680);
                androidx.compose.ui.Modifier$Companion v4_2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v32.getStart(), v4_1, v13_1, 48);
                v13_1.startReplaceableGroup(-1323940314);
                int v5_8 = ((androidx.compose.ui.unit.Density) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v7_15 = ((androidx.compose.ui.unit.LayoutDirection) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                androidx.compose.ui.Modifier v8_10 = ((androidx.compose.ui.platform.ViewConfiguration) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v9_11 = v33.getConstructor();
                float v0_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_9);
                if (v13_1.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v13_1.startReusableNode();
                if (!v13_1.getInserting()) {
                    v13_1.useNode();
                } else {
                    v13_1.createNode(v9_11);
                }
                v13_1.disableReusing();
                int v9_12 = androidx.compose.runtime.Updater.constructor-impl(v13_1);
                androidx.compose.runtime.Updater.set-impl(v9_12, v4_2, v33.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v9_12, v5_8, v33.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v9_12, v7_15, v33.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v9_12, v8_10, v33.getSetViewConfiguration());
                v13_1.enableReusing();
                v0_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_1)), v13_1, Integer.valueOf(0));
                v13_1.startReplaceableGroup(2058660585);
                androidx.compose.runtime.Composer v27_1 = v13_1;
                androidx.compose.ui.Modifier$Companion v4_13 = v6_3;
                androidx.compose.ui.graphics.painter.Painter v6_4 = v70_1;
                androidx.compose.material.TextKt.Text--4IGK_g(v6_4, 0, com.yunke.helper.compose.theme.AppColors.a.o3(), v35.H8(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27_1, (((v41_1 >> 6) & 14) | 3456), 0, 131058);
                v5_2 = v6_4;
                v13_1 = v27_1;
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_13, v35.nf()), v13_1, 6);
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231886, v13_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v4_13, v35.Ef()), 0, 0, 0, 0, v13_1, 440, 120);
                v13_1.endReplaceableGroup();
                v13_1.endNode();
                v13_1.endReplaceableGroup();
                v13_1.endReplaceableGroup();
            }
            v13_1.endReplaceableGroup();
            v13_1.endReplaceableGroup();
            v13_1.endNode();
            v13_1.endReplaceableGroup();
            v13_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_14 = v3_6;
            v3_5 = v5_2;
        }
        int v7_19 = v13_1.endRestartGroup();
        if (v7_19 != 0) {
            v7_19.updateScope(new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeSectionTitle$2(p68, p69, v3_5, v4_14, p73, p74));
            return;
        } else {
            return;
        }
    }

    private static final void HomeSegmentText(String p46, boolean p47, kotlin.jvm.functions.Function0 p48, androidx.compose.runtime.Composer p49, int p50)
    {
        androidx.compose.ui.Modifier v3_0;
        String v0_0 = p46;
        androidx.compose.runtime.Composer v10 = p49.startRestartGroup(-366192350);
        if ((p50 & 14) != 0) {
            v3_0 = p50;
        } else {
            androidx.compose.ui.Modifier v3_8;
            if (!v10.changed(p46)) {
                v3_8 = 2;
            } else {
                v3_8 = 4;
            }
            v3_0 = (v3_8 | p50);
        }
        if ((p50 & 112) == 0) {
            long v4_6;
            if (!v10.changed(p47)) {
                v4_6 = 16;
            } else {
                v4_6 = 32;
            }
            v3_0 |= v4_6;
        }
        if ((p50 & 896) == 0) {
            long v4_10;
            if (!v10.changedInstance(p48)) {
                v4_10 = 128;
            } else {
                v4_10 = 256;
            }
            v3_0 |= v4_10;
        }
        androidx.compose.runtime.Composer v21_0;
        int v11_2 = v3_0;
        if (((v11_2 & 731) == 146) && (v10.getSkipping())) {
            v10.skipToGroupEnd();
            v21_0 = v10;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-366192350, v11_2, -1, "com.yunke.helper.ui.newMain.screen.HomeSegmentText (HomeHeaderScreen.kt:452)");
            }
            int v12_2 = androidx.compose.ui.Modifier.Companion;
            long v13_2 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v2_16 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v12_2, v13_2.B8()), v13_2.A8()), 0, 0, 0, p48, 7, 0);
            androidx.compose.ui.Modifier v3_20 = androidx.compose.ui.Alignment.Companion.getCenter();
            v10.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v3_21 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_20, 0, v10, 6);
            v10.startReplaceableGroup(-1323940314);
            long v4_19 = ((androidx.compose.ui.unit.Density) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_7 = ((androidx.compose.ui.unit.LayoutDirection) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.text.font.FontWeight v7_5 = ((androidx.compose.ui.platform.ViewConfiguration) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.text.TextStyle v14_5 = v8_3.getConstructor();
            long v2_17 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_16);
            if (v10.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10.startReusableNode();
            if (!v10.getInserting()) {
                v10.useNode();
            } else {
                v10.createNode(v14_5);
            }
            v10.disableReusing();
            androidx.compose.ui.text.TextStyle v14_0 = androidx.compose.runtime.Updater.constructor-impl(v10);
            androidx.compose.runtime.Updater.set-impl(v14_0, v3_21, v8_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_0, v4_19, v8_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_0, v6_7, v8_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_0, v7_5, v8_3.getSetViewConfiguration());
            v10.enableReusing();
            v2_17.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10)), v10, Integer.valueOf(0));
            v10.startReplaceableGroup(2058660585);
            v10.startReplaceableGroup(-426764349);
            if (p47) {
                int v16_0 = com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomePillShape;
                long v2_4 = com.yunke.helper.compose.theme.AppColors.a;
                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v12_2, 0, 1, 0), v13_2.C8()), v13_2.D8(), v16_0, 0, v2_4.i1(), v2_4.i1(), 4, 0), v16_0), v2_4.G0(), 0, 2, 0), v10, 0);
            }
            v10.endReplaceableGroup();
            if (!p47) {
                String v0_1 = v10;
                v0_1.startReplaceableGroup(-426763301);
                v21_0 = v0_1;
                v0_0 = p46;
                androidx.compose.material.TextKt.Text--4IGK_g(p46, 0, com.yunke.helper.compose.theme.AppColors.a.j1(), v13_2.E8(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, v21_0, ((v11_2 & 14) | 200064), 3072, 122834);
                v21_0.endReplaceableGroup();
            } else {
                v10.startReplaceableGroup(-426763675);
                v21_0 = v10;
                androidx.compose.material.TextKt.Text--4IGK_g(p46, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeSegmentSelectedTextBrush, 0, v13_2.E8(), androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554418, 0), v21_0, (v11_2 & 14), 3072, 57342);
                v21_0.endReplaceableGroup();
                v0_0 = p46;
            }
            v21_0.endReplaceableGroup();
            v21_0.endNode();
            v21_0.endReplaceableGroup();
            v21_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_8 = v21_0.endRestartGroup();
        if (v1_8) {
            v1_8.updateScope(new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeSegmentText$2(v0_0, p47, p48, p50));
            return;
        } else {
            return;
        }
    }

    private static final void HomeStatCard(String p65, String p66, kotlin.jvm.functions.Function0 p67, androidx.compose.ui.Modifier p68, androidx.compose.runtime.Composer p69, int p70, int p71)
    {
        String v2_0;
        kotlin.jvm.functions.Function0 v6_0;
        androidx.compose.ui.Modifier v1_4 = p69.startRestartGroup(2130956590);
        if ((p71 & 1) == 0) {
            v6_0 = p65;
            if ((p70 & 14) != 0) {
                v2_0 = p70;
            } else {
                String v2_2;
                if (!v1_4.changed(p65)) {
                    v2_2 = 2;
                } else {
                    v2_2 = 4;
                }
                v2_0 = (v2_2 | p70);
            }
        } else {
            v2_0 = (p70 | 6);
            v6_0 = p65;
        }
        kotlin.jvm.functions.Function0 v3_2;
        if ((p71 & 2) == 0) {
            if ((p70 & 112) != 0) {
                v3_2 = p66;
            } else {
                androidx.compose.ui.Modifier v4_1;
                v3_2 = p66;
                if (!v1_4.changed(p66)) {
                    v4_1 = 16;
                } else {
                    v4_1 = 32;
                }
                v2_0 |= v4_1;
            }
        } else {
            v2_0 |= 48;
        }
        androidx.compose.ui.platform.ViewConfiguration v11_3;
        if ((p71 & 4) == 0) {
            v11_3 = p67;
            if ((p70 & 896) == 0) {
                androidx.compose.ui.Modifier v4_5;
                if (!v1_4.changedInstance(p67)) {
                    v4_5 = 128;
                } else {
                    v4_5 = 256;
                }
                v2_0 |= v4_5;
            }
        } else {
            v2_0 |= 384;
            v11_3 = p67;
        }
        int v7_11;
        androidx.compose.ui.Modifier v4_6 = (p71 & 8);
        if (v4_6 == null) {
            if ((p70 & 7168) != 0) {
                v7_11 = p68;
            } else {
                long v8_17;
                v7_11 = p68;
                if (!v1_4.changed(p68)) {
                    v8_17 = 1024;
                } else {
                    v8_17 = 2048;
                }
                v2_0 |= v8_17;
            }
        } else {
            v2_0 |= 3072;
        }
        if (((v2_0 & 5851) == 1170) && (v1_4.getSkipping())) {
            v1_4.skipToGroupEnd();
            String v27_1 = v1_4;
            androidx.compose.ui.Modifier v4_7 = v7_11;
        } else {
            if (v4_6 == null) {
                v4_7 = v7_11;
            } else {
                v4_7 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2130956590, v2_0, -1, "com.yunke.helper.ui.newMain.screen.HomeStatCard (HomeHeaderScreen.kt:538)");
            }
            boolean v0_7 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v14_5 = com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeStatShape;
            com.yunke.helper.compose.theme.AppColors v31 = com.yunke.helper.compose.theme.AppColors.a;
            int v7_16 = androidx.compose.ui.graphics.Color.Companion;
            int v7_1 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v4_7, v0_7.F8()), v0_7.jg(), v14_5, 0, v31.n1(), v31.n1(), 4, 0), v14_5), v7_16.getWhite-0d7_KjU(), 0, 2, 0), v0_7.kg(), v7_16.getWhite-0d7_KjU(), v14_5), 0, 0, 0, v11_3, 7, 0);
            long v8_3 = androidx.compose.ui.Alignment.Companion.getCenterHorizontally();
            v1_4.startReplaceableGroup(-483455358);
            long v8_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v8_3, v1_4, 48);
            v1_4.startReplaceableGroup(-1323940314);
            int v9_8 = ((androidx.compose.ui.unit.Density) v1_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v10_4 = ((androidx.compose.ui.unit.LayoutDirection) v1_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) v1_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_1 = v12_2.getConstructor();
            int v7_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_1);
            if (v1_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_4.startReusableNode();
            if (!v1_4.getInserting()) {
                v1_4.useNode();
            } else {
                v1_4.createNode(v13_1);
            }
            v1_4.disableReusing();
            int v13_2 = androidx.compose.runtime.Updater.constructor-impl(v1_4);
            androidx.compose.runtime.Updater.set-impl(v13_2, v8_4, v12_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_2, v9_8, v12_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_2, v10_4, v12_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_2, v11_2, v12_2.getSetViewConfiguration());
            v1_4.enableReusing();
            v7_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_4)), v1_4, Integer.valueOf(0));
            v1_4.startReplaceableGroup(2058660585);
            int v7_4 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v7_4, v0_7.Ue()), v1_4, 6);
            int v26_0 = new androidx.compose.ui.text.TextStyle;
            v26_0(com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeStatNumberBrush, 0, v0_7.I8(), androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554418, 0);
            v27_1 = v1_4;
            androidx.compose.ui.Modifier v1_1 = v7_4;
            androidx.compose.material.TextKt.Text--4IGK_g(v6_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, v26_0, v27_1, (v2_0 & 14), 3072, 57342);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_1, v0_7.if()), v27_1, 6);
            androidx.compose.material.TextKt.Text--4IGK_g(v3_2, 0, v31.o1(), v0_7.H8(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, v27_1, (((v2_0 >> 3) & 14) | 3456), 3072, 122866);
            v27_1.endReplaceableGroup();
            v27_1.endNode();
            v27_1.endReplaceableGroup();
            v27_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        int v7_9 = v27_1.endRestartGroup();
        if (v7_9 != 0) {
            v7_9.updateScope(new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeStatCard$2(p65, p66, p67, v4_7, p70, p71));
            return;
        } else {
            return;
        }
    }

    private static final void HomeStatRow(int p21, java.util.List p22, java.util.List p23, kotlin.jvm.functions.Function2 p24, androidx.compose.runtime.Composer p25, int p26)
    {
        int v12;
        androidx.compose.runtime.Composer v9 = p25.startRestartGroup(-999504958);
        if (!androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            v12 = p26;
        } else {
            v12 = p26;
            androidx.compose.runtime.ComposerKt.traceEventStart(-999504958, p26, -1, "com.yunke.helper.ui.newMain.screen.HomeStatRow (HomeHeaderScreen.kt:506)");
        }
        java.util.List v2_4;
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeStatRow$2 v0_6 = com.yunke.helper.ui.newMain.model.HomeSegmentDef.values()[p21];
        if (p21 != com.yunke.helper.ui.newMain.model.HomeSegmentDef.c.ordinal()) {
            v2_4 = p23;
        } else {
            v2_4 = p22;
        }
        int v3_8 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0);
        String v5_13 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.G8());
        v9.startReplaceableGroup(693286680);
        String v5_14 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v5_13, androidx.compose.ui.Alignment.Companion.getTop(), v9, 6);
        v9.startReplaceableGroup(-1323940314);
        androidx.compose.runtime.ScopeUpdateScope v6_12 = ((androidx.compose.ui.unit.Density) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        kotlin.jvm.functions.Function0 v7_9 = ((androidx.compose.ui.unit.LayoutDirection) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.Modifier v8_5 = ((androidx.compose.ui.platform.ViewConfiguration) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v10_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v11_1 = v10_1.getConstructor();
        int v3_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_8);
        if (v9.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v9.startReusableNode();
        if (!v9.getInserting()) {
            v9.useNode();
        } else {
            v9.createNode(v11_1);
        }
        v9.disableReusing();
        int v11_2 = androidx.compose.runtime.Updater.constructor-impl(v9);
        androidx.compose.runtime.Updater.set-impl(v11_2, v5_14, v10_1.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v11_2, v6_12, v10_1.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v11_2, v7_9, v10_1.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v11_2, v8_5, v10_1.getSetViewConfiguration());
        v9.enableReusing();
        v3_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9)), v9, Integer.valueOf(0));
        v9.startReplaceableGroup(2058660585);
        v9.startReplaceableGroup(-886399825);
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeStatRow$2 v0_1 = v0_6.b().iterator();
        int v3_1 = 0;
        while (v0_1.hasNext()) {
            String v5_2 = v0_1.next();
            int v20 = (v3_1 + 1);
            if (v3_1 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            androidx.compose.runtime.ScopeUpdateScope v6_2 = ((String) v5_2);
            String v5_3 = Integer.valueOf(p21);
            kotlin.jvm.functions.Function0 v7_0 = Integer.valueOf(v3_1);
            v9.startReplaceableGroup(1618982084);
            String v5_6 = ((v9.changed(v5_3) | v9.changed(p24)) | v9.changed(v7_0));
            kotlin.jvm.functions.Function0 v7_2 = v9.rememberedValue();
            if ((v5_6 != null) || (v7_2 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v7_2 = new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeStatRow$1$1$onCardClick$1$1(p24, p21, v3_1);
                v9.updateRememberedValue(v7_2);
            }
            int v3_4;
            v9.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v7_4 = ((kotlin.jvm.functions.Function0) v7_2);
            if ((v3_1 < 0) || (v3_1 > kotlin.collections.CollectionsKt.getLastIndex(v2_4))) {
                v3_4 = Integer.valueOf(0);
            } else {
                v3_4 = v2_4.get(v3_1);
            }
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeStatCard(String.valueOf(((Number) v3_4).intValue()), v6_2, v7_4, androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v9, 0, 0);
            v3_1 = v20;
        }
        v9.endReplaceableGroup();
        v9.endReplaceableGroup();
        v9.endNode();
        v9.endReplaceableGroup();
        v9.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v6_0 = v9.endRestartGroup();
        if (v6_0 != null) {
            v6_0.updateScope(new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeStatRow$2(p21, p22, p23, p24, v12));
            return;
        } else {
            return;
        }
    }

    private static final void HomeTitleRow(int p66, kotlin.jvm.functions.Function1 p67, androidx.compose.runtime.Composer p68, int p69)
    {
        kotlin.jvm.functions.Function0 v4_3;
        androidx.compose.runtime.Composer v11_1 = p68.startRestartGroup(-1339168979);
        if ((p69 & 14) != 0) {
            v4_3 = p69;
        } else {
            kotlin.jvm.functions.Function0 v4_2;
            if (!v11_1.changed(p66)) {
                v4_2 = 2;
            } else {
                v4_2 = 4;
            }
            v4_3 = (p69 | v4_2);
        }
        if ((p69 & 112) == 0) {
            String v6_5;
            if (!v11_1.changedInstance(p67)) {
                v6_5 = 16;
            } else {
                v6_5 = 32;
            }
            v4_3 |= v6_5;
        }
        if (((v4_3 & 91) == 18) && (v11_1.getSkipping())) {
            v11_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1339168979, v4_3, -1, "com.yunke.helper.ui.newMain.screen.HomeTitleRow (HomeHeaderScreen.kt:389)");
            }
            int v3_14 = androidx.compose.ui.Modifier.Companion;
            kotlin.jvm.functions.Function0 v4_16 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_14, 0, 1, 0);
            androidx.compose.ui.Alignment$Companion v29 = androidx.compose.ui.Alignment.Companion;
            String v6_25 = v29.getCenterVertically();
            v11_1.startReplaceableGroup(693286680);
            androidx.compose.foundation.layout.Arrangement v30 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            String v6_26 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v30.getStart(), v6_25, v11_1, 48);
            v11_1.startReplaceableGroup(-1323940314);
            int v12_12 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.graphics.Brush v13_7 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_5 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v31 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v15_5 = v31.getConstructor();
            kotlin.jvm.functions.Function0 v4_18 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_16);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v15_5);
            }
            v11_1.disableReusing();
            int v15_6 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v15_6, v6_26, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_6, v12_12, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_6, v13_7, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_6, v14_5, v31.getSetViewConfiguration());
            v11_1.enableReusing();
            v4_18.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppDimensions v33 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.runtime.Composer v25 = v11_1;
            int v38 = -1323940314;
            androidx.compose.material.TextKt.Text--4IGK_g("今日概况", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.getTaskTitleBrush(), 0, v33.J8(), androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 0, 32505842, 0), v25, 6, 3120, 55294);
            v11_1 = v25;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231520, v11_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v3_14, v33.Z7(), v33.Y7()), 0, 0, 0, 0, v11_1, 440, 120);
            androidx.compose.ui.graphics.Brush v13_3 = v3_14;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v13_3, 1065353216, 0, 2, 0), v11_1, 0);
            v11_1.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function0 v4_7 = v11_1.changed(p67);
            int v5_10 = v11_1.rememberedValue();
            if ((v4_7 != null) || (v5_10 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_10 = new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeTitleRow$1$onLeftClick$1$1(p67);
                v11_1.updateRememberedValue(v5_10);
            }
            v11_1.endReplaceableGroup();
            int v5_12 = ((kotlin.jvm.functions.Function0) v5_10);
            v11_1.startReplaceableGroup(1157296644);
            int v3_3 = v11_1.changed(p67);
            kotlin.jvm.functions.Function0 v4_10 = v11_1.rememberedValue();
            if ((v3_3 != 0) || (v4_10 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v4_10 = new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeTitleRow$1$onRightClick$1$1(p67);
                v11_1.updateRememberedValue(v4_10);
            }
            v11_1.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v4_12 = ((kotlin.jvm.functions.Function0) v4_10);
            int v3_9 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v13_3, v33.A8()), com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomePillShape), com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeSegmentBgBrush, 0, 0, 6, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)));
            String v6_13 = v29.getCenterVertically();
            v11_1.startReplaceableGroup(693286680);
            String v6_14 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v30.getStart(), v6_13, v11_1, 48);
            v11_1.startReplaceableGroup(-1323940314);
            int v7_6 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v8_5 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v9_3 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v10_1 = v31.getConstructor();
            int v3_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_9);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v10_1);
            }
            int v7_9;
            v11_1.disableReusing();
            androidx.compose.runtime.Composer v10_2 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v10_2, v6_14, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_2, v7_6, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_2, v8_5, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_2, v9_3, v31.getSetViewConfiguration());
            v11_1.enableReusing();
            v3_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            int v3_11 = com.yunke.helper.ui.newMain.model.HomeSegmentDef.c;
            String v6_22 = v3_11.c();
            if (p66 != v3_11.ordinal()) {
                v7_9 = 0;
            } else {
                v7_9 = 1;
            }
            int v7_10;
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeSegmentText(v6_22, v7_9, v5_12, v11_1, 6);
            int v5_13 = com.yunke.helper.ui.newMain.model.HomeSegmentDef.d;
            String v6_23 = v5_13.c();
            if (p66 != v5_13.ordinal()) {
                v7_10 = 0;
            } else {
                v7_10 = 1;
            }
            com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeSegmentText(v6_23, v7_10, v4_12, v11_1, 6);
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
        boolean v2_2 = v11_1.endRestartGroup();
        if (v2_2) {
            v2_2.updateScope(new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeTitleRow$2(p66, p67, p69));
            return;
        } else {
            return;
        }
    }

    private static final void HomeToolCell(com.yunke.helper.ui.newMain.model.CommonFunctionItem p30, kotlin.jvm.functions.Function1 p31, androidx.compose.ui.Modifier p32, androidx.compose.runtime.Composer p33, int p34, int p35)
    {
        androidx.compose.ui.Modifier v3_0;
        int v12_1 = p33.startRestartGroup(453252561);
        if ((p35 & 1) == 0) {
            if ((p34 & 14) != 0) {
                v3_0 = p34;
            } else {
                androidx.compose.ui.Modifier v3_2;
                if (!v12_1.changed(p30)) {
                    v3_2 = 2;
                } else {
                    v3_2 = 4;
                }
                v3_0 = (v3_2 | p34);
            }
        } else {
            v3_0 = (p34 | 6);
        }
        if ((p35 & 2) == 0) {
            if ((p34 & 112) == 0) {
                String v5_12;
                if (!v12_1.changedInstance(p31)) {
                    v5_12 = 16;
                } else {
                    v5_12 = 32;
                }
                v3_0 |= v5_12;
            }
        } else {
            v3_0 |= 48;
        }
        int v6_18;
        String v5_14 = (p35 & 4);
        if (v5_14 == null) {
            if ((p34 & 896) != 0) {
                v6_18 = p32;
            } else {
                long v7_13;
                v6_18 = p32;
                if (!v12_1.changed(p32)) {
                    v7_13 = 128;
                } else {
                    v7_13 = 256;
                }
                v3_0 |= v7_13;
            }
        } else {
            v3_0 |= 384;
        }
        if (((v3_0 & 731) == 146) && (v12_1.getSkipping())) {
            v12_1.skipToGroupEnd();
            androidx.compose.ui.Modifier v3_3 = v6_18;
            androidx.compose.runtime.Composer v26 = v12_1;
        } else {
            androidx.compose.ui.Modifier v15;
            if (v5_14 == null) {
                v15 = v6_18;
            } else {
                v15 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(453252561, v3_0, -1, "com.yunke.helper.ui.newMain.screen.HomeToolCell (HomeHeaderScreen.kt:683)");
            }
            v12_1.startReplaceableGroup(511388516);
            androidx.compose.ui.Modifier v0_10 = (v12_1.changed(p30) | v12_1.changed(p31));
            androidx.compose.ui.Modifier v3_7 = v12_1.rememberedValue();
            if ((v0_10 != null) || (v3_7 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_7 = new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeToolCell$onClickRemembered$1$1(p31, p30);
                v12_1.updateRememberedValue(v3_7);
            }
            v12_1.endReplaceableGroup();
            androidx.compose.ui.Modifier v0_13 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v18_1 = com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeToolShape;
            androidx.compose.ui.Modifier v3_11 = com.yunke.helper.compose.theme.AppColors.a;
            String v5_2 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v15, v0_13.L8()), v0_13.Lg(), v18_1, 0, v3_11.r1(), v3_11.r1(), 4, 0), v18_1), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0), 0, 0, 0, ((kotlin.jvm.functions.Function0) v3_7), 7, 0);
            int v6_3 = androidx.compose.ui.Alignment.Companion.getCenterHorizontally();
            v12_1.startReplaceableGroup(-483455358);
            int v6_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v6_3, v12_1, 48);
            v12_1.startReplaceableGroup(-1323940314);
            long v7_7 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_4 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_1 = v10_1.getConstructor();
            String v5_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_2);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v11_1);
            }
            v12_1.disableReusing();
            int v11_2 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v11_2, v6_4, v10_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_2, v7_7, v10_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_2, v8_4, v10_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_2, v9_2, v10_1.getSetViewConfiguration());
            v12_1.enableReusing();
            v5_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            String v5_5 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v5_5, v0_13.N8()), v12_1, 6);
            com.yunke.helper.compose.theme.AppDimensions v32_1 = v0_13;
            androidx.compose.ui.Modifier v0_0 = v5_5;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p30.i(), v12_1, 0), p30.j(), androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v5_5, v0_13.M8()), 0, 0, 0, 0, v12_1, 392, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_0, v32_1.uf()), v12_1, 6);
            v26 = v12_1;
            androidx.compose.ui.Modifier v0_4 = v15;
            androidx.compose.material.TextKt.Text--4IGK_g(p30.j(), 0, v3_11.o1(), v32_1.O8(), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, v26, 3456, 3120, 120306);
            v26.endReplaceableGroup();
            v26.endNode();
            v26.endReplaceableGroup();
            v26.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_3 = v0_4;
        }
        int v6_16 = v26.endRestartGroup();
        if (v6_16 != 0) {
            v6_16.updateScope(new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeToolCell$2(p30, p31, v3_3, p34, p35));
            return;
        } else {
            return;
        }
    }

    private static final void HomeToolGrid(java.util.List p23, kotlin.jvm.functions.Function1 p24, androidx.compose.runtime.Composer p25, int p26)
    {
        androidx.compose.runtime.Composer v6 = p25.startRestartGroup(-1016641368);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1016641368, p26, -1, "com.yunke.helper.ui.newMain.screen.HomeToolGrid (HomeHeaderScreen.kt:655)");
        }
        androidx.compose.runtime.ScopeUpdateScope v2_3 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.Ue());
        v6.startReplaceableGroup(-483455358);
        int v9_3 = 6;
        androidx.compose.runtime.ScopeUpdateScope v2_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v2_3, androidx.compose.ui.Alignment.Companion.getStart(), v6, 6);
        int v10_1 = -1323940314;
        v6.startReplaceableGroup(-1323940314);
        int v4_17 = ((androidx.compose.ui.unit.Density) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.ui.Modifier v5_14 = ((androidx.compose.ui.unit.LayoutDirection) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v7_7 = ((androidx.compose.ui.platform.ViewConfiguration) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v8_4 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v11_0 = v8_4.getConstructor();
        int v3_18 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
        if (v6.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v6.startReusableNode();
        if (!v6.getInserting()) {
            v6.useNode();
        } else {
            v6.createNode(v11_0);
        }
        v6.disableReusing();
        int v11_1 = androidx.compose.runtime.Updater.constructor-impl(v6);
        androidx.compose.runtime.Updater.set-impl(v11_1, v2_5, v8_4.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v11_1, v4_17, v8_4.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v11_1, v5_14, v8_4.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v11_1, v7_7, v8_4.getSetViewConfiguration());
        v6.enableReusing();
        v3_18.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6)), v6, Integer.valueOf(0));
        v6.startReplaceableGroup(2058660585);
        v6.startReplaceableGroup(-44784469);
        java.util.Iterator v13 = kotlin.collections.CollectionsKt.chunked(p23, 3).iterator();
        while (v13.hasNext()) {
            java.util.List v14_1 = ((java.util.List) v13.next());
            int v3_4 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0);
            int v4_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.G8());
            v6.startReplaceableGroup(693286680);
            int v4_5 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v4_4, androidx.compose.ui.Alignment.Companion.getTop(), v6, v9_3);
            v6.startReplaceableGroup(v10_1);
            androidx.compose.ui.Modifier v5_8 = ((androidx.compose.ui.unit.Density) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_3 = ((androidx.compose.ui.unit.LayoutDirection) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_2 = ((androidx.compose.ui.platform.ViewConfiguration) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v15 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_0 = v15.getConstructor();
            int v3_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_4);
            if (v6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6.startReusableNode();
            if (!v6.getInserting()) {
                v6.useNode();
            } else {
                v6.createNode(v9_0);
            }
            v6.disableReusing();
            int v9_1 = androidx.compose.runtime.Updater.constructor-impl(v6);
            androidx.compose.runtime.Updater.set-impl(v9_1, v4_5, v15.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v5_8, v15.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v7_3, v15.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v8_2, v15.getSetViewConfiguration());
            v6.enableReusing();
            v3_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6)), v6, Integer.valueOf(0));
            v6.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v17 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            v6.startReplaceableGroup(871980013);
            int v9_2 = v14_1.iterator();
            while (v9_2.hasNext()) {
                com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeToolCell(((com.yunke.helper.ui.newMain.model.CommonFunctionItem) v9_2.next()), p24, androidx.compose.foundation.layout.RowScope.weight$default(v17, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v6, (p26 & 112), 0);
            }
            v6.endReplaceableGroup();
            v6.startReplaceableGroup(1725882976);
            int v3_14 = (3 - v14_1.size());
            int v4_11 = 0;
            while (v4_11 < v3_14) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(v17, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v6, 0);
                v4_11++;
            }
            v6.endReplaceableGroup();
            v6.endReplaceableGroup();
            v6.endNode();
            v6.endReplaceableGroup();
            v6.endReplaceableGroup();
            v9_3 = 6;
            v10_1 = -1323940314;
        }
        v6.endReplaceableGroup();
        v6.endReplaceableGroup();
        v6.endNode();
        v6.endReplaceableGroup();
        v6.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v2_1 = v6.endRestartGroup();
        if (v2_1 != null) {
            v2_1.updateScope(new com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt$HomeToolGrid$2(p23, p24, p26));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$HomeHeaderScreenPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeHeaderScreenPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HomeNoticeCard(int p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeNoticeCard(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$HomePermissionBanner(kotlin.jvm.functions.Function0 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomePermissionBanner(p0, p1, p2);
        return;
    }

    public static final synthetic void access$HomeSectionTitle(int p0, String p1, String p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.Composer p4, int p5, int p6)
    {
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeSectionTitle(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$HomeSegmentText(String p0, boolean p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeSegmentText(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$HomeStatCard(String p0, String p1, kotlin.jvm.functions.Function0 p2, androidx.compose.ui.Modifier p3, androidx.compose.runtime.Composer p4, int p5, int p6)
    {
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeStatCard(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$HomeStatRow(int p0, java.util.List p1, java.util.List p2, kotlin.jvm.functions.Function2 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeStatRow(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$HomeTitleRow(int p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeTitleRow(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$HomeToolCell(com.yunke.helper.ui.newMain.model.CommonFunctionItem p0, kotlin.jvm.functions.Function1 p1, androidx.compose.ui.Modifier p2, androidx.compose.runtime.Composer p3, int p4, int p5)
    {
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeToolCell(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$HomeToolGrid(java.util.List p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.screen.HomeHeaderScreenKt.HomeToolGrid(p0, p1, p2, p3);
        return;
    }
}
