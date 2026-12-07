package com.yunke.rpa.business.newinteraction.producer;
final class InteractionProducer$start$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.rpa.business.newinteraction.producer.i this$0;

    public InteractionProducer$start$2(com.yunke.rpa.business.newinteraction.producer.i p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.rpa.business.newinteraction.model.InteractionTask) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.rpa.business.newinteraction.model.InteractionTask p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        this.this$0.b.offer(p2);
        return;
    }
}
