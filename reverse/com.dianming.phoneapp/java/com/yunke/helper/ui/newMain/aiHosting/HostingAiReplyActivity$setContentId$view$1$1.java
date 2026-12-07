package com.yunke.helper.ui.newMain.aiHosting;
final class HostingAiReplyActivity$setContentId$view$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity a;

    HostingAiReplyActivity$setContentId$view$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity p1)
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

    public final void invoke(androidx.compose.runtime.Composer p13, int p14)
    {
        if (((p14 & 11) == 2) && (p13.getSkipping())) {
            p13.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(29413785, p14, -1, "com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity.setContentId.<anonymous>.<anonymous> (HostingAiReplyActivity.kt:66)");
            }
            com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity v14_1 = this.a;
            p13.startReplaceableGroup(-492369756);
            kotlin.reflect.KFunction v1_2 = p13.rememberedValue();
            Object v2_1 = androidx.compose.runtime.Composer.Companion;
            if (v1_2 == v2_1.getEmpty()) {
                v1_2 = new com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$setContentId$view$1$1$onBack$1$1(v14_1);
                p13.updateRememberedValue(v1_2);
            }
            p13.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v4_1 = ((kotlin.jvm.functions.Function0) v1_2);
            com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity v14_2 = this.a;
            p13.startReplaceableGroup(-492369756);
            kotlin.reflect.KFunction v1_4 = p13.rememberedValue();
            if (v1_4 == v2_1.getEmpty()) {
                v1_4 = new com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$setContentId$view$1$1$onChangeAssistant$1$1(v14_2);
                p13.updateRememberedValue(v1_4);
            }
            p13.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v5_1 = ((kotlin.jvm.functions.Function0) v1_4);
            com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity v14_3 = this.a;
            p13.startReplaceableGroup(-492369756);
            kotlin.reflect.KFunction v1_6 = p13.rememberedValue();
            if (v1_6 == v2_1.getEmpty()) {
                v1_6 = new com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$setContentId$view$1$1$onPlatformSetting$1$1(v14_3);
                p13.updateRememberedValue(v1_6);
            }
            p13.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v6_1 = ((kotlin.jvm.functions.Function0) v1_6);
            com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity v14_4 = this.a;
            p13.startReplaceableGroup(-492369756);
            kotlin.reflect.KFunction v1_8 = p13.rememberedValue();
            if (v1_8 == v2_1.getEmpty()) {
                v1_8 = new com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$setContentId$view$1$1$onSave$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity.M(v14_4));
                p13.updateRememberedValue(v1_8);
            }
            p13.endReplaceableGroup();
            kotlin.reflect.KFunction v1_10 = ((kotlin.reflect.KFunction) v1_8);
            com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity v14_6 = this.a;
            p13.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel v3_4 = p13.rememberedValue();
            if (v3_4 == v2_1.getEmpty()) {
                v3_4 = new com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$setContentId$view$1$1$onSaved$1$1(v14_6);
                p13.updateRememberedValue(v3_4);
            }
            p13.endReplaceableGroup();
            kotlin.jvm.functions.Function2 v8_1 = ((kotlin.jvm.functions.Function2) v3_4);
            com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity v14_7 = this.a;
            p13.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$setContentId$view$1$1$onShowToast$1$1 v0_4 = p13.rememberedValue();
            if (v0_4 == v2_1.getEmpty()) {
                v0_4 = new com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$setContentId$view$1$1$onShowToast$1$1(v14_7);
                p13.updateRememberedValue(v0_4);
            }
            p13.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.HostingAiReplyScreen(com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity.M(this.a), v4_1, v5_1, v6_1, ((kotlin.jvm.functions.Function0) v1_10), v8_1, ((kotlin.jvm.functions.Function1) v0_4), p13, 1797560);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
