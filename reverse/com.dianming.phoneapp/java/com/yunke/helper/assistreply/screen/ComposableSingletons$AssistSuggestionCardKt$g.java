package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistSuggestionCardKt$g extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$g a;

    static ComposableSingletons$AssistSuggestionCardKt$g()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$g.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$g();
        return;
    }

    ComposableSingletons$AssistSuggestionCardKt$g()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(1715162921, p15, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.lambda-7.<anonymous> (AssistSuggestionCard.kt:520)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$previewSuggestion(kotlin.collections.CollectionsKt.listOf("你们和同行最大的优势是什么？"), "和同行比，我们最大的优势是真正让销售少做重复工作、多签单。", com.yunke.helper.assistreply.timeline.SuggestionStatus.c, com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.previewMatchRows$default(0, 1, 0)), 0, 1, com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$getNoOpIntent$p(), 0, 0, 0, p14, 3504, 112);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
