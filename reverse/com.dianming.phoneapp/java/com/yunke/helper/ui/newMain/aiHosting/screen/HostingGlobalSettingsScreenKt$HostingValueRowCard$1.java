package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingGlobalSettingsScreenKt$HostingValueRowCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic String a;
    final synthetic int b;
    final synthetic String c;

    HostingGlobalSettingsScreenKt$HostingValueRowCard$1(String p1, int p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p58, androidx.compose.runtime.Composer p59, int p60)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p58, "$this$HostingCard");
        if (((p60 & 81) == 16) && (p59.getSkipping())) {
            p59.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(485109905, p60, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingValueRowCard.<anonymous> (HostingGlobalSettingsScreen.kt:286)");
            }
            int v2_10 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            androidx.compose.ui.Modifier$Companion v4_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v3_8 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_1, 0, 1, 0), v26.n(), v26.Q5());
            long v5_5 = this.a;
            int v9_2 = this.b;
            long v10_1 = this.c;
            p59.startReplaceableGroup(693286680);
            int v2_11 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v2_10, p59, 48);
            p59.startReplaceableGroup(-1323940314);
            int v7_15 = ((androidx.compose.ui.unit.Density) p59.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_6 = ((androidx.compose.ui.unit.LayoutDirection) p59.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_3 = ((androidx.compose.ui.platform.ViewConfiguration) p59.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_3 = v12_2.getConstructor();
            long v3_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_8);
            if (p59.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p59.startReusableNode();
            if (!p59.getInserting()) {
                p59.useNode();
            } else {
                p59.createNode(v13_3);
            }
            p59.disableReusing();
            int v13_4 = androidx.compose.runtime.Updater.constructor-impl(p59);
            androidx.compose.runtime.Updater.set-impl(v13_4, v2_11, v12_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_4, v7_15, v12_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_4, v8_6, v12_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_4, v11_3, v12_2.getSetViewConfiguration());
            p59.enableReusing();
            v3_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p59)), p59, Integer.valueOf(0));
            p59.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.access$SectionTitle(v5_5, 0, p59, (v9_2 & 14), 2);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v4_1, 1065353216, 0, 2, 0), p59, 0);
            int v2_4 = com.yunke.helper.compose.theme.AppColors.a.s0();
            long v5_1 = v26.S5();
            androidx.compose.ui.text.TextStyle v21 = new androidx.compose.ui.text.TextStyle;
            v21(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0);
            boolean v0_1 = v4_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(v10_1, 0, v2_4, v5_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21, p59, (((v9_2 >> 3) & 14) | 3456), 0, 65522);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_1, v26.S6()), p59, 6);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.access$ValueRowArrow(p59, 0);
            p59.endReplaceableGroup();
            p59.endNode();
            p59.endReplaceableGroup();
            p59.endReplaceableGroup();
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
