package com.yunke.rpa.business.newinteraction.producer;
final class InteractionProducer$start$4 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.rpa.business.newinteraction.producer.i this$0;

    public InteractionProducer$start$4(com.yunke.rpa.business.newinteraction.producer.i p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final Integer invoke()
    {
        return Integer.valueOf(this.this$0.b.getQueue().size());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
