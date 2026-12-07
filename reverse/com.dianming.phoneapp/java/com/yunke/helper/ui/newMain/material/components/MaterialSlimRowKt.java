package com.yunke.helper.ui.newMain.material.components;
public final class MaterialSlimRowKt {

    public static final void MaterialSlimRow(String p65, String p66, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p67, com.yunke.helper.ui.newMain.material.model.MaterialSource p68, boolean p69, kotlin.jvm.functions.Function0 p70, androidx.compose.ui.Modifier p71, androidx.compose.runtime.Composer p72, int p73, int p74)
    {
        androidx.compose.ui.graphics.painter.Painter v6_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p65, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p66, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p70, "onClick");
        androidx.compose.runtime.Composer v13_0 = p72.startRestartGroup(-148551341);
        if ((p74 & 1) == 0) {
            if ((p73 & 14) != 0) {
                v6_0 = p73;
            } else {
                androidx.compose.ui.graphics.painter.Painter v6_5;
                if (!v13_0.changed(p65)) {
                    v6_5 = 2;
                } else {
                    v6_5 = 4;
                }
                v6_0 = (v6_5 | p73);
            }
        } else {
            v6_0 = (p73 | 6);
        }
        if ((p74 & 2) == 0) {
            if ((p73 & 112) == 0) {
                androidx.compose.ui.Modifier v8_11;
                if (!v13_0.changed(p66)) {
                    v8_11 = 16;
                } else {
                    v8_11 = 32;
                }
                v6_0 |= v8_11;
            }
        } else {
            v6_0 |= 48;
        }
        if ((p74 & 4) == 0) {
            if ((p73 & 896) == 0) {
                androidx.compose.ui.Modifier v8_20;
                if (!v13_0.changed(p67)) {
                    v8_20 = 128;
                } else {
                    v8_20 = 256;
                }
                v6_0 |= v8_20;
            }
        } else {
            v6_0 |= 384;
        }
        int v9_3;
        androidx.compose.ui.Modifier v8_21 = (p74 & 8);
        if (v8_21 == null) {
            if ((p73 & 7168) != 0) {
                v9_3 = p68;
            } else {
                int v10_17;
                v9_3 = p68;
                if (!v13_0.changed(p68)) {
                    v10_17 = 1024;
                } else {
                    v10_17 = 2048;
                }
                v6_0 |= v10_17;
            }
        } else {
            v6_0 |= 3072;
        }
        int v11_18;
        int v10_18 = (p74 & 16);
        if (v10_18 == 0) {
            if ((57344 & p73) != 0) {
                v11_18 = p69;
            } else {
                int v12_18;
                v11_18 = p69;
                if (!v13_0.changed(p69)) {
                    v12_18 = 8192;
                } else {
                    v12_18 = 16384;
                }
                v6_0 |= v12_18;
            }
        } else {
            v6_0 |= 24576;
        }
        int v12_23;
        if ((p74 & 32) == 0) {
            if ((458752 & p73) == 0) {
                if (!v13_0.changedInstance(p70)) {
                    v12_23 = 65536;
                    v6_0 |= v12_23;
                } else {
                    v12_23 = 131072;
                }
            }
        } else {
            v12_23 = 196608;
        }
        int v14_1;
        int v12_24 = (p74 & 64);
        if (v12_24 == 0) {
            if ((3670016 & p73) != 0) {
                v14_1 = p71;
            } else {
                int v15_13;
                v14_1 = p71;
                if (!v13_0.changed(p71)) {
                    v15_13 = 524288;
                } else {
                    v15_13 = 1048576;
                }
                v6_0 |= v15_13;
            }
        } else {
            v6_0 |= 1572864;
        }
        if (((2995931 & v6_0) == 599186) && (v13_0.getSkipping())) {
            v13_0.skipToGroupEnd();
            com.yunke.helper.ui.newMain.material.model.MaterialSource v4_0 = v9_3;
            boolean v5_1 = v11_18;
            int v7_2 = v14_1;
        } else {
            com.yunke.helper.ui.newMain.material.model.MaterialSource v25;
            if (v8_21 == null) {
                v25 = v9_3;
            } else {
                v25 = 0;
            }
            boolean v26;
            if (v10_18 == 0) {
                v26 = v11_18;
            } else {
                v26 = 0;
            }
            int v9_0;
            if (v12_24 == 0) {
                v9_0 = v14_1;
            } else {
                v9_0 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-148551341, v6_0, -1, "com.yunke.helper.ui.newMain.material.components.MaterialSlimRow (MaterialSlimRow.kt:50)");
            }
            com.yunke.helper.compose.theme.AppDimensions v27 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v16_0 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v27.jb());
            com.yunke.helper.compose.theme.AppColors v28 = com.yunke.helper.compose.theme.AppColors.a;
            boolean v5_7 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v9_0, 0, 1, 0), v27.kb(), v16_0, 0, v28.U1(), v28.U1(), 4, 0), v16_0), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0), p70, v13_0, ((v6_0 >> 12) & 112));
            v13_0.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v29 = androidx.compose.ui.Alignment.Companion;
            int v7_9 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v29.getTopStart(), 0, v13_0, 0);
            v13_0.startReplaceableGroup(-1323940314);
            int v12_2 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_6 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_6 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_3 = v16_1.getConstructor();
            boolean v5_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_7);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v10_3);
            }
            v13_0.disableReusing();
            int v10_4 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v10_4, v7_9, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_4, v12_2, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_4, v14_6, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_4, v15_6, v16_1.getSetViewConfiguration());
            v13_0.enableReusing();
            v5_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
            v13_0.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v8_3 = v29.getCenterVertically();
            int v10_5 = androidx.compose.ui.Modifier.Companion;
            int v12_4 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(v10_5, v27.hb(), v27.ib());
            v13_0.startReplaceableGroup(693286680);
            int v15_7 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Modifier v8_4 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v15_7.getStart(), v8_3, v13_0, 48);
            v13_0.startReplaceableGroup(-1323940314);
            int v14_12 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            boolean v5_13 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_4 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.Unit v0_1 = v16_1.getConstructor();
            int v12_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_4);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v0_1);
            }
            v13_0.disableReusing();
            kotlin.Unit v0_2 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v0_2, v8_4, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_2, v14_12, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_2, v5_13, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_2, v11_4, v16_1.getSetViewConfiguration());
            v13_0.enableReusing();
            v12_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
            v13_0.startReplaceableGroup(2058660585);
            int v18_4 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            int v19_1 = v10_5;
            kotlin.Unit v0_6 = androidx.compose.foundation.layout.RowScope.weight$default(v18_4, v19_1, 1065353216, 0, 2, 0);
            boolean v5_14 = v18_4;
            float v1_6 = v19_1;
            v13_0.startReplaceableGroup(-483455358);
            androidx.compose.ui.Modifier v8_10 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v15_7.getTop(), v29.getStart(), v13_0, 0);
            v13_0.startReplaceableGroup(-1323940314);
            int v10_10 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_8 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_8 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_13 = v16_1.getConstructor();
            kotlin.Unit v0_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_6);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v14_13);
            }
            v13_0.disableReusing();
            int v14_14 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v14_14, v8_10, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_14, v10_10, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_14, v11_8, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_14, v12_8, v16_1.getSetViewConfiguration());
            v13_0.enableReusing();
            v0_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
            v13_0.startReplaceableGroup(2058660585);
            kotlin.Unit v0_9 = v29.getCenterVertically();
            v13_0.startReplaceableGroup(693286680);
            kotlin.Unit v0_10 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v15_7.getStart(), v0_9, v13_0, 48);
            v13_0.startReplaceableGroup(-1323940314);
            float v2_11 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v8_18 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_14 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_9 = v16_1.getConstructor();
            int v12_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_6);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v11_9);
            }
            int v7_17;
            v13_0.disableReusing();
            int v11_10 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v11_10, v0_10, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_10, v2_11, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_10, v8_18, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_10, v10_14, v16_1.getSetViewConfiguration());
            v13_0.enableReusing();
            v12_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
            v13_0.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v21_1 = v13_0;
            androidx.compose.ui.text.style.TextOverflow$Companion v31_1 = androidx.compose.ui.text.style.TextOverflow.Companion;
            kotlin.jvm.functions.Function0 v33_1 = v6_0;
            androidx.compose.ui.Modifier v30_2 = v9_0;
            androidx.compose.ui.Modifier$Companion v63 = v1_6;
            androidx.compose.material3.TextKt.Text--4IGK_g(p65, v5_14.weight(v1_6, 1065353216, 0), 0, v27.Ag(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, v27.ob(), v31_1.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.getTaskTitleBrush(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0), v21_1, ((v6_0 & 14) | 199680), 1575990, 54228);
            v13_0 = v21_1;
            v13_0.startReplaceableGroup(539272309);
            if (p67 != null) {
                v7_17 = v63;
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v7_17, v27.mb()), v13_0, 6);
                com.yunke.helper.ui.newMain.material.components.MaterialChgTagChipKt.MaterialChgTagChip-KmRG4DE(p67, v27.lb(), v13_0, 48, 0);
            } else {
                v7_17 = v63;
            }
            int v64;
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            v13_0.endNode();
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            v13_0.startReplaceableGroup(-810040223);
            if (kotlin.text.StringsKt.isBlank(p66)) {
                v64 = v7_17;
            } else {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v7_17, v27.nb()), v13_0, 6);
                androidx.compose.runtime.Composer v21_2 = v13_0;
                v64 = v7_17;
                androidx.compose.material3.TextKt.Text--4IGK_g(p66, 0, v28.C1(), v27.wg(), 0, 0, 0, 0, 0, 0, v27.ob(), v31_1.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, v21_2, (((v33_1 >> 3) & 14) | 3456), 3126, 119794);
                v13_0 = v21_2;
            }
            kotlin.Unit v0_34;
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            v13_0.endNode();
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            float v1_10 = v64;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v1_10, v27.mb()), v13_0, 6);
            if (!v26) {
                v0_34 = 2131231621;
            } else {
                v0_34 = 2131231622;
            }
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v0_34, v13_0, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v1_10, v27.td()), 0, 0, 0, 0, v13_0, 440, 120);
            v13_0.endReplaceableGroup();
            v13_0.endNode();
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            v13_0.startReplaceableGroup(1712179554);
            if (v25 != null) {
                kotlin.Unit v0_39;
                kotlin.Unit v0_38 = com.yunke.helper.ui.newMain.material.components.MaterialSlimRowKt$WhenMappings.a[v25.ordinal()];
                if (v0_38 == 1) {
                    v0_39 = 2131231605;
                } else {
                    if (v0_38 != 2) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        v0_39 = 2131231606;
                    }
                }
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v0_39, v13_0, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v1_10, v29.getTopEnd()), v27.Qa(), v27.Pa()), 0, 0, 0, 0, v13_0, 56, 120);
            }
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            v13_0.endNode();
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_0 = v25;
            v5_1 = v26;
            v7_2 = v30_2;
        }
        int v10_21 = v13_0.endRestartGroup();
        if (v10_21 != 0) {
            v10_21.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialSlimRowKt$MaterialSlimRow$2(p65, p66, p67, v4_0, v5_1, p70, v7_2, p73, p74));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialSlimRowPreview(androidx.compose.runtime.Composer p11, int p12)
    {
        androidx.compose.runtime.Composer v8 = p11.startRestartGroup(-1366091369);
        if ((p12 == 0) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1366091369, p12, -1, "com.yunke.helper.ui.newMain.material.components.MaterialSlimRowPreview (MaterialSlimRow.kt:157)");
            }
            boolean v11_5 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.gb());
            v8.startReplaceableGroup(-483455358);
            boolean v11_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v11_5, androidx.compose.ui.Alignment.Companion.getStart(), v8, 6);
            v8.startReplaceableGroup(-1323940314);
            String v1_8 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            String v2_5 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v3_3 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v4_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v5_0 = v4_0.getConstructor();
            com.yunke.helper.ui.newMain.material.components.MaterialSlimRowKt$MaterialSlimRowPreview$2 v0_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v5_0);
            }
            v8.disableReusing();
            int v5_1 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v5_1, v11_6, v4_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_1, v1_8, v4_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_1, v2_5, v4_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_1, v3_3, v4_0.getSetViewConfiguration());
            v8.enableReusing();
            v0_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.components.MaterialSlimRowKt.MaterialSlimRow("国庆活动推广话术", "#国庆  #活动  #满减", com.yunke.helper.ui.newMain.material.model.MaterialChgTag.a, 0, 0, com.yunke.helper.ui.newMain.material.components.MaterialSlimRowKt$MaterialSlimRowPreview$1$1.a, 0, v8, 197046, 88);
            com.yunke.helper.ui.newMain.material.components.MaterialSlimRowKt.MaterialSlimRow("产品功能演示话术", "#手册  #资料  #说明书", com.yunke.helper.ui.newMain.material.model.MaterialChgTag.b, 0, 0, com.yunke.helper.ui.newMain.material.components.MaterialSlimRowKt$MaterialSlimRowPreview$1$2.a, 0, v8, 197046, 88);
            com.yunke.helper.ui.newMain.material.components.MaterialSlimRowKt.MaterialSlimRow("新加好友欢迎语", "#欢迎  #自我介绍  #破冰", 0, 0, 0, com.yunke.helper.ui.newMain.material.components.MaterialSlimRowKt$MaterialSlimRowPreview$1$3.a, 0, v8, 197046, 88);
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v11_3 = v8.endRestartGroup();
        if (v11_3) {
            v11_3.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialSlimRowKt$MaterialSlimRowPreview$2(p12));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$MaterialSlimRowPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialSlimRowKt.MaterialSlimRowPreview(p0, p1);
        return;
    }
}
