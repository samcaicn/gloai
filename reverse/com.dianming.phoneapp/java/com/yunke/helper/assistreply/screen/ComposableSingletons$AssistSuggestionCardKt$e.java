package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistSuggestionCardKt$e extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$e a;

    static ComposableSingletons$AssistSuggestionCardKt$e()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$e.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$e();
        return;
    }

    ComposableSingletons$AssistSuggestionCardKt$e()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-633542540, p19, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.lambda-5.<anonymous> (AssistSuggestionCard.kt:486)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.previewSuggestion$default(kotlin.collections.CollectionsKt.listOf("你们这个价格太贵了？你先给我来个两人的报价方案"), "两人方案的价格需要根据您选择的年限和功能模块来定。我们这边有不同配置档位，基础版和高级版功", com.yunke.helper.assistreply.timeline.SuggestionStatus.b, 0, 8, 0), 1, 1, com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$getNoOpIntent$p(), 0, 0, 0, p18, 3504, 112);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
