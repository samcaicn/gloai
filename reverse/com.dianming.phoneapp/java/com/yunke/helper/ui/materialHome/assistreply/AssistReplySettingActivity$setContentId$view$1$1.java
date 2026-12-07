package com.yunke.helper.ui.materialHome.assistreply;
final class AssistReplySettingActivity$setContentId$view$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity a;

    AssistReplySettingActivity$setContentId$view$1$1(com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity p1)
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

    public final void invoke(androidx.compose.runtime.Composer p11, int p12)
    {
        if (((p12 & 11) == 2) && (p11.getSkipping())) {
            p11.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1331183059, p12, -1, "com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity.setContentId.<anonymous>.<anonymous> (AssistReplySettingActivity.kt:50)");
            }
            com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity v12_1 = this.a;
            p11.startReplaceableGroup(-492369756);
            Object v1_2 = p11.rememberedValue();
            androidx.compose.runtime.Composer$Companion v2_1 = androidx.compose.runtime.Composer.Companion;
            if (v1_2 == v2_1.getEmpty()) {
                v1_2 = new com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity$setContentId$view$1$1$onBack$1$1(v12_1);
                p11.updateRememberedValue(v1_2);
            }
            p11.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v4_1 = ((kotlin.jvm.functions.Function0) v1_2);
            com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity v12_2 = this.a;
            p11.startReplaceableGroup(-492369756);
            Object v1_4 = p11.rememberedValue();
            if (v1_4 == v2_1.getEmpty()) {
                v1_4 = new com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity$setContentId$view$1$1$onChangeAssistant$1$1(v12_2);
                p11.updateRememberedValue(v1_4);
            }
            p11.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v5_1 = ((kotlin.jvm.functions.Function0) v1_4);
            com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity v12_3 = this.a;
            p11.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity$setContentId$view$1$1$onShowToast$1$1 v0_4 = p11.rememberedValue();
            if (v0_4 == v2_1.getEmpty()) {
                v0_4 = new com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity$setContentId$view$1$1$onShowToast$1$1(v12_3);
                p11.updateRememberedValue(v0_4);
            }
            p11.endReplaceableGroup();
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistReplySettingScreen(com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity.K(this.a), v4_1, v5_1, ((kotlin.jvm.functions.Function1) v0_4), p11, 3512, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
