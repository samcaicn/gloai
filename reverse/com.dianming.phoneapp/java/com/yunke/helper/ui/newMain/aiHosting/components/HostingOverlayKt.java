package com.yunke.helper.ui.newMain.aiHosting.components;
public final class HostingOverlayKt {

    public static final void HostingOverlay(boolean p22, kotlin.jvm.functions.Function0 p23, Integer p24, boolean p25, kotlin.jvm.functions.Function2 p26, androidx.compose.runtime.Composer p27, int p28, int p29)
    {
        androidx.compose.animation.EnterTransition v2_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "onDismiss");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "content");
        int v6_0 = p27.startRestartGroup(-503633455);
        if ((p29 & 1) == 0) {
            if ((p28 & 14) != 0) {
                v2_6 = p28;
            } else {
                androidx.compose.animation.EnterTransition v2_14;
                if (!v6_0.changed(p22)) {
                    v2_14 = 2;
                } else {
                    v2_14 = 4;
                }
                v2_6 = (v2_14 | p28);
            }
        } else {
            v2_6 = (p28 | 6);
        }
        if ((p29 & 2) == 0) {
            if ((p28 & 112) == 0) {
                boolean v3_14;
                if (!v6_0.changedInstance(p23)) {
                    v3_14 = 16;
                } else {
                    v3_14 = 32;
                }
                v2_6 |= v3_14;
            }
        } else {
            v2_6 |= 48;
        }
        int v4_14;
        boolean v3_15 = (p29 & 4);
        if (!v3_15) {
            if ((p28 & 896) != 0) {
                v4_14 = p24;
            } else {
                androidx.compose.runtime.internal.ComposableLambda v5_8;
                v4_14 = p24;
                if (!v6_0.changed(p24)) {
                    v5_8 = 128;
                } else {
                    v5_8 = 256;
                }
                v2_6 |= v5_8;
            }
        } else {
            v2_6 |= 384;
        }
        int v7_3;
        androidx.compose.runtime.internal.ComposableLambda v5_9 = (p29 & 8);
        if (v5_9 == null) {
            if ((p28 & 7168) != 0) {
                v7_3 = p25;
            } else {
                int v8_7;
                v7_3 = p25;
                if (!v6_0.changed(p25)) {
                    v8_7 = 1024;
                } else {
                    v8_7 = 2048;
                }
                v2_6 |= v8_7;
            }
        } else {
            v2_6 |= 3072;
        }
        if ((p29 & 16) == 0) {
            if ((57344 & p28) == 0) {
                int v8_12;
                if (!v6_0.changedInstance(p26)) {
                    v8_12 = 8192;
                } else {
                    v8_12 = 16384;
                }
                v2_6 |= v8_12;
            }
        } else {
            v2_6 |= 24576;
        }
        int v12 = v2_6;
        if (((46811 & v12) == 9362) && (v6_0.getSkipping())) {
            v6_0.skipToGroupEnd();
            boolean v3_11 = v4_14;
            int v4_12 = v7_3;
        } else {
            boolean v14;
            if (!v3_15) {
                v14 = v4_14;
            } else {
                v14 = 0;
            }
            if (v5_9 != null) {
                v7_3 = 1;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-503633455, v12, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlay (HostingOverlay.kt:49)");
            }
            v6_0.startReplaceableGroup(-492369756);
            androidx.compose.ui.Modifier v1_0 = v6_0.rememberedValue();
            if (v1_0 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v6_0.updateRememberedValue(p23);
                v1_0 = p23;
            }
            v6_0.endReplaceableGroup();
            androidx.compose.ui.Modifier v1_1 = ((kotlin.jvm.functions.Function0) v1_0);
            androidx.compose.animation.EnterTransition v2_2 = (v12 & 14);
            androidx.activity.compose.BackHandlerKt.BackHandler(p22, v1_1, v6_0, (v2_2 | 48), 0);
            boolean v3_1 = androidx.compose.ui.Modifier.Companion;
            int v8_0 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_1, 0, 1, 0);
            v6_0.startReplaceableGroup(733328855);
            int v15_1 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.runtime.internal.ComposableLambda v5_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v15_1.getTopStart(), 0, v6_0, 0);
            v6_0.startReplaceableGroup(-1323940314);
            int v4_4 = ((androidx.compose.ui.unit.Density) v6_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.foundation.layout.BoxScopeInstance v13_2 = ((androidx.compose.ui.unit.LayoutDirection) v6_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            boolean v0_3 = ((androidx.compose.ui.platform.ViewConfiguration) v6_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v17 = v2_2;
            androidx.compose.animation.EnterTransition v2_5 = v16_0.getConstructor();
            int v8_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_0);
            if (v6_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6_0.startReusableNode();
            if (!v6_0.getInserting()) {
                v6_0.useNode();
            } else {
                v6_0.createNode(v2_5);
            }
            v6_0.disableReusing();
            androidx.compose.animation.EnterTransition v2_7 = androidx.compose.runtime.Updater.constructor-impl(v6_0);
            androidx.compose.ui.Modifier$Companion v18_2 = v3_1;
            androidx.compose.runtime.Updater.set-impl(v2_7, v5_2, v16_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v2_7, v4_4, v16_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v2_7, v13_2, v16_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v2_7, v0_3, v16_0.getSetViewConfiguration());
            v6_0.enableReusing();
            v8_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_0)), v6_0, Integer.valueOf(0));
            v6_0.startReplaceableGroup(2058660585);
            int v7_0 = (v17 | 200064);
            androidx.compose.ui.Modifier$Companion v21 = v18_2;
            int v20 = v7_3;
            androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility(p22, 0, androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(0, 0, 3, 0), androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(0, 0, 3, 0), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v6_0, 1531696687, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt$HostingOverlay$1$1(v1_1)), v6_0, v7_0, 18);
            int v15_2 = v20;
            androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility(p22, androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v21, v15_1.getBottomCenter()), androidx.compose.animation.EnterExitTransitionKt.slideInVertically$default(0, com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt$HostingOverlay$1$2.a, 1, 0).plus(androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(0, 0, 3, 0)), androidx.compose.animation.EnterExitTransitionKt.slideOutVertically$default(0, com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt$HostingOverlay$1$3.a, 1, 0).plus(androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(0, 0, 3, 0)), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v6_0, 927644902, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt$HostingOverlay$1$4(v15_2, v14, v12, p26)), v6_0, v7_0, 16);
            v6_0.endReplaceableGroup();
            v6_0.endNode();
            v6_0.endReplaceableGroup();
            v6_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_11 = v14;
            v4_12 = v15_2;
        }
        int v8_5 = v6_0.endRestartGroup();
        if (v8_5 != 0) {
            v8_5.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt$HostingOverlay$2(p22, p23, v3_11, v4_12, p26, p28, p29));
            return;
        } else {
            return;
        }
    }

    public static final void HostingSheetHeader-JHQioms(String p62, kotlin.jvm.functions.Function0 p63, androidx.compose.ui.Modifier p64, long p65, androidx.compose.runtime.Composer p67, int p68, int p69)
    {
        long v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p62, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p63, "onClose");
        androidx.compose.runtime.Composer v11_0 = p67.startRestartGroup(276990733);
        if ((p69 & 1) == 0) {
            if ((p68 & 14) != 0) {
                v4_2 = p68;
            } else {
                long v4_4;
                if (!v11_0.changed(p62)) {
                    v4_4 = 2;
                } else {
                    v4_4 = 4;
                }
                v4_2 = (v4_4 | p68);
            }
        } else {
            v4_2 = (p68 | 6);
        }
        if ((p69 & 2) == 0) {
            if ((p68 & 112) == 0) {
                androidx.compose.ui.Modifier v6_5;
                if (!v11_0.changedInstance(p63)) {
                    v6_5 = 16;
                } else {
                    v6_5 = 32;
                }
                v4_2 |= v6_5;
            }
        } else {
            v4_2 |= 48;
        }
        int v7_11;
        androidx.compose.ui.Modifier v6_9 = (p69 & 4);
        if (v6_9 == null) {
            if ((p68 & 896) != 0) {
                v7_11 = p64;
            } else {
                int v8_12;
                v7_11 = p64;
                if (!v11_0.changed(p64)) {
                    v8_12 = 128;
                } else {
                    v8_12 = 256;
                }
                v4_2 |= v8_12;
            }
        } else {
            v4_2 |= 384;
        }
        int v9_4;
        int v8_13 = (p69 & 8);
        if (v8_13 == 0) {
            if ((p68 & 7168) != 0) {
                v9_4 = p65;
            } else {
                int v12_11;
                v9_4 = p65;
                if (!v11_0.changed(p65)) {
                    v12_11 = 1024;
                } else {
                    v12_11 = 2048;
                }
                v4_2 |= v12_11;
            }
        } else {
            v4_2 |= 3072;
        }
        if (((v4_2 & 5851) == 1170) && (v11_0.getSkipping())) {
            v11_0.skipToGroupEnd();
            int v3_17 = v7_11;
            long v4_19 = v9_4;
        } else {
            androidx.compose.ui.Modifier v6_12;
            if (v6_9 == null) {
                v6_12 = v7_11;
            } else {
                v6_12 = androidx.compose.ui.Modifier.Companion;
            }
            if (v8_13 != 0) {
                v9_4 = com.yunke.helper.compose.theme.AppDimensions.a.g6();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(276990733, v4_2, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingSheetHeader (HostingOverlay.kt:125)");
            }
            v11_0.startReplaceableGroup(-492369756);
            int v3_21 = v11_0.rememberedValue();
            if (v3_21 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v11_0.updateRememberedValue(p63);
                v3_21 = p63;
            }
            v11_0.endReplaceableGroup();
            int v3_22 = ((kotlin.jvm.functions.Function0) v3_21);
            androidx.compose.ui.Alignment$Companion v25 = androidx.compose.ui.Alignment.Companion;
            int v7_19 = v25.getCenterVertically();
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v8_0 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_12, 0, 1, 0), v26.h6(), v26.i6(), 0, 0, 12, 0);
            v11_0.startReplaceableGroup(693286680);
            int v7_0 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v7_19, v11_0, 48);
            v11_0.startReplaceableGroup(-1323940314);
            int v13_4 = ((androidx.compose.ui.unit.Density) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_3 = ((androidx.compose.ui.unit.LayoutDirection) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_3 = ((androidx.compose.ui.platform.ViewConfiguration) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v27 = androidx.compose.ui.node.ComposeUiNode.Companion;
            String v5_0 = v27.getConstructor();
            int v8_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_0);
            if (v11_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_0.startReusableNode();
            if (!v11_0.getInserting()) {
                v11_0.useNode();
            } else {
                v11_0.createNode(v5_0);
            }
            v11_0.disableReusing();
            String v5_1 = androidx.compose.runtime.Updater.constructor-impl(v11_0);
            androidx.compose.runtime.Updater.set-impl(v5_1, v7_0, v27.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_1, v13_4, v27.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_1, v14_3, v27.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_1, v15_3, v27.getSetViewConfiguration());
            v11_0.enableReusing();
            v8_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_0)), v11_0, Integer.valueOf(0));
            v11_0.startReplaceableGroup(2058660585);
            long v4_7 = v9_4;
            androidx.compose.runtime.Composer v21 = v11_0;
            int v32_1 = v6_12;
            kotlin.jvm.functions.Function0 v59 = v3_22;
            androidx.compose.material3.TextKt.Text--4IGK_g(p62, 0, com.yunke.helper.compose.theme.AppColors.a.A3(), v4_7, 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v21, ((196992 | (v4_2 & 14)) | (v4_2 & 7168)), 0, 65490);
            long v0_1 = v4_7;
            v11_0 = v21;
            int v13_7 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v13_7, 1065353216, 0, 2, 0), v11_0, 0);
            int v9_1 = v25.getCenter();
            boolean v2_8 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v13_7, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl((v26.d6() - androidx.compose.ui.unit.Dp.constructor-impl((androidx.compose.ui.unit.Dp.constructor-impl((v26.e6() - v26.c6())) / ((float) 2))))), 0, 11, 0), v26.e6()), v59, v11_0, 54);
            v11_0.startReplaceableGroup(733328855);
            int v3_11 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v9_1, 0, v11_0, 6);
            v11_0.startReplaceableGroup(-1323940314);
            long v4_16 = ((androidx.compose.ui.unit.Density) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            String v5_8 = ((androidx.compose.ui.unit.LayoutDirection) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v6_8 = ((androidx.compose.ui.platform.ViewConfiguration) v11_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v7_7 = v27.getConstructor();
            boolean v2_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_8);
            if (v11_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_0.startReusableNode();
            if (!v11_0.getInserting()) {
                v11_0.useNode();
            } else {
                v11_0.createNode(v7_7);
            }
            v11_0.disableReusing();
            int v7_8 = androidx.compose.runtime.Updater.constructor-impl(v11_0);
            androidx.compose.runtime.Updater.set-impl(v7_8, v3_11, v27.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_8, v4_16, v27.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_8, v5_8, v27.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_8, v6_8, v27.getSetViewConfiguration());
            v11_0.enableReusing();
            v2_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_0)), v11_0, Integer.valueOf(0));
            v11_0.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231624, v11_0, 0), "关闭", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v13_7, v26.c6()), 0, 0, 0, 0, v11_0, 440, 120);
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
            v4_19 = v0_1;
            v3_17 = v32_1;
        }
        int v8_10 = v11_0.endRestartGroup();
        if (v8_10 != 0) {
            v8_10.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt$HostingSheetHeader$2(p62, p63, v3_17, v4_19, p68, p69));
            return;
        } else {
            return;
        }
    }

    private static final void HostingSheetHeaderPreview(androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.Composer v6 = p9.startRestartGroup(-1965869012);
        if ((p10 == 0) && (v6.getSkipping())) {
            v6.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1965869012, p10, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingSheetHeaderPreview (HostingOverlay.kt:174)");
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt.HostingSheetHeader-JHQioms("工作时间", com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt$HostingSheetHeaderPreview$1.a, 0, 0, v6, 54, 12);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_3 = v6.endRestartGroup();
        if (v9_3 != null) {
            v9_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt$HostingSheetHeaderPreview$2(p10));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$HostingSheetHeaderPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt.HostingSheetHeaderPreview(p0, p1);
        return;
    }
}
