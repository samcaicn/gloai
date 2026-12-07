package com.yunke.rpa.business.interaction.msgparser;
final class FacebookRPAMessageParser$parseBarrage$4 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic String $fixNickname;
    final synthetic com.yunke.rpa.business.interaction.msgparser.d this$0;

    public FacebookRPAMessageParser$parseBarrage$4(String p1, com.yunke.rpa.business.interaction.msgparser.d p2)
    {
        this.$fixNickname = p1;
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
        kotlinx.coroutines.flow.q v0_0 = this.$fixNickname;
        long v1 = this.this$0.c;
        String v3_3 = new StringBuilder;
        v3_3();
        v3_3.append(v0_0);
        v3_3.append(" 关注了主播, 本场关注数= ");
        v3_3.append(v1);
        String v3_1 = v3_3.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_1, "message");
        h.a.a.setValue(v3_1);
        return;
    }
}
