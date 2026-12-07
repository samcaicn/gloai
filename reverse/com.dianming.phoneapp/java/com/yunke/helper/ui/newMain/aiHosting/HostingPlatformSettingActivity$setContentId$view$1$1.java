package com.yunke.helper.ui.newMain.aiHosting;
final class HostingPlatformSettingActivity$setContentId$view$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity a;

    HostingPlatformSettingActivity$setContentId$view$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity p1)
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

    public final void invoke(androidx.compose.runtime.Composer p10, int p11)
    {
        if (((p11 & 11) == 2) && (p10.getSkipping())) {
            p10.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1139961507, p11, -1, "com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity.setContentId.<anonymous>.<anonymous> (HostingPlatformSettingActivity.kt:45)");
            }
            com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity v11_1 = this.a;
            p10.startReplaceableGroup(-492369756);
            Object v1_2 = p10.rememberedValue();
            androidx.compose.runtime.Composer$Companion v2_1 = androidx.compose.runtime.Composer.Companion;
            if (v1_2 == v2_1.getEmpty()) {
                v1_2 = new com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity$setContentId$view$1$1$onBack$1$1(v11_1);
                p10.updateRememberedValue(v1_2);
            }
            p10.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v4_1 = ((kotlin.jvm.functions.Function0) v1_2);
            com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity v11_2 = this.a;
            p10.startReplaceableGroup(-492369756);
            Object v1_4 = p10.rememberedValue();
            if (v1_4 == v2_1.getEmpty()) {
                v1_4 = new com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity$setContentId$view$1$1$onShowToast$1$1(v11_2);
                p10.updateRememberedValue(v1_4);
            }
            p10.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v5_1 = ((kotlin.jvm.functions.Function1) v1_4);
            com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity v11_3 = this.a;
            p10.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity$setContentId$view$1$1$onConfirmResult$1$1 v0_4 = p10.rememberedValue();
            if (v0_4 == v2_1.getEmpty()) {
                v0_4 = new com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity$setContentId$view$1$1$onConfirmResult$1$1(v11_3);
                p10.updateRememberedValue(v0_4);
            }
            p10.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt.HostingPlatformSettingScreen(com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity.J(this.a), v4_1, v5_1, ((kotlin.jvm.functions.Function3) v0_4), p10, 3512);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
