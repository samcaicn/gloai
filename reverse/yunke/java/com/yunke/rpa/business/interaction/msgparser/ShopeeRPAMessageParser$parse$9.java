package com.yunke.rpa.business.interaction.msgparser;
final class ShopeeRPAMessageParser$parse$9 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic String $msg;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $sender;

    public ShopeeRPAMessageParser$parse$9(kotlin.jvm.internal.Ref$ObjectRef p1, String p2)
    {
        this.$sender = p1;
        this.$msg = p2;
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
        kotlinx.coroutines.flow.q v0_3 = this.$sender.element;
        String v3_2 = this.$msg;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("弹幕：  ");
        v1_1.append(v0_3);
        v1_1.append(" ： ");
        v1_1.append(v3_2);
        String v3_1 = v1_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_1, "message");
        h.a.a.setValue(v3_1);
        return;
    }
}
