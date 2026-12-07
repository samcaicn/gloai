package com.yunke.rpa.business.newinteraction.producer.old;
final class OldInteractionProducer$start$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.old.f this$0;

    public OldInteractionProducer$start$3(com.yunke.rpa.business.newinteraction.producer.old.f p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$start$3(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$start$3) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v7_1 = new IllegalStateException;
            v7_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v7_1;
        } else {
            kotlin.e.b(p8);
            int v8_5 = this.this$0.g;
            if (v8_5 != 0) {
                v8_5.clear();
            }
            int v8_1 = this.this$0;
            com.yunke.api.live.model.LiveInfo v4 = this.this$0.a;
            v8_1.g = com.yunke.rpa.business.interaction.dataengine.z.a(v8_1.a.getTaskInfo().getLivePlatform(), this.this$0.a.getTaskInfo().getTaskId(), v4, v4.getRoomNumber(), new com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$start$3$1(this.this$0));
            kotlin.l v7_3 = this.this$0.g;
            if (v7_3 != null) {
                int v8_2 = v7_3.size();
                int v0_9 = 0;
                while (v0_9 < v8_2) {
                    com.yunke.rpa.business.interaction.dataengine.x v1_1 = v7_3.get(v0_9);
                    v0_9++;
                    ((com.yunke.rpa.business.interaction.dataengine.x) v1_1).a();
                }
            }
            return kotlin.l.a;
        }
    }
}
