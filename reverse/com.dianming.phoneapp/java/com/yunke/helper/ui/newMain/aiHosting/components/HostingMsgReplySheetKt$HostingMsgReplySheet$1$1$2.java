package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState a;
    final synthetic kotlin.jvm.functions.Function1 b;

    HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$2(com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p1, kotlin.jvm.functions.Function1 p2)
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

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        if (((p5 & 11) == 2) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1127534583, p5, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheet.<anonymous>.<anonymous>.<anonymous> (HostingMsgReplySheet.kt:106)");
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$PillFlowRow(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p4, 2097675057, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt$HostingMsgReplySheet$1$1$2$1(this.a, this.b)), p4, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
