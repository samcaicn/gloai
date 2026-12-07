package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingEmployeeEditScreenKt$InfoCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState a;
    final synthetic kotlin.jvm.functions.Function1 b;

    HostingEmployeeEditScreenKt$InfoCard$1(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p12, androidx.compose.runtime.Composer p13, int p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "$this$HostingCard");
        if (((p14 & 81) == 16) && (p13.getSkipping())) {
            p13.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-857471144, p14, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.InfoCard.<anonymous> (HostingEmployeeEditScreen.kt:317)");
            }
            boolean v12_6 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppDimensions.a.n(), 0, 2, 0);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v14_3 = this.a;
            kotlin.jvm.functions.Function1 v6 = this.b;
            p13.startReplaceableGroup(-483455358);
            String v0_8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), p13, 0);
            p13.startReplaceableGroup(-1323940314);
            int v1_8 = ((androidx.compose.ui.unit.Density) p13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            String v3_3 = ((androidx.compose.ui.unit.LayoutDirection) p13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            String v4_3 = ((androidx.compose.ui.platform.ViewConfiguration) p13.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            boolean v5_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v7_1 = v5_1.getConstructor();
            boolean v12_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_6);
            if (p13.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p13.startReusableNode();
            if (!p13.getInserting()) {
                p13.useNode();
            } else {
                p13.createNode(v7_1);
            }
            p13.disableReusing();
            int v7_2 = androidx.compose.runtime.Updater.constructor-impl(p13);
            androidx.compose.runtime.Updater.set-impl(v7_2, v0_8, v5_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_2, v1_8, v5_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_2, v3_3, v5_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_2, v4_3, v5_1.getSetViewConfiguration());
            p13.enableReusing();
            v12_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p13)), p13, Integer.valueOf(0));
            p13.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.access$EditFieldRow-CBfj69M("姓名", 1, (v14_3.s() ^ 1), v14_3.w(), "请输入姓名", v14_3.s(), v6, 0, p13, 1597494, 128);
            p13.endReplaceableGroup();
            p13.endNode();
            p13.endReplaceableGroup();
            p13.endReplaceableGroup();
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
