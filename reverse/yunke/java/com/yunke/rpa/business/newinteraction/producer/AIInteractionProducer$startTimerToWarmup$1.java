package com.yunke.rpa.business.newinteraction.producer;
final class AIInteractionProducer$startTimerToWarmup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.b this$0;

    public AIInteractionProducer$startTimerToWarmup$1(com.yunke.rpa.business.newinteraction.producer.b p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.rpa.business.newinteraction.producer.AIInteractionProducer$startTimerToWarmup$1 v0_1 = new com.yunke.rpa.business.newinteraction.producer.AIInteractionProducer$startTimerToWarmup$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.AIInteractionProducer$startTimerToWarmup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p20)
    {
        com.yunke.rpa.business.newinteraction.model.InteractionTask v6_0;
        String v2_0;
        Object[] v1_1 = kotlin.coroutines.intrinsics.a.e();
        String v2_3 = this.label;
        if (v2_3 == null) {
            kotlin.e.b(p20);
            v2_0 = ((kotlinx.coroutines.m0) this.L$0);
            if (!kotlinx.coroutines.n0.e(v2_0)) {
                Object[] v1_2 = new Object[0];
                timber.log.Timber.a.a("取消定时生成ai暖场", v1_2);
                return kotlin.l.a;
            } else {
                com.yunke.rpa.business.newinteraction.model.InteractionTask v6_9 = (((long) this.this$0.c.getAiNumberPersonLiveTime()) * 1000);
                this.L$0 = v2_0;
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(v6_9, this) != v1_1) {
                    com.yunke.rpa.business.newinteraction.model.InteractionTask v6_11 = this.this$0;
                    this.L$0 = v2_0;
                    this.label = 2;
                    v6_11.getClass();
                    v6_0 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.business.newinteraction.producer.AIInteractionProducer$getReplyByAgent$2(v6_11, 0), this);
                    if (v6_0 == v1_1) {
                    }
                }
            }
        } else {
            if (v2_3 == 1) {
                v2_0 = ((kotlinx.coroutines.m0) this.L$0);
                kotlin.e.b(p20);
            } else {
                if (v2_3 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_0 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p20);
                    v6_0 = p20;
                    Object[] v8_1 = ((String) v6_0);
                    if (v8_1 != null) {
                        com.yunke.rpa.business.newinteraction.model.InteractionTask v6_3 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.TIMED_INTERACT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_AI_WARM_UP, 0, (System.currentTimeMillis() + ((long) 20000)), 0, 0, new com.yunke.rpa.business.newinteraction.model.CommentData(v8_1, 0, 0, 0, 0, 0, 12, 0), 73, 0);
                        Object[] v8_3 = new Object[0];
                        timber.log.Timber.a.k("生成ai暖场", v8_3);
                        this.this$0.b.invoke(v6_3);
                    } else {
                        return kotlin.l.a;
                    }
                }
            }
        }
        return v1_1;
    }
}
