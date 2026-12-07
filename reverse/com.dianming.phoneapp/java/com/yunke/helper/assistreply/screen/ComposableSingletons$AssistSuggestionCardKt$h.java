package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistSuggestionCardKt$h extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$h a;

    static ComposableSingletons$AssistSuggestionCardKt$h()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$h.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$h();
        return;
    }

    ComposableSingletons$AssistSuggestionCardKt$h()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-924947962, p15, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.lambda-8.<anonymous> (AssistSuggestionCard.kt:538)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$previewSuggestion(kotlin.collections.CollectionsKt.listOf("你们都有哪些功能？"), "", com.yunke.helper.assistreply.timeline.SuggestionStatus.d, com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$previewMatchRows(2)), 1, 1, com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$getNoOpIntent$p(), 0, 0, 0, p14, 3504, 112);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
