package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingLogSectionKt$HostingLogTypePreviewCard$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel b;

    HostingLogSectionKt$HostingLogTypePreviewCard$1$1$1(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p1, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p2)
    {
        this.a = p1;
        this.b = p2;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-1189344188, p10, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogTypePreviewCard.<anonymous>.<anonymous>.<anonymous> (HostingLogSection.kt:1359)");
            }
            boolean v8_9;
            String v0_2 = this.a.M();
            String v1_1 = this.a.K();
            String v2 = this.a.I();
            String vtmp6 = this.a.L();
            if (this.b != null) {
                v8_9 = 0;
            } else {
                v8_9 = 1;
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$HostingLogDateHeader(v0_2, v1_1, v2, vtmp6, v8_9, p9, 0);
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
