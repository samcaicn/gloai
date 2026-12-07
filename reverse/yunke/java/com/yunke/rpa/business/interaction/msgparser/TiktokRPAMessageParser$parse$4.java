package com.yunke.rpa.business.interaction.msgparser;
final class TiktokRPAMessageParser$parse$4 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.rpa.model.TikTokBarrageInfo $info;
    final synthetic com.yunke.rpa.business.interaction.msgparser.m this$0;

    public TiktokRPAMessageParser$parse$4(com.yunke.rpa.model.TikTokBarrageInfo p1, com.yunke.rpa.business.interaction.msgparser.m p2)
    {
        this.$info = p1;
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
        kotlinx.coroutines.flow.q v0_3 = this.$info.getName();
        long v1 = this.this$0.d;
        String v3_3 = new StringBuilder;
        v3_3();
        v3_3.append(v0_3);
        v3_3.append(" 关注了主播, 本场关注数= ");
        v3_3.append(v1);
        String v3_1 = v3_3.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_1, "message");
        h.a.a.setValue(v3_1);
        return;
    }
}
