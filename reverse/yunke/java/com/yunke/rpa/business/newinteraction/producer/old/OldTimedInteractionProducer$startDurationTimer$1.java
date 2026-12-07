package com.yunke.rpa.business.newinteraction.producer.old;
final class OldTimedInteractionProducer$startDurationTimer$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $delay;
    final synthetic com.yunke.api.rpa.model.CommonInteractionRule $durationRule;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.old.h this$0;

    public OldTimedInteractionProducer$startDurationTimer$1(long p1, com.yunke.rpa.business.newinteraction.producer.old.h p3, com.yunke.api.rpa.model.CommonInteractionRule p4, kotlin.coroutines.c p5)
    {
        this.$delay = p1;
        this.this$0 = p3;
        this.$durationRule = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        com.yunke.rpa.business.newinteraction.producer.old.OldTimedInteractionProducer$startDurationTimer$1 v0_1 = new com.yunke.rpa.business.newinteraction.producer.old.OldTimedInteractionProducer$startDurationTimer$1(this.$delay, this.this$0, this.$durationRule, p8);
        v0_1.L$0 = p7;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.old.OldTimedInteractionProducer$startDurationTimer$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p23)
    {
        kotlinx.coroutines.m0 v2_1;
        String v1_1 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.m0 v2_2 = this.label;
        if (v2_2 == null) {
            kotlin.e.b(p23);
            v2_1 = ((kotlinx.coroutines.m0) this.L$0);
        } else {
            if (v2_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_1 = ((kotlinx.coroutines.m0) this.L$0);
                kotlin.e.b(p23);
                if (this.this$0.a.c.getQueue().size() < 5) {
                    com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v4_16 = this.$durationRule.getNextVoiceReply();
                    if (v4_16 != null) {
                        long v8_1 = v4_16.getReply();
                        if ((v8_1 != 0) && (v8_1.length() != 0)) {
                            long v8_3;
                            long v14_2 = v4_16.getReply();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v14_2);
                            com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v4_17 = v4_16.getDuration();
                            if (v4_17 == null) {
                                v8_3 = 0;
                            } else {
                                v8_3 = (((long) v4_17.intValue()) * 1000);
                            }
                            com.yunke.rpa.business.newinteraction.model.InteractionTask v9_9 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.TIMED_INTERACT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_USER_SET, 0, ((System.currentTimeMillis() + ((long) (this.$durationRule.getTriggerNum() * 1000))) - ((long) 10000)), 0, 0, new com.yunke.rpa.business.newinteraction.model.AudioData(v14_2, v8_3, 0, 0, 12, 0), 73, 0);
                            com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v4_23 = this.this$0.a;
                            v4_23.getClass();
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v9_9, "interactionTask");
                            v4_23.c.offer(v9_9);
                        }
                    }
                }
                if (this.this$0.a.a.getTaskInfo().isLocalTask()) {
                    if (this.this$0.a.b.getQueue().size() <= 5) {
                        com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v4_1 = this.$durationRule.getNextTextReply();
                        if (v4_1 != null) {
                            long v8_0 = v4_1.getReply();
                            if (v8_0 != 0) {
                                com.yunke.rpa.business.newinteraction.model.CommentData v19_0 = new com.yunke.rpa.business.newinteraction.model.CommentData;
                                v19_0(v8_0, 0, 0, 0, 0, 0, 28, 0);
                                com.yunke.rpa.business.newinteraction.model.InteractionTask v9_7 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.TIMED_INTERACT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_USER_SET, 0, ((System.currentTimeMillis() + ((long) (this.$durationRule.getTriggerNum() * 1000))) - ((long) 10000)), 0, 0, v19_0, 73, 0);
                                com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v4_4 = this.this$0.a;
                                v4_4.getClass();
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v9_7, "interactionTask");
                                v4_4.b.offer(v9_7);
                            }
                        }
                    } else {
                        Object[] v5_1 = new Object[0];
                        timber.log.Timber.a.a("有较多任务，忽略本次定时任务", v5_1);
                    }
                }
            }
        }
        if (!kotlinx.coroutines.n0.e(v2_1)) {
            return kotlin.l.a;
        } else {
            com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue v4_8 = this.$delay;
            this.L$0 = v2_1;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(v4_8, this) != v1_1) {
            } else {
                return v1_1;
            }
        }
    }
}
