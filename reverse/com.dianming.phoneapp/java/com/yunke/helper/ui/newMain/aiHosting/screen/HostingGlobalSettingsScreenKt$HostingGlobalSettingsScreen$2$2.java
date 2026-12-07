package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$2$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function2 a;
    final synthetic kotlin.reflect.KFunction b;
    final synthetic androidx.compose.runtime.State c;

    HostingGlobalSettingsScreenKt$HostingGlobalSettingsScreen$2$2(kotlin.jvm.functions.Function2 p1, kotlin.reflect.KFunction p2, androidx.compose.runtime.State p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p7, int p8)
    {
        if (((p8 & 11) == 2) && (p7.getSkipping())) {
            p7.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-63093684, p8, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreen.<anonymous>.<anonymous> (HostingGlobalSettingsScreen.kt:202)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.access$WorkTimeSheetContent(com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.access$HostingGlobalSettingsScreen$lambda$0(this.c).B(), com.yunke.helper.ui.newMain.aiHosting.screen.HostingGlobalSettingsScreenKt.access$HostingGlobalSettingsScreen$lambda$0(this.c).A(), this.a, ((kotlin.jvm.functions.Function0) this.b), p7, 3072);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
