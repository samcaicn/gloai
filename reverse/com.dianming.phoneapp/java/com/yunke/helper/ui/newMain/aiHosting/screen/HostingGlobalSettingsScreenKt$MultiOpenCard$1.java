package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingGlobalSettingsScreenKt$MultiOpenCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic java.util.List a;

    HostingGlobalSettingsScreenKt$MultiOpenCard$1(java.util.List p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p62, androidx.compose.runtime.Composer p63, int p64)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p62, "$this$HostingCard");
        if (((p64 & 81) == 16) && (p63.getSkipping())) {
            p63.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1577660157, p64, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.MultiOpenCard.<anonymous> (HostingGlobalSettingsScreen.kt:572)");
            }
            androidx.compose.ui.platform.ViewConfiguration v5_2 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v25 = com.yunke.helper.compose.theme.AppDimensions.a;
            java.util.Iterator v1_5 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v5_2, v25.n(), 0, 2, 0);
            int v13_2 = this.a;
            p63.startReplaceableGroup(-483455358);
            int v15_2 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v26 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.runtime.Composer v6_14 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v15_2.getTop(), v26.getStart(), p63, 0);
            p63.startReplaceableGroup(-1323940314);
            int v8_13 = ((androidx.compose.ui.unit.Density) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_10 = ((androidx.compose.ui.unit.LayoutDirection) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_8 = ((androidx.compose.ui.platform.ViewConfiguration) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v27 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v14_6 = v27.getConstructor();
            java.util.Iterator v1_15 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_5);
            if (p63.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p63.startReusableNode();
            if (!p63.getInserting()) {
                p63.useNode();
            } else {
                p63.createNode(v14_6);
            }
            p63.disableReusing();
            int v14_7 = androidx.compose.runtime.Updater.constructor-impl(p63);
            androidx.compose.runtime.Updater.set-impl(v14_7, v6_14, v27.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_7, v8_13, v27.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_7, v9_10, v27.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_7, v10_8, v27.getSetViewConfiguration());
            p63.enableReusing();
            v1_15.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p63)), p63, Integer.valueOf(0));
            p63.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v6_0 = v26.getCenterVertically();
            com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel v2_0 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v5_2, 0, 1, 0), 0, v25.Q5(), 0, 0, 13, 0);
            p63.startReplaceableGroup(693286680);
            androidx.compose.runtime.Composer v6_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v15_2.getStart(), v6_0, p63, 48);
            p63.startReplaceableGroup(-1323940314);
            int v8_5 = ((androidx.compose.ui.unit.Density) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_3 = ((androidx.compose.ui.unit.LayoutDirection) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_2 = ((androidx.compose.ui.platform.ViewConfiguration) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_0 = v27.getConstructor();
            com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel v2_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_0);
            if (p63.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p63.startReusableNode();
            if (!p63.getInserting()) {
                p63.useNode();
            } else {
                p63.createNode(v11_0);
            }
            p63.disableReusing();
            int v11_1 = androidx.compose.runtime.Updater.constructor-impl(p63);
            androidx.compose.runtime.Updater.set-impl(v11_1, v6_1, v27.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_5, v27.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_3, v27.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v10_2, v27.getSetViewConfiguration());
            p63.enableReusing();
            v2_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p63)), p63, Integer.valueOf(0));
            p63.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v6_7 = v5_2;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.access$SectionTitle("多开托管", 0, p63, 6, 2);
            androidx.compose.ui.platform.ViewConfiguration v5_1 = v6_7;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v6_7, 1065353216, 0, 2, 0), p63, 0);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.access$ValueRowArrow(p63, 0);
            p63.endReplaceableGroup();
            p63.endNode();
            p63.endReplaceableGroup();
            p63.endReplaceableGroup();
            androidx.compose.ui.Modifier$Companion v29_1 = v5_1;
            java.util.List v32 = v13_2;
            androidx.compose.foundation.layout.Arrangement v58 = v15_2;
            androidx.compose.material3.TextKt.Text--4IGK_g("开启后数智员工将自动对多开App执行托管任务", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v5_1, 0, v25.y3(), 0, 0, 13, 0), com.yunke.helper.compose.theme.AppColors.a.X(), v25.z3(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p63, 3510, 0, 65520);
            boolean v0_2 = p63;
            java.util.Iterator v1_4 = v58.spacedBy-0680j_4(v25.v3());
            com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel v2_10 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v29_1, 0, v25.x3(), 0, 0, 13, 0), 0, 0, 0, v25.t3(), 7, 0);
            p63.startReplaceableGroup(-483455358);
            java.util.Iterator v1_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v1_4, v26.getStart(), p63, 6);
            p63.startReplaceableGroup(-1323940314);
            Integer v3_13 = ((androidx.compose.ui.unit.Density) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_7 = ((androidx.compose.ui.unit.LayoutDirection) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_7 = ((androidx.compose.ui.platform.ViewConfiguration) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v6_11 = v27.getConstructor();
            com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel v2_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_10);
            if (p63.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p63.startReusableNode();
            if (!p63.getInserting()) {
                p63.useNode();
            } else {
                p63.createNode(v6_11);
            }
            p63.disableReusing();
            androidx.compose.runtime.Composer v6_12 = androidx.compose.runtime.Updater.constructor-impl(p63);
            androidx.compose.runtime.Updater.set-impl(v6_12, v1_6, v27.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_12, v3_13, v27.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_12, v4_7, v27.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_12, v5_7, v27.getSetViewConfiguration());
            p63.enableReusing();
            v2_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v0_2)), v0_2, Integer.valueOf(0));
            p63.startReplaceableGroup(2058660585);
            p63.startReplaceableGroup(-1552402217);
            java.util.Iterator v1_14 = v32.iterator();
            while (v1_14.hasNext()) {
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.access$MultiOpenPlatformRow(((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenPlatformUiModel) v1_14.next()), p63, 0);
            }
            p63.endReplaceableGroup();
            p63.endReplaceableGroup();
            p63.endNode();
            p63.endReplaceableGroup();
            p63.endReplaceableGroup();
            p63.endReplaceableGroup();
            p63.endNode();
            p63.endReplaceableGroup();
            p63.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.layout.BoxScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
