package com.yunke.rpa.business.interaction.msgparser;
final class LazadaRPAMessageParser$parse$8 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $sender;
    final synthetic com.yunke.rpa.business.interaction.msgparser.g this$0;

    public LazadaRPAMessageParser$parse$8(kotlin.jvm.internal.Ref$ObjectRef p1, com.yunke.rpa.business.interaction.msgparser.g p2)
    {
        this.$sender = p1;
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
        kotlinx.coroutines.flow.q v0_4 = this.$sender.element;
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
