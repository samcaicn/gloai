package com.yunke.rpa.business.newinteraction.consumer;
final class RpaInteractionConsumer$processAIWarmup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.business.newinteraction.model.InteractionTask $interactionTask;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.consumer.i this$0;

    public RpaInteractionConsumer$processAIWarmup$1(com.yunke.rpa.business.newinteraction.consumer.i p1, com.yunke.rpa.business.newinteraction.model.InteractionTask p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$interactionTask = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$processAIWarmup$1(this.this$0, this.$interactionTask, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$processAIWarmup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_4 = this.label;
        try {
            if (v1_4 == 0) {
                kotlin.e.b(p13);
                int v1_3;
                com.yunke.rpa.business.newinteraction.consumer.i v13_2 = ((com.yunke.rpa.data.h) this.this$0.d.getValue());
                int v1_2 = this.this$0.a.getInteractionNewRule();
                if (v1_2 == 0) {
                    v1_3 = 0;
                } else {
                    v1_3 = v1_2.getAiLanguage();
                }
                this.label = 1;
                p13 = v13_2.q(v1_3, this);
                if (p13 == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_4 != 1) {
                    kotlin.l v12_1 = new IllegalStateException;
                    v12_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_1;
                } else {
                    kotlin.e.b(p13);
                }
            }
        } catch (boolean v0_4) {
            timber.log.Timber.a.v("RpaInteractionConsumer").s(v0_4);
            return kotlin.l.a;
        }
        if (((com.yunke.rpa.model.GetSubmitRobotQuestion) p13) != null) {
            String v4 = ((com.yunke.rpa.model.GetSubmitRobotQuestion) p13).getReply();
            if (v4 != null) {
                if (v4.length() != 0) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v4, "null")) {
                        this.this$0.g(this.$interactionTask, new com.yunke.rpa.business.newinteraction.model.CommentData(v4, 0, 0, 0, 0, 0, 28, 0));
                    } else {
                    }
                } else {
                }
                return kotlin.l.a;
            }
        }
        return 0;
    }
}
