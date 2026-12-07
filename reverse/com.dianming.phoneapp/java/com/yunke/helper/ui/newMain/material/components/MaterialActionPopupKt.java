package com.yunke.helper.ui.newMain.material.components;
public final class MaterialActionPopupKt {

    public static final void MaterialActionPopup(boolean p19, kotlin.jvm.functions.Function0 p20, kotlin.jvm.functions.Function1 p21, androidx.compose.runtime.Composer p22, int p23)
    {
        androidx.compose.ui.window.PopupProperties v3_7;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "onDismiss");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "onAction");
        androidx.compose.runtime.Composer v5 = p22.startRestartGroup(826802124);
        if ((p23 & 14) != 0) {
            v3_7 = p23;
        } else {
            androidx.compose.ui.window.PopupProperties v3_9;
            if (!v5.changed(p19)) {
                v3_9 = 2;
            } else {
                v3_9 = 4;
            }
            v3_7 = (v3_9 | p23);
        }
        if ((p23 & 112) == 0) {
            androidx.compose.runtime.internal.ComposableLambda v4_5;
            if (!v5.changedInstance(p20)) {
                v4_5 = 16;
            } else {
                v4_5 = 32;
            }
            v3_7 |= v4_5;
        }
        if ((p23 & 896) == 0) {
            androidx.compose.runtime.internal.ComposableLambda v4_8;
            if (!v5.changedInstance(p21)) {
                v4_8 = 128;
            } else {
                v4_8 = 256;
            }
            v3_7 |= v4_8;
        }
        if (((v3_7 & 731) == 146) && (v5.getSkipping())) {
            v5.skipToGroupEnd();
            boolean v1_1 = v5.endRestartGroup();
            if (v1_1) {
                v1_1.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialActionPopupKt$MaterialActionPopup$3(p19, p20, p21, p23));
                return;
            }
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(826802124, v3_7, -1, "com.yunke.helper.ui.newMain.material.components.MaterialActionPopup (MaterialActionPopup.kt:58)");
            }
            if (p19) {
                boolean v1_7 = ((androidx.compose.ui.unit.Density) v5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                androidx.compose.runtime.internal.ComposableLambda v4_15 = androidx.compose.foundation.layout.WindowInsets_androidKt.getNavigationBars(androidx.compose.foundation.layout.WindowInsets.Companion, v5, 8).getBottom(v1_7);
                int v6_5 = Integer.valueOf(v4_15);
                v5.startReplaceableGroup(511388516);
                int v6_7 = (v5.changed(v6_5) | v5.changed(v1_7));
                int v7_4 = v5.rememberedValue();
                if ((v6_7 != 0) || (v7_4 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    int v6_10 = com.yunke.helper.compose.theme.AppDimensions.a;
                    v7_4 = new com.yunke.helper.ui.newMain.material.components.AnchoredFlipProvider(v1_7.roundToPx-0680j_4(v6_10.ic()), (v1_7.roundToPx-0680j_4(v6_10.jc()) + v4_15));
                    v5.updateRememberedValue(v7_4);
                }
                v5.endReplaceableGroup();
                androidx.compose.ui.window.AndroidPopup_androidKt.Popup(((com.yunke.helper.ui.newMain.material.components.AnchoredFlipProvider) v7_4), p20, new androidx.compose.ui.window.PopupProperties(1, 0, 0, 0, 0, 0, 62, 0), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5, -1413788946, 1, new com.yunke.helper.ui.newMain.material.components.MaterialActionPopupKt$MaterialActionPopup$2(p21, v3_7)), v5, ((v3_7 & 112) | 3456), 0);
                if (!androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                } else {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                boolean v1_3 = v5.endRestartGroup();
                if (v1_3) {
                    v1_3.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialActionPopupKt$MaterialActionPopup$1(p19, p20, p21, p23));
                    return;
                }
            }
        }
        return;
    }

    private static final void PopupCard(kotlin.jvm.functions.Function1 p22, androidx.compose.runtime.Composer p23, int p24)
    {
        int v3_0;
        androidx.compose.runtime.Composer v8 = p23.startRestartGroup(-1344206873);
        if ((p24 & 14) != 0) {
            v3_0 = p24;
        } else {
            int v3_2;
            if (!v8.changedInstance(p22)) {
                v3_2 = 2;
            } else {
                v3_2 = 4;
            }
            v3_0 = (v3_2 | p24);
        }
        if (((v3_0 & 11) == 2) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1344206873, v3_0, -1, "com.yunke.helper.ui.newMain.material.components.PopupCard (MaterialActionPopup.kt:89)");
            }
            boolean v2_6 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v13_3 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v2_6.kc());
            int v3_15 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppColors v21 = com.yunke.helper.compose.theme.AppColors.a;
            float v4_8 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_15, v2_6.lc()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)), v13_3, 0, v21.i2(), v21.i2(), 4, 0), v13_3), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0);
            v8.startReplaceableGroup(-483455358);
            float v5_16 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v8, 0);
            v8.startReplaceableGroup(-1323940314);
            String v6_14 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v7_7 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_4 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Modifier v13_4 = v12_2.getConstructor();
            float v4_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_8);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v13_4);
            }
            v8.disableReusing();
            androidx.compose.ui.Modifier v13_0 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v13_0, v5_16, v12_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_0, v6_14, v12_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_0, v7_7, v12_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_0, v9_4, v12_2.getSetViewConfiguration());
            v8.enableReusing();
            v4_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            float v4_1 = v2_6.pc();
            float v5_5 = v2_6.pc();
            v8.startReplaceableGroup(1157296644);
            String v6_1 = v8.changed(p22);
            kotlin.jvm.functions.Function0 v7_0 = v8.rememberedValue();
            if ((v6_1 != null) || (v7_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v7_0 = new com.yunke.helper.ui.newMain.material.components.MaterialActionPopupKt$PopupCard$1$1$1(p22);
                v8.updateRememberedValue(v7_0);
            }
            v8.endReplaceableGroup();
            androidx.compose.ui.Modifier v13_1 = v3_15;
            com.yunke.helper.ui.newMain.material.components.MaterialActionPopupKt.PopupRow-djqs-MU(2131231620, v4_1, v5_5, "编辑素材", ((kotlin.jvm.functions.Function0) v7_0), v8, 3504);
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v13_1, v2_6.mc(), 0, 2, 0), 0, 1, 0), v2_6.Qe()), v21.h2(), 0, 2, 0), v8, 0);
            float v4_4 = v2_6.oc();
            float v5_8 = v2_6.nc();
            v8.startReplaceableGroup(1157296644);
            boolean v2_0 = v8.changed(p22);
            int v3_8 = v8.rememberedValue();
            if ((v2_0) || (v3_8 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_8 = new com.yunke.helper.ui.newMain.material.components.MaterialActionPopupKt$PopupCard$1$2$1(p22);
                v8.updateRememberedValue(v3_8);
            }
            v8.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialActionPopupKt.PopupRow-djqs-MU(2131231619, v4_4, v5_8, "删除素材", ((kotlin.jvm.functions.Function0) v3_8), v8, 3504);
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_5 = v8.endRestartGroup();
        if (v2_5) {
            v2_5.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialActionPopupKt$PopupCard$2(p22, p24));
            return;
        } else {
            return;
        }
    }

    private static final void PopupRow-djqs-MU(int p32, float p33, float p34, String p35, kotlin.jvm.functions.Function0 p36, androidx.compose.runtime.Composer p37, int p38)
    {
        androidx.compose.ui.Modifier v4_0;
        int v14_1 = p37.startRestartGroup(-1524451488);
        if ((p38 & 14) != 0) {
            v4_0 = p38;
        } else {
            androidx.compose.ui.Modifier v4_3;
            if (!v14_1.changed(p32)) {
                v4_3 = 2;
            } else {
                v4_3 = 4;
            }
            v4_0 = (v4_3 | p38);
        }
        if ((p38 & 112) == 0) {
            String v7_6;
            if (!v14_1.changed(p33)) {
                v7_6 = 16;
            } else {
                v7_6 = 32;
            }
            v4_0 |= v7_6;
        }
        if ((p38 & 896) == 0) {
            String v7_9;
            if (!v14_1.changed(p34)) {
                v7_9 = 128;
            } else {
                v7_9 = 256;
            }
            v4_0 |= v7_9;
        }
        if ((p38 & 7168) == 0) {
            int v8_2;
            if (!v14_1.changed(p35)) {
                v8_2 = 1024;
            } else {
                v8_2 = 2048;
            }
            v4_0 |= v8_2;
        }
        if ((57344 & p38) == 0) {
            int v8_6;
            if (!v14_1.changedInstance(p36)) {
                v8_6 = 8192;
            } else {
                v8_6 = 16384;
            }
            v4_0 |= v8_6;
        }
        if (((46811 & v4_0) == 9362) && (v14_1.getSkipping())) {
            v14_1.skipToGroupEnd();
            androidx.compose.runtime.Composer v28 = v14_1;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1524451488, v4_0, -1, "com.yunke.helper.ui.newMain.material.components.PopupRow (MaterialActionPopup.kt:133)");
            }
            boolean v0_18 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            int v8_12 = androidx.compose.ui.Modifier.Companion;
            int v17 = (v4_0 >> 9);
            int v25_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v9_7 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v8_12, 0, 1, 0), p36, v14_1, ((v17 & 112) | 6)), v25_1.rc(), v25_1.sc(), 0, v25_1.sc(), 4, 0);
            v14_1.startReplaceableGroup(693286680);
            boolean v0_0 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v0_18, v14_1, 48);
            v14_1.startReplaceableGroup(-1323940314);
            int v10_3 = ((androidx.compose.ui.unit.Density) v14_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_3 = ((androidx.compose.ui.unit.LayoutDirection) v14_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) v14_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v11_0 = v15_0.getConstructor();
            long v9_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_7);
            if (v14_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v14_1.startReusableNode();
            if (!v14_1.getInserting()) {
                v14_1.useNode();
            } else {
                v14_1.createNode(v11_0);
            }
            v14_1.disableReusing();
            long v11_1 = androidx.compose.runtime.Updater.constructor-impl(v14_1);
            long v16_2 = v4_0;
            androidx.compose.runtime.Updater.set-impl(v11_1, v0_0, v15_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v10_3, v15_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v12_3, v15_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v13_2, v15_0.getSetViewConfiguration());
            v14_1.enableReusing();
            v9_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v14_1)), v14_1, Integer.valueOf(0));
            v14_1.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v4_6 = v8_12;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p32, v14_1, (v16_2 & 14)), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v8_12, p33, p34), 0, 0, 0, 0, v14_1, 56, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_6, v25_1.qc()), v14_1, 6);
            v28 = v14_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(p35, 0, com.yunke.helper.compose.theme.AppColors.a.a2(), v25_1.tc(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v28, ((v17 & 14) | 3456), 0, 131058);
            v28.endReplaceableGroup();
            v28.endNode();
            v28.endReplaceableGroup();
            v28.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        String v7_5 = v28.endRestartGroup();
        if (v7_5 != null) {
            v7_5.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialActionPopupKt$PopupRow$2(p32, p33, p34, p35, p36, p38));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$PopupCard(kotlin.jvm.functions.Function1 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialActionPopupKt.PopupCard(p0, p1, p2);
        return;
    }

    public static final synthetic void access$PopupRow-djqs-MU(int p0, float p1, float p2, String p3, kotlin.jvm.functions.Function0 p4, androidx.compose.runtime.Composer p5, int p6)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialActionPopupKt.PopupRow-djqs-MU(p0, p1, p2, p3, p4, p5, p6);
        return;
    }
}
