package com.yunke.helper.ui.newMain.screen;
final class TaskRecordScreenKt$TaskRecordScreen$11$1$7$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic int b;

    TaskRecordScreenKt$TaskRecordScreen$11$1$7$3(kotlin.jvm.functions.Function1 p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        super(4);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p10, com.yunke.helper.ui.newMain.model.TimelineCardUiModel p11, androidx.compose.runtime.Composer p12, int p13)
    {
        boolean v10_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "$this$items");
        if ((p13 & 112) != 0) {
            v10_1 = p13;
        } else {
            boolean v10_14;
            if (!p12.changed(p11)) {
                v10_14 = 16;
            } else {
                v10_14 = 32;
            }
            v10_1 = (v10_14 | p13);
        }
        if (((v10_1 & 721) == 144) && (p12.getSkipping())) {
            p12.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1783075457, p13, -1, "com.yunke.helper.ui.newMain.screen.TaskRecordScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TaskRecordScreen.kt:333)");
            }
            if (p11 != null) {
                boolean v10_7 = com.yunke.helper.compose.theme.AppDimensions.a;
                com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt.TimelineCard(p11, this.a, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.ui.Modifier.Companion, v10_7.pg(), 0, v10_7.pg(), v10_7.og(), 2, 0), p12, (((this.b >> 24) & 112) | 384), 0);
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
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((com.yunke.helper.ui.newMain.model.TimelineCardUiModel) p2), ((androidx.compose.runtime.Composer) p3), ((Number) p4).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
