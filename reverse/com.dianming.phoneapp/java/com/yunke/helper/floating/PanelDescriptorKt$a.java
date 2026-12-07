package com.yunke.helper.floating;
final class PanelDescriptorKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic kotlin.jvm.functions.Function2 a;

    PanelDescriptorKt$a(kotlin.jvm.functions.Function2 p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final void a(androidx.lifecycle.ViewModel p3, androidx.compose.runtime.Composer p4, int p5)
    {
        if (((p5 & 11) == 2) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(736410814, p5, -1, "com.yunke.helper.floating.panelDescriptor.<anonymous> (PanelDescriptor.kt:62)");
            }
            this.a.invoke(p4, Integer.valueOf(0));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.lifecycle.ViewModel) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
