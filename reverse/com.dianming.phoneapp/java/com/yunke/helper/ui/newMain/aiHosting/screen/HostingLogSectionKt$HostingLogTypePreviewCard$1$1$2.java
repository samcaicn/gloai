package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingLogSectionKt$HostingLogTypePreviewCard$1$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel a;

    HostingLogSectionKt$HostingLogTypePreviewCard$1$1$2(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p1)
    {
        this.a = p1;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(1072876031, p13, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogTypePreviewCard.<anonymous>.<anonymous>.<anonymous> (HostingLogSection.kt:1369)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$HostingLogRow(this.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogTypePreviewCard$1$1$2$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogTypePreviewCard$1$1$2$2.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogTypePreviewCard$1$1$2$3.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogTypePreviewCard$1$1$2$4.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt$HostingLogTypePreviewCard$1$1$2$5.a, p12, 224688);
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
