package com.yunke.helper.ui.aitalk.screen;
final class AITalkPanelScreenKt$AITalkList$2$4$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic int b;

    AITalkPanelScreenKt$AITalkList$2$4$2(kotlin.jvm.functions.Function1 p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        super(4);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p3, com.yunke.helper.ui.aitalk.model.AITalkItemUiModel p4, androidx.compose.runtime.Composer p5, int p6)
    {
        boolean v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$this$items");
        if ((p6 & 112) != 0) {
            v3_1 = p6;
        } else {
            boolean v3_11;
            if (!p5.changed(p4)) {
                v3_11 = 16;
            } else {
                v3_11 = 32;
            }
            v3_1 = (v3_11 | p6);
        }
        if (((v3_1 & 721) == 144) && (p5.getSkipping())) {
            p5.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1467994794, p6, -1, "com.yunke.helper.ui.aitalk.screen.AITalkList.<anonymous>.<anonymous>.<anonymous> (AITalkPanelScreen.kt:292)");
            }
            if (p4 != null) {
                com.yunke.helper.ui.aitalk.screen.AITalkPanelScreenKt.access$AITalkCard(p4, this.a, p5, (this.b & 112));
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                    return;
                }
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((com.yunke.helper.ui.aitalk.model.AITalkItemUiModel) p2), ((androidx.compose.runtime.Composer) p3), ((Number) p4).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
