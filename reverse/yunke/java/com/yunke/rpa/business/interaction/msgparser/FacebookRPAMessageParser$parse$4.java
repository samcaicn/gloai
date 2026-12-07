package com.yunke.rpa.business.interaction.msgparser;
final class FacebookRPAMessageParser$parse$4 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic String $nickname;
    final synthetic com.yunke.rpa.business.interaction.msgparser.d this$0;

    public FacebookRPAMessageParser$parse$4(String p1, com.yunke.rpa.business.interaction.msgparser.d p2)
    {
        this.$nickname = p1;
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
        kotlinx.coroutines.flow.q v0_0 = this.$nickname;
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
