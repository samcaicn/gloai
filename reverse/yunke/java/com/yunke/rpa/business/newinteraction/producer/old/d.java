package com.yunke.rpa.business.newinteraction.producer.old;
public final class d implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.rpa.business.newinteraction.producer.old.f a;

    public d(com.yunke.rpa.business.newinteraction.producer.old.f p1)
    {
        this.a = p1;
        return;
    }

    public final Object emit(Object p7, kotlin.coroutines.c p8)
    {
        ((Number) p7).longValue();
        kotlin.l v6_3 = this.a.k;
        if ((v6_3 != null) && (v6_3.d.compareAndSet(0, 1))) {
            kotlinx.coroutines.g.b(((kotlinx.coroutines.m0) v6_3.a.f.getValue()), 0, 0, new com.yunke.rpa.business.newinteraction.producer.old.OldRemoteServerProducer$getRemoteTask$1(v6_3, 0), 3, 0);
        }
        return kotlin.l.a;
    }
}
