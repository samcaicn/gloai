package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingLogSectionKt$hostingLogSection$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic kotlin.jvm.functions.Function0 e;
    final synthetic kotlin.jvm.functions.Function1 f;

    HostingLogSectionKt$hostingLogSection$2(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function0 p5, kotlin.jvm.functions.Function1 p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p11, androidx.compose.runtime.Composer p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$this$item");
        if (((p13 & 81) == 16) && (p12.getSkipping())) {
            p12.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1753418530, p13, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.hostingLogSection.<anonymous> (HostingLogSection.kt:225)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$HostingLogRow(this.a, this.b, this.c, this.d, this.e, this.f, p12, 0);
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
