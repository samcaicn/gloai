package com.yunke.rpa.business.interaction.dataengine;
final class TiktokInteractionDataEngine$hookMsgParser$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic long $taskId;
    final synthetic com.yunke.rpa.business.interaction.dataengine.o this$0;

    public TiktokInteractionDataEngine$hookMsgParser$2(long p1, com.yunke.rpa.business.interaction.dataengine.o p3)
    {
        this.$taskId = p1;
        this.this$0 = p3;
        super(0);
        return;
    }

    public final com.yunke.rpa.business.interaction.msgparser.l invoke()
    {
        String v4_1 = this.this$0;
        return new com.yunke.rpa.business.interaction.msgparser.l(this.$taskId, v4_1.e, v4_1.c());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
