package com.yunke.rpa.business.newinteraction.producer;
final class InteractionProducer$handleAppFollow$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.rpa.business.newinteraction.producer.i this$0;

    public InteractionProducer$handleAppFollow$1(com.yunke.rpa.business.newinteraction.producer.i p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p30)
    {
        com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v0_0 = this;
        this.result = p30;
        this.label = (this.label | -2147483648);
        String v1_5 = this.this$0;
        v1_5.getClass();
        com.yunke.rpa.model.db.MatchingRuleRecordEntity v3_4 = this.label;
        if ((v3_4 & -2147483648) == 0) {
            v0_0 = new com.yunke.rpa.business.newinteraction.producer.InteractionProducer$handleAppFollow$1(v1_5, this);
        } else {
            this.label = (v3_4 - -2147483648);
        }
        com.yunke.rpa.business.newinteraction.model.InteractionTask v2_10;
        int v4_13;
        int v13;
        com.yunke.rpa.model.db.MatchingRuleRecordEntity v3_2;
        com.yunke.rpa.business.newinteraction.model.InteractionTask v2_9 = v0_0.result;
        com.yunke.rpa.model.db.MatchingRuleRecordEntity v3_1 = kotlin.coroutines.intrinsics.a.e();
        int v4_9 = v0_0.label;
        if (v4_9 == 0) {
            kotlin.e.b(v2_9);
            v2_10 = new kotlin.jvm.internal.Ref$BooleanRef();
            v1_5.b.getQueue().size();
            int v4_12 = v1_5.h;
            if (v4_12 != 0) {
                com.yunke.rpa.business.newinteraction.model.CommentData v7_3 = v1_5.b.getQueue().size();
                v0_0.L$0 = v1_5;
                v0_0.L$1 = 0;
                v0_0.L$2 = v2_10;
                v0_0.Z$0 = 0;
                v0_0.label = 1;
                com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v0_13 = v4_12.e(0, v7_3, v0_0);
                if (v0_13 != v3_1) {
                    v3_2 = v2_10;
                    v13 = 0;
                    v4_13 = 0;
                    v2_9 = v0_13;
                    com.yunke.rpa.business.newinteraction.model.InteractionTask v2_13 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v2_9);
                    if (v2_13 != null) {
                        if (v2_13.getMatch_rule_reply_url().length() > 0) {
                            com.yunke.rpa.business.newinteraction.model.InteractionTask v14_0 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.USER_ACTION, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_FOLLOW, 0, (System.currentTimeMillis() + ((long) 120000)), 0, 0, new com.yunke.rpa.business.newinteraction.model.AudioData(v2_13.getMatch_rule_reply_url(), (((long) v2_13.getMatch_rule_replay_duration()) * 1000), 0, 0, 12, 0), 105, 0);
                            v3_2.element = 1;
                            v1_5.getClass();
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v14_0, "interactionTask");
                            v1_5.c.offer(v14_0);
                        }
                        com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v0_2 = v2_13.getReplayContent();
                        if ((v0_2 != null) && (v0_2.length() != 0)) {
                            com.yunke.rpa.business.newinteraction.model.InteractionTask v2_7;
                            String v9_0 = kotlin.text.StringsKt__StringsKt.m0(v4_13.getNickname(), "* ");
                            com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v0_5 = v2_13.getReplayContent();
                            com.yunke.rpa.business.newinteraction.model.InteractionTask v2_3 = v1_5.a.getTaskInfo().getLivePlatform();
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_5, "content");
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_3, "livePlatform");
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_3, "livePlatform");
                            com.yunke.rpa.business.newinteraction.model.InteractionTask v2_6 = i.a.a[v2_3.ordinal()];
                            if ((v2_6 == 1) || (v2_6 == 2)) {
                                v2_7 = 49;
                            } else {
                                if ((v2_6 == 3) || (v2_6 == 5)) {
                                    v2_7 = 39;
                                } else {
                                    v2_7 = 149;
                                }
                            }
                            int v4_8;
                            if (v9_0 == null) {
                                v4_8 = 0;
                            } else {
                                v4_8 = v9_0.length();
                            }
                            if (v4_8 > 0) {
                                v4_8 += 2;
                            }
                            int v6_0 = kotlin.ranges.a.d((v2_7 - v4_8), 0);
                            if ((v0_5.length() + v4_8) > v2_7) {
                                v0_5 = kotlin.text.v.d1(v0_5, v6_0);
                            }
                            long v19_0 = (System.currentTimeMillis() + ((long) 120000));
                            com.yunke.rpa.business.newinteraction.model.CommentData v24_0 = new com.yunke.rpa.business.newinteraction.model.CommentData;
                            v24_0(v0_5, v9_0, 0, 0, 0, v13, 28, 0);
                            com.yunke.rpa.business.newinteraction.model.InteractionTask v14_4 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.USER_ACTION, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_FOLLOW, 0, v19_0, 0, 0, v24_0, 105, 0);
                            v3_2.element = 1;
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v14_4, "interactionTask");
                            if (v13 == 0) {
                                v1_5.b.offer(v14_4);
                            } else {
                                v1_5.d.offer(v14_4);
                            }
                        } else {
                            return d4.a.a(v3_2.element);
                        }
                    }
                    v2_10 = v3_2;
                } else {
                    return v3_1;
                }
            }
        } else {
            if (v4_9 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                String v1_4 = v0_0.Z$0;
                v3_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v0_0.L$2);
                v4_13 = ((com.yunke.rpa.model.db.FollowEntity) v0_0.L$1);
                com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v0_17 = ((com.yunke.rpa.business.newinteraction.producer.i) v0_0.L$0);
                kotlin.e.b(v2_9);
                v13 = v1_4;
                v1_5 = v0_17;
            }
        }
        return d4.a.a(v2_10.element);
    }
}
