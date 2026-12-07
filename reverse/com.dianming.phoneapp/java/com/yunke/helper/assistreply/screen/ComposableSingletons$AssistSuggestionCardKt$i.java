package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistSuggestionCardKt$i extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$i a;

    static ComposableSingletons$AssistSuggestionCardKt$i()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$i.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$i();
        return;
    }

    ComposableSingletons$AssistSuggestionCardKt$i()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p16, int p17)
    {
        if (((p17 & 11) == 2) && (p16.getSkipping())) {
            p16.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1787356984, p17, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.lambda-9.<anonymous> (AssistSuggestionCard.kt:556)");
            }
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$previewSuggestion(kotlin.collections.CollectionsKt.listOf("你们和同行最大的优势是什么？"), "和同行比，我们最大的优势是真正让销售少做重复工作、多签单。", com.yunke.helper.assistreply.timeline.SuggestionStatus.c, kotlin.collections.CollectionsKt.listOf(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel.k(((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) kotlin.collections.CollectionsKt.first(com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$previewMatchRows(1))), 0, 0, 0, 0, 0, 0, 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c, "有的，这个面膜试用反馈特别好，您直接点击链接购买，商城满 50 元就有优惠券点击链接直接下单有减免", 0, 0, 0, 0, 0, 124, 0)), 0, 383, 0))), 0, 1, com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$getNoOpIntent$p(), "m1", com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$i$a.a, 0, p16, 224688, 64);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
