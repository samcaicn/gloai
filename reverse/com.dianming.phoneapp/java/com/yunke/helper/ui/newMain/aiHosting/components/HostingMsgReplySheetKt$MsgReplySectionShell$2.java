package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingMsgReplySheetKt$MsgReplySectionShell$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function2 a;
    final synthetic int b;

    HostingMsgReplySheetKt$MsgReplySectionShell$2(kotlin.jvm.functions.Function2 p1, int p2)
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

    public final void invoke(androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMsgReplySheetKt.access$MsgReplySectionShell(this.a, p2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.b | 1)));
        return;
    }
}
