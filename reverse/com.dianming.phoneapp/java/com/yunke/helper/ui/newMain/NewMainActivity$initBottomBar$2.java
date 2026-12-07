package com.yunke.helper.ui.newMain;
final class NewMainActivity$initBottomBar$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.NewMainActivity a;

    NewMainActivity$initBottomBar$2(com.yunke.helper.ui.newMain.NewMainActivity p1)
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

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        if (((p5 & 11) == 2) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2046423777, p5, -1, "com.yunke.helper.ui.newMain.NewMainActivity.initBottomBar.<anonymous> (NewMainActivity.kt:553)");
            }
            com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.TaskCreateSheet(com.yunke.helper.ui.newMain.NewMainActivity.S(this.a), new com.yunke.helper.ui.newMain.NewMainActivity$initBottomBar$2$1(this.a), new com.yunke.helper.ui.newMain.NewMainActivity$initBottomBar$2$2(this.a), p4, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
