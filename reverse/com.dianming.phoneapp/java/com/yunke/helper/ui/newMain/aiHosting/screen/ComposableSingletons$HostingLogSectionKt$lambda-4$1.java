package com.yunke.helper.ui.newMain.aiHosting.screen;
final class ComposableSingletons$HostingLogSectionKt$lambda-4$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt$lambda-4$1 a;

    static ComposableSingletons$HostingLogSectionKt$lambda-4$1()
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt$lambda-4$1.a = new com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt$lambda-4$1();
        return;
    }

    ComposableSingletons$HostingLogSectionKt$lambda-4$1()
    {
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
                androidx.compose.runtime.ComposerKt.traceEventStart(542320787, p5, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingLogSectionKt.lambda-4.<anonymous> (HostingLogSection.kt:1354)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$HostingLogTitleRow(p4, 0);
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
