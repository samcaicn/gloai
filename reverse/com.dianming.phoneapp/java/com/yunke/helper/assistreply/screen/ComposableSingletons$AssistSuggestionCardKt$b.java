package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistSuggestionCardKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$b a;

    static ComposableSingletons$AssistSuggestionCardKt$b()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$b.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$b();
        return;
    }

    ComposableSingletons$AssistSuggestionCardKt$b()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-1873301230, p19, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.lambda-2.<anonymous> (AssistSuggestionCard.kt:430)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.previewSuggestion$default(kotlin.collections.CollectionsKt.listOf("你们和同行相比最大的优势是什么？"), "我们最大的优势是真正帮销售少做重复工作、多签单：自动记录沟通内容、智能推荐下一步动作、支持私有化部署。", com.yunke.helper.assistreply.timeline.SuggestionStatus.c, 0, 8, 0), 0, 1, com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$getNoOpIntent$p(), 0, 0, 0, p18, 3504, 112);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
