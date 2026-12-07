package com.yunke.helper.compose.components;
public final class EmptyStateKt {

    public static final void EmptyState(String p28, androidx.compose.ui.Modifier p29, int p30, androidx.compose.runtime.Composer p31, int p32, int p33)
    {
        int v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "text");
        androidx.compose.runtime.Composer v10_2 = p31.startRestartGroup(-780995376);
        if ((p33 & 1) == 0) {
            if ((p32 & 14) != 0) {
                v3_1 = p32;
            } else {
                int v3_4;
                if (!v10_2.changed(p28)) {
                    v3_4 = 2;
                } else {
                    v3_4 = 4;
                }
                v3_1 = (v3_4 | p32);
            }
        } else {
            v3_1 = (p32 | 6);
        }
        int v5_4;
        long v4_1 = (p33 & 2);
        if (v4_1 == 0) {
            if ((p32 & 112) != 0) {
                v5_4 = p29;
            } else {
                int v6_10;
                v5_4 = p29;
                if (!v10_2.changed(p29)) {
                    v6_10 = 16;
                } else {
                    v6_10 = 32;
                }
                v3_1 |= v6_10;
            }
        } else {
            v3_1 |= 48;
        }
        int v7_14;
        int v6_14 = (p33 & 4);
        if (v6_14 == 0) {
            if ((p32 & 896) != 0) {
                v7_14 = p30;
            } else {
                int v8_12;
                v7_14 = p30;
                if (!v10_2.changed(p30)) {
                    v8_12 = 128;
                } else {
                    v8_12 = 256;
                }
                v3_1 |= v8_12;
            }
        } else {
            v3_1 |= 384;
        }
        long v13_2 = v3_1;
        if (((v13_2 & 731) == 146) && (v10_2.getSkipping())) {
            v10_2.skipToGroupEnd();
            androidx.compose.ui.Modifier v2_6 = v5_4;
            int v3_7 = v7_14;
            androidx.compose.runtime.Composer v21_0 = v10_2;
        } else {
            androidx.compose.ui.Modifier v14;
            if (v4_1 == 0) {
                v14 = v5_4;
            } else {
                v14 = androidx.compose.ui.Modifier.Companion;
            }
            int v15_2;
            if (v6_14 == 0) {
                v15_2 = v7_14;
            } else {
                v15_2 = 0;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-780995376, v13_2, -1, "com.yunke.helper.compose.components.EmptyState (EmptyState.kt:22)");
            }
            int v25;
            androidx.compose.ui.Modifier v26;
            if (v15_2 == 0) {
                androidx.compose.ui.Modifier v27 = v14;
                v25 = v15_2;
                v10_2.startReplaceableGroup(-206135639);
                boolean v0_16 = androidx.compose.ui.Alignment.Companion.getCenter();
                int v1_4 = v27;
                int v5_9 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_4, 0, 1, 0);
                v10_2.startReplaceableGroup(733328855);
                boolean v0_17 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v0_16, 0, v10_2, 6);
                v10_2.startReplaceableGroup(-1323940314);
                long v4_17 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v6_1 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v7_2 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v8_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
                long v9_0 = v8_0.getConstructor();
                int v5_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_9);
                if (v10_2.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v10_2.startReusableNode();
                if (!v10_2.getInserting()) {
                    v10_2.useNode();
                } else {
                    v10_2.createNode(v9_0);
                }
                v10_2.disableReusing();
                long v9_1 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
                androidx.compose.runtime.Updater.set-impl(v9_1, v0_17, v8_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v9_1, v4_17, v8_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v9_1, v6_1, v8_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v9_1, v7_2, v8_0.getSetViewConfiguration());
                v10_2.enableReusing();
                v5_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
                v10_2.startReplaceableGroup(2058660585);
                v26 = v1_4;
                v21_0 = v10_2;
                androidx.compose.material.TextKt.Text--4IGK_g(p28, 0, com.yunke.helper.compose.theme.AppColors.a.E3(), com.yunke.helper.compose.theme.AppDimensions.a.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21_0, ((v13_2 & 14) | 3456), 0, 131058);
                v21_0.endReplaceableGroup();
                v21_0.endNode();
                v21_0.endReplaceableGroup();
                v21_0.endReplaceableGroup();
                v21_0.endReplaceableGroup();
            } else {
                v10_2.startReplaceableGroup(-206136263);
                int v8_4 = androidx.compose.ui.Alignment.Companion.getCenterHorizontally();
                int v23_1 = com.yunke.helper.compose.theme.AppDimensions.a;
                int v5_1 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14, 0, 1, 0), 0, v23_1.xf(), 0, 0, 13, 0);
                v10_2.startReplaceableGroup(-483455358);
                int v6_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v8_4, v10_2, 48);
                v10_2.startReplaceableGroup(-1323940314);
                long v4_4 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v7_7 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v8_7 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                long v9_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
                int v11_4 = v9_3.getConstructor();
                int v5_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_1);
                if (v10_2.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v10_2.startReusableNode();
                if (!v10_2.getInserting()) {
                    v10_2.useNode();
                } else {
                    v10_2.createNode(v11_4);
                }
                v10_2.disableReusing();
                int v11_5 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
                androidx.compose.runtime.Updater.set-impl(v11_5, v6_6, v9_3.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v11_5, v4_4, v9_3.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v11_5, v7_7, v9_3.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v11_5, v8_7, v9_3.getSetViewConfiguration());
                v10_2.enableReusing();
                v5_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
                v10_2.startReplaceableGroup(2058660585);
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v15_2, v10_2, ((v13_2 >> 6) & 14)), 0, 0, 0, 0, 0, 0, v10_2, 56, 124);
                v21_0 = v10_2;
                v25 = v15_2;
                v26 = v14;
                androidx.compose.material.TextKt.Text--4IGK_g(p28, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.ui.Modifier.Companion, 0, v23_1.Se(), 0, 0, 13, 0), com.yunke.helper.compose.theme.AppColors.a.E3(), v23_1.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21_0, ((v13_2 & 14) | 3504), 0, 131056);
                androidx.compose.runtime.Composer v10_1 = v21_0;
                v10_1.endReplaceableGroup();
                v10_1.endNode();
                v10_1.endReplaceableGroup();
                v10_1.endReplaceableGroup();
                v10_1.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_7 = v25;
            v2_6 = v26;
        }
        int v6_15 = v21_0.endRestartGroup();
        if (v6_15 != 0) {
            v6_15.updateScope(new com.yunke.helper.compose.components.EmptyStateKt$a(p28, v2_6, v3_7, p32, p33));
            return;
        } else {
            return;
        }
    }
}
