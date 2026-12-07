package com.yunke.helper.ui.newMain.material.components;
public final class MaterialTabRowKt {
    private static final androidx.compose.ui.graphics.Brush MaterialTabIndicatorBrush;

    static MaterialTabRowKt()
    {
        java.util.List v1_0 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.material.components.MaterialTabRowKt.MaterialTabIndicatorBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v1_0.Z1()), androidx.compose.ui.graphics.Color.box-impl(v1_0.Y1())})), 0, 0, 0, 14, 0);
        return;
    }

    public static final void MaterialTabRow(com.yunke.helper.ui.newMain.material.model.MaterialViewType p41, kotlin.jvm.functions.Function1 p42, androidx.compose.ui.Modifier p43, androidx.compose.runtime.Composer p44, int p45, int p46)
    {
        androidx.compose.ui.Modifier v5_6;
        com.yunke.helper.ui.newMain.material.model.MaterialViewType v1_0 = p41;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "selected");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "onSelect");
        androidx.compose.ui.Modifier$Companion v3_0 = p44.startRestartGroup(-58939217);
        int v6_0 = 2;
        if ((p46 & 1) == 0) {
            if ((p45 & 14) != 0) {
                v5_6 = p45;
            } else {
                androidx.compose.ui.Modifier v5_9;
                if (!v3_0.changed(p41)) {
                    v5_9 = 2;
                } else {
                    v5_9 = 4;
                }
                v5_6 = (v5_9 | p45);
            }
        } else {
            v5_6 = (p45 | 6);
        }
        if ((p46 & 2) == 0) {
            if ((p45 & 112) == 0) {
                int v7_17;
                if (!v3_0.changedInstance(p42)) {
                    v7_17 = 16;
                } else {
                    v7_17 = 32;
                }
                v5_6 |= v7_17;
            }
        } else {
            v5_6 |= 48;
        }
        int v8_9;
        int v7_19 = (p46 & 4);
        if (v7_19 == 0) {
            if ((p45 & 896) != 0) {
                v8_9 = p43;
            } else {
                int v9_14;
                v8_9 = p43;
                if (!v3_0.changed(p43)) {
                    v9_14 = 128;
                } else {
                    v9_14 = 256;
                }
                v5_6 |= v9_14;
            }
        } else {
            v5_6 |= 384;
        }
        if (((v5_6 & 731) == 146) && (v3_0.getSkipping())) {
            v3_0.skipToGroupEnd();
            androidx.compose.ui.Modifier v5_5 = v3_0;
            androidx.compose.ui.Modifier$Companion v3_1 = v8_9;
        } else {
            if (v7_19 != 0) {
                v8_9 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-58939217, v5_6, -1, "com.yunke.helper.ui.newMain.material.components.MaterialTabRow (MaterialTabRow.kt:42)");
            }
            androidx.compose.ui.Modifier v5_12 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v0_28 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v5_12.vb());
            androidx.compose.ui.Modifier v5_13 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v8_9, v5_12.Bb(), 0, 0, 0, 14, 0);
            androidx.compose.ui.Modifier$Companion v30 = v8_9;
            v3_0.startReplaceableGroup(693286680);
            int v8_10 = 6;
            int v0_29 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v0_28, androidx.compose.ui.Alignment.Companion.getTop(), v3_0, 6);
            v3_0.startReplaceableGroup(-1323940314);
            int v9_21 = ((androidx.compose.ui.unit.Density) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_1 = ((androidx.compose.ui.unit.LayoutDirection) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.text.font.FontWeight v12_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_0 = v12_0.getConstructor();
            androidx.compose.ui.Modifier v5_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_13);
            if (v3_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_0.startReusableNode();
            if (!v3_0.getInserting()) {
                v3_0.useNode();
            } else {
                v3_0.createNode(v13_0);
            }
            v3_0.disableReusing();
            int v13_1 = androidx.compose.runtime.Updater.constructor-impl(v3_0);
            androidx.compose.runtime.Updater.set-impl(v13_1, v0_29, v12_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v9_21, v12_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v10_1, v12_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v11_2, v12_0.getSetViewConfiguration());
            v3_0.enableReusing();
            int v9_0 = 0;
            v5_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_0)), v3_0, Integer.valueOf(0));
            v3_0.startReplaceableGroup(2058660585);
            v3_0.startReplaceableGroup(343480922);
            androidx.compose.ui.Modifier v5_4 = com.yunke.helper.ui.newMain.material.model.MaterialViewType.values();
            int v10_3 = v5_4.length;
            int v11_3 = 0;
            while (v11_3 < v10_3) {
                int v31;
                androidx.compose.ui.text.font.FontWeight v12_1 = v5_4[v11_3];
                if (v12_1 != v1_0) {
                    v31 = v9_0;
                } else {
                    v31 = 1;
                }
                int v13_3 = androidx.compose.ui.Alignment.Companion;
                long v14_3 = v13_3.getCenterHorizontally();
                androidx.compose.ui.Modifier$Companion v15_0 = androidx.compose.ui.Modifier.Companion;
                com.yunke.helper.compose.theme.AppDimensions v32 = com.yunke.helper.compose.theme.AppDimensions.a;
                int v43_1 = v9_0;
                int v0_10 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v15_0, v32.zb(), 0, v6_0, 0);
                v3_0.startReplaceableGroup(511388516);
                int v7_3 = (v3_0.changed(p42) | v3_0.changed(v12_1));
                int v9_3 = v3_0.rememberedValue();
                if ((v7_3 != 0) || (v9_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v9_3 = new com.yunke.helper.ui.newMain.material.components.MaterialTabRowKt$MaterialTabRow$1$1$1$1(p42, v12_1);
                    v3_0.updateRememberedValue(v9_3);
                }
                v3_0.endReplaceableGroup();
                int v0_11 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v0_10, ((kotlin.jvm.functions.Function0) v9_3), v3_0, v8_10);
                v3_0.startReplaceableGroup(-483455358);
                int v7_9 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v14_3, v3_0, 48);
                v3_0.startReplaceableGroup(-1323940314);
                int v9_10 = ((androidx.compose.ui.unit.Density) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                long v14_6 = ((androidx.compose.ui.unit.LayoutDirection) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v6_4 = ((androidx.compose.ui.platform.ViewConfiguration) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v18_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
                int v8_0 = v18_0.getConstructor();
                int v0_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_11);
                if (v3_0.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v3_0.startReusableNode();
                if (!v3_0.getInserting()) {
                    v3_0.useNode();
                } else {
                    v3_0.createNode(v8_0);
                }
                v3_0.disableReusing();
                int v8_1 = androidx.compose.runtime.Updater.constructor-impl(v3_0);
                androidx.compose.runtime.Updater.set-impl(v8_1, v7_9, v18_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v8_1, v9_10, v18_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v8_1, v14_6, v18_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v8_1, v6_4, v18_0.getSetViewConfiguration());
                v3_0.enableReusing();
                v0_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_0)), v3_0, Integer.valueOf(v43_1));
                v3_0.startReplaceableGroup(2058660585);
                int v0_14 = v13_3.getCenter();
                com.yunke.helper.ui.newMain.material.model.MaterialViewType v1_9 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v15_0, v32.Db());
                v3_0.startReplaceableGroup(733328855);
                int v0_15 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v0_14, v43_1, v3_0, 6);
                v3_0.startReplaceableGroup(-1323940314);
                int v7_16 = ((androidx.compose.ui.unit.Density) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v8_4 = ((androidx.compose.ui.unit.LayoutDirection) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v13_6 = ((androidx.compose.ui.platform.ViewConfiguration) v3_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                long v14_7 = v18_0.getConstructor();
                com.yunke.helper.ui.newMain.material.model.MaterialViewType v1_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_9);
                if (v3_0.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v3_0.startReusableNode();
                if (!v3_0.getInserting()) {
                    v3_0.useNode();
                } else {
                    v3_0.createNode(v14_7);
                }
                androidx.compose.ui.text.font.FontWeight v12_2;
                v3_0.disableReusing();
                long v14_8 = androidx.compose.runtime.Updater.constructor-impl(v3_0);
                androidx.compose.runtime.Updater.set-impl(v14_8, v0_15, v18_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v14_8, v7_16, v18_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v14_8, v8_4, v18_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v14_8, v13_6, v18_0.getSetViewConfiguration());
                v3_0.enableReusing();
                v1_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_0)), v3_0, Integer.valueOf(0));
                v3_0.startReplaceableGroup(2058660585);
                com.yunke.helper.ui.newMain.material.model.MaterialViewType v1_11 = v12_1.c();
                if (v31 == 0) {
                    v12_2 = v32.Ab();
                } else {
                    v12_2 = v32.Cb();
                }
                int v6_11;
                int v6_10 = androidx.compose.ui.text.font.FontWeight.Companion;
                if (v31 == 0) {
                    v6_11 = v6_10.getNormal();
                } else {
                    v6_11 = v6_10.getMedium();
                }
                int v20_2;
                if (v31 == 0) {
                    v20_2 = com.yunke.helper.compose.theme.AppColors.a.a2();
                } else {
                    v20_2 = com.yunke.helper.compose.theme.AppColors.a.A3();
                }
                androidx.compose.ui.Modifier$Companion v15_1;
                int v38 = v10_3;
                int v0_23 = v15_0;
                int v34_1 = v11_3;
                androidx.compose.ui.Modifier$Companion v26_1 = v3_0;
                androidx.compose.ui.Modifier v33_1 = v5_4;
                androidx.compose.material3.TextKt.Text--4IGK_g(v1_11, 0, v20_2, v12_2, 0, v6_11, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, v26_1, 0, 3072, 122834);
                androidx.compose.ui.Modifier v5_11 = v26_1;
                v5_11.endReplaceableGroup();
                v5_11.endNode();
                v5_11.endReplaceableGroup();
                v5_11.endReplaceableGroup();
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_23, v32.wb()), v5_11, 6);
                int v6_16 = androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v0_23, v32.yb(), v32.xb());
                if (v31 == 0) {
                    v15_1 = v0_23;
                } else {
                    v15_1 = androidx.compose.foundation.BackgroundKt.background$default(v0_23, com.yunke.helper.ui.newMain.material.components.MaterialTabRowKt.MaterialTabIndicatorBrush, androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape(), 0, 4, 0);
                }
                androidx.compose.foundation.layout.BoxKt.Box(v6_16.then(v15_1), v5_11, 0);
                v5_11.endReplaceableGroup();
                v5_11.endNode();
                v5_11.endReplaceableGroup();
                v5_11.endReplaceableGroup();
                v11_3 = (v34_1 + 1);
                v8_10 = 6;
                v9_0 = 0;
                v3_0 = v5_11;
                v5_4 = v33_1;
                v6_0 = 2;
                v10_3 = v38;
                v1_0 = p41;
            }
            v5_5 = v3_0;
            v5_5.endReplaceableGroup();
            v5_5.endReplaceableGroup();
            v5_5.endNode();
            v5_5.endReplaceableGroup();
            v5_5.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_1 = v30;
        }
        int v6_1 = v5_5.endRestartGroup();
        if (v6_1 != 0) {
            v6_1.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialTabRowKt$MaterialTabRow$2(p41, p42, v3_1, p45, p46));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialTabRowPreview(androidx.compose.runtime.Composer p7, int p8)
    {
        androidx.compose.runtime.Composer v4 = p7.startRestartGroup(-391426873);
        if ((p8 == 0) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-391426873, p8, -1, "com.yunke.helper.ui.newMain.material.components.MaterialTabRowPreview (MaterialTabRow.kt:109)");
            }
            com.yunke.helper.ui.newMain.material.components.MaterialTabRowKt.MaterialTabRow(com.yunke.helper.ui.newMain.material.model.MaterialViewType.h, com.yunke.helper.ui.newMain.material.components.MaterialTabRowKt$MaterialTabRowPreview$1.a, 0, v4, 54, 4);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v7_3 = v4.endRestartGroup();
        if (v7_3 != null) {
            v7_3.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialTabRowKt$MaterialTabRowPreview$2(p8));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$MaterialTabRowPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialTabRowKt.MaterialTabRowPreview(p0, p1);
        return;
    }
}
