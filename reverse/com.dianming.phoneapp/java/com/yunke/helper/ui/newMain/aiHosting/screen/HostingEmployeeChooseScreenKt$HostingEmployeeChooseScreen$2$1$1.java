package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$2$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic androidx.compose.runtime.State b;

    HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$2$1$1(kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.State p2)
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

    public final void invoke(androidx.compose.runtime.Composer p5, int p6)
    {
        if (((p6 & 11) == 2) && (p5.getSkipping())) {
            p5.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1181795157, p6, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreen.<anonymous>.<anonymous>.<anonymous> (HostingEmployeeChooseScreen.kt:120)");
            }
            if (com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.access$HostingEmployeeChooseScreen$lambda$0(this.b).l()) {
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.access$CreateAction(this.a, 0, p5, 6, 2);
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
