package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingLogSectionKt$HostingLogContent$13 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel a;

    HostingLogSectionKt$HostingLogContent$13(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p5, int p6)
    {
        if (((p6 & 11) == 2) && (p5.getSkipping())) {
            p5.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2063852413, p6, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogContent.<anonymous> (HostingLogSection.kt:1027)");
            }
            com.yunke.helper.ui.materialHome.screen.MsgScreenKt.DiscussionAvatarStack(this.a.E(), 0, p5, 8, 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
