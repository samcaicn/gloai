package com.yunke.rpa.business.newinteraction.consumer;
final class RpaInteractionConsumer$processCommentNotMatch$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.business.newinteraction.model.CommentData $commentData;
    final synthetic com.yunke.rpa.business.newinteraction.model.InteractionTask $interactionTask;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.consumer.i this$0;

    public RpaInteractionConsumer$processCommentNotMatch$1(com.yunke.rpa.business.newinteraction.model.CommentData p1, com.yunke.rpa.business.newinteraction.consumer.i p2, com.yunke.rpa.business.newinteraction.model.InteractionTask p3, kotlin.coroutines.c p4)
    {
        this.$commentData = p1;
        this.this$0 = p2;
        this.$interactionTask = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$processCommentNotMatch$1(this.$commentData, this.this$0, this.$interactionTask, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$processCommentNotMatch$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        com.yunke.rpa.business.newinteraction.model.CommentData v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.newinteraction.consumer.i v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p11);
                Object v11_6;
                Object v11_15 = this.$commentData.getNickname();
                if (v11_15 == null) {
                    v11_6 = 0;
                } else {
                    if (v11_15.length() != 0) {
                        v11_6 = (this.$commentData.getNickname().length() + 2);
                    } else {
                    }
                }
                int v3_1;
                com.yunke.rpa.business.newinteraction.consumer.i v4_3 = this.this$0.a.getTaskInfo().getLivePlatform();
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4_3, "livePlatform");
                com.yunke.rpa.business.newinteraction.consumer.i v4_5 = i.a.a[v4_3.ordinal()];
                if ((v4_5 == 1) || (v4_5 == 2)) {
                    v3_1 = 49;
                } else {
                    if ((v4_5 == 3) || (v4_5 == 5)) {
                        v3_1 = 39;
                    } else {
                        v3_1 = 149;
                    }
                }
                String v6_0 = this.this$0.b(kotlin.ranges.a.d((v3_1 - v11_6), 0));
                com.yunke.rpa.business.newinteraction.consumer.i v4_6 = this.this$0;
                String v7_0 = this.$commentData.getContent();
                String v5_2 = this.$commentData.getNickname();
                this.label = 1;
                v4_6.getClass();
                p11 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.business.newinteraction.consumer.RpaInteractionConsumer$getReplyByAgent$2(v4_6, v5_2, v6_0, v7_0, 0), this);
                if (p11 != v0_0) {
                    if (((String) p11) != null) {
                        if (((String) p11).length() != 0) {
                            Object v11_14 = this.this$0;
                            if (v11_14.f) {
                                v11_14.g(this.$interactionTask, new com.yunke.rpa.business.newinteraction.model.CommentData(((String) p11), this.$commentData.getNickname(), 0, this.$commentData.getCommentBarrageId(), 0, 0, 52, 0));
                            }
                        } else {
                        }
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    com.yunke.rpa.business.newinteraction.model.CommentData v10_2 = new IllegalStateException;
                    v10_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_2;
                } else {
                    kotlin.e.b(p11);
                }
            }
        } catch (com.yunke.rpa.business.newinteraction.model.CommentData v0_5) {
            timber.log.Timber.a.v("RpaInteractionConsumer").s(v0_5);
        }
        return kotlin.l.a;
    }
}
