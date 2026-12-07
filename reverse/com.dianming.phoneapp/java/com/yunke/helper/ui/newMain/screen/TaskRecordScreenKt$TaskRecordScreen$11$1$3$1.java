package com.yunke.helper.ui.newMain.screen;
final class TaskRecordScreenKt$TaskRecordScreen$11$1$3$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.model.TaskCardUiModel a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;

    TaskRecordScreenKt$TaskRecordScreen$11$1$3$1(com.yunke.helper.ui.newMain.model.TaskCardUiModel p1, kotlin.jvm.functions.Function1 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p17, androidx.compose.runtime.Composer p18, int p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "$this$item");
        if (((p19 & 81) == 16) && (p18.getSkipping())) {
            p18.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-871108605, p19, -1, "com.yunke.helper.ui.newMain.screen.TaskRecordScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskRecordScreen.kt:237)");
            }
            boolean v1_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskCard(this.a, "执行异常", 1, this.b, 0, " 截止", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.ui.Modifier.Companion, v1_1.Xe(), 0, v1_1.Xe(), v1_1.Se(), 2, 0), p18, (((this.c >> 3) & 7168) | 1769904), 16);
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
