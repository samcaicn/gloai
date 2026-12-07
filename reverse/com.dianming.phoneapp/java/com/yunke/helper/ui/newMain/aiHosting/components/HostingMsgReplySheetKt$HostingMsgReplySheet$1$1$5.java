package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$5 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState a;
    final synthetic kotlin.jvm.functions.Function1 b;

    HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$5(com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p6, int p7)
    {
        if (((p7 & 11) == 2) && (p6.getSkipping())) {
            p6.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(573869798, p7, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheet.<anonymous>.<anonymous>.<anonymous> (HostingMsgReplySheet.kt:187)");
            }
            int v7_2 = this.a.t();
            int v0_2 = this.b;
            p6.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v2_1 = p6.rememberedValue();
            Object v3_0 = androidx.compose.runtime.Composer.Companion;
            if (v2_1 == v3_0.getEmpty()) {
                v2_1 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$5$1$1(v0_2);
                p6.updateRememberedValue(v2_1);
            }
            p6.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v2_3 = ((kotlin.jvm.functions.Function0) v2_1);
            int v0_3 = this.b;
            p6.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v1_3 = p6.rememberedValue();
            if (v1_3 == v3_0.getEmpty()) {
                v1_3 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$5$2$1(v0_3);
                p6.updateRememberedValue(v1_3);
            }
            p6.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$StepperRow(v7_2, v2_3, ((kotlin.jvm.functions.Function0) v1_3), p6, 432);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
