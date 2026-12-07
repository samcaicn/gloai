package com.yunke.helper.ui.newMain.screen;
final class TaskRecordScreenKt$TaskRecordScreen$11$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState a;
    final synthetic int b;
    final synthetic kotlinx.coroutines.CoroutineScope c;
    final synthetic androidx.compose.foundation.lazy.LazyListState d;
    final synthetic kotlin.jvm.functions.Function0 e;

    TaskRecordScreenKt$TaskRecordScreen$11$1$1(com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState p1, int p2, kotlinx.coroutines.CoroutineScope p3, androidx.compose.foundation.lazy.LazyListState p4, kotlin.jvm.functions.Function0 p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p6, androidx.compose.runtime.Composer p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "$this$item");
        if (((p8 & 81) == 16) && (p7.getSkipping())) {
            p7.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-389488198, p8, -1, "com.yunke.helper.ui.newMain.screen.TaskRecordScreen.<anonymous>.<anonymous>.<anonymous> (TaskRecordScreen.kt:205)");
            }
            boolean v6_3 = this.a;
            com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.access$TaskStatsRow(v6_3, new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$1$1(v6_3, this.c, this.d), new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$1$2(this.e, this.c, this.d, this.a), p7, (this.b & 14));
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
