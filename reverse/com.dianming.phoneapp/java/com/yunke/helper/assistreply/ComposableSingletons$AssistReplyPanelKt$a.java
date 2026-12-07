package com.yunke.helper.assistreply;
final class ComposableSingletons$AssistReplyPanelKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.assistreply.ComposableSingletons$AssistReplyPanelKt$a a;

    static ComposableSingletons$AssistReplyPanelKt$a()
    {
        com.yunke.helper.assistreply.ComposableSingletons$AssistReplyPanelKt$a.a = new com.yunke.helper.assistreply.ComposableSingletons$AssistReplyPanelKt$a();
        return;
    }

    ComposableSingletons$AssistReplyPanelKt$a()
    {
        super(3);
        return;
    }

    public final void a(com.yunke.helper.assistreply.viewModel.AssistPanelViewModel p4, androidx.compose.runtime.Composer p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "vm");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(987457741, p6, -1, "com.yunke.helper.assistreply.ComposableSingletons$AssistReplyPanelKt.lambda-1.<anonymous> (AssistReplyPanel.kt:70)");
        }
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.AssistOverlayHostScreen(p4, p5, 8);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((com.yunke.helper.assistreply.viewModel.AssistPanelViewModel) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
