package com.yunke.helper.ui.newMain.material.components;
public final class MaterialOverlayKt {
    private static final int OverlayAnimMs = 220;

    public static final void MaterialOverlay-hYmLsZ8(boolean p24, kotlin.jvm.functions.Function0 p25, androidx.compose.ui.Modifier p26, long p27, androidx.compose.ui.Alignment p29, boolean p30, kotlin.jvm.functions.Function2 p31, androidx.compose.runtime.Composer p32, int p33, int p34)
    {
        kotlin.Pair v2_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onDismiss");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "content");
        androidx.compose.animation.ExitTransition v7_0 = p32.startRestartGroup(2087955546);
        if ((p34 & 1) == 0) {
            if ((p33 & 14) != 0) {
                v2_0 = p33;
            } else {
                kotlin.Pair v2_13;
                if (!v7_0.changed(p24)) {
                    v2_13 = 2;
                } else {
                    v2_13 = 4;
                }
                v2_0 = (v2_13 | p33);
            }
        } else {
            v2_0 = (p33 | 6);
        }
        if ((p34 & 2) == 0) {
            if ((p33 & 112) == 0) {
                androidx.compose.animation.EnterTransition v4_21;
                if (!v7_0.changedInstance(p25)) {
                    v4_21 = 16;
                } else {
                    v4_21 = 32;
                }
                v2_0 |= v4_21;
            }
        } else {
            v2_0 |= 48;
        }
        int v6_15;
        androidx.compose.animation.EnterTransition v4_23 = (p34 & 4);
        if (v4_23 == null) {
            if ((p33 & 896) != 0) {
                v6_15 = p26;
            } else {
                int v8_13;
                v6_15 = p26;
                if (!v7_0.changed(p26)) {
                    v8_13 = 128;
                } else {
                    v8_13 = 256;
                }
                v2_0 |= v8_13;
            }
        } else {
            v2_0 |= 384;
        }
        boolean v11_0;
        int v8_14 = (p34 & 8);
        if (v8_14 == 0) {
            if ((p33 & 7168) != 0) {
                v11_0 = p27;
            } else {
                int v13_5;
                v11_0 = p27;
                if (!v7_0.changed(p27)) {
                    v13_5 = 1024;
                } else {
                    v13_5 = 2048;
                }
                v2_0 |= v13_5;
            }
        } else {
            v2_0 |= 3072;
        }
        androidx.compose.ui.Alignment v14_0;
        int v13_6 = (p34 & 16);
        if (v13_6 == 0) {
            if ((57344 & p33) != 0) {
                v14_0 = p29;
            } else {
                int v15_2;
                v14_0 = p29;
                if (!v7_0.changed(p29)) {
                    v15_2 = 8192;
                } else {
                    v15_2 = 16384;
                }
                v2_0 |= v15_2;
            }
        } else {
            v2_0 |= 24576;
        }
        int v15_3 = (p34 & 32);
        if (v15_3 == 0) {
            if ((p33 & 458752) == 0) {
                androidx.compose.animation.ExitTransition v17_9;
                if (!v7_0.changed(p30)) {
                    v17_9 = 65536;
                } else {
                    v17_9 = 131072;
                }
                v2_0 |= v17_9;
            }
        } else {
            v2_0 |= 196608;
        }
        androidx.compose.animation.ExitTransition v17_0;
        if ((p34 & 64) == 0) {
            if ((p33 & 3670016) == 0) {
                if (!v7_0.changedInstance(p31)) {
                    v17_0 = 524288;
                    v2_0 |= v17_0;
                } else {
                    v17_0 = 1048576;
                }
            }
        } else {
            v17_0 = 1572864;
        }
        if (((v2_0 & 2995931) == 599186) && (v7_0.getSkipping())) {
            v7_0.skipToGroupEnd();
            int v3_1 = v6_15;
            boolean v0_1 = v7_0;
            androidx.compose.animation.EnterTransition v4_0 = v11_0;
            androidx.compose.animation.ExitTransition v7_1 = p30;
        } else {
            int v1_2;
            if (v4_23 == null) {
                v1_2 = v6_15;
            } else {
                v1_2 = androidx.compose.ui.Modifier.Companion;
            }
            if (v8_14 != 0) {
                v11_0 = com.yunke.helper.compose.theme.AppColors.a.V1();
            }
            if (v13_6 != 0) {
                v14_0 = androidx.compose.ui.Alignment.Companion.getBottomCenter();
            }
            androidx.compose.animation.EnterTransition v4_1;
            if (v15_3 == 0) {
                v4_1 = p30;
            } else {
                v4_1 = 1;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2087955546, v2_0, -1, "com.yunke.helper.ui.newMain.material.components.MaterialOverlay (MaterialOverlay.kt:51)");
            }
            v7_0.startReplaceableGroup(1157296644);
            int v3_9 = v7_0.changed(p25);
            int v6_1 = v7_0.rememberedValue();
            if ((v3_9 != 0) || (v6_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v6_1 = new com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt$MaterialOverlay$1$1(p25);
                v7_0.updateRememberedValue(v6_1);
            }
            androidx.compose.animation.ExitTransition v29_1;
            int v6_5;
            androidx.compose.animation.ExitTransition v17_2;
            kotlin.Pair v23;
            kotlin.Pair v2_12;
            v7_0.endReplaceableGroup();
            int v15_0 = (v2_0 & 14);
            androidx.activity.compose.BackHandlerKt.BackHandler(p24, ((kotlin.jvm.functions.Function0) v6_1), v7_0, v15_0, 0);
            int v6_4 = androidx.compose.ui.Alignment.Companion;
            boolean v0_2 = 0;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v14_0, v6_4.getCenter())) {
                kotlin.Pair v2_6;
                v23 = v2_0;
                v29_1 = v4_1;
                v17_2 = v6_4;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v14_0, v17_2.getBottomCenter())) {
                    v2_6 = kotlin.jvm.internal.Intrinsics.areEqual(v14_0, v17_2.getBottomStart());
                } else {
                    v2_6 = 1;
                }
                kotlin.Pair v2_9;
                if (v2_6 == null) {
                    v2_9 = kotlin.jvm.internal.Intrinsics.areEqual(v14_0, v17_2.getBottomEnd());
                } else {
                    v2_9 = 1;
                }
                if (v2_9 == null) {
                    v6_5 = 0;
                    v2_12 = kotlin.TuplesKt.to(androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(220, 0, 0, 6, 0), 0, 2, 0), androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(220, 0, v0_2, 6, v0_2), 0, 2, v0_2));
                } else {
                    v6_5 = 0;
                    v2_12 = kotlin.TuplesKt.to(androidx.compose.animation.EnterExitTransitionKt.slideInVertically(androidx.compose.animation.core.AnimationSpecKt.tween$default(220, 0, 0, 6, 0), com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt$MaterialOverlay$2.a).plus(androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(220, 0, v0_2, 6, v0_2), 0, 2, v0_2)), androidx.compose.animation.EnterExitTransitionKt.slideOutVertically(androidx.compose.animation.core.AnimationSpecKt.tween$default(220, 0, 0, 6, 0), com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt$MaterialOverlay$3.a).plus(androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(220, 0, v0_2, 6, v0_2), 0, 2, 0)));
                }
            } else {
                v23 = v2_0;
                v29_1 = v4_1;
                v17_2 = v6_4;
                v2_12 = kotlin.TuplesKt.to(androidx.compose.animation.EnterExitTransitionKt.scaleIn-L8ZKh-E$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(220, 0, 0, 6, 0), 1064011039, 0, 4, 0).plus(androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(220, 0, 0, 6, 0), 0, 2, 0)), androidx.compose.animation.EnterExitTransitionKt.scaleOut-L8ZKh-E$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(220, 0, 0, 6, 0), 1064011039, 0, 4, 0).plus(androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(220, 0, 0, 6, 0), 0, 2, 0)));
                v6_5 = 0;
            }
            androidx.compose.animation.EnterTransition v18_2 = ((androidx.compose.animation.EnterTransition) v2_12.component1());
            androidx.compose.animation.ExitTransition v19_2 = ((androidx.compose.animation.ExitTransition) v2_12.component2());
            int v3_22 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_2, v6_5, 1, 0);
            v7_0.startReplaceableGroup(733328855);
            kotlin.Pair v2_23 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v17_2.getTopStart(), 0, v7_0, 0);
            v7_0.startReplaceableGroup(-1323940314);
            androidx.compose.animation.EnterTransition v4_19 = ((androidx.compose.ui.unit.Density) v7_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.animation.core.TweenSpec v5_9 = ((androidx.compose.ui.unit.LayoutDirection) v7_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_9 = ((androidx.compose.ui.platform.ViewConfiguration) v7_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_8 = androidx.compose.ui.node.ComposeUiNode.Companion;
            boolean v0_3 = v8_8.getConstructor();
            int v3_23 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_22);
            if (v7_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7_0.startReusableNode();
            if (!v7_0.getInserting()) {
                v7_0.useNode();
            } else {
                v7_0.createNode(v0_3);
            }
            v7_0.disableReusing();
            boolean v0_4 = androidx.compose.runtime.Updater.constructor-impl(v7_0);
            androidx.compose.runtime.Updater.set-impl(v0_4, v2_23, v8_8.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_4, v4_19, v8_8.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_4, v5_9, v8_8.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_4, v6_9, v8_8.getSetViewConfiguration());
            v7_0.enableReusing();
            v3_23.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7_0)), v7_0, Integer.valueOf(0));
            v7_0.startReplaceableGroup(2058660585);
            androidx.compose.animation.EnterTransition v4_24 = v29_1;
            kotlin.Pair v2_29 = v11_0;
            boolean v11_1 = v1_2;
            int v6_12 = v23;
            long v20_2 = v2_29;
            androidx.compose.animation.ExitTransition v17_5 = v4_24;
            kotlin.Pair v12 = v6_12;
            int v6_14 = v7_0;
            androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility(p24, 0, androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(220, 0, 0, 6, 0), 0, 2, 0), androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(220, 0, 0, 6, 0), 0, 2, 0), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v7_0, -1427005896, 1, new com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt$MaterialOverlay$4$1(v2_29, v4_24, p25, v6_12)), v6_14, (200064 | v15_0), 18);
            androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility(p24, 0, v18_2, v19_2, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v6_14, -309030481, 1, new com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt$MaterialOverlay$4$2(v14_0, p31, v12)), v6_14, (v15_0 | 196608), 18);
            v6_14.endReplaceableGroup();
            v6_14.endNode();
            v6_14.endReplaceableGroup();
            v6_14.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v0_1 = v6_14;
            v3_1 = v11_1;
            v7_1 = v17_5;
            v4_0 = v20_2;
        }
        int v6_16 = v14_0;
        boolean v11_2 = v0_1.endRestartGroup();
        if (v11_2) {
            v11_2.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt$MaterialOverlay$5(p24, p25, v3_1, v4_0, v6_16, v7_1, p31, p33, p34));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialOverlayBottomPreview(androidx.compose.runtime.Composer p12, int p13)
    {
        androidx.compose.runtime.Composer v9 = p12.startRestartGroup(1231178374);
        if ((p13 == 0) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1231178374, p13, -1, "com.yunke.helper.ui.newMain.material.components.MaterialOverlayBottomPreview (MaterialOverlay.kt:124)");
            }
            com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt.MaterialOverlay-hYmLsZ8(1, com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt$MaterialOverlayBottomPreview$1.a, 0, 0, 0, 0, com.yunke.helper.ui.newMain.material.components.ComposableSingletons$MaterialOverlayKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), v9, 1572918, 60);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v12_4 = v9.endRestartGroup();
        if (v12_4 != null) {
            v12_4.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt$MaterialOverlayBottomPreview$2(p13));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialOverlayCenterPreview(androidx.compose.runtime.Composer p12, int p13)
    {
        androidx.compose.runtime.Composer v9 = p12.startRestartGroup(1278036892);
        if ((p13 == 0) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1278036892, p13, -1, "com.yunke.helper.ui.newMain.material.components.MaterialOverlayCenterPreview (MaterialOverlay.kt:144)");
            }
            com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt.MaterialOverlay-hYmLsZ8(1, com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt$MaterialOverlayCenterPreview$1.a, 0, 0, androidx.compose.ui.Alignment.Companion.getCenter(), 0, com.yunke.helper.ui.newMain.material.components.ComposableSingletons$MaterialOverlayKt.INSTANCE.getLambda-2$ui_yxz_dRelease(), v9, 1597494, 44);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v12_5 = v9.endRestartGroup();
        if (v12_5 != null) {
            v12_5.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt$MaterialOverlayCenterPreview$2(p13));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$MaterialOverlayBottomPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt.MaterialOverlayBottomPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialOverlayCenterPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt.MaterialOverlayCenterPreview(p0, p1);
        return;
    }
}
