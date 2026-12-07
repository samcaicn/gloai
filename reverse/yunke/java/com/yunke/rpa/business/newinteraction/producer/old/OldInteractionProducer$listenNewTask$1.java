package com.yunke.rpa.business.newinteraction.producer.old;
final class OldInteractionProducer$listenNewTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.old.f this$0;

    public OldInteractionProducer$listenNewTask$1(com.yunke.rpa.business.newinteraction.producer.old.f p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$listenNewTask$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$listenNewTask$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.newinteraction.producer.old.b v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p5);
            com.yunke.rpa.business.newinteraction.producer.old.b v1_2 = new com.yunke.rpa.business.newinteraction.producer.old.b(this.this$0);
            this.label = 1;
            kotlin.l v4_1 = com.yunke.rpa.business.newinteraction.b.a.collect(new com.yunke.rpa.business.newinteraction.producer.old.c(v1_2), this);
            if (v4_1 != kotlin.coroutines.intrinsics.a.e()) {
                v4_1 = kotlin.l.a;
            }
            if (v4_1 == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
            }
        }
        return kotlin.l.a;
    }
}
