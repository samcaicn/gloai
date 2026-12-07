package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistPanelPreviewsKt$f extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$f a;

    static ComposableSingletons$AssistPanelPreviewsKt$f()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$f.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$f();
        return;
    }

    ComposableSingletons$AssistPanelPreviewsKt$f()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p22, int p23)
    {
        if (((p23 & 11) == 2) && (p22.getSkipping())) {
            p22.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(25444566, p23, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.lambda-2.<anonymous> (AssistPanelPreviews.kt:120)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.AssistPanelHeader(0, 0, p22, 6, 2);
            androidx.compose.ui.Modifier$Companion v11 = androidx.compose.ui.Modifier.Companion;
            int v1_5 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v11, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 0, 2, 0);
            p22.startReplaceableGroup(-483455358);
            int v2_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), p22, 0);
            p22.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function1 v3_10 = ((androidx.compose.ui.unit.Density) p22.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_5 = ((androidx.compose.ui.unit.LayoutDirection) p22.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v5_3 = ((androidx.compose.ui.platform.ViewConfiguration) p22.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v8_1 = v6_1.getConstructor();
            int v1_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_5);
            if (p22.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p22.startReusableNode();
            if (!p22.getInserting()) {
                p22.useNode();
            } else {
                p22.createNode(v8_1);
            }
            p22.disableReusing();
            int v8_2 = androidx.compose.runtime.Updater.constructor-impl(p22);
            androidx.compose.runtime.Updater.set-impl(v8_2, v2_5, v6_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_2, v3_10, v6_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_2, v4_5, v6_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_2, v5_3, v6_1.getSetViewConfiguration());
            p22.enableReusing();
            v1_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p22)), p22, Integer.valueOf(0));
            p22.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.suggestion$default("s3", "你们这个价格太贵了？你先给我来个两人的报价方案", "两人方案的价格需要根据您选择的年限和功能模块来定。我们这边有不同配置档位，基础版和高级版功", com.yunke.helper.assistreply.timeline.SuggestionStatus.b, 0, 0, 48, 0), 2, 1, com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.access$getNoOp$p(), 0, 0, 0, p22, 3504, 112);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v11, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), p22, 6);
            p22.endReplaceableGroup();
            p22.endNode();
            p22.endReplaceableGroup();
            p22.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
