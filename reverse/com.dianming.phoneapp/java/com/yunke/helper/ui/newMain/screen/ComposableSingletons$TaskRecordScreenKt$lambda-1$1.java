package com.yunke.helper.ui.newMain.screen;
final class ComposableSingletons$TaskRecordScreenKt$lambda-1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.ui.newMain.screen.ComposableSingletons$TaskRecordScreenKt$lambda-1$1 a;

    static ComposableSingletons$TaskRecordScreenKt$lambda-1$1()
    {
        com.yunke.helper.ui.newMain.screen.ComposableSingletons$TaskRecordScreenKt$lambda-1$1.a = new com.yunke.helper.ui.newMain.screen.ComposableSingletons$TaskRecordScreenKt$lambda-1$1();
        return;
    }

    ComposableSingletons$TaskRecordScreenKt$lambda-1$1()
    {
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p8, androidx.compose.runtime.Composer p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$this$item");
        if (((p10 & 81) == 16) && (p9.getSkipping())) {
            p9.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1923541565, p10, -1, "com.yunke.helper.ui.newMain.screen.ComposableSingletons$TaskRecordScreenKt.lambda-1.<anonymous> (TaskRecordScreen.kt:197)");
            }
            com.yunke.helper.compose.components.PageHeaderKt.PageHeader--jt2gSs("任务", "安排今天的任务，回顾今天的执行", 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 0)), p9, 3126, 4);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
