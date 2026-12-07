package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistPanelPreviewsKt$j extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$j a;

    static ComposableSingletons$AssistPanelPreviewsKt$j()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$j.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$j();
        return;
    }

    ComposableSingletons$AssistPanelPreviewsKt$j()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-1599553779, p23, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.lambda-6.<anonymous> (AssistPanelPreviews.kt:192)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.AssistPanelHeader(1, 0, p22, 6, 2);
            androidx.compose.ui.Modifier$Companion v11 = androidx.compose.ui.Modifier.Companion;
            boolean v0_11 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v11, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 0, 2, 0);
            p22.startReplaceableGroup(-483455358);
            int v1_8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), p22, 0);
            p22.startReplaceableGroup(-1323940314);
            int v2_7 = ((androidx.compose.ui.unit.Density) p22.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_4 = ((androidx.compose.ui.unit.LayoutDirection) p22.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v5_3 = ((androidx.compose.ui.platform.ViewConfiguration) p22.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v8_1 = v6_1.getConstructor();
            boolean v0_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_11);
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
            androidx.compose.runtime.Updater.set-impl(v8_2, v1_8, v6_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_2, v2_7, v6_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_2, v4_4, v6_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_2, v5_3, v6_1.getSetViewConfiguration());
            p22.enableReusing();
            v0_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p22)), p22, Integer.valueOf(0));
            p22.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.suggestion$default("s5", "你们都有哪些功能？", com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.access$getListReply$p(), com.yunke.helper.assistreply.timeline.SuggestionStatus.c, 0, 0, 48, 0), 0, 0, com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.access$getNoOp$p(), 0, 0, 0, p22, 3504, 112);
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
