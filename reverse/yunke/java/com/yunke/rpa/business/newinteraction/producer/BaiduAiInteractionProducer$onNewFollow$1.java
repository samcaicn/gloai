package com.yunke.rpa.business.newinteraction.producer;
final class BaiduAiInteractionProducer$onNewFollow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.FollowEntity $entity;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.c this$0;

    public BaiduAiInteractionProducer$onNewFollow$1(com.yunke.rpa.business.newinteraction.producer.c p1, com.yunke.rpa.model.db.FollowEntity p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$entity = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$onNewFollow$1(this.this$0, this.$entity, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$onNewFollow$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p6);
                timber.log.Timber$a v6_2 = ((com.yunke.rpa.data.b) this.this$0.e.getValue());
                String v1_1 = this.this$0.b;
                String v4_1 = this.$entity.getNickname();
                this.label = 1;
                if (v6_2.a(v1_1, v4_1, 3, this) != v0_0) {
                    kotlin.l v5_4 = this.$entity.getNickname();
                    Object[] v0_3 = new StringBuilder();
                    v0_3.append("onNewFollow：");
                    v0_3.append(v5_4);
                    v0_3.append("}");
                    Object[] v0_4 = new Object[0];
                    timber.log.Timber.a.a(v0_3.toString(), v0_4);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (kotlin.l v5_2) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.t(v5_2, "onNewFollow", v0_1);
        }
        return kotlin.l.a;
    }
}
