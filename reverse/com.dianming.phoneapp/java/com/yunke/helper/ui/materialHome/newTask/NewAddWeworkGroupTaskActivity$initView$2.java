package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivity$initView$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity a;

    NewAddWeworkGroupTaskActivity$initView$2(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p1)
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
                androidx.compose.runtime.ComposerKt.traceEventStart(1277367561, p5, -1, "com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.initView.<anonymous> (NewAddWeworkGroupTaskActivity.kt:87)");
            }
            this.a.K(p4, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
