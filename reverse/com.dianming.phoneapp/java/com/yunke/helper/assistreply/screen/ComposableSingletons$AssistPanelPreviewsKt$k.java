package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistPanelPreviewsKt$k extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$k a;

    static ComposableSingletons$AssistPanelPreviewsKt$k()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$k.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$k();
        return;
    }

    ComposableSingletons$AssistPanelPreviewsKt$k()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p18, int p19)
    {
        if (((p19 & 11) == 2) && (p18.getSkipping())) {
            p18.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(754394948, p19, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.lambda-7.<anonymous> (AssistPanelPreviews.kt:215)");
            }
            boolean v0_5 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.ui.Modifier.Companion, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4621537642612260864)), 0, 0, 13, 0);
            p18.startReplaceableGroup(-483455358);
            int v1_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), p18, 0);
            p18.startReplaceableGroup(-1323940314);
            int v2_8 = ((androidx.compose.ui.unit.Density) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_3 = ((androidx.compose.ui.unit.LayoutDirection) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v5_3 = ((androidx.compose.ui.platform.ViewConfiguration) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v8_3 = v6_1.getConstructor();
            boolean v0_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_5);
            if (p18.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p18.startReusableNode();
            if (!p18.getInserting()) {
                p18.useNode();
            } else {
                p18.createNode(v8_3);
            }
            p18.disableReusing();
            int v8_4 = androidx.compose.runtime.Updater.constructor-impl(p18);
            androidx.compose.runtime.Updater.set-impl(v8_4, v1_7, v6_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_4, v2_8, v6_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_4, v4_3, v6_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_4, v5_3, v6_1.getSetViewConfiguration());
            p18.enableReusing();
            v0_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p18)), p18, Integer.valueOf(0));
            p18.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.suggestion$default("s6", "你们和同行最大的优势是什么？", "和同行比，我们最大的优势是真正让销售少做重复工作、多签单。", com.yunke.helper.assistreply.timeline.SuggestionStatus.c, 0, com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.access$getMatchRows8$p(), 16, 0), 0, 1, com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.access$getNoOp$p(), 0, 0, 0, p18, 3504, 112);
            p18.endReplaceableGroup();
            p18.endNode();
            p18.endReplaceableGroup();
            p18.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
