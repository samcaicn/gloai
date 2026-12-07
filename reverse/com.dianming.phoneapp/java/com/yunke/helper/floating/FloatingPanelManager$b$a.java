package com.yunke.helper.floating;
final class FloatingPanelManager$b$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.floating.PanelDescriptor a;
    final synthetic androidx.lifecycle.ViewModel b;

    FloatingPanelManager$b$a(com.yunke.helper.floating.PanelDescriptor p1, androidx.lifecycle.ViewModel p2)
    {
        this.a = p1;
        this.b = p2;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-1902402470, p5, -1, "com.yunke.helper.floating.FloatingPanelManager.install.<anonymous>.<anonymous> (FloatingPanelManager.kt:154)");
            }
            this.a.a(this.b).invoke(p4, Integer.valueOf(0));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
