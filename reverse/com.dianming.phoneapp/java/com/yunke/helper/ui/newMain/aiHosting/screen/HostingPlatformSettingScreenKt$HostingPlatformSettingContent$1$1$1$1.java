package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingPlatformSettingScreenKt$HostingPlatformSettingContent$1$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState a;
    final synthetic kotlin.jvm.functions.Function2 b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic int d;

    HostingPlatformSettingScreenKt$HostingPlatformSettingContent$1$1$1$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState p1, kotlin.jvm.functions.Function2 p2, kotlin.jvm.functions.Function1 p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-819245940, p64, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HostingPlatformSettingScreen.kt:180)");
            }
            kotlin.jvm.functions.Function1 v6_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            float v2_11 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_1, 0, 1, 0), v26.q5(), 0, 2, 0);
            int v3_7 = this.a;
            int v4_6 = this.b;
            kotlin.jvm.functions.Function2 v5_6 = this.c;
            int v13_1 = this.d;
            p63.startReplaceableGroup(-483455358);
            int v7_10 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), p63, 0);
            p63.startReplaceableGroup(-1323940314);
            androidx.compose.ui.text.font.FontWeight v8_9 = ((androidx.compose.ui.unit.Density) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v10_4 = ((androidx.compose.ui.unit.LayoutDirection) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_3 = ((androidx.compose.ui.platform.ViewConfiguration) p63.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v14_2 = v12_1.getConstructor();
            float v2_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_11);
            if (p63.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p63.startReusableNode();
            if (!p63.getInserting()) {
                p63.useNode();
            } else {
                p63.createNode(v14_2);
            }
            p63.disableReusing();
            long v14_3 = androidx.compose.runtime.Updater.constructor-impl(p63);
            androidx.compose.runtime.Updater.set-impl(v14_3, v7_10, v12_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_3, v8_9, v12_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_3, v10_4, v12_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_3, v11_3, v12_1.getSetViewConfiguration());
            p63.enableReusing();
            v2_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p63)), p63, Integer.valueOf(0));
            p63.startReplaceableGroup(2058660585);
            long v14_0 = com.yunke.helper.compose.theme.AppColors.a.O3();
            int v16_0 = v26.R5();
            float v2_2 = v3_7;
            int v18_0 = v4_6;
            int v3_1 = v14_0;
            long v14_1 = v26.Q6();
            int v19_0 = androidx.compose.ui.text.font.FontWeight.Companion.getMedium();
            androidx.compose.ui.text.TextStyle v21 = new androidx.compose.ui.text.TextStyle;
            v21(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0);
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState v28_1 = v2_2;
            int v29 = v13_1;
            kotlin.jvm.functions.Function1 v58 = v5_6;
            kotlin.jvm.functions.Function2 v57 = v18_0;
            boolean v0_1 = v6_1;
            androidx.compose.material3.TextKt.Text--4IGK_g("回复平台顺序", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v6_1, 0, v26.r5(), 0, 0, 13, 0), v3_1, v16_0, 0, v19_0, 0, 0, 0, 0, v14_1, 0, 0, 0, 0, 0, v21, p63, 200118, 6, 64464);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_1, v26.K5()), p63, 6);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.access$PlatformDragList(v28_1.k(), v57, v58, p63, ((((v29 >> 3) & 112) | 8) | ((v29 >> 6) & 896)));
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_1, v26.p5()), p63, 6);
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
