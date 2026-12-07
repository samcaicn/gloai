package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistSuggestionCardKt$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$c a;

    static ComposableSingletons$AssistSuggestionCardKt$c()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$c.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$c();
        return;
    }

    ComposableSingletons$AssistSuggestionCardKt$c()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(1482808031, p19, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.lambda-3.<anonymous> (AssistSuggestionCard.kt:447)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.previewSuggestion$default(kotlin.collections.CollectionsKt.listOf(new String[] {"你们都有哪些功能？", "价格大概什么档位？", "数据安全吗？", "能私有化部署吗？"})), "功能覆盖客户管理、智能推荐、数据看板；支持私有化部署，客户数据掌握在自己手里。", com.yunke.helper.assistreply.timeline.SuggestionStatus.c, 0, 8, 0), 2, 0, com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$getNoOpIntent$p(), 0, 0, 0, p18, 3504, 112);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
