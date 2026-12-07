package com.yunke.helper.ui.newMain.material.components;
public final class MaterialGroupManageSheetKt {
    private static final String GROUP_ROW_TYPE = "material_group_row";

    private static final void GroupManageRow(com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p4, kotlin.jvm.functions.Function0 p5, kotlin.jvm.functions.Function0 p6, androidx.compose.runtime.Composer p7, int p8)
    {
        int v1_1;
        androidx.compose.runtime.ScopeUpdateScope v7_1 = p7.startRestartGroup(-1074421936);
        if ((p8 & 14) != 0) {
            v1_1 = p8;
        } else {
            int v1_0;
            if (!v7_1.changed(p4)) {
                v1_0 = 2;
            } else {
                v1_0 = 4;
            }
            v1_1 = (v1_0 | p8);
        }
        if ((p8 & 112) == 0) {
            int v2_2;
            if (!v7_1.changedInstance(p5)) {
                v2_2 = 16;
            } else {
                v2_2 = 32;
            }
            v1_1 |= v2_2;
        }
        if ((p8 & 896) == 0) {
            int v2_5;
            if (!v7_1.changedInstance(p6)) {
                v2_5 = 128;
            } else {
                v2_5 = 256;
            }
            v1_1 |= v2_5;
        }
        if (((v1_1 & 731) == 146) && (v7_1.getSkipping())) {
            v7_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1074421936, v1_1, -1, "com.yunke.helper.ui.newMain.material.components.GroupManageRow (MaterialGroupManageSheet.kt:320)");
            }
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.GroupRowCard(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v7_1, 1509297936, 1, new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$GroupManageRow$1(p5, v1_1, p6, p4)), v7_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v7_2 = v7_1.endRestartGroup();
        if (v7_2 != null) {
            v7_2.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$GroupManageRow$2(p4, p5, p6, p8));
            return;
        } else {
            return;
        }
    }

    private static final void GroupRenameRow(com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p5, kotlin.jvm.functions.Function1 p6, kotlin.jvm.functions.Function0 p7, androidx.compose.runtime.Composer p8, int p9)
    {
        int v1_3;
        androidx.compose.runtime.ScopeUpdateScope v8_2 = p8.startRestartGroup(1271426538);
        if ((p9 & 14) != 0) {
            v1_3 = p9;
        } else {
            int v1_0;
            if (!v8_2.changed(p5)) {
                v1_0 = 2;
            } else {
                v1_0 = 4;
            }
            v1_3 = (v1_0 | p9);
        }
        if ((p9 & 112) == 0) {
            androidx.compose.runtime.MutableState v3_2;
            if (!v8_2.changedInstance(p6)) {
                v3_2 = 16;
            } else {
                v3_2 = 32;
            }
            v1_3 |= v3_2;
        }
        if ((p9 & 896) == 0) {
            androidx.compose.runtime.MutableState v3_5;
            if (!v8_2.changedInstance(p7)) {
                v3_5 = 128;
            } else {
                v3_5 = 256;
            }
            v1_3 |= v3_5;
        }
        if (((v1_3 & 731) == 146) && (v8_2.getSkipping())) {
            v8_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1271426538, v1_3, -1, "com.yunke.helper.ui.newMain.material.components.GroupRenameRow (MaterialGroupManageSheet.kt:370)");
            }
            boolean v0_8 = Integer.valueOf(p5.g());
            v8_2.startReplaceableGroup(1157296644);
            boolean v0_9 = v8_2.changed(v0_8);
            androidx.compose.runtime.MutableState v3_10 = v8_2.rememberedValue();
            if ((v0_9) || (v3_10 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_10 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(p5.h(), 0, 2, 0);
                v8_2.updateRememberedValue(v3_10);
            }
            v8_2.endReplaceableGroup();
            androidx.compose.runtime.MutableState v3_12 = ((androidx.compose.runtime.MutableState) v3_10);
            boolean v0_15 = ((androidx.compose.ui.focus.FocusManager) v8_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalFocusManager()));
            v8_2.startReplaceableGroup(1157296644);
            int v2_2 = v8_2.changed(p6);
            kotlin.jvm.functions.Function0 v4_2 = v8_2.rememberedValue();
            if ((v2_2 != 0) || (v4_2 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v4_2 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$GroupRenameRow$confirm$1$1(v0_15, p6, v3_12);
                v8_2.updateRememberedValue(v4_2);
            }
            v8_2.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v4_4 = ((kotlin.jvm.functions.Function0) v4_2);
            v8_2.startReplaceableGroup(1157296644);
            int v1_7 = v8_2.changed(p7);
            int v2_5 = v8_2.rememberedValue();
            if ((v1_7 != 0) || (v2_5 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v2_5 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$GroupRenameRow$deleteWithFocusClear$1$1(v0_15, p7);
                v8_2.updateRememberedValue(v2_5);
            }
            v8_2.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.GroupRowCard(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v8_2, -439820886, 1, new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$GroupRenameRow$1(v4_4, v3_12, ((kotlin.jvm.functions.Function0) v2_5))), v8_2, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v8_1 = v8_2.endRestartGroup();
        if (v8_1 != null) {
            v8_1.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$GroupRenameRow$2(p5, p6, p7, p9));
            return;
        } else {
            return;
        }
    }

    private static final String GroupRenameRow$lambda$13(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final void GroupRenameRow$lambda$14(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final void GroupRowCard(kotlin.jvm.functions.Function3 p13, androidx.compose.runtime.Composer p14, int p15)
    {
        Integer v1_1;
        androidx.compose.runtime.ScopeUpdateScope v14_2 = p14.startRestartGroup(-224665311);
        if ((p15 & 14) != 0) {
            v1_1 = p15;
        } else {
            Integer v1_0;
            if (!v14_2.changedInstance(p13)) {
                v1_0 = 2;
            } else {
                v1_0 = 4;
            }
            v1_1 = (v1_0 | p15);
        }
        if (((v1_1 & 11) == 2) && (v14_2.getSkipping())) {
            v14_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-224665311, v1_1, -1, "com.yunke.helper.ui.newMain.material.components.GroupRowCard (MaterialGroupManageSheet.kt:431)");
            }
            boolean v0_6 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.platform.ViewConfiguration v5_0 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_6.jb());
            androidx.compose.runtime.SkippableUpdater v2_10 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            androidx.compose.ui.node.ComposeUiNode$Companion v6_1 = com.yunke.helper.compose.theme.AppColors.a;
            boolean v0_8 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v0_6.kb(), v5_0, 0, v6_1.U1(), v6_1.U1(), 4, 0), v5_0), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0), v0_6.Ma(), v0_6.Na());
            Integer v1_9 = (((v1_1 << 9) & 7168) | 384);
            v14_2.startReplaceableGroup(693286680);
            androidx.compose.runtime.SkippableUpdater v2_12 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v2_10, v14_2, 48);
            v14_2.startReplaceableGroup(-1323940314);
            Integer v3_15 = ((androidx.compose.ui.unit.Density) v14_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v4_6 = ((androidx.compose.ui.unit.LayoutDirection) v14_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_3 = ((androidx.compose.ui.platform.ViewConfiguration) v14_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v6_4 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_4 = v6_4.getConstructor();
            boolean v0_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_8);
            if (v14_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v14_2.startReusableNode();
            if (!v14_2.getInserting()) {
                v14_2.useNode();
            } else {
                v14_2.createNode(v7_4);
            }
            v14_2.disableReusing();
            androidx.compose.runtime.Composer v7_0 = androidx.compose.runtime.Updater.constructor-impl(v14_2);
            androidx.compose.runtime.Updater.set-impl(v7_0, v2_12, v6_4.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_0, v3_15, v6_4.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_0, v4_6, v6_4.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_0, v5_3, v6_4.getSetViewConfiguration());
            v14_2.enableReusing();
            v0_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v14_2)), v14_2, Integer.valueOf(0));
            v14_2.startReplaceableGroup(2058660585);
            p13.invoke(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v14_2, Integer.valueOf((((v1_9 >> 6) & 112) | 6)));
            v14_2.endReplaceableGroup();
            v14_2.endNode();
            v14_2.endReplaceableGroup();
            v14_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v14_1 = v14_2.endRestartGroup();
        if (v14_1 != null) {
            v14_1.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$GroupRowCard$1(p13, p15));
            return;
        } else {
            return;
        }
    }

    private static final void GroupRowIcon-6PoWaU8(int p17, String p18, kotlin.jvm.functions.Function0 p19, float p20, float p21, androidx.compose.runtime.Composer p22, int p23, int p24)
    {
        float v2_2;
        androidx.compose.runtime.Composer v14 = p22.startRestartGroup(297903383);
        if ((p24 & 1) == 0) {
            if ((p23 & 14) != 0) {
                v2_2 = p23;
            } else {
                float v2_4;
                if (!v14.changed(p17)) {
                    v2_4 = 2;
                } else {
                    v2_4 = 4;
                }
                v2_2 = (v2_4 | p23);
            }
        } else {
            v2_2 = (p23 | 6);
        }
        androidx.compose.runtime.ScopeUpdateScope v8_1;
        if ((p24 & 2) == 0) {
            v8_1 = p18;
            if ((p23 & 112) == 0) {
                float v4_3;
                if (!v14.changed(p18)) {
                    v4_3 = 16;
                } else {
                    v4_3 = 32;
                }
                v2_2 |= v4_3;
            }
        } else {
            v2_2 |= 48;
            v8_1 = p18;
        }
        if ((p24 & 4) == 0) {
            if ((p23 & 896) == 0) {
                float v4_7;
                if (!v14.changedInstance(p19)) {
                    v4_7 = 128;
                } else {
                    v4_7 = 256;
                }
                v2_2 |= v4_7;
            }
        } else {
            v2_2 |= 384;
        }
        float v5_3;
        float v4_8 = (p24 & 8);
        if (v4_8 == 0) {
            if ((p23 & 7168) != 0) {
                v5_3 = p20;
            } else {
                androidx.compose.ui.graphics.painter.Painter v7_6;
                v5_3 = p20;
                if (!v14.changed(p20)) {
                    v7_6 = 1024;
                } else {
                    v7_6 = 2048;
                }
                v2_2 |= v7_6;
            }
        } else {
            v2_2 |= 3072;
        }
        androidx.compose.ui.graphics.painter.Painter v7_9;
        if ((57344 & p23) != 0) {
            v7_9 = p21;
        } else {
            androidx.compose.ui.Modifier v9_8;
            if ((p24 & 16) != 0) {
                v7_9 = p21;
                v9_8 = 8192;
            } else {
                v7_9 = p21;
                if (!v14.changed(p21)) {
                } else {
                    v9_8 = 16384;
                }
            }
            v2_2 |= v9_8;
        }
        if (((46811 & v2_2) == 9362) && (v14.getSkipping())) {
            v14.skipToGroupEnd();
            float v4_9 = v5_3;
            float v5_1 = v7_9;
        } else {
            float v2_0;
            float v5_0;
            v14.startDefaults();
            if (((p23 & 1) != 0) && (!v14.getDefaultsInvalid())) {
                v14.skipToGroupEnd();
                if ((p24 & 16) != 0) {
                    v2_2 &= -57345;
                }
                v4_9 = v5_3;
                v5_0 = v2_2;
                v2_0 = v7_9;
            } else {
                if (v4_8 == 0) {
                    v4_9 = v5_3;
                } else {
                    v4_9 = com.yunke.helper.compose.theme.AppDimensions.a.Ja();
                }
                if ((p24 & 16) == 0) {
                } else {
                    v5_0 = (v2_2 & -57345);
                    v2_0 = v4_9;
                }
            }
            v14.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(297903383, v5_0, -1, "com.yunke.helper.ui.newMain.material.components.GroupRowIcon (MaterialGroupManageSheet.kt:456)");
            }
            boolean v0_1 = androidx.compose.ui.Alignment.Companion.getCenter();
            androidx.compose.ui.graphics.painter.Painter v7_2 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Modifier v9_4 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v7_2, com.yunke.helper.compose.theme.AppDimensions.a.Ia()), p19, v14, (((v5_0 >> 3) & 112) | 6));
            v14.startReplaceableGroup(733328855);
            boolean v0_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v0_1, 0, v14, 6);
            v14.startReplaceableGroup(-1323940314);
            int v11_4 = ((androidx.compose.ui.unit.Density) v14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_2 = ((androidx.compose.ui.unit.LayoutDirection) v14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) v14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_5 = v15_0.getConstructor();
            androidx.compose.ui.Modifier v9_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_4);
            if (v14.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v14.startReusableNode();
            if (!v14.getInserting()) {
                v14.useNode();
            } else {
                v14.createNode(v10_5);
            }
            v14.disableReusing();
            int v10_6 = androidx.compose.runtime.Updater.constructor-impl(v14);
            androidx.compose.runtime.Updater.set-impl(v10_6, v0_2, v15_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_6, v11_4, v15_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_6, v12_2, v15_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_6, v13_2, v15_0.getSetViewConfiguration());
            v14.enableReusing();
            v9_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v14)), v14, Integer.valueOf(0));
            v14.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p17, v14, (v5_0 & 14)), v8_1, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v7_2, v4_9, v2_0), 0, 0, 0, 0, v14, ((v5_0 & 112) | 8), 120);
            v14.endReplaceableGroup();
            v14.endNode();
            v14.endReplaceableGroup();
            v14.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v5_1 = v2_0;
        }
        androidx.compose.runtime.ScopeUpdateScope v8_0 = v14.endRestartGroup();
        if (v8_0 != null) {
            v8_0.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$GroupRowIcon$2(p17, p18, p19, v4_9, v5_1, p23, p24));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialGroupManageSheet(java.util.List p48, Integer p49, boolean p50, kotlin.jvm.functions.Function0 p51, kotlin.jvm.functions.Function1 p52, kotlin.jvm.functions.Function2 p53, kotlin.jvm.functions.Function1 p54, kotlin.jvm.functions.Function2 p55, kotlin.jvm.functions.Function1 p56, kotlin.jvm.functions.Function0 p57, kotlin.jvm.functions.Function0 p58, int p59, kotlin.jvm.functions.Function0 p60, androidx.compose.runtime.Composer p61, int p62, int p63, int p64)
    {
        boolean v41;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p48, "groups");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p52, "onRenameStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "onRenameConfirm");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p54, "onDeleteClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p55, "onMove");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p57, "onCreateClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p58, "onClose");
        int v14_1 = p61.startRestartGroup(1715633314);
        Integer v2_12 = (p64 & 4);
        kotlin.jvm.functions.Function0 v4_15 = Integer.valueOf(0);
        if (v2_12 == null) {
            v41 = p50;
        } else {
            v41 = 0;
        }
        Integer v2_16;
        if ((p64 & 8) == 0) {
            v2_16 = p51;
        } else {
            v2_16 = com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$1.a;
        }
        kotlin.jvm.functions.Function1 v5_13;
        if ((p64 & 256) == 0) {
            v5_13 = p56;
        } else {
            v5_13 = com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$2.a;
        }
        boolean v3_26;
        if ((p64 & 2048) == 0) {
            v3_26 = p59;
        } else {
            v3_26 = 0;
        }
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$6 v0_34;
        if ((p64 & 4096) == 0) {
            v0_34 = p60;
        } else {
            v0_34 = com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$3.a;
        }
        kotlin.jvm.functions.Function0 v50_1 = v0_34;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1715633314, p62, p63, "com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheet (MaterialGroupManageSheet.kt:92)");
        }
        kotlin.jvm.functions.Function0 v43 = v2_16;
        androidx.compose.runtime.ScopeUpdateScope v1_25 = v3_26;
        Integer v42 = v4_15;
        boolean v3_29 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(0, 0, v14_1, 0, 3);
        kotlin.jvm.functions.Function2 v6_11 = v5_13;
        kotlin.jvm.functions.Function0 v4_23 = v50_1;
        int v12_1 = v1_25;
        kotlin.jvm.functions.Function0 v13_1 = v4_23;
        androidx.compose.runtime.EffectsKt.LaunchedEffect(Integer.valueOf(v3_26), new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$4(v1_25, p48, v3_29, v4_23, 0), v14_1, (((p63 >> 3) & 14) | 64));
        v14_1.startReplaceableGroup(-492369756);
        Integer v2_23 = v14_1.rememberedValue();
        kotlin.jvm.functions.Function0 v4_24 = androidx.compose.runtime.Composer.Companion;
        if (v2_23 == v4_24.getEmpty()) {
            v2_23 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(-1), 0, 2, 0);
            v14_1.updateRememberedValue(v2_23);
        }
        v14_1.endReplaceableGroup();
        Integer v2_0 = ((androidx.compose.runtime.MutableState) v2_23);
        v14_1.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function1 v5_1 = v14_1.rememberedValue();
        if (v5_1 == v4_24.getEmpty()) {
            kotlin.jvm.functions.Function0 v4_2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Float.valueOf(0), 0, 2, 0);
            v14_1.updateRememberedValue(v4_2);
            v5_1 = v4_2;
        }
        v14_1.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v5_3 = ((androidx.compose.runtime.MutableState) v5_1);
        kotlin.jvm.functions.Function0 v4_4 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(p48, v14_1, 8);
        int v22_0 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(p55, v14_1, ((p62 >> 21) & 14));
        int v44 = (p62 >> 24);
        kotlin.jvm.functions.Function1 v7_3 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(v6_11, v14_1, (v44 & 14));
        androidx.compose.runtime.ScopeUpdateScope v1_1 = androidx.compose.ui.Modifier.Companion;
        com.yunke.helper.compose.theme.AppDimensions v56_1 = v2_0;
        androidx.compose.foundation.lazy.LazyListState v59_1 = v3_29;
        androidx.compose.runtime.State v60_1 = v4_4;
        kotlin.jvm.functions.Function0 v4_6 = com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.groupSheetContainer(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_1, 0, 1, 0), v14_1, 6);
        v14_1.startReplaceableGroup(-483455358);
        int v23_0 = androidx.compose.ui.Alignment.Companion;
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$6 v0_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v23_0.getStart(), v14_1, 0);
        v14_1.startReplaceableGroup(-1323940314);
        boolean v3_7 = ((androidx.compose.ui.unit.Density) v14_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        Integer v2_6 = ((androidx.compose.ui.unit.LayoutDirection) v14_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v16_1 = v4_6;
        kotlin.jvm.functions.Function0 v4_9 = ((androidx.compose.ui.platform.ViewConfiguration) v14_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v27_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v28_0 = v5_3;
        kotlin.jvm.functions.Function1 v5_4 = v27_0.getConstructor();
        kotlin.jvm.functions.Function1 v46 = v6_11;
        kotlin.jvm.functions.Function2 v6_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v16_1);
        if (v14_1.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v14_1.startReusableNode();
        if (!v14_1.getInserting()) {
            v14_1.useNode();
        } else {
            v14_1.createNode(v5_4);
        }
        kotlin.jvm.functions.Function1 v5_11;
        int v14_0;
        v14_1.disableReusing();
        kotlin.jvm.functions.Function1 v5_5 = androidx.compose.runtime.Updater.constructor-impl(v14_1);
        long v29_0 = v7_3;
        androidx.compose.runtime.Updater.set-impl(v5_5, v0_4, v27_0.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v5_5, v3_7, v27_0.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v5_5, v2_6, v27_0.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v5_5, v4_9, v27_0.getSetViewConfiguration());
        v14_1.enableReusing();
        Integer v2_7 = v42;
        v6_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v14_1)), v14_1, v2_7);
        v14_1.startReplaceableGroup(2058660585);
        int v19_0 = v14_1;
        com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.GroupSheetHeader("管理分组", p58, "拖动模块可调整分组的先后顺序", v19_0, (((p63 << 3) & 112) | 390), 0);
        kotlin.jvm.functions.Function1 v5_6 = v19_0;
        if ((!v41) || (!p48.isEmpty())) {
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$6 v0_14 = v5_6;
            v14_0 = v43;
            kotlin.jvm.functions.Function0 v4_10 = 0;
            v0_14.startReplaceableGroup(1917380207);
            androidx.compose.runtime.ScopeUpdateScope v1_2 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_1, 0, 1, 0);
            int v16_5 = v59_1;
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical v20_1 = v60_1;
            int v21_1 = v22_0;
            boolean v3_13 = new Object[] {v16_5, v21_1});
            int v19_1 = v28_0;
            androidx.compose.foundation.layout.PaddingValues v18_2 = v56_1;
            int v17_2 = v16_5;
            v0_14.startReplaceableGroup(-568225417);
            kotlin.jvm.functions.Function1 v5_8 = 0;
            while (v4_10 < 6) {
                v5_8 |= v0_14.changed(v3_13[v4_10]);
                v4_10++;
            }
            boolean v3_14 = v0_14.rememberedValue();
            if ((v5_8 != null) || (v3_14 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_14 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$2$1(v17_2, v18_2, v19_1, v29_0, v20_1, v21_1, 0);
                v0_14.updateRememberedValue(v3_14);
            }
            v0_14.endReplaceableGroup();
            Integer v2_11 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v16_8 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(v1_2, kotlin.Unit.INSTANCE, ((kotlin.jvm.functions.Function2) v3_14)), v2_11.Ka(), 0, 2, 0), com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.groupSheetListHeight(p48.size()));
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical v20_4 = androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, v2_11.za(), 0, v2_11.wa(), 5, 0);
            int v21_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v2_11.Ca());
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3 v24_1 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3;
            int v19_2 = v0_14;
            v24_1(p48, v19_1, v18_2, p49, p53, p62, p54, p52);
            v5_11 = v19_2;
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(v16_8, v17_2, v20_4, 0, v21_4, 0, 0, 0, v24_1, v5_11, 24960, 232);
            v5_11.endReplaceableGroup();
        } else {
            v5_6.startReplaceableGroup(1917379550);
            boolean v3_22 = v23_0.getCenter();
            kotlin.jvm.functions.Function1 v7_11 = com.yunke.helper.compose.theme.AppDimensions.a;
            v14_0 = v43;
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$6 v0_20 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_1, 0, 1, 0), v7_11.Ka(), 0, 2, 0), com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.groupSheetListHeight(0)), v14_0, v5_6, ((p62 >> 6) & 112));
            v5_6.startReplaceableGroup(733328855);
            boolean v3_23 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_22, 0, v5_6, 6);
            v5_6.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ScopeUpdateScope v1_16 = ((androidx.compose.ui.unit.Density) v5_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v4_20 = ((androidx.compose.ui.unit.LayoutDirection) v5_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function2 v6_8 = ((androidx.compose.ui.platform.ViewConfiguration) v5_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier v51_1 = v0_20;
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$6 v0_21 = v27_0.getConstructor();
            com.yunke.helper.compose.theme.AppDimensions v56_2 = v7_11;
            kotlin.jvm.functions.Function1 v7_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v51_1);
            if (v5_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_6.startReusableNode();
            if (!v5_6.getInserting()) {
                v5_6.useNode();
            } else {
                v5_6.createNode(v0_21);
            }
            v5_6.disableReusing();
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$6 v0_22 = androidx.compose.runtime.Updater.constructor-impl(v5_6);
            androidx.compose.runtime.Updater.set-impl(v0_22, v3_23, v27_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_22, v1_16, v27_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_22, v4_20, v27_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_22, v6_8, v27_0.getSetViewConfiguration());
            v5_6.enableReusing();
            v7_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_6)), v5_6, v2_7);
            v5_6.startReplaceableGroup(2058660585);
            int v37 = v5_6;
            androidx.compose.material3.TextKt.Text--4IGK_g("加载失败，点击重试", 0, com.yunke.helper.compose.theme.AppColors.a.I0(), v56_2.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v37, 3462, 0, 131058);
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$6 v0_27 = v37;
            v0_27.endReplaceableGroup();
            v0_27.endNode();
            v0_27.endReplaceableGroup();
            v0_27.endReplaceableGroup();
            v0_27.endReplaceableGroup();
            v5_11 = v0_27;
        }
        com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.MaterialDashAddButton--jt2gSs("新建分组", p57, 0, 0, v5_11, ((v44 & 112) | 6), 12);
        v5_11.endReplaceableGroup();
        v5_11.endNode();
        v5_11.endReplaceableGroup();
        v5_11.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$6 v0_31 = v5_11.endRestartGroup();
        if (v0_31 != null) {
            v0_31.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$6(p48, p49, v41, v14_0, p52, p53, p54, p55, v46, p57, p58, v12_1, v13_1, p62, p63, p64));
            return;
        } else {
            return;
        }
    }

    private static final int MaterialGroupManageSheet$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void MaterialGroupManageSheet$lambda$2(androidx.compose.runtime.MutableState p0, int p1)
    {
        p0.setValue(Integer.valueOf(p1));
        return;
    }

    private static final float MaterialGroupManageSheet$lambda$4(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).floatValue();
    }

    private static final void MaterialGroupManageSheet$lambda$5(androidx.compose.runtime.MutableState p0, float p1)
    {
        p0.setValue(Float.valueOf(p1));
        return;
    }

    private static final java.util.List MaterialGroupManageSheet$lambda$6(androidx.compose.runtime.State p0)
    {
        return ((java.util.List) p0.getValue());
    }

    private static final kotlin.jvm.functions.Function2 MaterialGroupManageSheet$lambda$7(androidx.compose.runtime.State p0)
    {
        return ((kotlin.jvm.functions.Function2) p0.getValue());
    }

    private static final kotlin.jvm.functions.Function1 MaterialGroupManageSheet$lambda$8(androidx.compose.runtime.State p0)
    {
        return ((kotlin.jvm.functions.Function1) p0.getValue());
    }

    private static final void MaterialGroupManageSheetPreview(androidx.compose.runtime.Composer p19, int p20)
    {
        androidx.compose.runtime.Composer v15 = p19.startRestartGroup(2040037127);
        if ((p20 == 0) && (v15.getSkipping())) {
            v15.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2040037127, p20, -1, "com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetPreview (MaterialGroupManageSheet.kt:480)");
            }
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.MaterialGroupManageSheet(kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(1, "新加好友欢迎语", 3), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(2, "售后应答", 4), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(3, "产品介绍话术", 5), new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(4, "活动促销推广", 0)})), Integer.valueOf(1), 0, 0, com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheetPreview$1.a, com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheetPreview$2.a, com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheetPreview$3.a, com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheetPreview$4.a, com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheetPreview$5.a, com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheetPreview$6.a, com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheetPreview$7.a, 0, 0, v15, 920346678, 6, 6156);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_5 = v15.endRestartGroup();
        if (v1_5 != null) {
            v1_5.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheetPreview$8(p20));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$GroupManageRow(com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.GroupManageRow(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$GroupRenameRow(com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p0, kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.GroupRenameRow(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic String access$GroupRenameRow$lambda$13(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.GroupRenameRow$lambda$13(p0);
    }

    public static final synthetic void access$GroupRenameRow$lambda$14(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.GroupRenameRow$lambda$14(p0, p1);
        return;
    }

    public static final synthetic void access$GroupRowCard(kotlin.jvm.functions.Function3 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.GroupRowCard(p0, p1, p2);
        return;
    }

    public static final synthetic void access$GroupRowIcon-6PoWaU8(int p0, String p1, kotlin.jvm.functions.Function0 p2, float p3, float p4, androidx.compose.runtime.Composer p5, int p6, int p7)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.GroupRowIcon-6PoWaU8(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final synthetic int access$MaterialGroupManageSheet$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.MaterialGroupManageSheet$lambda$1(p0);
    }

    public static final synthetic void access$MaterialGroupManageSheet$lambda$2(androidx.compose.runtime.MutableState p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.MaterialGroupManageSheet$lambda$2(p0, p1);
        return;
    }

    public static final synthetic float access$MaterialGroupManageSheet$lambda$4(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.MaterialGroupManageSheet$lambda$4(p0);
    }

    public static final synthetic void access$MaterialGroupManageSheet$lambda$5(androidx.compose.runtime.MutableState p0, float p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.MaterialGroupManageSheet$lambda$5(p0, p1);
        return;
    }

    public static final synthetic java.util.List access$MaterialGroupManageSheet$lambda$6(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.MaterialGroupManageSheet$lambda$6(p0);
    }

    public static final synthetic kotlin.jvm.functions.Function2 access$MaterialGroupManageSheet$lambda$7(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.MaterialGroupManageSheet$lambda$7(p0);
    }

    public static final synthetic kotlin.jvm.functions.Function1 access$MaterialGroupManageSheet$lambda$8(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.MaterialGroupManageSheet$lambda$8(p0);
    }

    public static final synthetic void access$MaterialGroupManageSheetPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.MaterialGroupManageSheetPreview(p0, p1);
        return;
    }
}
