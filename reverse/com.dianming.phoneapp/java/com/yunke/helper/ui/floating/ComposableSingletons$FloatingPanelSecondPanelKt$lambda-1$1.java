package com.yunke.helper.ui.floating;
final class ComposableSingletons$FloatingPanelSecondPanelKt$lambda-1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelSecondPanelKt$lambda-1$1 a;

    static ComposableSingletons$FloatingPanelSecondPanelKt$lambda-1$1()
    {
        com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelSecondPanelKt$lambda-1$1.a = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelSecondPanelKt$lambda-1$1();
        return;
    }

    ComposableSingletons$FloatingPanelSecondPanelKt$lambda-1$1()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(453524558, p5, -1, "com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelSecondPanelKt.lambda-1.<anonymous> (FloatingPanelSecondPanel.kt:41)");
            }
            com.yunke.helper.ui.floating.FloatingPanelSecondPanelKt.access$SecondPanelContent(p4, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
