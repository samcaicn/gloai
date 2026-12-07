package com.yunke.rpa.business.interaction.dataengine;
final class WechatInteractionDataEngine$msgParser$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic long $taskId;
    final synthetic com.yunke.rpa.business.interaction.dataengine.r this$0;

    public WechatInteractionDataEngine$msgParser$2(long p1, com.yunke.rpa.business.interaction.dataengine.r p3)
    {
        this.$taskId = p1;
        this.this$0 = p3;
        super(0);
        return;
    }

    public final com.yunke.rpa.business.interaction.msgparser.n invoke()
    {
        return new com.yunke.rpa.business.interaction.msgparser.n(this.$taskId, this.this$0.d);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
