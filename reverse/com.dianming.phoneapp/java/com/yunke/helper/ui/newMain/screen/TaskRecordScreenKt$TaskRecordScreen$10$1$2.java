package com.yunke.helper.ui.newMain.screen;
final class TaskRecordScreenKt$TaskRecordScreen$10$1$2 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic androidx.compose.runtime.MutableState a;

    TaskRecordScreenKt$TaskRecordScreen$10$1$2(androidx.compose.runtime.MutableState p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(Integer p2, kotlin.coroutines.Continuation p3)
    {
        if (p2 != null) {
            com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.access$TaskRecordScreen$lambda$3(this.a, kotlin.ranges.RangesKt.coerceAtLeast(p2.intValue(), 0));
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((Integer) p1), p2);
    }
}
