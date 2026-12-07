package com.yunke.rpa.business.interaction.msgparser;
final class LazadaRPAMessageParser$parse$5 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic String $fixSender;
    final synthetic com.yunke.rpa.business.interaction.msgparser.g this$0;

    public LazadaRPAMessageParser$parse$5(String p1, com.yunke.rpa.business.interaction.msgparser.g p2)
    {
        this.$fixSender = p1;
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
        kotlinx.coroutines.flow.q v0_0 = this.$fixSender;
        long v1 = this.this$0.d;
        String v3_3 = new StringBuilder;
        v3_3();
        v3_3.append(v0_0);
        v3_3.append(" 进入了直播间, 观众数：");
        v3_3.append(v1);
        String v3_1 = v3_3.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_1, "message");
        h.a.a.setValue(v3_1);
        return;
    }
}
