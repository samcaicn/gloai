package com.yunke.helper.ui.newMain.material.match;
public final class MatchResultContentKt {

    private static final void MatchClosePreviewOverlay(androidx.compose.foundation.layout.BoxScope p11, androidx.compose.runtime.Composer p12, int p13)
    {
        boolean v12_2;
        androidx.compose.runtime.Composer v8 = p12.startRestartGroup(1683735401);
        if ((p13 & 14) != 0) {
            v12_2 = p13;
        } else {
            boolean v12_1;
            if (!v8.changed(p11)) {
                v12_1 = 2;
            } else {
                v12_1 = 4;
            }
            v12_2 = (v12_1 | p13);
        }
        if (((v12_2 & 11) == 2) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1683735401, p13, -1, "com.yunke.helper.ui.newMain.material.match.MatchClosePreviewOverlay (MatchResultContent.kt:291)");
            }
            boolean v12_9 = androidx.compose.ui.Modifier.Companion;
            int v0_8 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.graphics.painter.Painter v1_6 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(p11.align(v12_9, v0_8.getTopEnd()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 29)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 18))), com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchClosePreviewOverlay$1.a, v8, 48);
            int v0_9 = v0_8.getCenter();
            v8.startReplaceableGroup(733328855);
            int v0_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v0_9, 0, v8, 6);
            v8.startReplaceableGroup(-1323940314);
            int v2_11 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_3 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v5_3 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v7_1 = v6_1.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v1_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_6);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v7_1);
            }
            v8.disableReusing();
            int v7_2 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v7_2, v0_10, v6_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_2, v2_11, v6_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_2, v4_3, v6_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_2, v5_3, v6_1.getSetViewConfiguration());
            v8.enableReusing();
            v1_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231341, v8, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v12_9, 0, 1, 0), 0, 0, 0, 0, v8, 440, 120);
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v12_5 = v8.endRestartGroup();
        if (v12_5) {
            v12_5.updateScope(new com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchClosePreviewOverlay$3(p11, p13));
            return;
        } else {
            return;
        }
    }

    private static final void MatchHeaderBackPreviewRow(int p28, androidx.compose.runtime.Composer p29, int p30)
    {
        String v3_2;
        int v10_1 = p29.startRestartGroup(1992430747);
        if ((p30 & 14) != 0) {
            v3_2 = p30;
        } else {
            String v3_1;
            if (!v10_1.changed(p28)) {
                v3_1 = 2;
            } else {
                v3_1 = 4;
            }
            v3_2 = (v3_1 | p30);
        }
        if (((v3_2 & 11) == 2) && (v10_1.getSkipping())) {
            v10_1.skipToGroupEnd();
            androidx.compose.runtime.Composer v24 = v10_1;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1992430747, p30, -1, "com.yunke.helper.ui.newMain.material.match.MatchHeaderBackPreviewRow (MatchResultContent.kt:366)");
            }
            boolean v2_21 = androidx.compose.ui.Alignment.Companion;
            String v3_14 = v2_21.getCenterVertically();
            v10_1.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier$Companion v13 = androidx.compose.ui.Modifier.Companion;
            String v3_15 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v3_14, v10_1, 48);
            v10_1.startReplaceableGroup(-1323940314);
            long v5_5 = ((androidx.compose.ui.unit.Density) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_8 = ((androidx.compose.ui.unit.LayoutDirection) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v7_8 = ((androidx.compose.ui.platform.ViewConfiguration) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_4 = v8_1.getConstructor();
            int v11_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13);
            if (v10_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_1.startReusableNode();
            if (!v10_1.getInserting()) {
                v10_1.useNode();
            } else {
                v10_1.createNode(v9_4);
            }
            v10_1.disableReusing();
            int v9_5 = androidx.compose.runtime.Updater.constructor-impl(v10_1);
            androidx.compose.runtime.Updater.set-impl(v9_5, v3_15, v8_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_5, v5_5, v8_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_5, v6_8, v8_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_5, v7_8, v8_1.getSetViewConfiguration());
            v10_1.enableReusing();
            v11_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_1)), v10_1, Integer.valueOf(0));
            v10_1.startReplaceableGroup(2058660585);
            int v6_3 = androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v13, androidx.compose.ui.unit.Dp.constructor-impl(((float) 14)));
            boolean v2_0 = v2_21.getCenter();
            v10_1.startReplaceableGroup(733328855);
            boolean v2_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_0, 0, v10_1, 6);
            v10_1.startReplaceableGroup(-1323940314);
            int v4_2 = ((androidx.compose.ui.unit.Density) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v7_3 = ((androidx.compose.ui.unit.LayoutDirection) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_0 = v8_1.getConstructor();
            int v6_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_3);
            if (v10_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_1.startReusableNode();
            if (!v10_1.getInserting()) {
                v10_1.useNode();
            } else {
                v10_1.createNode(v11_0);
            }
            v10_1.disableReusing();
            int v11_1 = androidx.compose.runtime.Updater.constructor-impl(v10_1);
            androidx.compose.runtime.Updater.set-impl(v11_1, v2_1, v8_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v4_2, v8_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v7_3, v8_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_2, v8_1.getSetViewConfiguration());
            v10_1.enableReusing();
            v6_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_1)), v10_1, Integer.valueOf(0));
            v10_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231631, v10_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v13, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4622888722500472013)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4621988002574997914))), 0, 0, 0, 0, v10_1, 440, 120);
            v10_1.endReplaceableGroup();
            v10_1.endNode();
            v10_1.endReplaceableGroup();
            v10_1.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v13, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4616752568008179712))), v10_1, 6);
            boolean v2_16 = new StringBuilder();
            v2_16.append("素材库·命中素材·");
            v2_16.append(p28);
            v2_16.append("条");
            v24 = v10_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(v2_16.toString(), 0, com.yunke.helper.compose.theme.AppColors.a.C1(), com.yunke.helper.compose.theme.AppDimensions.a.vg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24, 3456, 0, 131058);
            v24.endReplaceableGroup();
            v24.endNode();
            v24.endReplaceableGroup();
            v24.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_20 = v24.endRestartGroup();
        if (v2_20) {
            v2_20.updateScope(new com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchHeaderBackPreviewRow$2(p28, p30));
            return;
        } else {
            return;
        }
    }

    private static final void MatchPreviewShell(kotlin.jvm.functions.Function2 p17, androidx.compose.runtime.Composer p18, int p19)
    {
        int v4_2;
        com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchPreviewShell$2 v3_3 = p18.startRestartGroup(-317231376);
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-317231376, v4_2, -1, "com.yunke.helper.ui.newMain.material.match.MatchPreviewShell (MatchResultContent.kt:224)");
            }
            androidx.compose.runtime.SkippableUpdater v5_13 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v2_11 = com.yunke.helper.compose.theme.AppColors.a;
            boolean v2_0 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, v5_13.Tc()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4620130267728707584)), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v5_13.Fc()), 0, v2_11.s2(), v2_11.s2(), 4, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v5_13.Fc())), androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v2_11.m2()), androidx.compose.ui.graphics.Color.box-impl(v2_11.l2())})), 0, 0, 0, 14, 0), 0, 0, 6, 0), v5_13.Ec(), v2_11.n2(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v5_13.Fc())), v5_13.od(), androidx.compose.ui.unit.Dp.constructor-impl(((float) 9)), v5_13.od(), v5_13.nd());
            v3_3.startReplaceableGroup(-483455358);
            androidx.compose.runtime.SkippableUpdater v5_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v3_3, 0);
            v3_3.startReplaceableGroup(-1323940314);
            Integer v6_5 = ((androidx.compose.ui.unit.Density) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v8_3 = ((androidx.compose.ui.unit.LayoutDirection) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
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
            androidx.compose.runtime.Updater.set-impl(v11_1, v6_5, v10_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_3, v10_0.getSetLayoutDirection());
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
            v2_6.updateScope(new com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchPreviewShell$2(p17, p19));
            return;
        } else {
            return;
        }
    }

    public static final void MatchResultContent(kotlin.jvm.functions.Function0 p45, kotlin.jvm.functions.Function0 p46, androidx.compose.runtime.Composer p47, int p48, int p49)
    {
        androidx.compose.ui.graphics.painter.Painter v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p45, "onClose");
        int v11_2 = p47.startRestartGroup(-1045751906);
        if ((p49 & 1) == 0) {
            if ((p48 & 14) != 0) {
                v4_1 = p48;
            } else {
                androidx.compose.ui.graphics.painter.Painter v4_3;
                if (!v11_2.changedInstance(p45)) {
                    v4_3 = 2;
                } else {
                    v4_3 = 4;
                }
                v4_1 = (p48 | v4_3);
            }
        } else {
            v4_1 = (p48 | 6);
        }
        androidx.compose.runtime.Composer v6_3;
        int v5_0 = (p49 & 2);
        if (v5_0 == 0) {
            if ((p48 & 112) != 0) {
                v6_3 = p46;
            } else {
                int v7_13;
                v6_3 = p46;
                if (!v11_2.changedInstance(p46)) {
                    v7_13 = 16;
                } else {
                    v7_13 = 32;
                }
                v4_1 |= v7_13;
            }
        } else {
            v4_1 |= 48;
        }
        int v15_0 = v4_1;
        if (((v15_0 & 91) == 18) && (v11_2.getSkipping())) {
            v11_2.skipToGroupEnd();
        } else {
            if (v5_0 != 0) {
                v6_3 = 0;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1045751906, v15_0, -1, "com.yunke.helper.ui.newMain.material.match.MatchResultContent (MatchResultContent.kt:60)");
            }
            int v11_3 = v6_3;
            int v8_7 = v11_2;
            androidx.compose.runtime.State v29 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(com.yunke.helper.ui.newMain.material.match.MatchResultController.a.e(), 0, 0, 0, v8_7, 8, 7);
            androidx.compose.ui.graphics.painter.Painter v4_20 = androidx.compose.ui.Modifier.Companion;
            int v7_38 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_20, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 9)), 0, 2, 0);
            v8_7.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v30 = androidx.compose.ui.Alignment.Companion;
            int v10_17 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v30.getTopStart(), 0, v8_7, 0);
            v8_7.startReplaceableGroup(-1323940314);
            int v13_21 = ((androidx.compose.ui.unit.Density) v8_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_44 = ((androidx.compose.ui.unit.LayoutDirection) v8_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function2 v14_2 = ((androidx.compose.ui.platform.ViewConfiguration) v8_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v31 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_0 = v31.getConstructor();
            int v7_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_38);
            if (v8_7.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8_7.startReusableNode();
            if (!v8_7.getInserting()) {
                v8_7.useNode();
            } else {
                v8_7.createNode(v12_0);
            }
            v8_7.disableReusing();
            int v12_1 = androidx.compose.runtime.Updater.constructor-impl(v8_7);
            androidx.compose.runtime.Updater.set-impl(v12_1, v10_17, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v13_21, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v9_44, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v14_2, v31.getSetViewConfiguration());
            v8_7.enableReusing();
            v7_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_7)), v8_7, Integer.valueOf(0));
            v8_7.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppDimensions v32 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.compose.theme.AppColors v33 = com.yunke.helper.compose.theme.AppColors.a;
            int v7_10 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_20, 0, 1, 0), v32.Tc()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4620130267728707584)), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v32.Fc()), 0, v33.s2(), v33.s2(), 4, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v32.Fc())), androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v33.m2()), androidx.compose.ui.graphics.Color.box-impl(v33.l2())})), 0, 0, 0, 14, 0), 0, 0, 6, 0), v32.Ec(), v33.n2(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v32.Fc())), v32.od(), v32.Lb(), v32.od(), v32.nd());
            v8_7.startReplaceableGroup(-483455358);
            int v10_3 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v12_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v10_3.getTop(), v30.getStart(), v8_7, 0);
            v8_7.startReplaceableGroup(-1323940314);
            int v5_5 = ((androidx.compose.ui.unit.Density) v8_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_4 = ((androidx.compose.ui.unit.LayoutDirection) v8_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.Composer v6_4 = ((androidx.compose.ui.platform.ViewConfiguration) v8_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_11 = v31.getConstructor();
            int v7_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_10);
            if (v8_7.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8_7.startReusableNode();
            if (!v8_7.getInserting()) {
                v8_7.useNode();
            } else {
                v8_7.createNode(v9_11);
            }
            v8_7.disableReusing();
            int v9_12 = androidx.compose.runtime.Updater.constructor-impl(v8_7);
            androidx.compose.runtime.Updater.set-impl(v9_12, v12_5, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_12, v5_5, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_12, v13_4, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_12, v6_4, v31.getSetViewConfiguration());
            v8_7.enableReusing();
            v7_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_7)), v8_7, Integer.valueOf(0));
            v8_7.startReplaceableGroup(2058660585);
            int v5_7 = v30.getCenterVertically();
            v8_7.startReplaceableGroup(693286680);
            int v5_8 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v10_3.getStart(), v5_7, v8_7, 48);
            v8_7.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.Composer v6_10 = ((androidx.compose.ui.unit.Density) v8_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_17 = ((androidx.compose.ui.unit.LayoutDirection) v8_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_15 = ((androidx.compose.ui.platform.ViewConfiguration) v8_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_6 = v31.getConstructor();
            int v13_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_20);
            if (v8_7.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8_7.startReusableNode();
            if (!v8_7.getInserting()) {
                v8_7.useNode();
            } else {
                v8_7.createNode(v12_6);
            }
            androidx.compose.runtime.Composer v35;
            int v3_25;
            int v11_0;
            androidx.compose.ui.unit.LayoutDirection v39;
            v8_7.disableReusing();
            int v12_7 = androidx.compose.runtime.Updater.constructor-impl(v8_7);
            androidx.compose.runtime.Updater.set-impl(v12_7, v5_8, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_7, v6_10, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_7, v7_17, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_7, v9_15, v31.getSetViewConfiguration());
            v8_7.enableReusing();
            v13_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_7)), v8_7, Integer.valueOf(0));
            v8_7.startReplaceableGroup(2058660585);
            v8_7.startReplaceableGroup(1114470383);
            if (v11_3 == 0) {
                v3_25 = v4_20;
                v39 = v10_3;
                v35 = v11_3;
                v11_0 = v8_7;
            } else {
                int v5_14 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v4_20, androidx.compose.ui.unit.Dp.constructor-impl(((float) 14))), v11_3, v8_7, ((v15_0 & 112) | 6));
                androidx.compose.runtime.Composer v6_13 = v30.getCenter();
                v8_7.startReplaceableGroup(733328855);
                androidx.compose.runtime.Composer v6_14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_13, 0, v8_7, 6);
                v8_7.startReplaceableGroup(-1323940314);
                int v12_10 = ((androidx.compose.ui.unit.Density) v8_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v13_9 = ((androidx.compose.ui.unit.LayoutDirection) v8_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v7_21 = ((androidx.compose.ui.platform.ViewConfiguration) v8_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v9_18 = v31.getConstructor();
                int v5_15 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_14);
                if (v8_7.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v8_7.startReusableNode();
                if (!v8_7.getInserting()) {
                    v8_7.useNode();
                } else {
                    v8_7.createNode(v9_18);
                }
                v8_7.disableReusing();
                int v9_19 = androidx.compose.runtime.Updater.constructor-impl(v8_7);
                androidx.compose.runtime.Updater.set-impl(v9_19, v6_14, v31.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v9_19, v12_10, v31.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v9_19, v13_9, v31.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v9_19, v7_21, v31.getSetViewConfiguration());
                v8_7.enableReusing();
                v5_15.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_7)), v8_7, Integer.valueOf(0));
                v8_7.startReplaceableGroup(2058660585);
                v3_25 = v4_20;
                v35 = v11_3;
                v39 = v10_3;
                v11_0 = v8_7;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231631, v8_7, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v4_20, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4622888722500472013)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4621988002574997914))), 0, 0, 0, 0, v11_0, 440, 120);
                v11_0.endReplaceableGroup();
                v11_0.endNode();
                v11_0.endReplaceableGroup();
                v11_0.endReplaceableGroup();
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_25, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4616752568008179712))), v11_0, 6);
            }
            v11_0.endReplaceableGroup();
            androidx.compose.ui.graphics.painter.Painter v4_14 = com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchResultContent$lambda$0(v29).h().size();
            int v5_24 = new StringBuilder();
            v5_24.append("素材库·命中素材·");
            v5_24.append(v4_14);
            v5_24.append("条");
            int v25_3 = v11_0;
            int v40 = v15_0;
            androidx.compose.material3.TextKt.Text--4IGK_g(v5_24.toString(), 0, v33.C1(), v32.vg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, v25_3, 3456, 3072, 122866);
            v11_2 = v25_3;
            v11_2.endReplaceableGroup();
            v11_2.endNode();
            v11_2.endReplaceableGroup();
            v11_2.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_25, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), v11_2, 6);
            androidx.compose.runtime.Composer v6_22 = androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.ColumnScope.weight$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_25, 0, 1, 0), 1065353216, 0, 2, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v11_2, 0, 1), 0, 0, 0, 14, 0);
            int v7_27 = v39.spacedBy-0680j_4(v32.bd());
            v11_2.startReplaceableGroup(-483455358);
            int v7_28 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v7_27, v30.getStart(), v11_2, 6);
            v11_2.startReplaceableGroup(-1323940314);
            int v9_26 = ((androidx.compose.ui.unit.Density) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_9 = ((androidx.compose.ui.unit.LayoutDirection) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_16 = ((androidx.compose.ui.platform.ViewConfiguration) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_13 = v31.getConstructor();
            androidx.compose.runtime.Composer v6_24 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_22);
            if (v11_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_2.startReusableNode();
            if (!v11_2.getInserting()) {
                v11_2.useNode();
            } else {
                v11_2.createNode(v13_13);
            }
            boolean v1_5;
            int v3_39;
            v11_2.disableReusing();
            int v13_14 = androidx.compose.runtime.Updater.constructor-impl(v11_2);
            androidx.compose.runtime.Updater.set-impl(v13_14, v7_28, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_14, v9_26, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_14, v10_9, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_14, v12_16, v31.getSetViewConfiguration());
            v11_2.enableReusing();
            v6_24.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_2)), v11_2, Integer.valueOf(0));
            v11_2.startReplaceableGroup(2058660585);
            v11_2.startReplaceableGroup(1114471782);
            if ((!com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchResultContent$lambda$0(v29).g()) || (!com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchResultContent$lambda$0(v29).h().isEmpty())) {
                v3_39 = 0;
                v1_5 = 733328855;
            } else {
                int v3_41 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_25, 0, 1, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 40)), 1, 0);
                androidx.compose.runtime.Composer v6_35 = v30.getCenter();
                v11_2.startReplaceableGroup(733328855);
                androidx.compose.runtime.Composer v6_36 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_35, 0, v11_2, 6);
                v11_2.startReplaceableGroup(-1323940314);
                int v9_31 = ((androidx.compose.ui.unit.Density) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v10_12 = ((androidx.compose.ui.unit.LayoutDirection) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v12_19 = ((androidx.compose.ui.platform.ViewConfiguration) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v13_15 = v31.getConstructor();
                int v3_42 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_41);
                if (v11_2.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v11_2.startReusableNode();
                if (!v11_2.getInserting()) {
                    v11_2.useNode();
                } else {
                    v11_2.createNode(v13_15);
                }
                v11_2.disableReusing();
                int v13_16 = androidx.compose.runtime.Updater.constructor-impl(v11_2);
                androidx.compose.runtime.Updater.set-impl(v13_16, v6_36, v31.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v13_16, v9_31, v31.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v13_16, v10_12, v31.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v13_16, v12_19, v31.getSetViewConfiguration());
                v11_2.enableReusing();
                v3_42.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_2)), v11_2, Integer.valueOf(0));
                v11_2.startReplaceableGroup(2058660585);
                int v25_5 = v11_2;
                v1_5 = 733328855;
                v3_39 = 0;
                androidx.compose.material3.TextKt.Text--4IGK_g("暂无命中素材", 0, v33.C1(), v32.xg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_5, 3462, 0, 131058);
                v11_2 = v25_5;
                v11_2.endReplaceableGroup();
                v11_2.endNode();
                v11_2.endReplaceableGroup();
                v11_2.endReplaceableGroup();
            }
            v11_2.endReplaceableGroup();
            v11_2.startReplaceableGroup(1114472302);
            androidx.compose.ui.graphics.painter.Painter v4_25 = com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchResultContent$lambda$0(v29).h().iterator();
            while (v4_25.hasNext()) {
                com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchRowItem(((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) v4_25.next()), p45, v11_2, ((v40 << 3) & 112));
            }
            v11_2.endReplaceableGroup();
            androidx.compose.ui.graphics.painter.Painter v4_26 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v4_26, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), v11_2, 6);
            v11_2.endReplaceableGroup();
            v11_2.endNode();
            v11_2.endReplaceableGroup();
            v11_2.endReplaceableGroup();
            v11_2.endReplaceableGroup();
            v11_2.endNode();
            v11_2.endReplaceableGroup();
            v11_2.endReplaceableGroup();
            int v5_36 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.runtime.Composer v6_47 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v4_26, v5_36.getTopEnd()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 29)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 18))), p45, v11_2, ((v40 << 3) & 112));
            int v5_37 = v5_36.getCenter();
            v11_2.startReplaceableGroup(v1_5);
            boolean v1_6 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_37, v3_39, v11_2, 6);
            v11_2.startReplaceableGroup(-1323940314);
            int v5_41 = ((androidx.compose.ui.unit.Density) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_47 = ((androidx.compose.ui.unit.LayoutDirection) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_14 = ((androidx.compose.ui.platform.ViewConfiguration) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_40 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_15 = v9_40.getConstructor();
            androidx.compose.runtime.Composer v6_48 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_47);
            if (v11_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_2.startReusableNode();
            if (!v11_2.getInserting()) {
                v11_2.useNode();
            } else {
                v11_2.createNode(v10_15);
            }
            v11_2.disableReusing();
            int v10_16 = androidx.compose.runtime.Updater.constructor-impl(v11_2);
            androidx.compose.runtime.Updater.set-impl(v10_16, v1_6, v9_40.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_16, v5_41, v9_40.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_16, v7_47, v9_40.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_16, v8_14, v9_40.getSetViewConfiguration());
            v11_2.enableReusing();
            v6_48.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_2)), v11_2, Integer.valueOf(v3_39));
            v11_2.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231341, v11_2, v3_39), 0, androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v4_26, 0, 1, 0), 0, 0, 0, 0, v11_2, 440, 120);
            v11_2.endReplaceableGroup();
            v11_2.endNode();
            v11_2.endReplaceableGroup();
            v11_2.endReplaceableGroup();
            v11_2.endReplaceableGroup();
            v11_2.endNode();
            v11_2.endReplaceableGroup();
            v11_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v6_3 = v35;
        }
        boolean v1_15 = v11_2.endRestartGroup();
        if (v1_15) {
            v1_15.updateScope(new com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchResultContent$2(p45, v6_3, p48, p49));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState MatchResultContent$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState) p0.getValue());
    }

    private static final void MatchRowItem(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p17, kotlin.jvm.functions.Function0 p18, androidx.compose.runtime.Composer p19, int p20)
    {
        int v2_2;
        com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v0_0 = p17;
        androidx.compose.runtime.Composer v7_3 = p19.startRestartGroup(-274368106);
        if ((p20 & 14) != 0) {
            v2_2 = p20;
        } else {
            int v2_1;
            if (!v7_3.changed(p17)) {
                v2_1 = 2;
            } else {
                v2_1 = 4;
            }
            v2_2 = (v2_1 | p20);
        }
        if ((p20 & 112) == 0) {
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowItem$1$2 v3_10;
            if (!v7_3.changedInstance(p18)) {
                v3_10 = 16;
            } else {
                v3_10 = 32;
            }
            v2_2 |= v3_10;
        }
        androidx.compose.runtime.Composer v6_1;
        int v9_2 = v2_2;
        if (((v9_2 & 91) == 18) && (v7_3.getSkipping())) {
            v7_3.skipToGroupEnd();
            v6_1 = v7_3;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-274368106, v9_2, -1, "com.yunke.helper.ui.newMain.material.match.MatchRowItem (MatchResultContent.kt:178)");
            }
            androidx.compose.runtime.Composer v6_3 = v7_3;
            boolean v1_12 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(com.yunke.helper.ui.newMain.material.match.MatchResultController.a.e(), 0, 0, 0, v6_3, 8, 7);
            v6_3.startReplaceableGroup(-492369756);
            int v2_14 = v6_3.rememberedValue();
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowItem$1$2 v3_14 = androidx.compose.runtime.Composer.Companion;
            if (v2_14 == v3_14.getEmpty()) {
                v2_14 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowItem$isExpanded$2$1(p17, v1_12));
                v6_3.updateRememberedValue(v2_14);
            }
            v6_3.endReplaceableGroup();
            int v2_17 = ((androidx.compose.runtime.State) v2_14);
            boolean v1_13 = p17.m();
            v6_3.startReplaceableGroup(1157296644);
            boolean v1_14 = v6_3.changed(v1_13);
            androidx.compose.runtime.Composer v5_3 = v6_3.rememberedValue();
            if ((v1_14) || (v5_3 == v3_14.getEmpty())) {
                v5_3 = new com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowItem$onToggle$1$1(p17);
                v6_3.updateRememberedValue(v5_3);
            }
            v6_3.endReplaceableGroup();
            androidx.compose.runtime.Composer v5_5 = ((kotlin.jvm.functions.Function0) v5_3);
            v6_3.startReplaceableGroup(1157296644);
            boolean v1_16 = v6_3.changed(p18);
            androidx.compose.runtime.Composer v7_4 = v6_3.rememberedValue();
            if ((v1_16) || (v7_4 == v3_14.getEmpty())) {
                v7_4 = new com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowItem$onForward$1$1(p18);
                v6_3.updateRememberedValue(v7_4);
            }
            v6_3.endReplaceableGroup();
            androidx.compose.runtime.Composer v7_6 = ((kotlin.jvm.functions.Function2) v7_4);
            v6_3.startReplaceableGroup(1157296644);
            boolean v1_18 = v6_3.changed(p18);
            kotlin.jvm.functions.Function2 v4_0 = v6_3.rememberedValue();
            if ((v1_18) || (v4_0 == v3_14.getEmpty())) {
                v4_0 = new com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowItem$onCopy$1$1(p18);
                v6_3.updateRememberedValue(v4_0);
            }
            v6_3.endReplaceableGroup();
            kotlin.jvm.functions.Function2 v4_2 = ((kotlin.jvm.functions.Function1) v4_0);
            boolean v1_2 = androidx.compose.animation.AnimationModifierKt.animateContentSize$default(androidx.compose.ui.Modifier.Companion, 0, 0, 3, 0);
            v6_3.startReplaceableGroup(733328855);
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowItem$1$2 v3_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v6_3, 0);
            v6_3.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v12_3 = ((androidx.compose.ui.unit.Density) v6_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v13_2 = ((androidx.compose.ui.unit.LayoutDirection) v6_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v14_2 = ((androidx.compose.ui.platform.ViewConfiguration) v6_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v15 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v8_2 = v15.getConstructor();
            boolean v1_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_2);
            if (v6_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6_3.startReusableNode();
            if (!v6_3.getInserting()) {
                v6_3.useNode();
            } else {
                v6_3.createNode(v8_2);
            }
            v6_3.disableReusing();
            int v8_3 = androidx.compose.runtime.Updater.constructor-impl(v6_3);
            androidx.compose.runtime.Updater.set-impl(v8_3, v3_4, v15.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_3, v12_3, v15.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_3, v13_2, v15.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_3, v14_2, v15.getSetViewConfiguration());
            v6_3.enableReusing();
            v1_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_3)), v6_3, Integer.valueOf(0));
            v6_3.startReplaceableGroup(2058660585);
            if (!com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchRowItem$lambda$10(v2_17)) {
                com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel v0_9 = v4_2;
                kotlin.jvm.functions.Function2 v4_3 = v5_5;
                androidx.compose.runtime.Composer v5_0 = v7_6;
                v6_3.startReplaceableGroup(-126821070);
                androidx.compose.runtime.Composer v7_0 = v6_3;
                v0_0 = p17;
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSlimRow(p17, 0, 1, com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowItem$1$2.a, v4_3, v5_0, v0_9, v7_0, ((v9_2 & 14) | 3504), 0);
                v6_1 = v7_0;
                v6_1.endReplaceableGroup();
            } else {
                v6_3.startReplaceableGroup(-126821410);
                androidx.compose.runtime.Composer v7_1 = v6_3;
                v0_0 = p17;
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelExpandedCard(p17, 0, 1, com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowItem$1$1.a, v5_5, v7_6, v4_2, v7_1, ((v9_2 & 14) | 3504), 0);
                v6_1 = v7_1;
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
        boolean v1_9 = v6_1.endRestartGroup();
        if (v1_9) {
            v1_9.updateScope(new com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowItem$2(v0_0, p18, p20));
            return;
        } else {
            return;
        }
    }

    private static final boolean MatchRowItem$lambda$10(androidx.compose.runtime.State p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void MatchRowPreview(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p11, boolean p12, androidx.compose.runtime.Composer p13, int p14)
    {
        int v13_2;
        androidx.compose.runtime.Composer v8 = p13.startRestartGroup(633116375);
        if ((p14 & 14) != 0) {
            v13_2 = p14;
        } else {
            int v13_1;
            if (!v8.changed(p11)) {
                v13_1 = 2;
            } else {
                v13_1 = 4;
            }
            v13_2 = (v13_1 | p14);
        }
        if ((p14 & 112) == 0) {
            androidx.compose.runtime.ScopeUpdateScope v1_3;
            if (!v8.changed(p12)) {
                v1_3 = 16;
            } else {
                v1_3 = 32;
            }
            v13_2 |= v1_3;
        }
        if (((v13_2 & 91) == 18) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v1_0 = p11;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(633116375, v13_2, -1, "com.yunke.helper.ui.newMain.material.match.MatchRowPreview (MatchResultContent.kt:248)");
            }
            int v0_4 = androidx.compose.animation.AnimationModifierKt.animateContentSize$default(androidx.compose.ui.Modifier.Companion, 0, 0, 3, 0);
            v8.startReplaceableGroup(733328855);
            androidx.compose.runtime.ScopeUpdateScope v1_12 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v8, 0);
            v8.startReplaceableGroup(-1323940314);
            int v3_5 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowPreview$1$3 v4_4 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowPreview$1$4 v5_4 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v7_2 = v6_2.getConstructor();
            int v0_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_4);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v7_2);
            }
            v8.disableReusing();
            int v7_3 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v7_3, v1_12, v6_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_3, v3_5, v6_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_3, v4_4, v6_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_3, v5_4, v6_2.getSetViewConfiguration());
            v8.enableReusing();
            v0_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            if (!p12) {
                v1_0 = p11;
                v8.startReplaceableGroup(-186116208);
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSlimRow(p11, 0, 1, com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowPreview$1$3.a, com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowPreview$1$4.a, 0, 0, v8, ((v13_2 & 14) | 28080), 96);
                v8.endReplaceableGroup();
            } else {
                v8.startReplaceableGroup(-186116441);
                v1_0 = p11;
                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelExpandedCard(p11, 0, 1, com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowPreview$1$1.a, com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowPreview$1$2.a, 0, 0, v8, ((v13_2 & 14) | 28080), 96);
                v8.endReplaceableGroup();
            }
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v11_4 = v8.endRestartGroup();
        if (v11_4) {
            v11_4.updateScope(new com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$MatchRowPreview$2(v1_0, p12, p14));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewMatchExpanded(androidx.compose.runtime.Composer p13, int p14)
    {
        androidx.compose.runtime.ScopeUpdateScope v13_2 = p13.startRestartGroup(246552091);
        if ((p14 == 0) && (v13_2.getSkipping())) {
            v13_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(246552091, p14, -1, "com.yunke.helper.ui.newMain.material.match.PreviewMatchExpanded (MatchResultContent.kt:337)");
            }
            kotlin.jvm.functions.Function3 v3_1 = androidx.compose.ui.Modifier.Companion;
            boolean v0_10 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(v3_1, androidx.compose.ui.graphics.ColorKt.Color(4293783021), 0, 2, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)), 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 9)), 0, 2, 0);
            v13_2.startReplaceableGroup(733328855);
            Integer v2_7 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.foundation.layout.BoxScopeInstance v4_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_7.getTopStart(), 0, v13_2, 0);
            v13_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.platform.ViewConfiguration v7_7 = ((androidx.compose.ui.unit.Density) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v8_5 = ((androidx.compose.ui.unit.LayoutDirection) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function2 v9_5 = ((androidx.compose.ui.platform.ViewConfiguration) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v10 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v11_0 = v10.getConstructor();
            boolean v0_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_10);
            if (v13_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_2.startReusableNode();
            if (!v13_2.getInserting()) {
                v13_2.useNode();
            } else {
                v13_2.createNode(v11_0);
            }
            v13_2.disableReusing();
            androidx.compose.runtime.Composer v11_1 = androidx.compose.runtime.Updater.constructor-impl(v13_2);
            androidx.compose.runtime.Updater.set-impl(v11_1, v4_4, v10.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v7_7, v10.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_5, v10.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_5, v10.getSetViewConfiguration());
            v13_2.enableReusing();
            v0_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_2)), v13_2, Integer.valueOf(0));
            v13_2.startReplaceableGroup(2058660585);
            v13_2.startReplaceableGroup(733328855);
            int v1_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_7.getTopStart(), 0, v13_2, 0);
            v13_2.startReplaceableGroup(-1323940314);
            Integer v2_2 = ((androidx.compose.ui.unit.Density) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v6_2 = ((androidx.compose.ui.unit.LayoutDirection) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v7_3 = ((androidx.compose.ui.platform.ViewConfiguration) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v8_0 = v10.getConstructor();
            kotlin.jvm.functions.Function3 v3_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_1);
            if (v13_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_2.startReusableNode();
            if (!v13_2.getInserting()) {
                v13_2.useNode();
            } else {
                v13_2.createNode(v8_0);
            }
            v13_2.disableReusing();
            androidx.compose.runtime.Composer v8_1 = androidx.compose.runtime.Updater.constructor-impl(v13_2);
            androidx.compose.runtime.Updater.set-impl(v8_1, v1_1, v10.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_1, v2_2, v10.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_1, v6_2, v10.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_1, v7_3, v10.getSetViewConfiguration());
            v13_2.enableReusing();
            v3_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_2)), v13_2, Integer.valueOf(0));
            v13_2.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchPreviewShell(com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt.INSTANCE.getLambda-2$ui_yxz_dRelease(), v13_2, 6);
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchClosePreviewOverlay(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE, v13_2, 6);
            v13_2.endReplaceableGroup();
            v13_2.endNode();
            v13_2.endReplaceableGroup();
            v13_2.endReplaceableGroup();
            v13_2.endReplaceableGroup();
            v13_2.endNode();
            v13_2.endReplaceableGroup();
            v13_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v13_1 = v13_2.endRestartGroup();
        if (v13_1 != null) {
            v13_1.updateScope(new com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$PreviewMatchExpanded$2(p14));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewMatchList(androidx.compose.runtime.Composer p13, int p14)
    {
        androidx.compose.runtime.ScopeUpdateScope v13_2 = p13.startRestartGroup(-463628928);
        if ((p14 == 0) && (v13_2.getSkipping())) {
            v13_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-463628928, p14, -1, "com.yunke.helper.ui.newMain.material.match.PreviewMatchList (MatchResultContent.kt:309)");
            }
            kotlin.jvm.functions.Function3 v3_1 = androidx.compose.ui.Modifier.Companion;
            boolean v0_10 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(v3_1, androidx.compose.ui.graphics.ColorKt.Color(4293783021), 0, 2, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)), 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 9)), 0, 2, 0);
            v13_2.startReplaceableGroup(733328855);
            Integer v2_7 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.foundation.layout.BoxScopeInstance v4_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_7.getTopStart(), 0, v13_2, 0);
            v13_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.platform.ViewConfiguration v7_7 = ((androidx.compose.ui.unit.Density) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v8_5 = ((androidx.compose.ui.unit.LayoutDirection) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function2 v9_5 = ((androidx.compose.ui.platform.ViewConfiguration) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v10 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v11_0 = v10.getConstructor();
            boolean v0_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_10);
            if (v13_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_2.startReusableNode();
            if (!v13_2.getInserting()) {
                v13_2.useNode();
            } else {
                v13_2.createNode(v11_0);
            }
            v13_2.disableReusing();
            androidx.compose.runtime.Composer v11_1 = androidx.compose.runtime.Updater.constructor-impl(v13_2);
            androidx.compose.runtime.Updater.set-impl(v11_1, v4_4, v10.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v7_7, v10.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_5, v10.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_5, v10.getSetViewConfiguration());
            v13_2.enableReusing();
            v0_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_2)), v13_2, Integer.valueOf(0));
            v13_2.startReplaceableGroup(2058660585);
            v13_2.startReplaceableGroup(733328855);
            int v1_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_7.getTopStart(), 0, v13_2, 0);
            v13_2.startReplaceableGroup(-1323940314);
            Integer v2_2 = ((androidx.compose.ui.unit.Density) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v6_2 = ((androidx.compose.ui.unit.LayoutDirection) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v7_3 = ((androidx.compose.ui.platform.ViewConfiguration) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v8_0 = v10.getConstructor();
            kotlin.jvm.functions.Function3 v3_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_1);
            if (v13_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_2.startReusableNode();
            if (!v13_2.getInserting()) {
                v13_2.useNode();
            } else {
                v13_2.createNode(v8_0);
            }
            v13_2.disableReusing();
            androidx.compose.runtime.Composer v8_1 = androidx.compose.runtime.Updater.constructor-impl(v13_2);
            androidx.compose.runtime.Updater.set-impl(v8_1, v1_1, v10.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_1, v2_2, v10.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_1, v6_2, v10.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_1, v7_3, v10.getSetViewConfiguration());
            v13_2.enableReusing();
            v3_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_2)), v13_2, Integer.valueOf(0));
            v13_2.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchPreviewShell(com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), v13_2, 6);
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchClosePreviewOverlay(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE, v13_2, 6);
            v13_2.endReplaceableGroup();
            v13_2.endNode();
            v13_2.endReplaceableGroup();
            v13_2.endReplaceableGroup();
            v13_2.endReplaceableGroup();
            v13_2.endNode();
            v13_2.endReplaceableGroup();
            v13_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v13_1 = v13_2.endRestartGroup();
        if (v13_1 != null) {
            v13_1.updateScope(new com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$PreviewMatchList$2(p14));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewMatchListWithBack(androidx.compose.runtime.Composer p13, int p14)
    {
        androidx.compose.runtime.ScopeUpdateScope v13_2 = p13.startRestartGroup(-1200089747);
        if ((p14 == 0) && (v13_2.getSkipping())) {
            v13_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1200089747, p14, -1, "com.yunke.helper.ui.newMain.material.match.PreviewMatchListWithBack (MatchResultContent.kt:389)");
            }
            kotlin.jvm.functions.Function3 v3_1 = androidx.compose.ui.Modifier.Companion;
            boolean v0_10 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(v3_1, androidx.compose.ui.graphics.ColorKt.Color(4293783021), 0, 2, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)), 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 9)), 0, 2, 0);
            v13_2.startReplaceableGroup(733328855);
            Integer v2_7 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.foundation.layout.BoxScopeInstance v4_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_7.getTopStart(), 0, v13_2, 0);
            v13_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.platform.ViewConfiguration v7_7 = ((androidx.compose.ui.unit.Density) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v8_5 = ((androidx.compose.ui.unit.LayoutDirection) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function2 v9_5 = ((androidx.compose.ui.platform.ViewConfiguration) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v10 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v11_0 = v10.getConstructor();
            boolean v0_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_10);
            if (v13_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_2.startReusableNode();
            if (!v13_2.getInserting()) {
                v13_2.useNode();
            } else {
                v13_2.createNode(v11_0);
            }
            v13_2.disableReusing();
            androidx.compose.runtime.Composer v11_1 = androidx.compose.runtime.Updater.constructor-impl(v13_2);
            androidx.compose.runtime.Updater.set-impl(v11_1, v4_4, v10.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v7_7, v10.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_5, v10.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_5, v10.getSetViewConfiguration());
            v13_2.enableReusing();
            v0_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_2)), v13_2, Integer.valueOf(0));
            v13_2.startReplaceableGroup(2058660585);
            v13_2.startReplaceableGroup(733328855);
            int v1_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_7.getTopStart(), 0, v13_2, 0);
            v13_2.startReplaceableGroup(-1323940314);
            Integer v2_2 = ((androidx.compose.ui.unit.Density) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v6_2 = ((androidx.compose.ui.unit.LayoutDirection) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v7_3 = ((androidx.compose.ui.platform.ViewConfiguration) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v8_0 = v10.getConstructor();
            kotlin.jvm.functions.Function3 v3_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_1);
            if (v13_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_2.startReusableNode();
            if (!v13_2.getInserting()) {
                v13_2.useNode();
            } else {
                v13_2.createNode(v8_0);
            }
            v13_2.disableReusing();
            androidx.compose.runtime.Composer v8_1 = androidx.compose.runtime.Updater.constructor-impl(v13_2);
            androidx.compose.runtime.Updater.set-impl(v8_1, v1_1, v10.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_1, v2_2, v10.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_1, v6_2, v10.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_1, v7_3, v10.getSetViewConfiguration());
            v13_2.enableReusing();
            v3_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_2)), v13_2, Integer.valueOf(0));
            v13_2.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchPreviewShell(com.yunke.helper.ui.newMain.material.match.ComposableSingletons$MatchResultContentKt.INSTANCE.getLambda-3$ui_yxz_dRelease(), v13_2, 6);
            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchClosePreviewOverlay(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE, v13_2, 6);
            v13_2.endReplaceableGroup();
            v13_2.endNode();
            v13_2.endReplaceableGroup();
            v13_2.endReplaceableGroup();
            v13_2.endReplaceableGroup();
            v13_2.endNode();
            v13_2.endReplaceableGroup();
            v13_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v13_1 = v13_2.endRestartGroup();
        if (v13_1 != null) {
            v13_1.updateScope(new com.yunke.helper.ui.newMain.material.match.MatchResultContentKt$PreviewMatchListWithBack$2(p14));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$MatchClosePreviewOverlay(androidx.compose.foundation.layout.BoxScope p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchClosePreviewOverlay(p0, p1, p2);
        return;
    }

    public static final synthetic void access$MatchHeaderBackPreviewRow(int p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchHeaderBackPreviewRow(p0, p1, p2);
        return;
    }

    public static final synthetic void access$MatchPreviewShell(kotlin.jvm.functions.Function2 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchPreviewShell(p0, p1, p2);
        return;
    }

    public static final synthetic void access$MatchRowItem(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchRowItem(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$MatchRowPreview(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p0, boolean p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchRowPreview(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$PreviewMatchExpanded(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.PreviewMatchExpanded(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewMatchList(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.PreviewMatchList(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewMatchListWithBack(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.PreviewMatchListWithBack(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel access$previewMatchRow(String p0, java.util.List p1)
    {
        return com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.previewMatchRow(p0, p1);
    }

    private static final com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel previewMatchRow(String p12, java.util.List p13)
    {
        return new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel(p12, "产品功能演示话术", 0, p13, "#产品介绍", 0, 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c, "您好，产品按配置分三档：标准版、专业版与旗舰版，功能覆盖销售全流程，您可以先了解下基础版～", 0, 0, 0, 0, 0, 124, 0)), "您好产品按配置分三档：标准...", 96, 0);
    }

    static synthetic com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel previewMatchRow$default(String p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 2) != 0) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        return com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.previewMatchRow(p0, p1);
    }
}
