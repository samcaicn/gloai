package com.yunke.helper.compose.components;
public final class PageTitleBarKt {

    public static final void PageTitleBar-FJfuzF0(String p28, int p29, kotlin.jvm.functions.Function0 p30, androidx.compose.ui.Modifier p31, float p32, androidx.compose.runtime.Composer p33, int p34, int p35)
    {
        androidx.compose.ui.Modifier v2_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "onTrailingIconClick");
        int v4_0 = p33.startRestartGroup(-1516401104);
        if ((p35 & 1) == 0) {
            if ((p34 & 14) != 0) {
                v2_3 = p34;
            } else {
                androidx.compose.ui.Modifier v2_13;
                if (!v4_0.changed(p28)) {
                    v2_13 = 2;
                } else {
                    v2_13 = 4;
                }
                v2_3 = (v2_13 | p34);
            }
        } else {
            v2_3 = (p34 | 6);
        }
        if ((p35 & 2) == 0) {
            if ((p34 & 112) == 0) {
                androidx.compose.ui.Modifier v3_12;
                if (!v4_0.changed(p29)) {
                    v3_12 = 16;
                } else {
                    v3_12 = 32;
                }
                v2_3 |= v3_12;
            }
        } else {
            v2_3 |= 48;
        }
        if ((p35 & 4) == 0) {
            if ((p34 & 896) == 0) {
                androidx.compose.ui.Modifier v3_16;
                if (!v4_0.changedInstance(p30)) {
                    v3_16 = 128;
                } else {
                    v3_16 = 256;
                }
                v2_3 |= v3_16;
            }
        } else {
            v2_3 |= 384;
        }
        androidx.compose.runtime.ScopeUpdateScope v5_8;
        androidx.compose.ui.Modifier v3_17 = (p35 & 8);
        if (v3_17 == null) {
            if ((p34 & 7168) != 0) {
                v5_8 = p31;
            } else {
                int v6_6;
                v5_8 = p31;
                if (!v4_0.changed(p31)) {
                    v6_6 = 1024;
                } else {
                    v6_6 = 2048;
                }
                v2_3 |= v6_6;
            }
        } else {
            v2_3 |= 3072;
        }
        androidx.compose.ui.graphics.painter.Painter v10_5;
        int v6_7 = (p35 & 16);
        if (v6_7 == 0) {
            if ((57344 & p34) != 0) {
                v10_5 = p32;
            } else {
                int v11_2;
                v10_5 = p32;
                if (!v4_0.changed(p32)) {
                    v11_2 = 8192;
                } else {
                    v11_2 = 16384;
                }
                v2_3 |= v11_2;
            }
        } else {
            v2_3 |= 24576;
        }
        int v11_3 = v2_3;
        if (((46811 & v11_3) == 9362) && (v4_0.getSkipping())) {
            v4_0.skipToGroupEnd();
            androidx.compose.ui.Modifier v2_11 = v5_8;
            androidx.compose.runtime.ScopeUpdateScope v5_6 = v10_5;
        } else {
            androidx.compose.ui.Modifier v12_2;
            if (v3_17 == null) {
                v12_2 = v5_8;
            } else {
                v12_2 = androidx.compose.ui.Modifier.Companion;
            }
            int v17_1;
            if (v6_7 == 0) {
                v17_1 = v10_5;
            } else {
                v17_1 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 0));
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1516401104, v11_3, -1, "com.yunke.helper.compose.components.PageTitleBar (PageTitleBar.kt:32)");
            }
            androidx.compose.ui.graphics.painter.Painter v1_1 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v12_2, 0, 1, 0), 0, 0, 0, v17_1, 7, 0);
            androidx.compose.runtime.ScopeUpdateScope v20 = v17_1;
            v4_0.startReplaceableGroup(733328855);
            androidx.compose.ui.graphics.painter.Painter v10_0 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v3_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v10_0.getTopStart(), 0, v4_0, 0);
            v4_0.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ScopeUpdateScope v5_4 = ((androidx.compose.ui.unit.Density) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_2 = ((androidx.compose.ui.unit.LayoutDirection) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_3 = ((androidx.compose.ui.platform.ViewConfiguration) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v15_1 = v14_1.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v1_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_1);
            if (v4_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_0.startReusableNode();
            if (!v4_0.getInserting()) {
                v4_0.useNode();
            } else {
                v4_0.createNode(v15_1);
            }
            v4_0.disableReusing();
            int v15_2 = androidx.compose.runtime.Updater.constructor-impl(v4_0);
            androidx.compose.runtime.Updater.set-impl(v15_2, v3_3, v14_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_2, v5_4, v14_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_2, v6_2, v14_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_2, v13_3, v14_1.getSetViewConfiguration());
            v4_0.enableReusing();
            v1_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_0)), v4_0, Integer.valueOf(0));
            v4_0.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.components.PageHeaderKt.PageHeader--jt2gSs(p28, "", 0, 0, v4_0, ((v11_3 & 14) | 48), 12);
            v4_0.startReplaceableGroup(-926801014);
            if (p29 == 0) {
                v2_11 = v12_2;
            } else {
                boolean v0_2 = (v11_3 >> 3);
                androidx.compose.ui.Modifier v2_14 = com.yunke.helper.compose.theme.AppDimensions.a;
                v2_11 = v12_2;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p29, v4_0, (v0_2 & 14)), 0, com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(androidx.compose.ui.Modifier.Companion, v10_0.getTopEnd()), 0, v2_14.Je(), v2_14.Me(), 0, 9, 0), v2_14.Le()), p30, v4_0, (v0_2 & 112)), 0, 0, 0, 0, v4_0, 56, 120);
            }
            v4_0.endReplaceableGroup();
            v4_0.endReplaceableGroup();
            v4_0.endNode();
            v4_0.endReplaceableGroup();
            v4_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v5_6 = v20;
        }
        androidx.compose.ui.graphics.painter.Painter v10_2 = v4_0.endRestartGroup();
        if (v10_2 != null) {
            v10_2.updateScope(new com.yunke.helper.compose.components.PageTitleBarKt$a(p28, p29, p30, v2_11, v5_6, p34, p35));
            return;
        } else {
            return;
        }
    }

    private static final void PageTitleBarPreview(androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.Composer v6 = p9.startRestartGroup(1289994371);
        if ((p10 == 0) && (v6.getSkipping())) {
            v6.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1289994371, p10, -1, "com.yunke.helper.compose.components.PageTitleBarPreview (PageTitleBar.kt:66)");
            }
            com.yunke.helper.compose.components.PageTitleBarKt.PageTitleBar-FJfuzF0("工具", 2131231935, com.yunke.helper.compose.components.PageTitleBarKt$b.a, 0, 0, v6, 390, 24);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_3 = v6.endRestartGroup();
        if (v9_3 != null) {
            v9_3.updateScope(new com.yunke.helper.compose.components.PageTitleBarKt$c(p10));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$PageTitleBarPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.compose.components.PageTitleBarKt.PageTitleBarPreview(p0, p1);
        return;
    }
}
