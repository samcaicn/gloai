package com.yunke.helper.compose.components;
public final class CommonTopBarKt {

    public static final void CommonTopBar-WH-ejsw(String p37, kotlin.jvm.functions.Function0 p38, int p39, androidx.compose.ui.Modifier p40, float p41, kotlin.jvm.functions.Function2 p42, androidx.compose.runtime.Composer p43, int p44, int p45)
    {
        androidx.compose.runtime.ScopeUpdateScope v5_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "onBack");
        androidx.compose.runtime.Composer v12_0 = p43.startRestartGroup(500161854);
        if ((p45 & 1) == 0) {
            if ((p44 & 14) != 0) {
                v5_2 = p44;
            } else {
                androidx.compose.runtime.ScopeUpdateScope v5_4;
                if (!v12_0.changed(p37)) {
                    v5_4 = 2;
                } else {
                    v5_4 = 4;
                }
                v5_2 = (v5_4 | p44);
            }
        } else {
            v5_2 = (p44 | 6);
        }
        if ((p45 & 2) == 0) {
            if ((p44 & 112) == 0) {
                int v6_9;
                if (!v12_0.changedInstance(p38)) {
                    v6_9 = 16;
                } else {
                    v6_9 = 32;
                }
                v5_2 |= v6_9;
            }
        } else {
            v5_2 |= 48;
        }
        if ((p45 & 4) == 0) {
            if ((p44 & 896) == 0) {
                int v6_18;
                if (!v12_0.changed(p39)) {
                    v6_18 = 128;
                } else {
                    v6_18 = 256;
                }
                v5_2 |= v6_18;
            }
        } else {
            v5_2 |= 384;
        }
        androidx.compose.runtime.Composer v7_13;
        int v6_20 = (p45 & 8);
        if (v6_20 == 0) {
            if ((p44 & 7168) != 0) {
                v7_13 = p40;
            } else {
                int v8_14;
                v7_13 = p40;
                if (!v12_0.changed(p40)) {
                    v8_14 = 1024;
                } else {
                    v8_14 = 2048;
                }
                v5_2 |= v8_14;
            }
        } else {
            v5_2 |= 3072;
        }
        kotlin.jvm.functions.Function2 v9_21;
        int v8_15 = (p45 & 16);
        if (v8_15 == 0) {
            if ((57344 & p44) != 0) {
                v9_21 = p41;
            } else {
                int v10_9;
                v9_21 = p41;
                if (!v12_0.changed(p41)) {
                    v10_9 = 8192;
                } else {
                    v10_9 = 16384;
                }
                v5_2 |= v10_9;
            }
        } else {
            v5_2 |= 24576;
        }
        int v11_0;
        int v10_10 = (p45 & 32);
        if (v10_10 == 0) {
            if ((458752 & p44) != 0) {
                v11_0 = p42;
            } else {
                int v13_6;
                v11_0 = p42;
                if (!v12_0.changedInstance(p42)) {
                    v13_6 = 65536;
                } else {
                    v13_6 = 131072;
                }
                v5_2 |= v13_6;
            }
        } else {
            v5_2 |= 196608;
        }
        if (((374491 & v5_2) == 74898) && (v12_0.getSkipping())) {
            v12_0.skipToGroupEnd();
            androidx.compose.ui.Modifier v4_12 = v7_13;
            androidx.compose.runtime.ScopeUpdateScope v5_17 = v9_21;
            int v6_19 = v11_0;
        } else {
            int v6_0;
            if (v6_20 == 0) {
                v6_0 = v7_13;
            } else {
                v6_0 = androidx.compose.ui.Modifier.Companion;
            }
            androidx.compose.runtime.Composer v7_0;
            if (v8_15 == 0) {
                v7_0 = v9_21;
            } else {
                v7_0 = com.yunke.helper.compose.theme.AppDimensions.a.Yf();
            }
            if (v10_10 != 0) {
                v11_0 = 0;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(500161854, v5_2, -1, "com.yunke.helper.compose.components.CommonTopBar (CommonTopBar.kt:31)");
            }
            androidx.compose.ui.Modifier v4_2 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_0, 0, 1, 0), v7_0);
            v12_0.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v25 = androidx.compose.ui.Alignment.Companion;
            kotlin.jvm.functions.Function2 v9_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v25.getTopStart(), 0, v12_0, 0);
            v12_0.startReplaceableGroup(-1323940314);
            int v14_2 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.foundation.layout.BoxScopeInstance v15_2 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_4 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v26 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_2 = v26.getConstructor();
            androidx.compose.ui.Modifier v4_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_2);
            if (v12_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_0.startReusableNode();
            if (!v12_0.getInserting()) {
                v12_0.useNode();
            } else {
                v12_0.createNode(v10_2);
            }
            v12_0.disableReusing();
            int v10_3 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
            androidx.compose.runtime.Updater.set-impl(v10_3, v9_4, v26.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_3, v14_2, v26.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_3, v15_2, v26.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_3, v8_4, v26.getSetViewConfiguration());
            v12_0.enableReusing();
            v4_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
            v12_0.startReplaceableGroup(2058660585);
            int v8_7 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            com.yunke.helper.compose.theme.AppDimensions v27 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v13_2 = v5_2;
            int v6_1 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.runtime.Composer v21 = v12_0;
            androidx.compose.runtime.ScopeUpdateScope v28 = v7_0;
            androidx.compose.ui.Modifier v29 = v6_0;
            float v33 = v13_2;
            androidx.compose.ui.Modifier$Companion v36_0 = v6_1;
            androidx.compose.foundation.layout.BoxScopeInstance v35 = v8_7;
            int v34 = v11_0;
            androidx.compose.material.TextKt.Text--4IGK_g(p37, v8_7.align(v6_1, v25.getCenter()), com.yunke.helper.compose.theme.AppColors.a.A3(), v27.Bg(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21, ((v13_2 & 14) | 200064), 0, 131024);
            v12_0 = v21;
            androidx.compose.runtime.Composer v7_3 = v25.getCenter();
            androidx.compose.foundation.layout.BoxScopeInstance v15_6 = v35;
            int v8_9 = v36_0;
            Integer v0_4 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v15_6.align(v8_9, v25.getCenterStart()), v27.pf()), 0, 0, 0, p38, 7, 0);
            v12_0.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function3 v2_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v7_3, 0, v12_0, 6);
            v12_0.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ScopeUpdateScope v5_8 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_7 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.Composer v7_6 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function2 v9_12 = v26.getConstructor();
            Integer v0_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_4);
            if (v12_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_0.startReusableNode();
            if (!v12_0.getInserting()) {
                v12_0.useNode();
            } else {
                v12_0.createNode(v9_12);
            }
            v12_0.disableReusing();
            kotlin.jvm.functions.Function2 v9_13 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
            androidx.compose.runtime.Updater.set-impl(v9_13, v2_4, v26.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_13, v5_8, v26.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_13, v6_7, v26.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_13, v7_6, v26.getSetViewConfiguration());
            v12_0.enableReusing();
            v0_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
            v12_0.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function3 v2_13 = v8_9;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p39, v12_0, ((v33 >> 6) & 14)), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v8_9, v27.Xf(), v27.Wf()), 0, 0, 0, 0, v12_0, 440, 120);
            v12_0.endReplaceableGroup();
            v12_0.endNode();
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            v12_0.startReplaceableGroup(1258901583);
            int v8_11 = v34;
            if (v8_11 != 0) {
                kotlin.jvm.functions.Function3 v2_14 = v15_6.align(v2_13, v25.getCenterEnd());
                v12_0.startReplaceableGroup(733328855);
                androidx.compose.runtime.SkippableUpdater v1_6 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v25.getTopStart(), 0, v12_0, 0);
                v12_0.startReplaceableGroup(-1323940314);
                androidx.compose.ui.Modifier v4_10 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                androidx.compose.runtime.ScopeUpdateScope v5_16 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v6_16 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.runtime.Composer v7_9 = v26.getConstructor();
                kotlin.jvm.functions.Function3 v2_15 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_14);
                if (v12_0.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v12_0.startReusableNode();
                if (!v12_0.getInserting()) {
                    v12_0.useNode();
                } else {
                    v12_0.createNode(v7_9);
                }
                v12_0.disableReusing();
                androidx.compose.runtime.Composer v7_10 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
                androidx.compose.runtime.Updater.set-impl(v7_10, v1_6, v26.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v7_10, v4_10, v26.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v7_10, v5_16, v26.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v7_10, v6_16, v26.getSetViewConfiguration());
                v12_0.enableReusing();
                v2_15.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
                v12_0.startReplaceableGroup(2058660585);
                v8_11.invoke(v12_0, Integer.valueOf(((v33 >> 15) & 14)));
                v12_0.endReplaceableGroup();
                v12_0.endNode();
                v12_0.endReplaceableGroup();
                v12_0.endReplaceableGroup();
            }
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            v12_0.endNode();
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v6_19 = v8_11;
            v5_17 = v28;
            v4_12 = v29;
        }
        kotlin.jvm.functions.Function2 v9_18 = v12_0.endRestartGroup();
        if (v9_18 != null) {
            v9_18.updateScope(new com.yunke.helper.compose.components.CommonTopBarKt$a(p37, p38, p39, v4_12, v5_17, v6_19, p44, p45));
            return;
        } else {
            return;
        }
    }

    private static final void CommonTopBarPreview(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.Composer v7 = p10.startRestartGroup(-2066620061);
        if ((p11 == 0) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2066620061, p11, -1, "com.yunke.helper.compose.components.CommonTopBarPreview (CommonTopBar.kt:85)");
            }
            com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw("需处理", com.yunke.helper.compose.components.CommonTopBarKt$b.a, 2131231884, 0, 0, 0, v7, 54, 56);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v10_3 = v7.endRestartGroup();
        if (v10_3 != null) {
            v10_3.updateScope(new com.yunke.helper.compose.components.CommonTopBarKt$c(p11));
            return;
        } else {
            return;
        }
    }

    private static final void CommonTopBarWithActionsPreview(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.Composer v7 = p10.startRestartGroup(-1632361716);
        if ((p11 == 0) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1632361716, p11, -1, "com.yunke.helper.compose.components.CommonTopBarWithActionsPreview (CommonTopBar.kt:96)");
            }
            com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw("待唤醒客户", com.yunke.helper.compose.components.CommonTopBarKt$d.a, 2131231884, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 52)), com.yunke.helper.compose.components.ComposableSingletons$CommonTopBarKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), v7, 221238, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v10_6 = v7.endRestartGroup();
        if (v10_6 != null) {
            v10_6.updateScope(new com.yunke.helper.compose.components.CommonTopBarKt$e(p11));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$CommonTopBarPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBarPreview(p0, p1);
        return;
    }

    public static final synthetic void access$CommonTopBarWithActionsPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBarWithActionsPreview(p0, p1);
        return;
    }
}
