package com.yunke.helper.ui.materialHome.screen;
final class ComposableSingletons$MsgScreenKt$lambda-1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.ui.materialHome.screen.ComposableSingletons$MsgScreenKt$lambda-1$1 a;

    static ComposableSingletons$MsgScreenKt$lambda-1$1()
    {
        com.yunke.helper.ui.materialHome.screen.ComposableSingletons$MsgScreenKt$lambda-1$1.a = new com.yunke.helper.ui.materialHome.screen.ComposableSingletons$MsgScreenKt$lambda-1$1();
        return;
    }

    ComposableSingletons$MsgScreenKt$lambda-1$1()
    {
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p9, androidx.compose.runtime.Composer p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$this$item");
        if (((p11 & 81) == 16) && (p10.getSkipping())) {
            p10.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1076425886, p11, -1, "com.yunke.helper.ui.materialHome.screen.ComposableSingletons$MsgScreenKt.lambda-1.<anonymous> (MsgScreen.kt:450)");
            }
            com.yunke.helper.compose.components.EmptyStateKt.EmptyState("暂无消息通知", 0, 2131233173, p10, 6, 2);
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
