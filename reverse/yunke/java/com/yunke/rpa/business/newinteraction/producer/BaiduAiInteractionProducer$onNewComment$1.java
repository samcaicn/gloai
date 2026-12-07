package com.yunke.rpa.business.newinteraction.producer;
final class BaiduAiInteractionProducer$onNewComment$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.BarrageEntity $barrageEntity;
    Object L$0;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.c this$0;

    public BaiduAiInteractionProducer$onNewComment$1(com.yunke.rpa.business.newinteraction.producer.c p1, com.yunke.rpa.model.db.BarrageEntity p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$barrageEntity = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$onNewComment$1(this.this$0, this.$barrageEntity, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$onNewComment$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object[] v0_1;
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p7);
                timber.log.Timber$a v7_9 = this.this$0;
                String v1_0 = this.$barrageEntity.getNickname();
                v7_9.getClass();
                timber.log.Timber$a v7_4 = ((com.yunke.rpa.data.b) this.this$0.e.getValue());
                int v4_1 = this.this$0.b;
                String v5_1 = this.$barrageEntity.getMsg();
                this.L$0 = v1_0;
                this.label = 1;
                if (v7_4.b(v4_1, v1_0, v5_1, this) != v0_0) {
                    v0_1 = v1_0;
                    kotlin.l v6_4 = this.$barrageEntity.getMsg();
                    String v1_4 = new StringBuilder();
                    v1_4.append("pushDanmuInteract：");
                    v1_4.append(v0_1);
                    v1_4.append("：");
                    v1_4.append(v6_4);
                    Object[] v0_5 = new Object[0];
                    timber.log.Timber.a.a(v1_4.toString(), v0_5);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    v0_1 = ((String) this.L$0);
                    kotlin.e.b(p7);
                }
            }
        } catch (kotlin.l v6_2) {
            Object[] v0_3 = new Object[0];
            timber.log.Timber.a.t(v6_2, "onNewComment", v0_3);
        }
        return kotlin.l.a;
    }
}
