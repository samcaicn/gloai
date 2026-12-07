package com.yunke.helper.assistreply;
final class ComposableSingletons$AssistReminderPanelKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.ComposableSingletons$AssistReminderPanelKt$a a;

    static ComposableSingletons$AssistReminderPanelKt$a()
    {
        com.yunke.helper.assistreply.ComposableSingletons$AssistReminderPanelKt$a.a = new com.yunke.helper.assistreply.ComposableSingletons$AssistReminderPanelKt$a();
        return;
    }

    ComposableSingletons$AssistReminderPanelKt$a()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(2114362477, p5, -1, "com.yunke.helper.assistreply.ComposableSingletons$AssistReminderPanelKt.lambda-1.<anonymous> (AssistReminderPanel.kt:33)");
            }
            com.yunke.helper.assistreply.screen.AssistReminderScreenKt.AssistReminderScreen(com.yunke.helper.assistreply.ComposableSingletons$AssistReminderPanelKt$a$a.a, p4, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
