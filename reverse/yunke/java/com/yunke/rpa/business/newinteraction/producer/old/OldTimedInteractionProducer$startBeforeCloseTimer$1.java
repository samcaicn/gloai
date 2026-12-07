package com.yunke.rpa.business.newinteraction.producer.old;
final class OldTimedInteractionProducer$startBeforeCloseTimer$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.rpa.model.CommonInteractionRule $beforeCloseRule;
    final synthetic long $delay;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.old.h this$0;

    public OldTimedInteractionProducer$startBeforeCloseTimer$1(long p1, com.yunke.api.rpa.model.CommonInteractionRule p3, com.yunke.rpa.business.newinteraction.producer.old.h p4, kotlin.coroutines.c p5)
    {
        this.$delay = p1;
        this.$beforeCloseRule = p3;
        this.this$0 = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.rpa.business.newinteraction.producer.old.OldTimedInteractionProducer$startBeforeCloseTimer$1(this.$delay, this.$beforeCloseRule, this.this$0, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.old.OldTimedInteractionProducer$startBeforeCloseTimer$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p20)
    {
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType v1_2 = kotlin.coroutines.intrinsics.a.e();
        String v2_3 = this.label;
        long v3_4 = 0;
        if (v2_3 == null) {
            kotlin.e.b(p20);
            int v6_4 = this.$delay;
            if (v6_4 > 0) {
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(v6_4, this) == v1_2) {
                    return v1_2;
                }
            }
        } else {
            if (v2_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(p20);
            }
        }
        String v2_2 = new Object[0];
        timber.log.Timber.a.a("触发关播前互动", v2_2);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType v1_5 = this.$beforeCloseRule.getNextVoiceReply();
        if (v1_5 != null) {
            com.yunke.rpa.business.newinteraction.model.InteractionTask v5_9 = v1_5.getReply();
            if ((v5_9 != null) && (v5_9.length() != 0)) {
                int v11_1 = v1_5.getReply();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v11_1);
                com.yunke.rpa.business.newinteraction.model.RPAInteractionType v1_6 = v1_5.getDuration();
                if (v1_6 != null) {
                    v3_4 = (((long) v1_6.intValue()) * 1000);
                }
                int v6_3 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.TIMED_INTERACT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_BEFORE_CLOSE, 0, ((this.this$0.b.getTaskInfo().getRemainStopTime() + System.currentTimeMillis()) - ((long) 10000)), 0, 0, new com.yunke.rpa.business.newinteraction.model.AudioData(v11_1, v3_4, 0, 0, 12, 0), 105, 0);
                com.yunke.rpa.business.newinteraction.model.RPAInteractionType v1_13 = this.this$0.a;
                v1_13.getClass();
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6_3, "interactionTask");
                v1_13.c.offer(v6_3);
            }
        }
        if (this.this$0.a.a.getTaskInfo().isLocalTask()) {
            com.yunke.rpa.business.newinteraction.model.RPAInteractionType v1_21 = this.$beforeCloseRule.getNextTextReply();
            if (v1_21 != null) {
                String v4 = v1_21.getReply();
                if (v4 != null) {
                    com.yunke.rpa.business.newinteraction.model.CommentData v15_0 = new com.yunke.rpa.business.newinteraction.model.CommentData;
                    v15_0(v4, 0, 0, 0, 0, 0, 60, 0);
                    com.yunke.rpa.business.newinteraction.model.InteractionTask v5_7 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.TIMED_INTERACT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_BEFORE_CLOSE, 0, ((this.this$0.b.getTaskInfo().getRemainStopTime() + System.currentTimeMillis()) - ((long) 30000)), 0, 0, v15_0, 73, 0);
                    com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v0_2 = this.this$0.a;
                    v0_2.getClass();
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_7, "interactionTask");
                    v0_2.d.offer(v5_7);
                    return kotlin.l.a;
                }
            }
            return kotlin.l.a;
        }
        return kotlin.l.a;
    }
}
