package com.yunke.helper.compose.components;
public final class PageHeaderKt {
    private static final androidx.compose.ui.graphics.Brush PageSubtitleBrush;
    private static final androidx.compose.ui.graphics.Brush PageTitleBrush;

    static PageHeaderKt()
    {
        androidx.compose.ui.graphics.Brush v0_0 = androidx.compose.ui.graphics.Brush.Companion;
        com.yunke.helper.compose.theme.AppColors v7 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.compose.components.PageHeaderKt.PageTitleBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.X3()), androidx.compose.ui.graphics.Color.box-impl(v7.A3())})), 0, 0, 0, 14, 0);
        com.yunke.helper.compose.components.PageHeaderKt.PageSubtitleBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.K0()), androidx.compose.ui.graphics.Color.box-impl(v7.J0())})), 0, 0, 0, 14, 0);
        return;
    }

    public static final void PageHeader--jt2gSs(String p93, String p94, androidx.compose.ui.Modifier p95, float p96, androidx.compose.runtime.Composer p97, int p98, int p99)
    {
        int v5_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p93, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p94, "subtitle");
        float v4_0 = p97.startRestartGroup(627840764);
        if ((p99 & 1) == 0) {
            if ((p98 & 14) != 0) {
                v5_2 = p98;
            } else {
                int v5_4;
                if (!v4_0.changed(p93)) {
                    v5_4 = 2;
                } else {
                    v5_4 = 4;
                }
                v5_2 = (v5_4 | p98);
            }
        } else {
            v5_2 = (p98 | 6);
        }
        if ((p99 & 2) == 0) {
            if ((p98 & 112) == 0) {
                int v6_5;
                if (!v4_0.changed(p94)) {
                    v6_5 = 16;
                } else {
                    v6_5 = 32;
                }
                v5_2 |= v6_5;
            }
        } else {
            v5_2 |= 48;
        }
        int v7_6;
        int v6_7 = (p99 & 4);
        if (v6_7 == 0) {
            if ((p98 & 896) != 0) {
                v7_6 = p95;
            } else {
                int v8_13;
                v7_6 = p95;
                if (!v4_0.changed(p95)) {
                    v8_13 = 128;
                } else {
                    v8_13 = 256;
                }
                v5_2 |= v8_13;
            }
        } else {
            v5_2 |= 384;
        }
        long v9_10;
        int v8_14 = (p99 & 8);
        if (v8_14 == 0) {
            if ((p98 & 7168) != 0) {
                v9_10 = p96;
            } else {
                int v10_5;
                v9_10 = p96;
                if (!v4_0.changed(p96)) {
                    v10_5 = 1024;
                } else {
                    v10_5 = 2048;
                }
                v5_2 |= v10_5;
            }
        } else {
            v5_2 |= 3072;
        }
        if (((v5_2 & 5851) == 1170) && (v4_0.getSkipping())) {
            v4_0.skipToGroupEnd();
            String v21_1 = v4_0;
            int v3_6 = v7_6;
            float v4_3 = v9_10;
        } else {
            int v6_8;
            if (v6_7 == 0) {
                v6_8 = v7_6;
            } else {
                v6_8 = androidx.compose.ui.Modifier.Companion;
            }
            float v25;
            if (v8_14 == 0) {
                v25 = v9_10;
            } else {
                v25 = com.yunke.helper.compose.theme.AppDimensions.a.He();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(627840764, v5_2, -1, "com.yunke.helper.compose.components.PageHeader (PageHeader.kt:39)");
            }
            long v13_0;
            long v9_11 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_8, 0, 1, 0);
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v10_8 = v26.Ie();
            int v11_7 = v26.Je();
            if (p94.length() != 0) {
                v13_0 = v25;
            } else {
                v13_0 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 0));
            }
            int v3_2 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v9_11, v10_8, v11_7, 0, v13_0, 4, 0);
            v4_0.startReplaceableGroup(-483455358);
            int v8_3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v4_0, 0);
            v4_0.startReplaceableGroup(-1323940314);
            long v9_5 = ((androidx.compose.ui.unit.Density) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_2 = ((androidx.compose.ui.unit.LayoutDirection) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v13_1 = v12_1.getConstructor();
            int v3_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_2);
            if (v4_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_0.startReusableNode();
            if (!v4_0.getInserting()) {
                v4_0.useNode();
            } else {
                v4_0.createNode(v13_1);
            }
            v4_0.disableReusing();
            long v13_2 = androidx.compose.runtime.Updater.constructor-impl(v4_0);
            androidx.compose.runtime.Updater.set-impl(v13_2, v8_3, v12_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_2, v9_5, v12_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_2, v10_2, v12_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_2, v11_2, v12_1.getSetViewConfiguration());
            v4_0.enableReusing();
            v3_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_0)), v4_0, Integer.valueOf(0));
            v4_0.startReplaceableGroup(2058660585);
            androidx.compose.ui.text.font.FontWeight$Companion v59 = androidx.compose.ui.text.font.FontWeight.Companion;
            String v21_0 = v4_0;
            int v28_1 = v5_2;
            int v27_2 = v6_8;
            androidx.compose.material.TextKt.Text--4IGK_g(p93, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.compose.components.PageHeaderKt.PageTitleBrush, 0, v26.Fg(), v59.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554418, 0), v21_0, (v5_2 & 14), 0, 65534);
            boolean v0_1 = v21_0;
            v0_1.startReplaceableGroup(-1759853099);
            if (p94.length() <= 0) {
                v21_1 = v0_1;
            } else {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, v26.Ke()), v0_1, 6);
                v21_1 = v0_1;
                androidx.compose.material.TextKt.Text--4IGK_g(p94, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.compose.components.PageHeaderKt.PageSubtitleBrush, 0, v26.yg(), v59.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554418, 0), v21_1, ((v28_1 >> 3) & 14), 0, 65534);
            }
            v21_1.endReplaceableGroup();
            v21_1.endReplaceableGroup();
            v21_1.endNode();
            v21_1.endReplaceableGroup();
            v21_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_3 = v25;
            v3_6 = v27_2;
        }
        int v7_4 = v21_1.endRestartGroup();
        if (v7_4 != 0) {
            v7_4.updateScope(new com.yunke.helper.compose.components.PageHeaderKt$a(p93, p94, v3_6, v4_3, p98, p99));
            return;
        } else {
            return;
        }
    }

    private static final void PageHeaderPreview(androidx.compose.runtime.Composer p8, int p9)
    {
        androidx.compose.runtime.Composer v5 = p8.startRestartGroup(-1801731517);
        if ((p9 == 0) && (v5.getSkipping())) {
            v5.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1801731517, p9, -1, "com.yunke.helper.compose.components.PageHeaderPreview (PageHeader.kt:82)");
            }
            com.yunke.helper.compose.components.PageHeaderKt.PageHeader--jt2gSs("任务", "安排今天的任务，回顾今天的执行", 0, 0, v5, 54, 12);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v8_3 = v5.endRestartGroup();
        if (v8_3 != null) {
            v8_3.updateScope(new com.yunke.helper.compose.components.PageHeaderKt$b(p9));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$PageHeaderPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.compose.components.PageHeaderKt.PageHeaderPreview(p0, p1);
        return;
    }
}
