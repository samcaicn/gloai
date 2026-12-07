package com.yunke.helper.ui.newMain.screen;
public final class NewBottomBarKt {
    private static final float BG_IMAGE_RATIO = 1081909679;
    private static final float BOARD_BODY_WIDTH_FRACTION = 1045220557;
    private static final float DESIGN_WIDTH_DP = 4438912;

    public static final void NewBottomBar(com.yunke.helper.ui.newMain.screen.NewMainTab p12, kotlin.jvm.functions.Function1 p13, boolean p14, androidx.compose.runtime.Composer p15, int p16, int p17)
    {
        com.yunke.helper.ui.newMain.screen.NewMainTab v1_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "selected");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "onTabClick");
        androidx.compose.runtime.Composer v9 = p15.startRestartGroup(-468290519);
        if ((p17 & 1) == 0) {
            if ((p16 & 14) != 0) {
                v1_1 = p16;
            } else {
                com.yunke.helper.ui.newMain.screen.NewMainTab v1_3;
                if (!v9.changed(p12)) {
                    v1_3 = 2;
                } else {
                    v1_3 = 4;
                }
                v1_1 = (v1_3 | p16);
            }
        } else {
            v1_1 = (p16 | 6);
        }
        if ((p17 & 2) == 0) {
            if ((p16 & 112) == 0) {
                kotlin.jvm.functions.Function1 v2_3;
                if (!v9.changedInstance(p13)) {
                    v2_3 = 16;
                } else {
                    v2_3 = 32;
                }
                v1_1 |= v2_3;
            }
        } else {
            v1_1 |= 48;
        }
        kotlin.jvm.functions.Function1 v2_4 = (p17 & 4);
        if (v2_4 == null) {
            if ((p16 & 896) == 0) {
                int v3_2;
                if (!v9.changed(p14)) {
                    v3_2 = 128;
                } else {
                    v3_2 = 256;
                }
                v1_1 |= v3_2;
            }
        } else {
            v1_1 |= 384;
        }
        if (((v1_1 & 731) == 146) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (v2_4 != null) {
                p14 = 0;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-468290519, v1_1, -1, "com.yunke.helper.ui.newMain.screen.NewBottomBar (NewBottomBar.kt:67)");
            }
            androidx.compose.foundation.layout.BoxWithConstraintsKt.BoxWithConstraints(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v9, -1467992429, 1, new com.yunke.helper.ui.newMain.screen.NewBottomBarKt$NewBottomBar$1(p12, p13, v1_1, p14)), v9, 3078, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v14_1 = v9.endRestartGroup();
        if (v14_1 != null) {
            v14_1.updateScope(new com.yunke.helper.ui.newMain.screen.NewBottomBarKt$NewBottomBar$2(p12, p13, p14, p16, p17));
            return;
        } else {
            return;
        }
    }

    private static final void NewBottomBarPreview(androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.Composer v4 = p9.startRestartGroup(1148955946);
        if ((p10 == 0) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1148955946, p10, -1, "com.yunke.helper.ui.newMain.screen.NewBottomBarPreview (NewBottomBar.kt:232)");
            }
            v4.startReplaceableGroup(-483455358);
            androidx.compose.runtime.SkippableUpdater v0_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v4, 0);
            v4.startReplaceableGroup(-1323940314);
            com.yunke.helper.ui.newMain.screen.NewMainTab v1_6 = ((androidx.compose.ui.unit.Density) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v3_2 = ((androidx.compose.ui.unit.LayoutDirection) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_0 = v6_0.getConstructor();
            boolean v9_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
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
            androidx.compose.runtime.Updater.set-impl(v7_1, v0_5, v6_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_1, v1_6, v6_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_1, v3_2, v6_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_1, v5_2, v6_0.getSetViewConfiguration());
            v4.enableReusing();
            v9_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4)), v4, Integer.valueOf(0));
            v4.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.screen.NewMainTab v1_8 = com.yunke.helper.ui.newMain.screen.NewMainTab.f;
            com.yunke.helper.ui.newMain.screen.NewBottomBarKt.NewBottomBar(v1_8, com.yunke.helper.ui.newMain.screen.NewBottomBarKt$NewBottomBarPreview$1$1.a, 1, v4, 438, 0);
            com.yunke.helper.ui.newMain.screen.NewBottomBarKt.NewBottomBar(v1_8, com.yunke.helper.ui.newMain.screen.NewBottomBarKt$NewBottomBarPreview$1$2.a, 0, v4, 438, 0);
            com.yunke.helper.ui.newMain.screen.NewBottomBarKt.NewBottomBar(com.yunke.helper.ui.newMain.screen.NewMainTab.d, com.yunke.helper.ui.newMain.screen.NewBottomBarKt$NewBottomBarPreview$1$3.a, 0, v4, 438, 0);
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
            v9_2.updateScope(new com.yunke.helper.ui.newMain.screen.NewBottomBarKt$NewBottomBarPreview$2(p10));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$NewBottomBarPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.NewBottomBarKt.NewBottomBarPreview(p0, p1);
        return;
    }
}
