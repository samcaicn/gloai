package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingHomeScreenKt$HostingHomeScreen$2$1$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;

    HostingHomeScreenKt$HostingHomeScreen$2$1$1$1$1(com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState p1, kotlin.jvm.functions.Function0 p2, int p3)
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
                androidx.compose.runtime.ComposerKt.traceEventStart(497153639, p5, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HostingHomeScreen.kt:135)");
            }
            int v0_2 = this.c;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.access$HostingStatusCard(this.a, this.b, p4, (((v0_2 >> 6) & 112) | (v0_2 & 14)));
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
