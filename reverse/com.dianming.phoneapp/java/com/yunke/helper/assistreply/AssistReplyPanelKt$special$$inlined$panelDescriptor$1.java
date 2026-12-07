package com.yunke.helper.assistreply;
public final class AssistReplyPanelKt$special$$inlined$panelDescriptor$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic kotlin.jvm.functions.Function3 a;

    public AssistReplyPanelKt$special$$inlined$panelDescriptor$1(kotlin.jvm.functions.Function3 p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final void a(androidx.lifecycle.ViewModel p4, androidx.compose.runtime.Composer p5, int p6)
    {
        Integer v0_3;
        if ((p6 & 14) != 0) {
            v0_3 = p6;
        } else {
            Integer v0_8;
            if (!p5.changed(p4)) {
                v0_8 = 2;
            } else {
                v0_8 = 4;
            }
            v0_3 = (v0_8 | p6);
        }
        if (((v0_3 & 91) == 18) && (p5.getSkipping())) {
            p5.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-375050050, p6, -1, "com.yunke.helper.floating.panelDescriptor.<anonymous> (PanelDescriptor.kt:52)");
            }
            kotlin.jvm.functions.Function3 v6_1 = this.a;
            kotlin.jvm.internal.Intrinsics.checkNotNull(p4);
            v6_1.invoke(p4, p5, Integer.valueOf(0));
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
