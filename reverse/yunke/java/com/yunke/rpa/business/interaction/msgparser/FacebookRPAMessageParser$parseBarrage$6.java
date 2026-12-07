package com.yunke.rpa.business.interaction.msgparser;
final class FacebookRPAMessageParser$parseBarrage$6 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic String $fixContent;
    final synthetic String $parsedSender;

    public FacebookRPAMessageParser$parseBarrage$6(String p1, String p2)
    {
        this.$parsedSender = p1;
        this.$fixContent = p2;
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
        kotlinx.coroutines.flow.q v0_0 = this.$parsedSender;
        String v3_2 = this.$fixContent;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("弹幕：");
        v1_1.append(v0_0);
        v1_1.append("：");
        v1_1.append(v3_2);
        String v3_1 = v1_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_1, "message");
        h.a.a.setValue(v3_1);
        return;
    }
}
