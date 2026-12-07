package com.yunke.helper.ui.aitalk;
final class ComposableSingletons$AITalkPanelKt$lambda-1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.ui.aitalk.ComposableSingletons$AITalkPanelKt$lambda-1$1 a;

    static ComposableSingletons$AITalkPanelKt$lambda-1$1()
    {
        com.yunke.helper.ui.aitalk.ComposableSingletons$AITalkPanelKt$lambda-1$1.a = new com.yunke.helper.ui.aitalk.ComposableSingletons$AITalkPanelKt$lambda-1$1();
        return;
    }

    ComposableSingletons$AITalkPanelKt$lambda-1$1()
    {
        super(3);
        return;
    }

    public final void a(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel p4, androidx.compose.runtime.Composer p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "vm");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(464138579, p6, -1, "com.yunke.helper.ui.aitalk.ComposableSingletons$AITalkPanelKt.lambda-1.<anonymous> (AITalkPanel.kt:26)");
        }
        com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.AITalkPanelScreen(p4, com.yunke.helper.ui.aitalk.ComposableSingletons$AITalkPanelKt$lambda-1$1$1.a, p5, 56);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
