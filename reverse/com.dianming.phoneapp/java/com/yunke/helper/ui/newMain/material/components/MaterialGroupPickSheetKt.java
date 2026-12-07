package com.yunke.helper.ui.newMain.material.components;
public final class MaterialGroupPickSheetKt {
    private static final String GROUP_ROW_TYPE = "material_group_row";

    private static final void GroupPickRow(com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p30, kotlin.jvm.functions.Function0 p31, androidx.compose.runtime.Composer p32, int p33)
    {
        String v4_4;
        int v11_2 = p32.startRestartGroup(-1848525188);
        if ((p33 & 14) != 0) {
            v4_4 = p33;
        } else {
            String v4_2;
            if (!v11_2.changed(p30)) {
                v4_2 = 2;
            } else {
                v4_2 = 4;
            }
            v4_4 = (v4_2 | p33);
        }
        if ((p33 & 112) == 0) {
            int v5_14;
            if (!v11_2.changedInstance(p31)) {
                v5_14 = 16;
            } else {
                v5_14 = 32;
            }
            v4_4 |= v5_14;
        }
        if (((v4_4 & 91) == 18) && (v11_2.getSkipping())) {
            v11_2.skipToGroupEnd();
            androidx.compose.runtime.Composer v25 = v11_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1848525188, v4_4, -1, "com.yunke.helper.ui.newMain.material.components.GroupPickRow (MaterialGroupPickSheet.kt:113)");
            }
            boolean v3_3 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier$Companion v14_1 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v3_3.jb());
            int v5_24 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            long v6_5 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppColors v29 = com.yunke.helper.compose.theme.AppColors.a;
            String v4_19 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_5, 0, 1, 0), v3_3.kb(), v14_1, 0, v29.U1(), v29.U1(), 4, 0), v14_1), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0), p31, v11_2, (v4_4 & 112)), v3_3.Ma(), v3_3.Na());
            v11_2.startReplaceableGroup(693286680);
            int v5_25 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v5_24, v11_2, 48);
            v11_2.startReplaceableGroup(-1323940314);
            int v7_13 = ((androidx.compose.ui.unit.Density) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v8_1 = ((androidx.compose.ui.unit.LayoutDirection) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_0 = v10_0.getConstructor();
            String v4_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_19);
            if (v11_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_2.startReusableNode();
            if (!v11_2.getInserting()) {
                v11_2.useNode();
            } else {
                v11_2.createNode(v12_0);
            }
            v11_2.disableReusing();
            int v12_1 = androidx.compose.runtime.Updater.constructor-impl(v11_2);
            androidx.compose.runtime.Updater.set-impl(v12_1, v5_25, v10_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v7_13, v10_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v8_1, v10_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v9_2, v10_0.getSetViewConfiguration());
            v11_2.enableReusing();
            v4_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_2)), v11_2, Integer.valueOf(0));
            v11_2.startReplaceableGroup(2058660585);
            int v16_0 = v6_5;
            androidx.compose.ui.Modifier$Companion v14_0 = v16_0;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231617, v11_2, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v6_5, v3_3.Aa()), 0, 0, 0, 0, v11_2, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v14_0, v3_3.Ba()), v11_2, 6);
            v25 = v11_2;
            androidx.compose.material3.TextKt.Text--4IGK_g(p30.h(), androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v16_0, 1065353216, 0, 2, 0), v29.P1(), v3_3.Ag(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, v25, 200064, 3120, 120784);
            String v4_10 = p30.f();
            int v5_16 = new StringBuilder();
            v5_16.append(v4_10);
            v5_16.append("条");
            androidx.compose.material3.TextKt.Text--4IGK_g(v5_16.toString(), 0, v29.O1(), v3_3.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25, 3456, 0, 131058);
            v25.endReplaceableGroup();
            v25.endNode();
            v25.endReplaceableGroup();
            v25.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v3_1 = v25.endRestartGroup();
        if (v3_1) {
            v3_1.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$GroupPickRow$2(p30, p31, p33));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialGroupPickSheet(java.util.List p37, boolean p38, kotlin.jvm.functions.Function0 p39, kotlin.jvm.functions.Function1 p40, kotlin.jvm.functions.Function0 p41, kotlin.jvm.functions.Function0 p42, androidx.compose.runtime.Composer p43, int p44, int p45)
    {
        long v2_11;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "groups");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "onSelect");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "onCreateClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "onClose");
        long v12_3 = p43.startRestartGroup(-697578222);
        long v2_7 = (p45 & 2);
        kotlin.jvm.functions.Function0 v5_0 = Integer.valueOf(0);
        if (v2_7 == 0) {
            v2_11 = p38;
        } else {
            v2_11 = 0;
        }
        kotlin.jvm.functions.Function0 v6_1;
        if ((p45 & 4) == 0) {
            v6_1 = p39;
        } else {
            v6_1 = com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$MaterialGroupPickSheet$1.a;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-697578222, p44, -1, "com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheet (MaterialGroupPickSheet.kt:48)");
        }
        com.yunke.helper.compose.theme.AppColors v0_21 = androidx.compose.ui.Modifier.Companion;
        long v14_10 = com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.groupSheetContainer(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_21, 0, 1, 0), v12_3, 6);
        v12_3.startReplaceableGroup(-483455358);
        String v10_11 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
        int v16_3 = androidx.compose.ui.Alignment.Companion;
        androidx.compose.runtime.Composer v13_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v10_11.getTop(), v16_3.getStart(), v12_3, 0);
        v12_3.startReplaceableGroup(-1323940314);
        int v15_8 = ((androidx.compose.ui.unit.Density) v12_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        kotlin.jvm.functions.Function0 v3_14 = ((androidx.compose.ui.unit.LayoutDirection) v12_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        kotlin.jvm.functions.Function2 v8_15 = ((androidx.compose.ui.platform.ViewConfiguration) v12_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v20_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
        boolean v35 = v2_11;
        long v2_18 = v20_1.getConstructor();
        long v14_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v14_10);
        if (v12_3.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v12_3.startReusableNode();
        if (!v12_3.getInserting()) {
            v12_3.useNode();
        } else {
            v12_3.createNode(v2_18);
        }
        androidx.compose.runtime.Composer v13_2;
        v12_3.disableReusing();
        long v2_19 = androidx.compose.runtime.Updater.constructor-impl(v12_3);
        androidx.compose.runtime.Updater.set-impl(v2_19, v13_7, v20_1.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v2_19, v15_8, v20_1.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v2_19, v3_14, v20_1.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v2_19, v8_15, v20_1.getSetViewConfiguration());
        v12_3.enableReusing();
        v14_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_3)), v12_3, v5_0);
        v12_3.startReplaceableGroup(2058660585);
        androidx.compose.runtime.Composer v13_0 = v12_3;
        androidx.compose.foundation.layout.Arrangement v36 = v10_11;
        com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.GroupSheetHeader("选择所属分组", p42, 0, v13_0, (((p44 >> 12) & 112) | 6), 4);
        if ((!v35) || (!p37.isEmpty())) {
            v13_0.startReplaceableGroup(1884506423);
            long v2_5 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v19_1 = v13_0;
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_21, 0, 1, 0), v2_5.Ka(), 0, 2, 0), com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.groupSheetListHeight(p37.size())), 0, androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, v2_5.za(), 0, v2_5.wa(), 5, 0), 0, v36.spacedBy-0680j_4(v2_5.Ca()), 0, 0, 0, new com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$MaterialGroupPickSheet$2$2(p37, p40, p44), v19_1, 24960, 234);
            v13_2 = v19_1;
            v13_2.endReplaceableGroup();
        } else {
            v13_0.startReplaceableGroup(1884505766);
            int v11_4 = v16_3.getCenter();
            kotlin.jvm.functions.Function0 v3_10 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.compose.theme.AppColors v0_10 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_21, 0, 1, 0), v3_10.Ka(), 0, 2, 0), com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.groupSheetListHeight(0)), v6_1, v13_0, ((p44 >> 3) & 112));
            v13_0.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function2 v8_6 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v11_4, 0, v13_0, 6);
            v13_0.startReplaceableGroup(-1323940314);
            long v2_10 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            String v10_5 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_7 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v12_5 = v20_1.getConstructor();
            com.yunke.helper.compose.theme.AppColors v0_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_10);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v12_5);
            }
            v13_0.disableReusing();
            long v12_6 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v12_6, v8_6, v20_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_6, v2_10, v20_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_6, v10_5, v20_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_6, v11_7, v20_1.getSetViewConfiguration());
            v13_0.enableReusing();
            v0_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, v5_0);
            v13_0.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v31_1 = v13_0;
            androidx.compose.material3.TextKt.Text--4IGK_g("加载失败，点击重试", 0, com.yunke.helper.compose.theme.AppColors.a.I0(), v3_10.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v31_1, 3462, 0, 131058);
            v13_2 = v31_1;
            v13_2.endReplaceableGroup();
            v13_2.endNode();
            v13_2.endReplaceableGroup();
            v13_2.endReplaceableGroup();
            v13_2.endReplaceableGroup();
        }
        long v12_8 = v13_2;
        com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.MaterialDashAddButton--jt2gSs("新建分组", p41, 0, 0, v12_8, (((p44 >> 9) & 112) | 6), 12);
        androidx.compose.runtime.Composer v13_4 = v12_8;
        v13_4.endReplaceableGroup();
        v13_4.endNode();
        v13_4.endReplaceableGroup();
        v13_4.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v9_2 = v13_4.endRestartGroup();
        if (v9_2 != null) {
            v9_2.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$MaterialGroupPickSheet$3(p37, v35, v6_1, p40, p41, p42, p44, p45));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialGroupPickSheetPreview(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.Composer v7 = p10.startRestartGroup(716583047);
        if ((p11 == 0) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(716583047, p11, -1, "com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetPreview (MaterialGroupPickSheet.kt:165)");
            }
            com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt.MaterialGroupPickSheet(kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(1, "新加好友欢迎语", 3), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(2, "售后应答", 5), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(3, "产品介绍话术", 2), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(4, "活动促销推广", 4)})), 0, 0, com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$MaterialGroupPickSheetPreview$1.a, com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$MaterialGroupPickSheetPreview$2.a, com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$MaterialGroupPickSheetPreview$3.a, v7, 224262, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v10_6 = v7.endRestartGroup();
        if (v10_6 != null) {
            v10_6.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt$MaterialGroupPickSheetPreview$4(p11));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$GroupPickRow(com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt.GroupPickRow(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$MaterialGroupPickSheetPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupPickSheetKt.MaterialGroupPickSheetPreview(p0, p1);
        return;
    }
}
