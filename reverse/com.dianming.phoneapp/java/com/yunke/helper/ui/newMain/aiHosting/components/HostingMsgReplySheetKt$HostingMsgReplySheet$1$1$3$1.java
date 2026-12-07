package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$3$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState a;
    final synthetic kotlin.jvm.functions.Function1 b;

    HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$3$1(com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p1, kotlin.jvm.functions.Function1 p2)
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

    public final void invoke(androidx.compose.runtime.Composer p9, int p10)
    {
        if (((p10 & 11) == 2) && (p9.getSkipping())) {
            p9.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(540327784, p10, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HostingMsgReplySheet.kt:134)");
            }
            String v10_3;
            int v0_2 = 0;
            if (this.a.s() != 1) {
                v10_3 = 0;
            } else {
                v10_3 = 1;
            }
            String v3_1 = this.b;
            p9.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v5_0 = p9.rememberedValue();
            androidx.compose.runtime.Composer$Companion v6 = androidx.compose.runtime.Composer.Companion;
            if (v5_0 == v6.getEmpty()) {
                v5_0 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$3$1$1$1(v3_1);
                p9.updateRememberedValue(v5_0);
            }
            p9.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$BadgeChip("按照会话(单条消息)提交", v10_3, ((kotlin.jvm.functions.Function0) v5_0), p9, 390);
            if (this.a.s() == 2) {
                v0_2 = 1;
            }
            String v10_6 = this.b;
            p9.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v1_1 = p9.rememberedValue();
            if (v1_1 == v6.getEmpty()) {
                v1_1 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$3$1$2$1(v10_6);
                p9.updateRememberedValue(v1_1);
            }
            p9.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$BadgeChip("按照”人“为维度提交", v0_2, ((kotlin.jvm.functions.Function0) v1_1), p9, 390);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
