package com.yunke.rpa.business.newinteraction.producer;
final class InteractionProducer$handleAppBarrageRule$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.rpa.business.newinteraction.producer.i this$0;

    public InteractionProducer$handleAppBarrageRule$1(com.yunke.rpa.business.newinteraction.producer.i p1, kotlin.coroutines.c p2)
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
            v0_0 = new com.yunke.rpa.business.newinteraction.producer.InteractionProducer$handleAppBarrageRule$1(v1_5, this);
        } else {
            this.label = (v3_4 - -2147483648);
        }
        com.yunke.rpa.model.db.MatchingRuleRecordEntity v3_2;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType v4_11;
        com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v0_6;
        com.yunke.rpa.business.newinteraction.model.InteractionTask v2_5;
        com.yunke.rpa.business.newinteraction.model.InteractionTask v2_3 = v0_0.result;
        com.yunke.rpa.model.db.MatchingRuleRecordEntity v3_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType v4_9 = v0_0.label;
        if (v4_9 == null) {
            kotlin.e.b(v2_3);
            v2_5 = new kotlin.jvm.internal.Ref$BooleanRef();
            com.yunke.rpa.business.newinteraction.model.RPAInteractionType v4_10 = v1_5.h;
            if (v4_10 != null) {
                v0_0.L$0 = v1_5;
                v0_0.L$1 = 0;
                v0_0.L$2 = v2_5;
                v0_0.Z$0 = 0;
                v0_0.label = 1;
                com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v0_5 = v4_10.d(0, v0_0);
                if (v0_5 != v3_1) {
                    v3_2 = v2_5;
                    v4_11 = 0;
                    v2_3 = v0_5;
                    v0_6 = 0;
                    com.yunke.rpa.business.newinteraction.model.InteractionTask v2_8 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v2_3);
                    if (v2_8 != null) {
                        long v7_7;
                        if (v2_8.getMatch_rule_reply_url().length() <= 0) {
                            v7_7 = 0;
                        } else {
                            v7_7 = 1;
                        }
                        int v8_5;
                        int v8_3 = v2_8.getReplayContent();
                        if ((v8_3 != 0) && (v8_3.length() != 0)) {
                            v8_5 = 0;
                        } else {
                            v8_5 = 1;
                        }
                        if ((v7_7 != 0) || (v8_5 == 0)) {
                            if ((v7_7 == 0) || (v8_5 != 0)) {
                                if (v7_7 == 0) {
                                    com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v9_0 = com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.SCREEN;
                                } else {
                                    v9_0 = com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE;
                                }
                            } else {
                                v9_0 = com.yunke.live.interaction.InteractionReplyDecider.a.a(v1_5.a.getInteractionReplyVoiceRatio());
                            }
                            if ((v7_7 != 0) && ((v9_0 == com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE) || (v9_0 == com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH))) {
                                com.yunke.rpa.business.newinteraction.model.CommentData v12_0 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_MATCH, 0, (System.currentTimeMillis() + ((long) 120000)), 0, 0, new com.yunke.rpa.business.newinteraction.model.AudioData(v2_8.getMatch_rule_reply_url(), (1000 * ((long) v2_8.getMatch_rule_replay_duration())), 0, 0, 12, 0), 105, 0);
                                v1_5.getClass();
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_0, "interactionTask");
                                v1_5.c.offer(v12_0);
                                v3_2.element = 1;
                            }
                            if ((v8_5 == 0) && ((v9_0 == com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.SCREEN) || (v9_0 == com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH))) {
                                com.yunke.rpa.business.newinteraction.model.RPAInteractionType v4_7;
                                com.yunke.rpa.business.newinteraction.model.InteractionTask v2_2 = v2_8.getReplayContent();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
                                String v14_0 = kotlin.text.StringsKt__StringsKt.m0(v4_11.getNickname(), "* ");
                                com.yunke.rpa.business.newinteraction.model.RPAInteractionType v4_4 = v1_5.a.getTaskInfo().getLivePlatform();
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_2, "content");
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4_4, "livePlatform");
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4_4, "livePlatform");
                                com.yunke.rpa.business.newinteraction.model.RPAInteractionType v4_6 = i.a.a[v4_4.ordinal()];
                                if ((v4_6 == 1) || (v4_6 == 2)) {
                                    v4_7 = 49;
                                } else {
                                    if ((v4_6 == 3) || (v4_6 == 5)) {
                                        v4_7 = 39;
                                    } else {
                                        v4_7 = 149;
                                    }
                                }
                                com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType v6_13;
                                if (v14_0 == null) {
                                    v6_13 = 0;
                                } else {
                                    v6_13 = v14_0.length();
                                }
                                if (v6_13 > null) {
                                    v6_13 += 2;
                                }
                                long v7_1 = kotlin.ranges.a.d((v4_7 - v6_13), 0);
                                if ((v2_2.length() + v6_13) > v4_7) {
                                    v2_2 = kotlin.text.v.d1(v2_2, v7_1);
                                }
                                String v13_1 = v2_2;
                                long v7_3 = (System.currentTimeMillis() + ((long) 120000));
                                com.yunke.rpa.business.newinteraction.model.CommentData v25_1 = new com.yunke.rpa.business.newinteraction.model.CommentData;
                                v25_1(v13_1, v14_0, 0, 0, 0, 0, 60, 0);
                                com.yunke.rpa.business.newinteraction.model.InteractionTask v15_2 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_MATCH, 0, v7_3, 0, 0, v25_1, 105, 0);
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v15_2, "interactionTask");
                                if (v0_6 == null) {
                                    v1_5.b.offer(v15_2);
                                } else {
                                    v1_5.d.offer(v15_2);
                                }
                                v3_2.element = 1;
                            }
                        }
                    }
                    v2_5 = v3_2;
                } else {
                    return v3_1;
                }
            }
        } else {
            if (v4_9 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                String v1_3 = v0_0.Z$0;
                v3_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v0_0.L$2);
                v4_11 = ((com.yunke.rpa.model.db.BarrageEntity) v0_0.L$1);
                com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v0_10 = ((com.yunke.rpa.business.newinteraction.producer.i) v0_0.L$0);
                kotlin.e.b(v2_3);
                v1_5 = v0_10;
                v0_6 = v1_3;
            }
        }
        return d4.a.a(v2_5.element);
    }
}
