package com.yunke.rpa.business.interaction.msgparser;
final class FacebookRPAMessageParser$parse$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic String $content;

    public FacebookRPAMessageParser$parse$2(String p1)
    {
        this.$content = p1;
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
        String v2_1 = this.$content;
        kotlinx.coroutines.flow.q v0_2 = new StringBuilder();
        v0_2.append("抓取：");
        v0_2.append(v2_1);
        String v2_2 = v0_2.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_2, "message");
        h.a.a.setValue(v2_2);
        return;
    }
}
