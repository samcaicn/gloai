package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistSuggestionCardKt$f extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$f a;

    static ComposableSingletons$AssistSuggestionCardKt$f()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$f.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$f();
        return;
    }

    ComposableSingletons$AssistSuggestionCardKt$f()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(235640543, p19, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.lambda-6.<anonymous> (AssistSuggestionCard.kt:503)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.previewSuggestion$default(kotlin.collections.CollectionsKt.listOf("你们都有哪些功能？"), "", com.yunke.helper.assistreply.timeline.SuggestionStatus.d, 0, 8, 0), 3, 1, com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$getNoOpIntent$p(), 0, 0, 0, p18, 3504, 112);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
