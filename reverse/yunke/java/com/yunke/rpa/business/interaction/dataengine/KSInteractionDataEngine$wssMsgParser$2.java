package com.yunke.rpa.business.interaction.dataengine;
final class KSInteractionDataEngine$wssMsgParser$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic String $roomNumber;
    final synthetic long $taskId;
    final synthetic com.yunke.rpa.business.interaction.dataengine.o0 this$0;

    public KSInteractionDataEngine$wssMsgParser$2(String p1, long p2, com.yunke.rpa.business.interaction.dataengine.o0 p4)
    {
        this.$roomNumber = p1;
        this.$taskId = p2;
        this.this$0 = p4;
        super(0);
        return;
    }

    public final com.yunke.rpa.business.interaction.msgparser.f invoke()
    {
        com.yunke.rpa.business.interaction.msgparser.f v0_0 = this.$roomNumber;
        String v1 = 0;
        if (v0_0 != null) {
            v1 = kotlin.text.StringsKt__StringsKt.O0(v0_0, "/", 0, 2, 0);
        }
        if (v1 == null) {
            v1 = "";
        }
        return new com.yunke.rpa.business.interaction.msgparser.f(this.$taskId, this.this$0.d, v1);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
