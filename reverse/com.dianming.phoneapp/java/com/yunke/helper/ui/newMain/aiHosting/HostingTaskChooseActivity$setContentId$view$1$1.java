package com.yunke.helper.ui.newMain.aiHosting;
final class HostingTaskChooseActivity$setContentId$view$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity a;

    HostingTaskChooseActivity$setContentId$view$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity p1)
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

    public final void invoke(androidx.compose.runtime.Composer p12, int p13)
    {
        if (((p13 & 11) == 2) && (p12.getSkipping())) {
            p12.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-504340749, p13, -1, "com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity.setContentId.<anonymous>.<anonymous> (HostingTaskChooseActivity.kt:49)");
            }
            com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity v13_1 = this.a;
            p12.startReplaceableGroup(-492369756);
            kotlin.reflect.KFunction v1_2 = p12.rememberedValue();
            Object v2_1 = androidx.compose.runtime.Composer.Companion;
            if (v1_2 == v2_1.getEmpty()) {
                v1_2 = new com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity$setContentId$view$1$1$onBack$1$1(v13_1);
                p12.updateRememberedValue(v1_2);
            }
            p12.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v4_1 = ((kotlin.jvm.functions.Function0) v1_2);
            com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity v13_2 = this.a;
            p12.startReplaceableGroup(-492369756);
            kotlin.reflect.KFunction v1_4 = p12.rememberedValue();
            if (v1_4 == v2_1.getEmpty()) {
                v1_4 = new com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity$setContentId$view$1$1$onSaveClick$1$1(v13_2);
                p12.updateRememberedValue(v1_4);
            }
            p12.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v5_1 = ((kotlin.jvm.functions.Function0) v1_4);
            com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity v13_3 = this.a;
            p12.startReplaceableGroup(-492369756);
            kotlin.reflect.KFunction v1_6 = p12.rememberedValue();
            if (v1_6 == v2_1.getEmpty()) {
                v1_6 = new com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity$setContentId$view$1$1$onToggleTask$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity.J(v13_3));
                p12.updateRememberedValue(v1_6);
            }
            p12.endReplaceableGroup();
            kotlin.reflect.KFunction v1_8 = ((kotlin.reflect.KFunction) v1_6);
            com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity v13_5 = this.a;
            p12.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel v3_3 = p12.rememberedValue();
            if (v3_3 == v2_1.getEmpty()) {
                v3_3 = new com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity$setContentId$view$1$1$onSettingClick$1$1(v13_5);
                p12.updateRememberedValue(v3_3);
            }
            p12.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v7_1 = ((kotlin.jvm.functions.Function1) v3_3);
            com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity v13_6 = this.a;
            p12.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity$setContentId$view$1$1$onShowToast$1$1 v0_4 = p12.rememberedValue();
            if (v0_4 == v2_1.getEmpty()) {
                v0_4 = new com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity$setContentId$view$1$1$onShowToast$1$1(v13_6);
                p12.updateRememberedValue(v0_4);
            }
            p12.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingTaskChooseScreenKt.HostingTaskChooseScreen(com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity.J(this.a), v4_1, v5_1, ((kotlin.jvm.functions.Function1) v1_8), v7_1, ((kotlin.jvm.functions.Function1) v0_4), p12, 224696);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
