package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingTaskChooseScreenKt$HostingTaskChooseScreen$2$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 a;

    HostingTaskChooseScreenKt$HostingTaskChooseScreen$2$1$1(kotlin.jvm.functions.Function0 p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p5, int p6)
    {
        if (((p6 & 11) == 2) && (p5.getSkipping())) {
            p5.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1946714774, p6, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreen.<anonymous>.<anonymous>.<anonymous> (HostingTaskChooseScreen.kt:105)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt.access$SaveAction(this.a, 0, p5, 6, 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
