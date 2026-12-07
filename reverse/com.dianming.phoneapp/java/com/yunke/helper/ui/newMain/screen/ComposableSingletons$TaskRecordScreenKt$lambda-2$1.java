package com.yunke.helper.ui.newMain.screen;
final class ComposableSingletons$TaskRecordScreenKt$lambda-2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.ui.newMain.screen.ComposableSingletons$TaskRecordScreenKt$lambda-2$1 a;

    static ComposableSingletons$TaskRecordScreenKt$lambda-2$1()
    {
        com.yunke.helper.ui.newMain.screen.ComposableSingletons$TaskRecordScreenKt$lambda-2$1.a = new com.yunke.helper.ui.newMain.screen.ComposableSingletons$TaskRecordScreenKt$lambda-2$1();
        return;
    }

    ComposableSingletons$TaskRecordScreenKt$lambda-2$1()
    {
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p10, androidx.compose.runtime.Composer p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "$this$item");
        if (((p12 & 81) == 16) && (p11.getSkipping())) {
            p11.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2064204751, p12, -1, "com.yunke.helper.ui.newMain.screen.ComposableSingletons$TaskRecordScreenKt.lambda-2.<anonymous> (TaskRecordScreen.kt:309)");
            }
            com.yunke.helper.compose.components.EmptyStateKt.EmptyState("暂无任务", androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.ui.Modifier.Companion, 0, com.yunke.helper.compose.theme.AppDimensions.a.jf(), 1, 0), 0, p11, 54, 4);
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
