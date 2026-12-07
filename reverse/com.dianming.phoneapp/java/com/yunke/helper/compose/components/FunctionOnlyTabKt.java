package com.yunke.helper.compose.components;
public final class FunctionOnlyTabKt {

    public static final void FunctionOnlyTab(String p33, String p34, androidx.compose.ui.Modifier p35, androidx.compose.runtime.Composer p36, int p37, int p38)
    {
        androidx.compose.ui.Modifier v3_0;
        String v5_0;
        androidx.compose.ui.Modifier v1_3 = p36.startRestartGroup(-763456020);
        String v2_2 = (p38 & 1);
        if (v2_2 == null) {
            if ((p37 & 14) != 0) {
                v3_0 = p33;
                v5_0 = p37;
            } else {
                String v5_2;
                v3_0 = p33;
                if (!v1_3.changed(p33)) {
                    v5_2 = 2;
                } else {
                    v5_2 = 4;
                }
                v5_0 = (v5_2 | p37);
            }
        } else {
            v5_0 = (p37 | 6);
            v3_0 = p33;
        }
        long v7_15;
        int v6_1 = (p38 & 2);
        if (v6_1 == 0) {
            if ((p37 & 112) != 0) {
                v7_15 = p34;
            } else {
                Integer v8_8;
                v7_15 = p34;
                if (!v1_3.changed(p34)) {
                    v8_8 = 16;
                } else {
                    v8_8 = 32;
                }
                v5_0 |= v8_8;
            }
        } else {
            v5_0 |= 48;
        }
        long v9_4;
        Integer v8_9 = (p38 & 4);
        if (v8_9 == null) {
            if ((p37 & 896) != 0) {
                v9_4 = p35;
            } else {
                androidx.compose.ui.unit.LayoutDirection v10_5;
                v9_4 = p35;
                if (!v1_3.changed(p35)) {
                    v10_5 = 128;
                } else {
                    v10_5 = 256;
                }
                v5_0 |= v10_5;
            }
        } else {
            v5_0 |= 384;
        }
        if (((v5_0 & 731) == 146) && (v1_3.getSkipping())) {
            v1_3.skipToGroupEnd();
            String v26_1 = v1_3;
            androidx.compose.ui.Modifier v1_2 = v3_0;
            String v2_1 = v7_15;
            androidx.compose.ui.Modifier v3_2 = v9_4;
        } else {
            String v2_3;
            if (v2_2 == null) {
                v2_3 = v3_0;
            } else {
                v2_3 = "设置起点";
            }
            androidx.compose.ui.Modifier v3_3;
            if (v6_1 == 0) {
                v3_3 = v7_15;
            } else {
                v3_3 = "";
            }
            int v6_6;
            if (v8_9 == null) {
                v6_6 = v9_4;
            } else {
                v6_6 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-763456020, v5_0, -1, "com.yunke.helper.compose.components.FunctionOnlyTab (FunctionOnlyTab.kt:19)");
            }
            com.yunke.helper.compose.theme.AppDimensions v30 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v0_1 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_6, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v30.Ne())), com.yunke.helper.compose.theme.AppColors.a.G0(), 0, 2, 0), v30.Xe(), v30.af(), v30.Xe(), v30.af());
            v1_3.startReplaceableGroup(-483455358);
            long v7_3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v1_3, 0);
            v1_3.startReplaceableGroup(-1323940314);
            Integer v8_5 = ((androidx.compose.ui.unit.Density) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v10_3 = ((androidx.compose.ui.unit.LayoutDirection) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_0 = v12_0.getConstructor();
            boolean v0_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_1);
            if (v1_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_3.startReusableNode();
            if (!v1_3.getInserting()) {
                v1_3.useNode();
            } else {
                v1_3.createNode(v13_0);
            }
            v1_3.disableReusing();
            int v13_1 = androidx.compose.runtime.Updater.constructor-impl(v1_3);
            androidx.compose.runtime.Updater.set-impl(v13_1, v7_3, v12_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v8_5, v12_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v10_3, v12_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v11_2, v12_0.getSetViewConfiguration());
            v1_3.enableReusing();
            v0_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_3)), v1_3, Integer.valueOf(0));
            v1_3.startReplaceableGroup(2058660585);
            boolean v0_4 = com.yunke.helper.compose.theme.ViewStyles.a;
            v26_1 = v1_3;
            androidx.compose.ui.Modifier v1_1 = v5_0;
            String v5_3 = v2_3;
            String v2_0 = v6_6;
            androidx.compose.material3.TextKt.Text--4IGK_g(v5_3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v0_4.b().i(), v26_1, (v5_0 & 14), 0, 65534);
            androidx.compose.ui.Modifier v31 = v5_3;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, v30.Se()), v26_1, 6);
            String v5_5 = v3_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(v5_5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v0_4.c().i(), v26_1, ((v1_1 >> 3) & 14), 0, 65534);
            v26_1.endReplaceableGroup();
            v26_1.endNode();
            v26_1.endReplaceableGroup();
            v26_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_2 = v2_0;
            v2_1 = v5_5;
            v1_2 = v31;
        }
        int v6_5 = v26_1.endRestartGroup();
        if (v6_5 != 0) {
            v6_5.updateScope(new com.yunke.helper.compose.components.FunctionOnlyTabKt$a(v1_2, v2_1, v3_2, p37, p38));
            return;
        } else {
            return;
        }
    }

    private static final void FunctionOnlyTabPreview(androidx.compose.runtime.Composer p7, int p8)
    {
        androidx.compose.runtime.Composer v4 = p7.startRestartGroup(-1339063451);
        if ((p8 == 0) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1339063451, p8, -1, "com.yunke.helper.compose.components.FunctionOnlyTabPreview (FunctionOnlyTab.kt:51)");
            }
            com.yunke.helper.compose.components.FunctionOnlyTabKt.FunctionOnlyTab("可用数量", "当前总共执行122", 0, v4, 54, 4);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v7_3 = v4.endRestartGroup();
        if (v7_3 != null) {
            v7_3.updateScope(new com.yunke.helper.compose.components.FunctionOnlyTabKt$b(p8));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$FunctionOnlyTabPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.compose.components.FunctionOnlyTabKt.FunctionOnlyTabPreview(p0, p1);
        return;
    }
}
