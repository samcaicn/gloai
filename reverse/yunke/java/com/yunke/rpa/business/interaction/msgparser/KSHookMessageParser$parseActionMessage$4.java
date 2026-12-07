package com.yunke.rpa.business.interaction.msgparser;
final class KSHookMessageParser$parseActionMessage$4 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.api.live.model.BaseMessageNano $message;
    final synthetic com.yunke.rpa.business.interaction.msgparser.e this$0;

    public KSHookMessageParser$parseActionMessage$4(com.yunke.api.live.model.BaseMessageNano p1, com.yunke.rpa.business.interaction.msgparser.e p2)
    {
        this.$message = p1;
        this.this$0 = p2;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        kotlinx.coroutines.flow.q v0_4 = this.$message.getUserName();
        long v1 = this.this$0.e;
        String v4_3 = new StringBuilder;
        v4_3();
        v4_3.append("点赞：  ");
        v4_3.append(v0_4);
        v4_3.append(" , 本场点赞= ");
        v4_3.append(v1);
        String v4_1 = v4_3.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4_1, "message");
        h.a.a.setValue(v4_1);
        return;
    }
}
