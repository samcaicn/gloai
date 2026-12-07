package com.yunke.helper.ui.newMain.material.components;
public final class MaterialGroupSheetPartsKt {
    private static final androidx.compose.ui.graphics.Brush DashAddBrush;
    private static final androidx.compose.ui.graphics.Brush GroupSheetBg;
    private static final androidx.compose.ui.graphics.Brush GroupSheetGradientBrush;

    static MaterialGroupSheetPartsKt()
    {
        androidx.compose.ui.graphics.Brush v0_0 = androidx.compose.ui.graphics.Brush.Companion;
        com.yunke.helper.compose.theme.AppColors v7 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.DashAddBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.K1()), androidx.compose.ui.graphics.Color.box-impl(v7.J1())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.GroupSheetGradientBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.K1()), androidx.compose.ui.graphics.Color.box-impl(v7.J1())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.GroupSheetBg = androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.B2()), androidx.compose.ui.graphics.Color.box-impl(v7.A2())})), 0, 0, 0, 14, 0);
        return;
    }

    public static final void GroupSheetGradientButton(String p32, boolean p33, kotlin.jvm.functions.Function0 p34, androidx.compose.ui.Modifier p35, androidx.compose.runtime.Composer p36, int p37, int p38)
    {
        androidx.compose.ui.Modifier v4_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "onClick");
        int v7_0 = p36.startRestartGroup(1993005386);
        if ((p38 & 1) == 0) {
            if ((p37 & 14) != 0) {
                v4_6 = p37;
            } else {
                androidx.compose.ui.Modifier v4_10;
                if (!v7_0.changed(p32)) {
                    v4_10 = 2;
                } else {
                    v4_10 = 4;
                }
                v4_6 = (v4_10 | p37);
            }
        } else {
            v4_6 = (p37 | 6);
        }
        if ((p38 & 2) == 0) {
            if ((p37 & 112) == 0) {
                int v6_12;
                if (!v7_0.changed(p33)) {
                    v6_12 = 16;
                } else {
                    v6_12 = 32;
                }
                v4_6 |= v6_12;
            }
        } else {
            v4_6 |= 48;
        }
        if ((p38 & 4) == 0) {
            if ((p37 & 896) == 0) {
                int v6_16;
                if (!v7_0.changedInstance(p34)) {
                    v6_16 = 128;
                } else {
                    v6_16 = 256;
                }
                v4_6 |= v6_16;
            }
        } else {
            v4_6 |= 384;
        }
        int v8_9;
        int v6_17 = (p38 & 8);
        if (v6_17 == 0) {
            if ((p37 & 7168) != 0) {
                v8_9 = p35;
            } else {
                int v9_9;
                v8_9 = p35;
                if (!v7_0.changed(p35)) {
                    v9_9 = 1024;
                } else {
                    v9_9 = 2048;
                }
                v4_6 |= v9_9;
            }
        } else {
            v4_6 |= 3072;
        }
        int v11_5 = v4_6;
        if (((v11_5 & 5851) == 1170) && (v7_0.getSkipping())) {
            v7_0.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v21_1 = v7_0;
            androidx.compose.ui.Modifier v4_12 = v8_9;
        } else {
            int v12_3;
            if (v6_17 == 0) {
                v12_3 = v8_9;
            } else {
                v12_3 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1993005386, v11_5, -1, "com.yunke.helper.ui.newMain.material.components.GroupSheetGradientButton (MaterialGroupSheetParts.kt:160)");
            }
            boolean v0_1;
            float v2_1;
            androidx.compose.ui.Alignment$Companion v25 = androidx.compose.ui.Alignment.Companion;
            int v13_6 = v25.getCenter();
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            float v2_0 = androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v12_3, v26.U9(), 0, 2, 0), 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50)), com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.GroupSheetGradientBrush, 0, 0, 6, 0);
            v7_0.startReplaceableGroup(-1312671997);
            if (!p33) {
                v0_1 = v2_0;
                v2_1 = androidx.compose.ui.Modifier.Companion;
            } else {
                v0_1 = v2_0;
                v2_1 = com.yunke.helper.compose.components.ThrottleClickableKt.throttleClickable(androidx.compose.ui.Modifier.Companion, 0, 0, p34, v7_0, (((v11_5 << 3) & 7168) | 6), 3);
            }
            v7_0.endReplaceableGroup();
            boolean v0_3 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v0_1.then(v2_1), 0, v26.pa(), 1, 0);
            v7_0.startReplaceableGroup(733328855);
            androidx.compose.ui.graphics.painter.Painter v3_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v13_6, 0, v7_0, 6);
            v7_0.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v4_4 = ((androidx.compose.ui.unit.Density) v7_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v5_6 = ((androidx.compose.ui.unit.LayoutDirection) v7_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_4 = ((androidx.compose.ui.platform.ViewConfiguration) v7_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_1 = v8_3.getConstructor();
            boolean v0_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_3);
            if (v7_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7_0.startReusableNode();
            if (!v7_0.getInserting()) {
                v7_0.useNode();
            } else {
                v7_0.createNode(v9_1);
            }
            v7_0.disableReusing();
            int v9_2 = androidx.compose.runtime.Updater.constructor-impl(v7_0);
            androidx.compose.runtime.Updater.set-impl(v9_2, v3_3, v8_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_2, v4_4, v8_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_2, v5_6, v8_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_2, v6_4, v8_3.getSetViewConfiguration());
            v7_0.enableReusing();
            v0_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7_0)), v7_0, Integer.valueOf(0));
            v7_0.startReplaceableGroup(2058660585);
            v21_1 = v7_0;
            androidx.compose.ui.Modifier v27 = v12_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(p32, 0, androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v26.S9(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21_1, ((v11_5 & 14) | 200064), 0, 131026);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231607, v21_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(androidx.compose.ui.Modifier.Companion, v25.getCenterEnd()), 0, 0, v26.ta(), 0, 11, 0), v26.va(), v26.ua()), 0, 0, 1063675494, 0, v21_1, 196664, 88);
            v21_1.endReplaceableGroup();
            v21_1.endNode();
            v21_1.endReplaceableGroup();
            v21_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_12 = v27;
        }
        int v7_4 = v21_1.endRestartGroup();
        if (v7_4 != 0) {
            v7_4.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt$GroupSheetGradientButton$2(p32, p33, p34, v4_12, p37, p38));
            return;
        } else {
            return;
        }
    }

    public static final void GroupSheetHeader(String p37, kotlin.jvm.functions.Function0 p38, String p39, androidx.compose.runtime.Composer p40, int p41, int p42)
    {
        androidx.compose.ui.graphics.painter.Painter v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "onClose");
        androidx.compose.runtime.Composer v11_0 = p40.startRestartGroup(837935497);
        if ((p42 & 1) == 0) {
            if ((p41 & 14) != 0) {
                v4_2 = p41;
            } else {
                androidx.compose.ui.graphics.painter.Painter v4_4;
                if (!v11_0.changed(p37)) {
                    v4_4 = 2;
                } else {
                    v4_4 = 4;
                }
                v4_2 = (v4_4 | p41);
            }
        } else {
            v4_2 = (p41 | 6);
        }
        if ((p42 & 2) == 0) {
            if ((p41 & 112) == 0) {
                String v5_10;
                if (!v11_0.changedInstance(p38)) {
                    v5_10 = 16;
                } else {
                    v5_10 = 32;
                }
                v4_2 |= v5_10;
            }
        } else {
            v4_2 |= 48;
        }
        androidx.compose.ui.Modifier v6_13;
        String v5_12 = (p42 & 4);
        if (v5_12 == null) {
            if ((p41 & 896) != 0) {
                v6_13 = p39;
            } else {
                int v7_7;
                v6_13 = p39;
                if (!v11_0.changed(p39)) {
                    v7_7 = 128;
                } else {
                    v7_7 = 256;
                }
                v4_2 |= v7_7;
            }
        } else {
            v4_2 |= 384;
        }
        if (((v4_2 & 731) == 146) && (v11_0.getSkipping())) {
            v11_0.skipToGroupEnd();
            kotlin.jvm.functions.Function0 v14_8 = p38;
            androidx.compose.runtime.Composer v3_8 = v6_13;
        } else {
            androidx.compose.runtime.Composer v25_1;
            if (v5_12 == null) {
                v25_1 = v6_13;
            } else {
                v25_1 = 0;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(837935497, v4_2, -1, "com.yunke.helper.ui.newMain.material.components.GroupSheetHeader (MaterialGroupSheetParts.kt:82)");
            }
            int v12_10 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.runtime.Composer v3_12 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v12_10, 0, 1, 0);
            v11_0.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v29 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v6_18 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v29.getTopStart(), 0, v11_0, 0);
            v11_0.startReplaceableGroup(-1323940314);
            int v9_13 = ((androidx.compose.ui.unit.Density) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_13 = ((androidx.compose.ui.unit.LayoutDirection) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_13 = ((androidx.compose.ui.platform.ViewConfiguration) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v30 = androidx.compose.ui.node.ComposeUiNode.Companion;
            kotlin.jvm.functions.Function0 v14_9 = v30.getConstructor();
            androidx.compose.runtime.Composer v3_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_12);
            if (v11_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_0.startReusableNode();
            if (!v11_0.getInserting()) {
                v11_0.useNode();
            } else {
                v11_0.createNode(v14_9);
            }
            v11_0.disableReusing();
            kotlin.jvm.functions.Function0 v14_0 = androidx.compose.runtime.Updater.constructor-impl(v11_0);
            androidx.compose.runtime.Updater.set-impl(v14_0, v6_18, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_0, v9_13, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_0, v10_13, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_0, v13_13, v30.getSetViewConfiguration());
            v11_0.enableReusing();
            v3_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_0)), v11_0, Integer.valueOf(0));
            v11_0.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v6_5 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            com.yunke.helper.compose.theme.AppDimensions v31 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v26_0 = v12_10;
            int v9_2 = v6_5.align(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v12_10, v31.ie(), v31.ke(), 0, 0, 12, 0), v29.getTopStart());
            v11_0.startReplaceableGroup(-483455358);
            int v10_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v29.getStart(), v11_0, 0);
            v11_0.startReplaceableGroup(-1323940314);
            int v12_3 = ((androidx.compose.ui.unit.Density) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_3 = ((androidx.compose.ui.unit.LayoutDirection) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function0 v14_4 = ((androidx.compose.ui.platform.ViewConfiguration) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_4 = v30.getConstructor();
            int v9_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_2);
            if (v11_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_0.startReusableNode();
            if (!v11_0.getInserting()) {
                v11_0.useNode();
            } else {
                v11_0.createNode(v15_4);
            }
            androidx.compose.runtime.Composer v1_2;
            boolean v0_2;
            v11_0.disableReusing();
            int v15_5 = androidx.compose.runtime.Updater.constructor-impl(v11_0);
            androidx.compose.runtime.Updater.set-impl(v15_5, v10_4, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_5, v12_3, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_5, v13_3, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_5, v14_4, v30.getSetViewConfiguration());
            v11_0.enableReusing();
            v9_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_0)), v11_0, Integer.valueOf(0));
            v11_0.startReplaceableGroup(2058660585);
            int v9_4 = v4_2;
            int v27_0 = com.yunke.helper.compose.theme.AppColors.a;
            int v21_0 = v11_0;
            int v32 = 2058660585;
            int v35 = v9_4;
            androidx.compose.foundation.layout.BoxScopeInstance v36 = v6_5;
            androidx.compose.material3.TextKt.Text--4IGK_g(p37, 0, v27_0.A3(), v31.je(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21_0, ((v9_4 & 14) | 200064), 0, 131026);
            v11_0 = v21_0;
            v11_0.startReplaceableGroup(1126092460);
            if (v25_1 == null) {
                v1_2 = v25_1;
                v0_2 = v26_0;
            } else {
                int v12_6 = v26_0;
                v0_2 = v12_6;
                androidx.compose.ui.graphics.painter.Painter v4_6 = v25_1;
                androidx.compose.runtime.Composer v25_0 = v11_0;
                androidx.compose.material3.TextKt.Text--4IGK_g(v4_6, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v12_6, 0, v31.Oa(), 0, 0, 13, 0), v27_0.C1(), v31.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v25_0, (((v35 >> 6) & 14) | 3504), 0, 131056);
                v1_2 = v4_6;
                v11_0 = v25_0;
            }
            v11_0.endReplaceableGroup();
            v11_0.endReplaceableGroup();
            v11_0.endNode();
            v11_0.endReplaceableGroup();
            v11_0.endReplaceableGroup();
            float v2_2 = v29.getCenter();
            v14_8 = p38;
            androidx.compose.runtime.Composer v3_6 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v36.align(v0_2, v29.getTopEnd()), 0, v31.ke(), v31.Pd(), 0, 9, 0), v31.Qd()), p38, v11_0, (v35 & 112));
            v11_0.startReplaceableGroup(733328855);
            float v2_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_2, 0, v11_0, 6);
            v11_0.startReplaceableGroup(-1323940314);
            androidx.compose.ui.graphics.painter.Painter v4_15 = ((androidx.compose.ui.unit.Density) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v6_11 = ((androidx.compose.ui.unit.LayoutDirection) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_4 = ((androidx.compose.ui.platform.ViewConfiguration) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_3 = v30.getConstructor();
            androidx.compose.runtime.Composer v3_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_6);
            if (v11_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_0.startReusableNode();
            if (!v11_0.getInserting()) {
                v11_0.useNode();
            } else {
                v11_0.createNode(v8_3);
            }
            v11_0.disableReusing();
            int v8_4 = androidx.compose.runtime.Updater.constructor-impl(v11_0);
            androidx.compose.runtime.Updater.set-impl(v8_4, v2_3, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_4, v4_15, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_4, v6_11, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_4, v7_4, v30.getSetViewConfiguration());
            v11_0.enableReusing();
            v3_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_0)), v11_0, Integer.valueOf(0));
            v11_0.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231624, v11_0, 0), "关闭", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_2, v31.Rd()), 0, 0, 0, 0, v11_0, 440, 120);
            v11_0.endReplaceableGroup();
            v11_0.endNode();
            v11_0.endReplaceableGroup();
            v11_0.endReplaceableGroup();
            v11_0.endReplaceableGroup();
            v11_0.endNode();
            v11_0.endReplaceableGroup();
            v11_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_8 = v1_2;
        }
        androidx.compose.ui.Modifier v6_15 = v11_0.endRestartGroup();
        if (v6_15 != null) {
            v6_15.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt$GroupSheetHeader$2(p37, v14_8, v3_8, p41, p42));
            return;
        } else {
            return;
        }
    }

    private static final void GroupSheetHeaderPreview(androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.Composer v4 = p9.startRestartGroup(-66243807);
        if ((p10 == 0) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-66243807, p10, -1, "com.yunke.helper.ui.newMain.material.components.GroupSheetHeaderPreview (MaterialGroupSheetParts.kt:262)");
            }
            boolean v9_5 = com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.groupSheetContainer(androidx.compose.ui.Modifier.Companion, v4, 6);
            v4.startReplaceableGroup(-483455358);
            androidx.compose.runtime.SkippableUpdater v0_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v4, 0);
            v4.startReplaceableGroup(-1323940314);
            String v1_6 = ((androidx.compose.ui.unit.Density) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            String v3_2 = ((androidx.compose.ui.unit.LayoutDirection) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_0 = v6_0.getConstructor();
            boolean v9_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_5);
            if (v4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4.startReusableNode();
            if (!v4.getInserting()) {
                v4.useNode();
            } else {
                v4.createNode(v7_0);
            }
            v4.disableReusing();
            androidx.compose.runtime.Composer v7_1 = androidx.compose.runtime.Updater.constructor-impl(v4);
            androidx.compose.runtime.Updater.set-impl(v7_1, v0_7, v6_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_1, v1_6, v6_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_1, v3_2, v6_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_1, v5_2, v6_0.getSetViewConfiguration());
            v4.enableReusing();
            v9_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4)), v4, Integer.valueOf(0));
            v4.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.GroupSheetHeader("新建分组", com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt$GroupSheetHeaderPreview$1$1.a, 0, v4, 54, 4);
            com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.GroupSheetHeader("管理分组", com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt$GroupSheetHeaderPreview$1$2.a, "拖动模块可调整分组的先后顺序", v4, 438, 0);
            v4.endReplaceableGroup();
            v4.endNode();
            v4.endReplaceableGroup();
            v4.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v9_2 = v4.endRestartGroup();
        if (v9_2) {
            v9_2.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt$GroupSheetHeaderPreview$2(p10));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialDashAddButton--jt2gSs(String p59, kotlin.jvm.functions.Function0 p60, androidx.compose.ui.Modifier p61, float p62, androidx.compose.runtime.Composer p63, int p64, int p65)
    {
        float v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p59, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p60, "onClick");
        androidx.compose.runtime.Composer v11_0 = p63.startRestartGroup(1206914286);
        if ((p65 & 1) == 0) {
            if ((p64 & 14) != 0) {
                v4_2 = p64;
            } else {
                float v4_4;
                if (!v11_0.changed(p59)) {
                    v4_4 = 2;
                } else {
                    v4_4 = 4;
                }
                v4_2 = (v4_4 | p64);
            }
        } else {
            v4_2 = (p64 | 6);
        }
        if ((p65 & 2) == 0) {
            if ((p64 & 112) == 0) {
                int v6_13;
                if (!v11_0.changedInstance(p60)) {
                    v6_13 = 16;
                } else {
                    v6_13 = 32;
                }
                v4_2 |= v6_13;
            }
        } else {
            v4_2 |= 48;
        }
        int v8_10;
        int v6_14 = (p65 & 4);
        if (v6_14 == 0) {
            if ((p64 & 896) != 0) {
                v8_10 = p61;
            } else {
                long v9_8;
                v8_10 = p61;
                if (!v11_0.changed(p61)) {
                    v9_8 = 128;
                } else {
                    v9_8 = 256;
                }
                v4_2 |= v9_8;
            }
        } else {
            v4_2 |= 384;
        }
        int v10_8;
        long v9_9 = (p65 & 8);
        if (v9_9 == 0) {
            if ((p64 & 7168) != 0) {
                v10_8 = p62;
            } else {
                int v12_7;
                v10_8 = p62;
                if (!v11_0.changed(p62)) {
                    v12_7 = 1024;
                } else {
                    v12_7 = 2048;
                }
                v4_2 |= v12_7;
            }
        } else {
            v4_2 |= 3072;
        }
        int v14 = v4_2;
        if (((v14 & 5851) == 1170) && (v11_0.getSkipping())) {
            v11_0.skipToGroupEnd();
            androidx.compose.ui.Modifier v3_14 = v8_10;
            float v4_9 = v10_8;
        } else {
            int v15_1;
            if (v6_14 == 0) {
                v15_1 = v8_10;
            } else {
                v15_1 = androidx.compose.ui.Modifier.Companion;
            }
            float v4_13;
            if (v9_9 == 0) {
                v4_13 = v10_8;
            } else {
                v4_13 = com.yunke.helper.compose.theme.AppDimensions.a.Ka();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1206914286, v14, -1, "com.yunke.helper.ui.newMain.material.components.MaterialDashAddButton (MaterialGroupSheetParts.kt:207)");
            }
            androidx.compose.ui.Modifier v3_17 = androidx.compose.ui.Alignment.Companion;
            int v6_18 = v3_17.getCenter();
            int v16_0 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v5_3 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.ui.draw.DrawModifierKt.drawBehind(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v15_1, v4_13, 0, 2, 0), 0, 1, 0), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)))), com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt$MaterialDashAddButton$1.a), p60, v11_0, (v14 & 112)), 0, v16_0.R9(), 1, 0);
            v11_0.startReplaceableGroup(733328855);
            int v6_0 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_18, 0, v11_0, 6);
            v11_0.startReplaceableGroup(-1323940314);
            int v10_2 = ((androidx.compose.ui.unit.Density) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_2 = ((androidx.compose.ui.unit.LayoutDirection) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v17_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v8_1 = v17_0.getConstructor();
            int v5_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_3);
            if (v11_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_0.startReusableNode();
            if (!v11_0.getInserting()) {
                v11_0.useNode();
            } else {
                v11_0.createNode(v8_1);
            }
            v11_0.disableReusing();
            int v8_2 = androidx.compose.runtime.Updater.constructor-impl(v11_0);
            androidx.compose.runtime.Updater.set-impl(v8_2, v6_0, v17_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_2, v10_2, v17_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_2, v12_2, v17_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_2, v13_2, v17_0.getSetViewConfiguration());
            v11_0.enableReusing();
            v5_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_0)), v11_0, Integer.valueOf(0));
            v11_0.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v3_0 = v3_17.getCenterVertically();
            v11_0.startReplaceableGroup(693286680);
            int v6_7 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Modifier v3_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v3_0, v11_0, 48);
            v11_0.startReplaceableGroup(-1323940314);
            int v7_14 = ((androidx.compose.ui.unit.Density) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_6 = ((androidx.compose.ui.unit.LayoutDirection) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v9_3 = ((androidx.compose.ui.platform.ViewConfiguration) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_3 = v17_0.getConstructor();
            int v12_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_7);
            if (v11_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_0.startReusableNode();
            if (!v11_0.getInserting()) {
                v11_0.useNode();
            } else {
                v11_0.createNode(v10_3);
            }
            v11_0.disableReusing();
            int v10_4 = androidx.compose.runtime.Updater.constructor-impl(v11_0);
            androidx.compose.runtime.Updater.set-impl(v10_4, v3_1, v17_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_4, v7_14, v17_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_4, v8_6, v17_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_4, v9_3, v17_0.getSetViewConfiguration());
            v11_0.enableReusing();
            v12_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_0)), v11_0, Integer.valueOf(0));
            v11_0.startReplaceableGroup(2058660585);
            float v25 = v4_13;
            androidx.compose.ui.Modifier v3_9 = v6_7;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231608, v11_0, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v6_7, v16_0.P9()), 0, 0, 0, 0, v11_0, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_9, v16_0.Q9()), v11_0, 6);
            androidx.compose.runtime.Composer v21 = v11_0;
            androidx.compose.ui.Modifier v26_2 = v15_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(p59, 0, 0, v16_0.S9(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.DashAddBrush, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0), v21, ((v14 & 14) | 3072), 1572864, 65526);
            v11_0 = v21;
            v11_0.endReplaceableGroup();
            v11_0.endNode();
            v11_0.endReplaceableGroup();
            v11_0.endReplaceableGroup();
            v11_0.endReplaceableGroup();
            v11_0.endNode();
            v11_0.endReplaceableGroup();
            v11_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_9 = v25;
            v3_14 = v26_2;
        }
        int v7_19 = v11_0.endRestartGroup();
        if (v7_19 != 0) {
            v7_19.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt$MaterialDashAddButton$3(p59, p60, v3_14, v4_9, p64, p65));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$GroupSheetHeaderPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.GroupSheetHeaderPreview(p0, p1);
        return;
    }

    public static final synthetic androidx.compose.ui.graphics.Brush access$getDashAddBrush$p()
    {
        return com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.DashAddBrush;
    }

    public static final androidx.compose.ui.Modifier groupSheetContainer(androidx.compose.ui.Modifier p17, androidx.compose.runtime.Composer p18, int p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "<this>");
        p18.startReplaceableGroup(1491356479);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1491356479, p19, -1, "com.yunke.helper.ui.newMain.material.components.groupSheetContainer (MaterialGroupSheetParts.kt:64)");
        }
        boolean v1_2 = com.yunke.helper.compose.theme.AppDimensions.a;
        androidx.compose.ui.Modifier v0_3 = androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(p17, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(v1_2.ge(), v1_2.ge(), 0, 0, 12, 0)), com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.GroupSheetBg, 0, 0, 6, 0), 0, 0, 0, v1_2.fe(), 7, 0));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        p18.endReplaceableGroup();
        return v0_3;
    }

    public static final float groupSheetListHeight(int p5)
    {
        float v5_1 = kotlin.ranges.RangesKt.coerceAtLeast(p5, 0);
        androidx.compose.ui.unit.Dp v1_0 = com.yunke.helper.compose.theme.AppDimensions.a;
        return ((androidx.compose.ui.unit.Dp) kotlin.ranges.RangesKt.coerceIn(androidx.compose.ui.unit.Dp.box-impl(androidx.compose.ui.unit.Dp.constructor-impl((androidx.compose.ui.unit.Dp.constructor-impl((androidx.compose.ui.unit.Dp.constructor-impl((v1_0.za() + v1_0.wa())) + androidx.compose.ui.unit.Dp.constructor-impl((v1_0.Da() * ((float) v5_1))))) + androidx.compose.ui.unit.Dp.constructor-impl((v1_0.Ca() * ((float) kotlin.ranges.RangesKt.coerceAtLeast((v5_1 - 1), 0))))))), androidx.compose.ui.unit.Dp.box-impl(v1_0.ya()), androidx.compose.ui.unit.Dp.box-impl(v1_0.xa()))).unbox-impl();
    }
}
