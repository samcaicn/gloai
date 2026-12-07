package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistPanelPreviewsKt$i extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$i a;

    static ComposableSingletons$AssistPanelPreviewsKt$i()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$i.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt$i();
        return;
    }

    ComposableSingletons$AssistPanelPreviewsKt$i()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p5, int p6)
    {
        if (((p6 & 11) == 2) && (p5.getSkipping())) {
            p5.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1333557683, p6, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.lambda-5.<anonymous> (AssistPanelPreviews.kt:181)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.AssistPanelHeader(0, 0, p5, 6, 2);
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistEmptyState(p5, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
