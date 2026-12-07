package com.yunke.helper.compose.components;
public final class ColoredShadowCardKt {

    public static final void ColoredShadowCard-iJQMabo(androidx.compose.ui.Modifier p32, long p33, androidx.compose.runtime.Composer p35, int p36, int p37)
    {
        String v5_0;
        androidx.compose.runtime.SkippableUpdater v3_1;
        androidx.compose.ui.Modifier v1_2 = p35.startRestartGroup(1427119861);
        long v2_2 = (p37 & 1);
        if (v2_2 == 0) {
            if ((p36 & 14) != 0) {
                v3_1 = p32;
                v5_0 = p36;
            } else {
                String v5_2;
                v3_1 = p32;
                if (!v1_2.changed(p32)) {
                    v5_2 = 2;
                } else {
                    v5_2 = 4;
                }
                v5_0 = (v5_2 | p36);
            }
        } else {
            v5_0 = (p36 | 6);
            v3_1 = p32;
        }
        long v8_6;
        int v6_2 = (p37 & 2);
        if (v6_2 == 0) {
            if ((p36 & 112) != 0) {
                v8_6 = p33;
            } else {
                androidx.compose.ui.platform.ViewConfiguration v10_4;
                v8_6 = p33;
                if (!v1_2.changed(p33)) {
                    v10_4 = 16;
                } else {
                    v10_4 = 32;
                }
                v5_0 |= v10_4;
            }
        } else {
            v5_0 |= 48;
        }
        if (((v5_0 & 91) == 18) && (v1_2.getSkipping())) {
            v1_2.skipToGroupEnd();
            androidx.compose.ui.Modifier v26_1 = v1_2;
            androidx.compose.ui.Modifier v1_1 = v3_1;
            long v2_0 = v8_6;
        } else {
            long v2_1;
            if (v2_2 == 0) {
                v2_1 = v3_1;
            } else {
                v2_1 = androidx.compose.ui.Modifier.Companion;
            }
            String v5_7;
            if (v6_2 == 0) {
                v5_7 = v8_6;
            } else {
                v5_7 = androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1427119861, p36, -1, "com.yunke.helper.compose.components.ColoredShadowCard (ColoredShadowCard.kt:15)");
            }
            boolean v0_8 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU(com.yunke.helper.compose.theme.ModifierExtensions.c(com.yunke.helper.compose.theme.ModifierExtensions.a, androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(v2_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 16))), androidx.compose.ui.graphics.ColorKt.Color(4294918273), 1056964608, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)), 0, 0, 48, 0), v5_7, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)))), androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)));
            v1_2.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v3_0 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v1_2, 0);
            v1_2.startReplaceableGroup(-1323940314);
            long v8_3 = ((androidx.compose.ui.unit.Density) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v9_2 = ((androidx.compose.ui.unit.LayoutDirection) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v10_2 = ((androidx.compose.ui.platform.ViewConfiguration) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_0 = v11_0.getConstructor();
            boolean v0_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_8);
            if (v1_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_2.startReusableNode();
            if (!v1_2.getInserting()) {
                v1_2.useNode();
            } else {
                v1_2.createNode(v12_0);
            }
            v1_2.disableReusing();
            int v12_1 = androidx.compose.runtime.Updater.constructor-impl(v1_2);
            androidx.compose.runtime.Updater.set-impl(v12_1, v3_0, v11_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v8_3, v11_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v9_2, v11_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v10_2, v11_0.getSetViewConfiguration());
            v1_2.enableReusing();
            v0_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_2)), v1_2, Integer.valueOf(0));
            v1_2.startReplaceableGroup(2058660585);
            long v30 = v5_7;
            v26_1 = v1_2;
            androidx.compose.material3.TextKt.Text--4IGK_g("哈哈哈哈哈", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_1, 6, 0, 131070);
            v26_1.endReplaceableGroup();
            v26_1.endNode();
            v26_1.endReplaceableGroup();
            v26_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v1_1 = v2_1;
            v2_0 = v30;
        }
        int v6_1 = v26_1.endRestartGroup();
        if (v6_1 != 0) {
            v6_1.updateScope(new com.yunke.helper.compose.components.ColoredShadowCardKt$a(v1_1, v2_0, p36, p37));
            return;
        } else {
            return;
        }
    }

    private static final void FunctionSmallEditPreview(androidx.compose.runtime.Composer p7, int p8)
    {
        androidx.compose.runtime.Composer v4 = p7.startRestartGroup(-1480464836);
        if ((p8 == 0) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1480464836, p8, -1, "com.yunke.helper.compose.components.FunctionSmallEditPreview (ColoredShadowCard.kt:40)");
            }
            com.yunke.helper.compose.components.ColoredShadowCardKt.ColoredShadowCard-iJQMabo(0, 0, v4, 0, 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v7_3 = v4.endRestartGroup();
        if (v7_3 != null) {
            v7_3.updateScope(new com.yunke.helper.compose.components.ColoredShadowCardKt$b(p8));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$FunctionSmallEditPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.compose.components.ColoredShadowCardKt.FunctionSmallEditPreview(p0, p1);
        return;
    }
}
