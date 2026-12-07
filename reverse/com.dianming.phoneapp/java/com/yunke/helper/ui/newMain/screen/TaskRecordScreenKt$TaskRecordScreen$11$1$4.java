package com.yunke.helper.ui.newMain.screen;
final class TaskRecordScreenKt$TaskRecordScreen$11$1$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;

    TaskRecordScreenKt$TaskRecordScreen$11$1$4(com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState p1, kotlin.jvm.functions.Function1 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p3, androidx.compose.runtime.Composer p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$this$item");
        if (((p5 & 81) == 16) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-504530411, p5, -1, "com.yunke.helper.ui.newMain.screen.TaskRecordScreen.<anonymous>.<anonymous>.<anonymous> (TaskRecordScreen.kt:257)");
            }
            boolean v3_6;
            if (this.a.v() < 2) {
                v3_6 = 0;
            } else {
                v3_6 = 1;
            }
            int v5_2 = this.b;
            p4.startReplaceableGroup(1157296644);
            String v0_3 = p4.changed(v5_2);
            kotlin.jvm.functions.Function0 v1_1 = p4.rememberedValue();
            if ((v0_3 != null) || (v1_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v1_1 = new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$4$1$1(v5_2);
                p4.updateRememberedValue(v1_1);
            }
            p4.endReplaceableGroup();
            com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.access$TaskSectionHeader("今日待办", v3_6, ((kotlin.jvm.functions.Function0) v1_1), p4, 6);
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
