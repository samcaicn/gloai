package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistPanelPreviewsKt$h extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$h a;

    static ComposableSingletons$AssistPanelPreviewsKt$h()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$h.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$h();
        return;
    }

    ComposableSingletons$AssistPanelPreviewsKt$h()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p14, int p15)
    {
        if (((p15 & 11) == 2) && (p14.getSkipping())) {
            p14.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1018490115, p15, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.lambda-4.<anonymous> (AssistPanelPreviews.kt:158)");
            }
            androidx.compose.ui.Modifier v15_1 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Alignment v0_5 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v15_1, androidx.compose.ui.unit.Dp.constructor-impl(1111228416));
            p14.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v3_1 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.foundation.layout.BoxScopeInstance v4_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_1.getTopStart(), 0, p14, 0);
            p14.startReplaceableGroup(-1323940314);
            int v7_6 = ((androidx.compose.ui.unit.Density) p14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_7 = ((androidx.compose.ui.unit.LayoutDirection) p14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_5 = ((androidx.compose.ui.platform.ViewConfiguration) p14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            float v10_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_4 = v10_1.getConstructor();
            androidx.compose.ui.Alignment v0_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_5);
            if (p14.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p14.startReusableNode();
            if (!p14.getInserting()) {
                p14.useNode();
            } else {
                p14.createNode(v11_4);
            }
            p14.disableReusing();
            int v11_5 = androidx.compose.runtime.Updater.constructor-impl(p14);
            androidx.compose.runtime.Updater.set-impl(v11_5, v4_1, v10_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_5, v7_6, v10_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_5, v8_7, v10_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_5, v9_5, v10_1.getSetViewConfiguration());
            p14.enableReusing();
            v0_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p14)), p14, Integer.valueOf(0));
            p14.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.BoxScopeInstance v4_7 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.AssistPanelHeader(0, 0, p14, 6, 2);
            kotlin.jvm.functions.Function3 v1_1 = androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v4_7.align(v15_1, v3_1.getBottomCenter()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 64)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)));
            p14.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v2_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_1.getTopStart(), 0, p14, 0);
            p14.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v6_2 = ((androidx.compose.ui.unit.Density) p14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_2 = ((androidx.compose.ui.unit.LayoutDirection) p14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_3 = ((androidx.compose.ui.platform.ViewConfiguration) p14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_0 = v10_1.getConstructor();
            kotlin.jvm.functions.Function3 v1_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_1);
            if (p14.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p14.startReusableNode();
            if (!p14.getInserting()) {
                p14.useNode();
            } else {
                p14.createNode(v9_0);
            }
            p14.disableReusing();
            int v9_1 = androidx.compose.runtime.Updater.constructor-impl(p14);
            androidx.compose.runtime.Updater.set-impl(v9_1, v2_1, v10_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v6_2, v10_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v7_2, v10_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v8_3, v10_1.getSetViewConfiguration());
            p14.enableReusing();
            v1_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p14)), p14, Integer.valueOf(0));
            p14.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.HandleBar(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v4_7.align(v15_1, v3_1.getBottomCenter()), 0, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)), 7, 0), p14, 0, 0);
            p14.endReplaceableGroup();
            p14.endNode();
            p14.endReplaceableGroup();
            p14.endReplaceableGroup();
            p14.endReplaceableGroup();
            p14.endNode();
            p14.endReplaceableGroup();
            p14.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
