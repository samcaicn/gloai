package com.yunke.helper.ui.newMain.aiHosting.components;
public final class HostingGradientChipKt {

    private static final void ChipLabel-T43hY1o(String p44, boolean p45, float p46, float p47, androidx.compose.runtime.Composer p48, int p49)
    {
        androidx.compose.ui.Modifier v7_0;
        androidx.compose.runtime.ScopeUpdateScope v6_0;
        String v1_2 = p48.startRestartGroup(1606079409);
        if ((p49 & 14) != 0) {
            v6_0 = p44;
            v7_0 = p49;
        } else {
            androidx.compose.ui.Modifier v7_5;
            v6_0 = p44;
            if (!v1_2.changed(p44)) {
                v7_5 = 2;
            } else {
                v7_5 = 4;
            }
            v7_0 = (v7_5 | p49);
        }
        if ((p49 & 112) == 0) {
            long v8_3;
            if (!v1_2.changed(p45)) {
                v8_3 = 16;
            } else {
                v8_3 = 32;
            }
            v7_0 |= v8_3;
        }
        if ((p49 & 896) == 0) {
            long v8_6;
            if (!v1_2.changed(p46)) {
                v8_6 = 128;
            } else {
                v8_6 = 256;
            }
            v7_0 |= v8_6;
        }
        if ((p49 & 7168) == 0) {
            long v8_9;
            if (!v1_2.changed(p47)) {
                v8_9 = 1024;
            } else {
                v8_9 = 2048;
            }
            v7_0 |= v8_9;
        }
        if (((v7_0 & 5851) == 1170) && (v1_2.getSkipping())) {
            v1_2.skipToGroupEnd();
            String v27_1 = v1_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1606079409, v7_0, -1, "com.yunke.helper.ui.newMain.aiHosting.components.ChipLabel (HostingGradientChip.kt:76)");
            }
            androidx.compose.ui.text.TextStyle v26_1;
            long v10 = com.yunke.helper.compose.theme.AppDimensions.a.p2();
            if (!p45) {
                v26_1 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.compose.theme.AppColors.a.O(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932158, 0);
            } else {
                v26_1 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 0, 32505854, 0);
            }
            v27_1 = v1_2;
            androidx.compose.material3.TextKt.Text--4IGK_g(v6_0, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.ui.Modifier.Companion, p47, p46), 0, v10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_1, v27_1, ((v7_0 & 14) | 3072), 0, 65524);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v6_1 = v27_1.endRestartGroup();
        if (v6_1 != null) {
            v6_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt$ChipLabel$1(p44, p45, p46, p47, p49));
            return;
        } else {
            return;
        }
    }

    public static final void HostingGradientChip-3GLzNTs(String p18, boolean p19, kotlin.jvm.functions.Function0 p20, androidx.compose.ui.Modifier p21, float p22, float p23, androidx.compose.ui.graphics.Shape p24, androidx.compose.runtime.Composer p25, int p26, int p27)
    {
        int v3_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "onClick");
        androidx.compose.ui.Modifier$Companion v4_0 = p25.startRestartGroup(1049606197);
        if ((p27 & 1) == 0) {
            if ((p26 & 14) != 0) {
                v3_0 = p26;
            } else {
                int v3_5;
                if (!v4_0.changed(p18)) {
                    v3_5 = 2;
                } else {
                    v3_5 = 4;
                }
                v3_0 = (v3_5 | p26);
            }
        } else {
            v3_0 = (p26 | 6);
        }
        if ((p27 & 2) == 0) {
            if ((p26 & 112) == 0) {
                float v5_15;
                if (!v4_0.changed(p19)) {
                    v5_15 = 16;
                } else {
                    v5_15 = 32;
                }
                v3_0 |= v5_15;
            }
        } else {
            v3_0 |= 48;
        }
        if ((p27 & 4) == 0) {
            if ((p26 & 896) == 0) {
                float v5_19;
                if (!v4_0.changedInstance(p20)) {
                    v5_19 = 128;
                } else {
                    v5_19 = 256;
                }
                v3_0 |= v5_19;
            }
        } else {
            v3_0 |= 384;
        }
        androidx.compose.ui.graphics.Shape v7_0;
        float v5_20 = (p27 & 8);
        if (v5_20 == 0) {
            if ((p26 & 7168) != 0) {
                v7_0 = p21;
            } else {
                kotlin.jvm.functions.Function3 v9_9;
                v7_0 = p21;
                if (!v4_0.changed(p21)) {
                    v9_9 = 1024;
                } else {
                    v9_9 = 2048;
                }
                v3_0 |= v9_9;
            }
        } else {
            v3_0 |= 3072;
        }
        float v10_0;
        kotlin.jvm.functions.Function3 v9_10 = (p27 & 16);
        if (v9_10 == null) {
            if ((57344 & p26) != 0) {
                v10_0 = p22;
            } else {
                androidx.compose.ui.platform.ViewConfiguration v11_12;
                v10_0 = p22;
                if (!v4_0.changed(p22)) {
                    v11_12 = 8192;
                } else {
                    v11_12 = 16384;
                }
                v3_0 |= v11_12;
            }
        } else {
            v3_0 |= 24576;
        }
        androidx.compose.ui.unit.Density v12_0;
        androidx.compose.ui.platform.ViewConfiguration v11_13 = (p27 & 32);
        if (v11_13 == null) {
            if ((458752 & p26) != 0) {
                v12_0 = p23;
            } else {
                androidx.compose.foundation.shape.RoundedCornerShape v13_2;
                v12_0 = p23;
                if (!v4_0.changed(p23)) {
                    v13_2 = 65536;
                } else {
                    v13_2 = 131072;
                }
                v3_0 |= v13_2;
            }
        } else {
            v3_0 |= 196608;
        }
        androidx.compose.foundation.shape.RoundedCornerShape v13_0;
        if ((3670016 & p26) != 0) {
            v13_0 = p24;
        } else {
            androidx.compose.ui.unit.LayoutDirection v14_0;
            if ((p27 & 64) != 0) {
                v13_0 = p24;
                v14_0 = 524288;
            } else {
                v13_0 = p24;
                if (!v4_0.changed(p24)) {
                } else {
                    v14_0 = 1048576;
                }
            }
            v3_0 |= v14_0;
        }
        if (((2995931 & v3_0) == 599186) && (v4_0.getSkipping())) {
            v4_0.skipToGroupEnd();
            float v5_0 = v10_0;
            int v6_0 = v12_0;
        } else {
            v4_0.startDefaults();
            if (((p26 & 1) != 0) && (!v4_0.getDefaultsInvalid())) {
                v4_0.skipToGroupEnd();
                if ((p27 & 64) != 0) {
                    v3_0 &= -3670017;
                }
            } else {
                if (v5_20 != 0) {
                    v7_0 = androidx.compose.ui.Modifier.Companion;
                }
                if (v9_10 != null) {
                    v10_0 = com.yunke.helper.compose.theme.AppDimensions.a.n2();
                }
                if (v11_13 != null) {
                    v12_0 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 0));
                }
                if ((p27 & 64) != 0) {
                    v3_0 &= -3670017;
                    v13_0 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape();
                }
            }
            float v5_9 = v3_0;
            int v3_3 = v12_0;
            v4_0.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1049606197, v5_9, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChip (HostingGradientChip.kt:37)");
            }
            androidx.compose.ui.unit.Density v12_2;
            float v2_1 = androidx.compose.ui.Alignment.Companion.getCenter();
            kotlin.jvm.functions.Function3 v9_3 = androidx.compose.foundation.BackgroundKt.background-bw27NRU(v7_0, androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v13_0);
            androidx.compose.ui.platform.ViewConfiguration v11_3 = com.yunke.helper.compose.theme.AppDimensions.a.o2();
            if (!p19) {
                v12_2 = com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt.SolidColorBrush-8_81llA(com.yunke.helper.compose.theme.AppColors.a.N());
            } else {
                v12_2 = com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush();
            }
            kotlin.jvm.functions.Function3 v9_5 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BorderKt.border-ziNgDLE(v9_3, v11_3, v12_2, v13_0), p20, v4_0, ((v5_9 >> 3) & 112));
            v4_0.startReplaceableGroup(733328855);
            float v2_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_1, 0, v4_0, 6);
            v4_0.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v12_6 = ((androidx.compose.ui.unit.Density) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v14_8 = ((androidx.compose.ui.unit.LayoutDirection) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v11_10 = ((androidx.compose.ui.platform.ViewConfiguration) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v16_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v15_2 = v16_1.getConstructor();
            kotlin.jvm.functions.Function3 v9_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_5);
            if (v4_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_0.startReusableNode();
            if (!v4_0.getInserting()) {
                v4_0.useNode();
            } else {
                v4_0.createNode(v15_2);
            }
            v4_0.disableReusing();
            androidx.compose.runtime.Composer v15_3 = androidx.compose.runtime.Updater.constructor-impl(v4_0);
            androidx.compose.runtime.Updater.set-impl(v15_3, v2_2, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_3, v12_6, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_3, v14_8, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_3, v11_10, v16_1.getSetViewConfiguration());
            v4_0.enableReusing();
            v9_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_0)), v4_0, Integer.valueOf(0));
            v4_0.startReplaceableGroup(2058660585);
            float v2_4 = (v5_9 >> 6);
            float v2_6 = v10_0;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt.ChipLabel-T43hY1o(p18, p19, v2_6, v3_3, v4_0, (((v5_9 & 126) | (v2_4 & 896)) | (v2_4 & 7168)));
            v4_0.endReplaceableGroup();
            v4_0.endNode();
            v4_0.endReplaceableGroup();
            v4_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v5_0 = v2_6;
            v6_0 = v3_3;
        }
        float v10_1 = v4_0.endRestartGroup();
        if (v10_1 != 0) {
            v10_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt$HostingGradientChip$2(p18, p19, p20, v7_0, v5_0, v6_0, v13_0, p26, p27));
            return;
        } else {
            return;
        }
    }

    private static final void HostingGradientChipPreview(androidx.compose.runtime.Composer p12, int p13)
    {
        androidx.compose.runtime.Composer v8 = p12.startRestartGroup(845660126);
        if ((p13 == 0) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(845660126, p13, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipPreview (HostingGradientChip.kt:106)");
            }
            v8.startReplaceableGroup(693286680);
            String v1_5 = androidx.compose.ui.Modifier.Companion;
            boolean v12_12 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), androidx.compose.ui.Alignment.Companion.getTop(), v8, 0);
            v8.startReplaceableGroup(-1323940314);
            androidx.compose.foundation.layout.RowScopeInstance v0_9 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt$HostingGradientChipPreview$1$2 v3_6 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v4_4 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v5_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v6_0 = v5_2.getConstructor();
            int v7_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_5);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v6_0);
            }
            v8.disableReusing();
            int v6_1 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v6_1, v12_12, v5_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_1, v0_9, v5_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_1, v3_6, v5_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_1, v4_4, v5_2.getSetViewConfiguration());
            v8.enableReusing();
            v7_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v0_11 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            androidx.compose.foundation.layout.RowScopeInstance v11 = v0_11;
            androidx.compose.foundation.layout.RowScopeInstance v0_12 = v1_5;
            com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt.HostingGradientChip-3GLzNTs("15分钟", 1, com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt$HostingGradientChipPreview$1$1.a, androidx.compose.foundation.layout.RowScope.weight$default(v0_11, v1_5, 1065353216, 0, 2, 0), 0, 0, 0, v8, 438, 112);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v0_12, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)), 0, 2, 0), v8, 6);
            com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt.HostingGradientChip-3GLzNTs("30分钟", 0, com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt$HostingGradientChipPreview$1$2.a, androidx.compose.foundation.layout.RowScope.weight$default(v11, v0_12, 1065353216, 0, 2, 0), 0, 0, 0, v8, 438, 112);
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v12_8 = v8.endRestartGroup();
        if (v12_8) {
            v12_8.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt$HostingGradientChipPreview$2(p13));
            return;
        } else {
            return;
        }
    }

    private static final androidx.compose.ui.graphics.Brush SolidColorBrush-8_81llA(long p7)
    {
        return androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(p7), androidx.compose.ui.graphics.Color.box-impl(p7)})), 0, 0, 0, 14, 0);
    }

    public static final synthetic void access$ChipLabel-T43hY1o(String p0, boolean p1, float p2, float p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt.ChipLabel-T43hY1o(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$HostingGradientChipPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt.HostingGradientChipPreview(p0, p1);
        return;
    }
}
