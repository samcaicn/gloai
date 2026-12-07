package com.yunke.helper.compose.components;
public final class ButtonsKt {

    public static final void StartBtn(String p30, kotlin.jvm.functions.Function0 p31, androidx.compose.ui.Modifier p32, androidx.compose.runtime.Composer p33, int p34, int p35)
    {
        long v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "text");
        androidx.compose.ui.Modifier v3_2 = p33.startRestartGroup(-834150894);
        if ((p35 & 1) == 0) {
            if ((p34 & 14) != 0) {
                v4_1 = p34;
            } else {
                long v4_3;
                if (!v3_2.changed(p30)) {
                    v4_3 = 2;
                } else {
                    v4_3 = 4;
                }
                v4_1 = (v4_3 | p34);
            }
        } else {
            v4_1 = (p34 | 6);
        }
        int v6_4;
        androidx.compose.ui.Modifier v5_0 = (p35 & 2);
        if (v5_0 == null) {
            if ((p34 & 112) != 0) {
                v6_4 = p31;
            } else {
                int v7_8;
                v6_4 = p31;
                if (!v3_2.changedInstance(p31)) {
                    v7_8 = 16;
                } else {
                    v7_8 = 32;
                }
                v4_1 |= v7_8;
            }
        } else {
            v4_1 |= 48;
        }
        int v8_13;
        int v7_9 = (p35 & 4);
        if (v7_9 == 0) {
            if ((p34 & 896) != 0) {
                v8_13 = p32;
            } else {
                long v9_10;
                v8_13 = p32;
                if (!v3_2.changed(p32)) {
                    v9_10 = 128;
                } else {
                    v9_10 = 256;
                }
                v4_1 |= v9_10;
            }
        } else {
            v4_1 |= 384;
        }
        if (((v4_1 & 731) == 146) && (v3_2.getSkipping())) {
            v3_2.skipToGroupEnd();
            androidx.compose.ui.Modifier v21_0 = v3_2;
            kotlin.jvm.functions.Function0 v2_4 = v6_4;
            androidx.compose.ui.Modifier v3_0 = v8_13;
        } else {
            int v12_3;
            if (v5_0 == null) {
                v12_3 = v6_4;
            } else {
                v12_3 = com.yunke.helper.compose.components.ButtonsKt$a.a;
            }
            androidx.compose.ui.Modifier v5_3;
            if (v7_9 == 0) {
                v5_3 = v8_13;
            } else {
                v5_3 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-834150894, v4_1, -1, "com.yunke.helper.compose.components.StartBtn (Buttons.kt:22)");
            }
            kotlin.jvm.functions.Function0 v2_6 = com.yunke.helper.compose.theme.AppColors.a;
            int v6_0 = com.yunke.helper.compose.theme.AppDimensions.a;
            kotlin.jvm.functions.Function0 v25_1 = v12_3;
            int v7_2 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.SizeKt.wrapContentHeight$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v5_3, 0, 1, 0), 0, 0, 3, 0), androidx.compose.ui.graphics.Brush$Companion.linearGradient-mHitzGk$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v2_6.I0()), androidx.compose.ui.graphics.Color.box-impl(v2_6.F3())})), androidx.compose.ui.geometry.OffsetKt.Offset(0, 0), androidx.compose.ui.geometry.OffsetKt.Offset(1148846080, 0), 0, 8, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v6_0.hf()), 0, 4, 0), 0, 0, 0, v12_3, 7, 0), v6_0.Xe());
            int v8_3 = androidx.compose.ui.Alignment.Companion.getCenter();
            v3_2.startReplaceableGroup(733328855);
            int v8_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v8_3, 0, v3_2, 6);
            v3_2.startReplaceableGroup(-1323940314);
            long v9_6 = ((androidx.compose.ui.unit.Density) v3_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v10_3 = ((androidx.compose.ui.unit.LayoutDirection) v3_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_3 = ((androidx.compose.ui.platform.ViewConfiguration) v3_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v13_1 = v12_0.getConstructor();
            int v7_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_2);
            if (v3_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_2.startReusableNode();
            if (!v3_2.getInserting()) {
                v3_2.useNode();
            } else {
                v3_2.createNode(v13_1);
            }
            v3_2.disableReusing();
            long v13_2 = androidx.compose.runtime.Updater.constructor-impl(v3_2);
            androidx.compose.runtime.Updater.set-impl(v13_2, v8_4, v12_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_2, v9_6, v12_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_2, v10_3, v12_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_2, v11_3, v12_0.getSetViewConfiguration());
            v3_2.enableReusing();
            v7_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_2)), v3_2, Integer.valueOf(0));
            v3_2.startReplaceableGroup(2058660585);
            v21_0 = v3_2;
            androidx.compose.ui.Modifier v26_1 = v5_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(p30, 0, v2_6.G0(), v6_0.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21_0, ((v4_1 & 14) | 3456), 0, 131058);
            v21_0.endReplaceableGroup();
            v21_0.endNode();
            v21_0.endReplaceableGroup();
            v21_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v2_4 = v25_1;
            v3_0 = v26_1;
        }
        int v6_5 = v21_0.endRestartGroup();
        if (v6_5 != 0) {
            v6_5.updateScope(new com.yunke.helper.compose.components.ButtonsKt$b(p30, v2_4, v3_0, p34, p35));
            return;
        } else {
            return;
        }
    }

    public static final void showBtn(androidx.compose.runtime.Composer p7, int p8)
    {
        androidx.compose.runtime.Composer v4 = p7.startRestartGroup(1872728993);
        if ((p8 == 0) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1872728993, p8, -1, "com.yunke.helper.compose.components.showBtn (Buttons.kt:46)");
            }
            com.yunke.helper.compose.components.ButtonsKt.StartBtn("开始执行", com.yunke.helper.compose.components.ButtonsKt$c.a, 0, v4, 54, 4);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v7_3 = v4.endRestartGroup();
        if (v7_3 != null) {
            v7_3.updateScope(new com.yunke.helper.compose.components.ButtonsKt$d(p8));
            return;
        } else {
            return;
        }
    }
}
