package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistPanelPreviewsKt$l extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$l a;

    static ComposableSingletons$AssistPanelPreviewsKt$l()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$l.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$l();
        return;
    }

    ComposableSingletons$AssistPanelPreviewsKt$l()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        if (((p5 & 11) == 2) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1929638382, p5, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.lambda-8.<anonymous> (AssistPanelPreviews.kt:278)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.access$StateExpandedMultiCards(p4, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
