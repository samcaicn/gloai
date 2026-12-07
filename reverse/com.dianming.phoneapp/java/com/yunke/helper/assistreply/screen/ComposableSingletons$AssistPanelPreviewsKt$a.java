package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistPanelPreviewsKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$a a;

    static ComposableSingletons$AssistPanelPreviewsKt$a()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$a.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$a();
        return;
    }

    ComposableSingletons$AssistPanelPreviewsKt$a()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-303317017, p23, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.lambda-1.<anonymous> (AssistPanelPreviews.kt:99)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.AssistPanelHeader(0, 0, p22, 6, 2);
            androidx.compose.ui.Modifier$Companion v11 = androidx.compose.ui.Modifier.Companion;
            int v1_7 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v11, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 0, 2, 0);
            p22.startReplaceableGroup(-483455358);
            int v2_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), p22, 0);
            p22.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function1 v3_13 = ((androidx.compose.ui.unit.Density) p22.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_7 = ((androidx.compose.ui.unit.LayoutDirection) p22.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v5_4 = ((androidx.compose.ui.platform.ViewConfiguration) p22.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v8_3 = v6_1.getConstructor();
            int v1_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_7);
            if (p22.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p22.startReusableNode();
            if (!p22.getInserting()) {
                p22.useNode();
            } else {
                p22.createNode(v8_3);
            }
            p22.disableReusing();
            int v8_4 = androidx.compose.runtime.Updater.constructor-impl(p22);
            androidx.compose.runtime.Updater.set-impl(v8_4, v2_7, v6_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_4, v3_13, v6_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_4, v4_7, v6_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_4, v5_4, v6_1.getSetViewConfiguration());
            p22.enableReusing();
            v1_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p22)), p22, Integer.valueOf(0));
            p22.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.timeline.SuggestionStatus v15 = com.yunke.helper.assistreply.timeline.SuggestionStatus.c;
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.suggestion$default("s1", "你们都有哪些功能？", com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.access$getListReply$p(), v15, 0, 0, 48, 0), 0, 0, com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.access$getNoOp$p(), 0, 0, 0, p22, 3504, 112);
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.suggestion$default("s2", "你们和同行相比最大的优势是什么？", com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.access$getLongReply$p(), v15, (com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.access$getNow$p() + 1), 0, 32, 0), 1, 0, com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.access$getNoOp$p(), 0, 0, 0, p22, 3504, 112);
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
