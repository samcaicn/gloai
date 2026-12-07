package com.yunke.rpa.business.interaction.msgparser;
final class TiktokRPAMessageParser$parse$3 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.rpa.model.TikTokBarrageInfo $info;
    final synthetic com.yunke.rpa.business.interaction.msgparser.m this$0;

    public TiktokRPAMessageParser$parse$3(com.yunke.rpa.model.TikTokBarrageInfo p1, com.yunke.rpa.business.interaction.msgparser.m p2)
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
        kotlinx.coroutines.flow.q v0_4 = this.$info.getName();
        long v1 = this.this$0.f;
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
