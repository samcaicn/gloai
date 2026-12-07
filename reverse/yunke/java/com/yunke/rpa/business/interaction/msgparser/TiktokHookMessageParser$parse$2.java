package com.yunke.rpa.business.interaction.msgparser;
final class TiktokHookMessageParser$parse$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.api.live.model.YKDanmakuMessage $message;

    public TiktokHookMessageParser$parse$2(com.yunke.api.live.model.YKDanmakuMessage p1)
    {
        this.$message = p1;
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
        String v3_3 = this.$message.getText();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("弹幕： ");
        v1_1.append(v0_4);
        v1_1.append(" ： ");
        v1_1.append(v3_3);
        String v3_1 = v1_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_1, "message");
        h.a.a.setValue(v3_1);
        return;
    }
}
