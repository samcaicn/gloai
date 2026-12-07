package com.yunke.helper.ui.newMain.aiHosting.screen;
final class ComposableSingletons$HostingLogSectionKt$lambda-2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt$lambda-2$1 a;

    static ComposableSingletons$HostingLogSectionKt$lambda-2$1()
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt$lambda-2$1.a = new com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt$lambda-2$1();
        return;
    }

    ComposableSingletons$HostingLogSectionKt$lambda-2$1()
    {
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p26, androidx.compose.runtime.Composer p27, int p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "$this$item");
        if (((p28 & 81) == 16) && (p27.getSkipping())) {
            p27.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1781473253, p28, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt.lambda-2.<anonymous> (HostingLogSection.kt:240)");
            }
            androidx.compose.ui.Modifier$Companion v10 = androidx.compose.ui.Modifier.Companion;
            int v11_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v0_12 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v10, 0, 1, 0), v11_1.w1(), 0, 2, 0), com.yunke.helper.compose.theme.AppColors.a.G0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(0, 0, v11_1.v1(), v11_1.v1(), 3, 0)), v11_1.F1());
            int v1_17 = androidx.compose.ui.Alignment.Companion;
            long v2_17 = v1_17.getCenter();
            p27.startReplaceableGroup(733328855);
            long v2_18 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_17, 0, p27, 6);
            p27.startReplaceableGroup(-1323940314);
            int v5_8 = ((androidx.compose.ui.unit.Density) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_5 = ((androidx.compose.ui.unit.LayoutDirection) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_5 = ((androidx.compose.ui.platform.ViewConfiguration) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v9_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v13_5 = v9_2.getConstructor();
            boolean v0_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_12);
            if (p27.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p27.startReusableNode();
            if (!p27.getInserting()) {
                p27.useNode();
            } else {
                p27.createNode(v13_5);
            }
            p27.disableReusing();
            long v13_6 = androidx.compose.runtime.Updater.constructor-impl(p27);
            androidx.compose.runtime.Updater.set-impl(v13_6, v2_18, v9_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_6, v5_8, v9_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_6, v6_5, v9_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_6, v8_5, v9_2.getSetViewConfiguration());
            p27.enableReusing();
            v0_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p27)), p27, Integer.valueOf(0));
            p27.startReplaceableGroup(2058660585);
            int v1_0 = v1_17.getCenterHorizontally();
            p27.startReplaceableGroup(-483455358);
            int v1_1 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v1_0, p27, 48);
            p27.startReplaceableGroup(-1323940314);
            long v2_9 = ((androidx.compose.ui.unit.Density) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v4_2 = ((androidx.compose.ui.unit.LayoutDirection) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v5_4 = ((androidx.compose.ui.platform.ViewConfiguration) p27.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_0 = v9_2.getConstructor();
            int v8_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10);
            if (p27.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p27.startReusableNode();
            if (!p27.getInserting()) {
                p27.useNode();
            } else {
                p27.createNode(v6_0);
            }
            p27.disableReusing();
            int v6_1 = androidx.compose.runtime.Updater.constructor-impl(p27);
            androidx.compose.runtime.Updater.set-impl(v6_1, v1_1, v9_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_1, v2_9, v9_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_1, v4_2, v9_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_1, v5_4, v9_2.getSetViewConfiguration());
            p27.enableReusing();
            v8_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p27)), p27, Integer.valueOf(0));
            p27.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231285, p27, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v10, v11_1.H1(), v11_1.G1()), 0, 0, 0, 0, p27, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v10, v11_1.c8()), p27, 6);
            androidx.compose.material.TextKt.Text--4IGK_g("您当前暂无工作日志～", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$getLogEmptyTextStyle$p(), p27, 6, 1572864, 65534);
            p27.endReplaceableGroup();
            p27.endNode();
            p27.endReplaceableGroup();
            p27.endReplaceableGroup();
            p27.endReplaceableGroup();
            p27.endNode();
            p27.endReplaceableGroup();
            p27.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
