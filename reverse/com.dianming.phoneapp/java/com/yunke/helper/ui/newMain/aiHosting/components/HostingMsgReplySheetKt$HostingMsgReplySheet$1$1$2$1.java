package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState a;
    final synthetic kotlin.jvm.functions.Function1 b;

    HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$2$1(com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p1, kotlin.jvm.functions.Function1 p2)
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

    public final void invoke(androidx.compose.runtime.Composer p7, int p8)
    {
        if (((p8 & 11) == 2) && (p7.getSkipping())) {
            p7.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2097675057, p8, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HostingMsgReplySheet.kt:107)");
            }
            boolean v8_2 = this.a.u();
            String v0_2 = this.b;
            p7.startReplaceableGroup(-492369756);
            Object v2_1 = p7.rememberedValue();
            androidx.compose.runtime.Composer$Companion v3 = androidx.compose.runtime.Composer.Companion;
            if (v2_1 == v3.getEmpty()) {
                v2_1 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$2$1$1$1(v0_2);
                p7.updateRememberedValue(v2_1);
            }
            p7.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$BadgeChip("所有消息", v8_2, ((kotlin.jvm.functions.Function0) v2_1), p7, 390);
            boolean v8_4 = this.a.v();
            String v0_4 = this.b;
            p7.startReplaceableGroup(-492369756);
            Object v2_4 = p7.rememberedValue();
            if (v2_4 == v3.getEmpty()) {
                v2_4 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$2$1$2$1(v0_4);
                p7.updateRememberedValue(v2_4);
            }
            p7.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$BadgeChip("@我的", v8_4, ((kotlin.jvm.functions.Function0) v2_4), p7, 390);
            if (this.a.C()) {
                boolean v8_8 = this.a.x();
                String v0_7 = this.b;
                p7.startReplaceableGroup(-492369756);
                Object v2_7 = p7.rememberedValue();
                if (v2_7 == v3.getEmpty()) {
                    v2_7 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$2$1$3$1(v0_7);
                    p7.updateRememberedValue(v2_7);
                }
                p7.endReplaceableGroup();
                com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$BadgeChip("仅引用消息中有@我", v8_8, ((kotlin.jvm.functions.Function0) v2_7), p7, 390);
                boolean v8_10 = this.a.w();
                String v0_9 = this.b;
                p7.startReplaceableGroup(-492369756);
                kotlin.jvm.functions.Function0 v1_3 = p7.rememberedValue();
                if (v1_3 == v3.getEmpty()) {
                    v1_3 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$2$1$4$1(v0_9);
                    p7.updateRememberedValue(v1_3);
                }
                p7.endReplaceableGroup();
                com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$BadgeChip("@我同时被引用消息中也有@我，回复时会@", v8_10, ((kotlin.jvm.functions.Function0) v1_3), p7, 390);
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
