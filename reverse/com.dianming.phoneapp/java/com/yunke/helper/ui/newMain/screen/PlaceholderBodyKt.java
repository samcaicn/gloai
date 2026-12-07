package com.yunke.helper.ui.newMain.screen;
public final class PlaceholderBodyKt {

    public static final void PlaceholderBody(String p38, androidx.compose.runtime.Composer p39, int p40)
    {
        int v3_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "title");
        String v2_10 = p39.startRestartGroup(-1325604349);
        if ((p40 & 14) != 0) {
            v3_0 = p40;
        } else {
            int v3_2;
            if (!v2_10.changed(p38)) {
                v3_2 = 2;
            } else {
                v3_2 = 4;
            }
            v3_0 = (p40 | v3_2);
        }
        if (((v3_0 & 11) == 2) && (v2_10.getSkipping())) {
            v2_10.skipToGroupEnd();
            com.yunke.helper.ui.newMain.screen.PlaceholderBodyKt$PlaceholderBody$2 v21_1 = v2_10;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1325604349, v3_0, -1, "com.yunke.helper.ui.newMain.screen.PlaceholderBody (PlaceholderBody.kt:19)");
            }
            boolean v1_6 = androidx.compose.ui.Modifier.Companion;
            int v25_1 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.ui.platform.ViewConfiguration v7_6 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_6, 0, 1, 0), v25_1.Q3(), 0, 2, 0);
            v2_10.startReplaceableGroup(-483455358);
            int v26_1 = androidx.compose.ui.Alignment.Companion;
            int v8_16 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v26_1.getStart(), v2_10, 0);
            v2_10.startReplaceableGroup(-1323940314);
            long v11_7 = ((androidx.compose.ui.unit.Density) v2_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_6 = ((androidx.compose.ui.unit.LayoutDirection) v2_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_6 = ((androidx.compose.ui.platform.ViewConfiguration) v2_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v27 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v14_3 = v27.getConstructor();
            androidx.compose.ui.platform.ViewConfiguration v7_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_6);
            if (v2_10.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_10.startReusableNode();
            if (!v2_10.getInserting()) {
                v2_10.useNode();
            } else {
                v2_10.createNode(v14_3);
            }
            v2_10.disableReusing();
            int v14_4 = androidx.compose.runtime.Updater.constructor-impl(v2_10);
            androidx.compose.runtime.Updater.set-impl(v14_4, v8_16, v27.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_4, v11_7, v27.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_4, v12_6, v27.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_4, v13_6, v27.getSetViewConfiguration());
            v2_10.enableReusing();
            v7_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_10)), v2_10, Integer.valueOf(0));
            v2_10.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppDimensions v28 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_6, v28.yf()), v2_10, 6);
            com.yunke.helper.ui.newMain.screen.PlaceholderBodyKt$PlaceholderBody$2 v21_0 = v2_10;
            int v32 = 2058660585;
            int v34 = -1323940314;
            int v36 = 0;
            androidx.compose.runtime.ScopeUpdateScope v37 = v1_6;
            androidx.compose.material.TextKt.Text--4IGK_g(p38, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(v1_6, v28.Xe(), v28.Se()), v25_1.O3(), v28.Cg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21_0, ((v3_0 & 14) | 3504), 0, 131056);
            boolean v1_2 = v21_0;
            String v2_3 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v37, 0, 1, 0), v28.yf());
            int v3_4 = v26_1.getCenter();
            v1_2.startReplaceableGroup(733328855);
            int v3_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_4, 0, v1_2, 6);
            v1_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v5_5 = ((androidx.compose.ui.unit.Density) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v6_3 = ((androidx.compose.ui.unit.LayoutDirection) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v7_4 = ((androidx.compose.ui.platform.ViewConfiguration) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_9 = v27.getConstructor();
            String v2_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_3);
            if (v1_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_2.startReusableNode();
            if (!v1_2.getInserting()) {
                v1_2.useNode();
            } else {
                v1_2.createNode(v8_9);
            }
            v1_2.disableReusing();
            int v8_10 = androidx.compose.runtime.Updater.constructor-impl(v1_2);
            androidx.compose.runtime.Updater.set-impl(v8_10, v3_5, v27.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_10, v5_5, v27.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_10, v6_3, v27.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_10, v7_4, v27.getSetViewConfiguration());
            v1_2.enableReusing();
            v2_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_2)), v1_2, Integer.valueOf(0));
            v1_2.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.screen.PlaceholderBodyKt$PlaceholderBody$2 v23_1 = v1_2;
            androidx.compose.material.TextKt.Text--4IGK_g("页面改版开发中", 0, v25_1.J3(), v28.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v23_1, 3462, 0, 131058);
            v21_1 = v23_1;
            v21_1.endReplaceableGroup();
            v21_1.endNode();
            v21_1.endReplaceableGroup();
            v21_1.endReplaceableGroup();
            v21_1.endReplaceableGroup();
            v21_1.endNode();
            v21_1.endReplaceableGroup();
            v21_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_4 = v21_1.endRestartGroup();
        if (v1_4) {
            v1_4.updateScope(new com.yunke.helper.ui.newMain.screen.PlaceholderBodyKt$PlaceholderBody$2(p38, p40));
            return;
        } else {
            return;
        }
    }
}
