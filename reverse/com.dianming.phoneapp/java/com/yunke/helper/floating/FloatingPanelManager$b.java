package com.yunke.helper.floating;
final class FloatingPanelManager$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.floating.PanelWindowHandle a;
    final synthetic com.yunke.helper.floating.PanelDescriptor b;
    final synthetic androidx.lifecycle.ViewModel c;

    FloatingPanelManager$b(com.yunke.helper.floating.PanelWindowHandle p1, com.yunke.helper.floating.PanelDescriptor p2, androidx.lifecycle.ViewModel p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-197557990, p5, -1, "com.yunke.helper.floating.FloatingPanelManager.install.<anonymous> (FloatingPanelManager.kt:153)");
            }
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(new androidx.compose.runtime.ProvidedValue[] {com.yunke.helper.floating.PanelWindowHandleKt.getLocalFloatingPanelWindow().provides(this.a)}), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p4, -1902402470, 1, new com.yunke.helper.floating.FloatingPanelManager$b$a(this.b, this.c)), p4, 56);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
