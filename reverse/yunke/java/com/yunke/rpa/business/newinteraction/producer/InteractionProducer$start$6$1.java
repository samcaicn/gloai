package com.yunke.rpa.business.newinteraction.producer;
final class InteractionProducer$start$6$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.rpa.business.newinteraction.producer.i this$0;

    public InteractionProducer$start$6$1(com.yunke.rpa.business.newinteraction.producer.i p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.l.a;
    }

    public final void invoke(java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "msgList");
        if (!p9.isEmpty()) {
            com.yunke.rpa.business.newinteraction.producer.i v0_2 = this.this$0;
            kotlinx.coroutines.g.b(((kotlinx.coroutines.m0) v0_2.f.getValue()), 0, 0, new com.yunke.rpa.business.newinteraction.producer.InteractionProducer$processNewMessage$1(p9, v0_2, 0), 3, 0);
            this.this$0.e.invoke(p9);
            return;
        } else {
            return;
        }
    }
}
