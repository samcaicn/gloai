package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistPanelScreenKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelScreenKt$b a;

    static ComposableSingletons$AssistPanelScreenKt$b()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelScreenKt$b.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelScreenKt$b();
        return;
    }

    ComposableSingletons$AssistPanelScreenKt$b()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-1164025451, p5, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelScreenKt.lambda-2.<anonymous> (AssistPanelScreen.kt:462)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$AssistAlphaBar(1060655596, com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelScreenKt$b$a.a, p4, 54);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
