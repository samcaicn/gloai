package com.yunke.rpa.business.newinteraction.producer.old;
public final class f {
    public final com.yunke.api.live.model.LiveInfo a;
    public final com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue b;
    public final com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue c;
    public final com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue d;
    public final j4.l e;
    public final kotlin.c f;
    public java.util.ArrayList g;
    public com.yunke.rpa.business.interaction.a h;
    public com.yunke.rpa.business.newinteraction.producer.old.a i;
    public com.yunke.rpa.business.newinteraction.producer.old.h j;
    public com.yunke.rpa.business.newinteraction.producer.old.g k;
    public com.yunke.rpa.business.newinteraction.producer.c l;
    public final com.yunke.live.interaction.LiveMetricsTracker m;

    public f(com.yunke.api.live.model.LiveInfo p2, com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue p3, com.yunke.rpa.business.newinteraction.model.AudioTaskPriorityBlockingQueue p4, com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue p5, j4.l p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "rpaTaskQueue");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "audioTaskQueue");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "digitalTaskQueue");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onLivingDataChanged");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        kotlinx.coroutines.m0 v3_2 = kotlin.d.a(com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$internalDefaultScope$2.INSTANCE);
        this.f = v3_2;
        String v2_1 = p2.getLiveTaskId();
        if (v2_1 == null) {
            v2_1 = "-";
        }
        this.m = new com.yunke.live.interaction.LiveMetricsTracker(v2_1, ((kotlinx.coroutines.m0) v3_2.getValue()));
        return;
    }

    public static com.yunke.rpa.business.newinteraction.model.InteractionTask a(String p16, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p17, String p18)
    {
        return new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.USER_ACTION, p17, 0, (((long) 120000) + System.currentTimeMillis()), 0, 0, new com.yunke.rpa.business.newinteraction.model.CommentData(p16, p18, 0, 0, 0, 0, 60, 0), 105, 0);
    }

    public static final Object b(com.yunke.rpa.business.newinteraction.producer.old.f p11, com.yunke.rpa.model.db.AudienceEntity p12, boolean p13, kotlin.coroutines.jvm.internal.ContinuationImpl p14)
    {
        Object v0_1;
        p11.getClass();
        if (!(p14 instanceof com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppAudienceEnter$1)) {
            v0_1 = new com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppAudienceEnter$1(p11, p14);
        } else {
            v0_1 = ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppAudienceEnter$1) p14);
            Object v1_2 = ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppAudienceEnter$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppAudienceEnter$1) p14).label = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v11_1;
        Object v14_3;
        Boolean v4_1;
        Object v14_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_1.label;
        if (v2_0 == 0) {
            int v2_1;
            kotlin.e.b(v14_1);
            v14_3 = new kotlin.jvm.internal.Ref$BooleanRef();
            if (p13 == null) {
                v2_1 = p11.b;
            } else {
                v2_1 = p11.d;
            }
            int v2_3 = v2_1.getQueue().size();
            Boolean v4_0 = p11.h;
            if (v4_0 != null) {
                v0_1.L$0 = p11;
                v0_1.L$1 = p12;
                v0_1.L$2 = v14_3;
                v0_1.Z$0 = p13;
                v0_1.label = 1;
                Object v0_3 = v4_0.b(p12, v2_3, v0_1);
                if (v0_3 != v1_1) {
                    v4_1 = p11;
                    v11_1 = v14_3;
                    v14_1 = v0_3;
                    Object v14_4 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v14_1);
                    if ((v14_4 != null) && (v4_1.g(p13, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_ENTER, v14_4.getMatch_rule_reply_url(), v14_4.getReplayContent(), v14_4.getMatch_rule_replay_duration(), kotlin.text.StringsKt__StringsKt.m0(p12.getNickname(), "* ")))) {
                        v11_1.element = 1;
                    }
                    v14_3 = v11_1;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p13 = v0_1.Z$0;
                v11_1 = ((kotlin.jvm.internal.Ref$BooleanRef) v0_1.L$2);
                p12 = ((com.yunke.rpa.model.db.AudienceEntity) v0_1.L$1);
                Object v0_5 = ((com.yunke.rpa.business.newinteraction.producer.old.f) v0_1.L$0);
                kotlin.e.b(v14_1);
                v4_1 = v0_5;
            }
        }
        return d4.a.a(v14_3.element);
    }

    public static final Object c(com.yunke.rpa.business.newinteraction.producer.old.f p27, com.yunke.rpa.model.db.BarrageEntity p28, boolean p29, kotlin.coroutines.jvm.internal.ContinuationImpl p30)
    {
        String v3_1;
        com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v0_0 = p27;
        int v1_0 = p28;
        p27.getClass();
        if (!(p30 instanceof com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppBarrageRule$1)) {
            v3_1 = new com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppBarrageRule$1(p27, p30);
        } else {
            v3_1 = ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppBarrageRule$1) p30);
            com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v4_9 = ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppBarrageRule$1) p30).label;
            if ((v4_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppBarrageRule$1) p30).label = (v4_9 - -2147483648);
            }
        }
        int v7_2;
        kotlin.jvm.internal.Ref$BooleanRef v2_3;
        String v3_5;
        kotlin.jvm.internal.Ref$BooleanRef v2_0 = v3_1.result;
        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v4_1 = kotlin.coroutines.intrinsics.a.e();
        int v5_2 = v3_1.label;
        if (v5_2 == 0) {
            kotlin.e.b(v2_0);
            v2_3 = new kotlin.jvm.internal.Ref$BooleanRef();
            int v5_3 = p27.h;
            if (v5_3 != 0) {
                v3_1.L$0 = p27;
                v3_1.L$1 = p28;
                v3_1.L$2 = v2_3;
                v7_2 = p29;
                v3_1.Z$0 = p29;
                v3_1.label = 1;
                v3_5 = v5_3.d(p28, v3_1);
                if (v3_5 != v4_1) {
                    String v3_9 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v3_5);
                    if (v3_9 != null) {
                        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v4_7;
                        if (v3_9.getMatch_rule_reply_url().length() <= 0) {
                            v4_7 = 0;
                        } else {
                            v4_7 = 1;
                        }
                        int v8_2;
                        int v8_0 = v3_9.getReplayContent();
                        if ((v8_0 != 0) && (v8_0.length() != 0)) {
                            v8_2 = 0;
                        } else {
                            v8_2 = 1;
                        }
                        if ((v4_7 != null) || (v8_2 == 0)) {
                            if (v4_7 == null) {
                                int v7_4;
                                com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v4_10 = com.yunke.live.interaction.InteractionReplyDecider.a.a(v0_0.a.getInteractionReplyVoiceRatio());
                                if ((v7_2 == 0) || (v4_10 != com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE)) {
                                    v7_4 = 0;
                                } else {
                                    v7_4 = 1;
                                }
                                String v3_2 = v3_9.getReplayContent();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2);
                                String v13_1 = kotlin.text.StringsKt__StringsKt.m0(v1_0.getNickname(), "* ");
                                if (v7_4 == 0) {
                                    int v1_5;
                                    int v1_2 = v0_0.a.getTaskInfo().getLivePlatform();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_2, "content");
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_2, "livePlatform");
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_2, "livePlatform");
                                    int v1_4 = i.a.a[v1_2.ordinal()];
                                    if ((v1_4 == 1) || (v1_4 == 2)) {
                                        v1_5 = 49;
                                    } else {
                                        if ((v1_4 == 3) || (v1_4 == 5)) {
                                            v1_5 = 39;
                                        } else {
                                            v1_5 = 149;
                                        }
                                    }
                                    int v10_6;
                                    if (v13_1 == null) {
                                        v10_6 = 0;
                                    } else {
                                        v10_6 = v13_1.length();
                                    }
                                    if (v10_6 > 0) {
                                        v10_6 += 2;
                                    }
                                    int v5_0 = kotlin.ranges.a.d((v1_5 - v10_6), 0);
                                    if ((v3_2.length() + v10_6) > v1_5) {
                                        v3_2 = kotlin.text.v.d1(v3_2, v5_0);
                                    }
                                }
                                String v12_0 = v3_2;
                                long v20_0 = (System.currentTimeMillis() + ((long) 120000));
                                com.yunke.rpa.business.newinteraction.model.CommentData v24_0 = new com.yunke.rpa.business.newinteraction.model.CommentData;
                                v24_0(v12_0, v13_1, 0, 0, 0, 0, 60, 0);
                                com.yunke.rpa.business.newinteraction.model.InteractionTask v14_3 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_MATCH, 0, v20_0, 0, 0, v24_0, 105, 0);
                                if (v7_4 != 0) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v14_3, "interactionTask");
                                    v0_0.d.offer(v14_3);
                                }
                                if ((v4_10 == com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.SCREEN) || (v4_10 == com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH)) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v14_3, "interactionTask");
                                    v0_0.b.offer(v14_3);
                                }
                                v2_3.element = 1;
                            } else {
                                int v10_9 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_MATCH, 0, (System.currentTimeMillis() + ((long) 120000)), 0, 0, new com.yunke.rpa.business.newinteraction.model.AudioData(v3_9.getMatch_rule_reply_url(), (((long) v3_9.getMatch_rule_replay_duration()) * 1000), 0, 0, 12, 0), 105, 0);
                                v0_0.getClass();
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v10_9, "interactionTask");
                                v0_0.c.offer(v10_9);
                                v2_3.element = 1;
                                return d4.a.a(1);
                            }
                        }
                    }
                } else {
                    return v4_1;
                }
            }
        } else {
            if (v5_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                com.yunke.rpa.business.newinteraction.model.RPATaskPriorityBlockingQueue v0_8 = v3_1.Z$0;
                int v1_13 = ((kotlin.jvm.internal.Ref$BooleanRef) v3_1.L$2);
                com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v4_4 = ((com.yunke.rpa.model.db.BarrageEntity) v3_1.L$1);
                String v3_8 = ((com.yunke.rpa.business.newinteraction.producer.old.f) v3_1.L$0);
                kotlin.e.b(v2_0);
                v7_2 = v0_8;
                v0_0 = v3_8;
                v3_5 = v2_0;
                v2_3 = v1_13;
                v1_0 = v4_4;
            }
        }
        return d4.a.a(v2_3.element);
    }

    public static final Object d(com.yunke.rpa.business.newinteraction.producer.old.f p11, com.yunke.rpa.model.db.FollowEntity p12, boolean p13, kotlin.coroutines.jvm.internal.ContinuationImpl p14)
    {
        Object v0_1;
        p11.getClass();
        if (!(p14 instanceof com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppFollow$1)) {
            v0_1 = new com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppFollow$1(p11, p14);
        } else {
            v0_1 = ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppFollow$1) p14);
            Object v1_2 = ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppFollow$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppFollow$1) p14).label = (v1_2 - -2147483648);
            }
        }
        Object v14_3;
        Boolean v4_1;
        IllegalStateException v11_1;
        Object v14_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_1.label;
        if (v2_0 == 0) {
            int v2_1;
            kotlin.e.b(v14_1);
            v14_3 = new kotlin.jvm.internal.Ref$BooleanRef();
            if (p13 == null) {
                v2_1 = p11.b;
            } else {
                v2_1 = p11.d;
            }
            int v2_3 = v2_1.getQueue().size();
            Boolean v4_0 = p11.h;
            if (v4_0 != null) {
                v0_1.L$0 = p11;
                v0_1.L$1 = p12;
                v0_1.L$2 = v14_3;
                v0_1.Z$0 = p13;
                v0_1.label = 1;
                Object v0_3 = v4_0.e(p12, v2_3, v0_1);
                if (v0_3 != v1_1) {
                    v4_1 = p11;
                    v11_1 = v14_3;
                    v14_1 = v0_3;
                    Object v14_4 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v14_1);
                    if ((v14_4 != null) && (v4_1.g(p13, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_FOLLOW, v14_4.getMatch_rule_reply_url(), v14_4.getReplayContent(), v14_4.getMatch_rule_replay_duration(), kotlin.text.StringsKt__StringsKt.m0(p12.getNickname(), "* ")))) {
                        v11_1.element = 1;
                    }
                    v14_3 = v11_1;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p13 = v0_1.Z$0;
                v11_1 = ((kotlin.jvm.internal.Ref$BooleanRef) v0_1.L$2);
                p12 = ((com.yunke.rpa.model.db.FollowEntity) v0_1.L$1);
                Object v0_5 = ((com.yunke.rpa.business.newinteraction.producer.old.f) v0_1.L$0);
                kotlin.e.b(v14_1);
                v4_1 = v0_5;
            }
        }
        return d4.a.a(v14_3.element);
    }

    public static final Object e(com.yunke.rpa.business.newinteraction.producer.old.f p11, com.yunke.rpa.model.db.LikeEntity p12, boolean p13, kotlin.coroutines.jvm.internal.ContinuationImpl p14)
    {
        Object v0_1;
        p11.getClass();
        if (!(p14 instanceof com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppLike$1)) {
            v0_1 = new com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppLike$1(p11, p14);
        } else {
            v0_1 = ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppLike$1) p14);
            Object v1_2 = ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppLike$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$handleAppLike$1) p14).label = (v1_2 - -2147483648);
            }
        }
        Boolean v4_1;
        Object v14_3;
        IllegalStateException v11_1;
        Object v14_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_1.label;
        if (v2_0 == 0) {
            int v2_1;
            kotlin.e.b(v14_1);
            v14_3 = new kotlin.jvm.internal.Ref$BooleanRef();
            if (p13 == null) {
                v2_1 = p11.b;
            } else {
                v2_1 = p11.d;
            }
            int v2_3 = v2_1.getQueue().size();
            Boolean v4_0 = p11.h;
            if (v4_0 != null) {
                v0_1.L$0 = p11;
                v0_1.L$1 = p12;
                v0_1.L$2 = v14_3;
                v0_1.Z$0 = p13;
                v0_1.label = 1;
                Object v0_3 = v4_0.f(p12, v2_3, v0_1);
                if (v0_3 != v1_1) {
                    v4_1 = p11;
                    v11_1 = v14_3;
                    v14_1 = v0_3;
                    Object v14_4 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v14_1);
                    if ((v14_4 != null) && (v4_1.g(p13, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_LIKE, v14_4.getMatch_rule_reply_url(), v14_4.getReplayContent(), v14_4.getMatch_rule_replay_duration(), kotlin.text.StringsKt__StringsKt.m0(p12.getNickname(), "* ")))) {
                        v11_1.element = 1;
                    }
                    v14_3 = v11_1;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p13 = v0_1.Z$0;
                v11_1 = ((kotlin.jvm.internal.Ref$BooleanRef) v0_1.L$2);
                p12 = ((com.yunke.rpa.model.db.LikeEntity) v0_1.L$1);
                Object v0_5 = ((com.yunke.rpa.business.newinteraction.producer.old.f) v0_1.L$0);
                kotlin.e.b(v14_1);
                v4_1 = v0_5;
            }
        }
        return d4.a.a(v14_3.element);
    }

    public final boolean f()
    {
        return (this.a.getTaskInfo().isLocalTask() ^ 1);
    }

    public final boolean g(boolean p25, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType p26, String p27, String p28, int p29, String p30)
    {
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType v3_3;
        String v1_0 = p28;
        if (p27.length() <= 0) {
            v3_3 = 0;
        } else {
            v3_3 = 1;
        }
        if ((p28 != null) && (p28.length() != 0)) {
            int v5_4 = 0;
        } else {
            v5_4 = 1;
        }
        if ((v3_3 != null) || (v5_4 == 0)) {
            if (v3_3 == null) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(p28);
                int v5_7 = com.yunke.live.interaction.InteractionReplyDecider.a.a(this.a.getUserActionReplyVoiceRatio());
                if (v5_7 != com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH) {
                    if ((!p25) || (v5_7 != com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE)) {
                        int v5_8 = 0;
                    } else {
                        v5_8 = 1;
                    }
                    if (v5_8 == 0) {
                        int v7_3;
                        int v6_11 = this.a.getTaskInfo().getLivePlatform();
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "content");
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6_11, "livePlatform");
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6_11, "livePlatform");
                        int v6_13 = i.a.a[v6_11.ordinal()];
                        if ((v6_13 == 1) || (v6_13 == 2)) {
                            v7_3 = 49;
                        } else {
                            if ((v6_13 == 3) || (v6_13 == 5)) {
                                v7_3 = 39;
                            } else {
                                v7_3 = 149;
                            }
                        }
                        int v6_14;
                        if (p30 == null) {
                            v6_14 = 0;
                        } else {
                            v6_14 = p30.length();
                        }
                        if (v6_14 > 0) {
                            v6_14 += 2;
                        }
                        int v4_5 = kotlin.ranges.a.d((v7_3 - v6_14), 0);
                        if ((p28.length() + v6_14) > v7_3) {
                            v1_0 = kotlin.text.v.d1(p28, v4_5);
                        }
                    }
                    String v1_4 = com.yunke.rpa.business.newinteraction.producer.old.f.a(v1_0, p26, p30);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_4, "interactionTask");
                    if (v5_8 == 0) {
                        this.b.offer(v1_4);
                    } else {
                        this.d.offer(v1_4);
                    }
                } else {
                    if (p25) {
                        int v5_9 = com.yunke.rpa.business.newinteraction.producer.old.f.a(p28, p26, p30);
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_9, "interactionTask");
                        this.d.offer(v5_9);
                    }
                    int v7_0;
                    int v5_12 = this.a.getTaskInfo().getLivePlatform();
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "content");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_12, "livePlatform");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_12, "livePlatform");
                    int v5_1 = i.a.a[v5_12.ordinal()];
                    if ((v5_1 == 1) || (v5_1 == 2)) {
                        v7_0 = 49;
                    } else {
                        if ((v5_1 == 3) || (v5_1 == 5)) {
                            v7_0 = 39;
                        } else {
                            v7_0 = 149;
                        }
                    }
                    int v5_2;
                    if (p30 == null) {
                        v5_2 = 0;
                    } else {
                        v5_2 = p30.length();
                    }
                    if (v5_2 > 0) {
                        v5_2 += 2;
                    }
                    int v4_0 = kotlin.ranges.a.d((v7_0 - v5_2), 0);
                    if ((p28.length() + v5_2) > v7_0) {
                        v1_0 = kotlin.text.v.d1(p28, v4_0);
                    }
                    String v1_1 = com.yunke.rpa.business.newinteraction.producer.old.f.a(v1_0, p26, p30);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_1, "interactionTask");
                    this.b.offer(v1_1);
                }
                return 1;
            } else {
                int v6_4 = (((long) 120000) + System.currentTimeMillis());
                int v11_0 = new com.yunke.rpa.business.newinteraction.model.AudioData;
                v11_0(p27, (((long) p29) * 1000), 0, 0, 12, 0);
                String v1_3 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.USER_ACTION, p26, 0, v6_4, 0, 0, v11_0, 105, 0);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_3, "interactionTask");
                this.c.offer(v1_3);
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final void h()
    {
        if (this.a.getInteractionNewRule() != null) {
            if (this.f()) {
                this.k = new com.yunke.rpa.business.newinteraction.producer.old.g(this, this.a);
            }
            int v5_2;
            if (this.f()) {
                v5_2 = this;
            } else {
                com.yunke.api.live.model.LivePlatform v2_5 = this.a;
                com.yunke.rpa.business.newinteraction.producer.old.a v3_4 = v2_5.getInteractionNewRule();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
                Object v0_5 = new com.yunke.rpa.business.newinteraction.producer.old.h(this, v2_5, v3_4);
                com.yunke.api.live.model.LivePlatform v2_6 = v3_4.getDurationRule();
                if (v2_6 != null) {
                    v0_5.b(v2_6);
                }
                com.yunke.api.live.model.LivePlatform v2_7 = v3_4.getBeforeCloseRule();
                if (v2_7 != null) {
                    v0_5.a(v2_7);
                }
                this.j = v0_5;
                this.h = new com.yunke.rpa.business.interaction.a(this.a, new com.yunke.rpa.data.e());
                Object v0_9 = this.a.getInteractionNewRule();
                if ((v0_9 == null) || (v0_9.isAIWarmupOpen() != 1)) {
                    Object v0_12 = this.a.getInteractionNewRule();
                    if ((v0_12 == null) || (v0_12.isAIReplyOpen() != 1)) {
                    }
                }
                com.yunke.api.live.model.LiveInfo v4_1 = this.a;
                com.yunke.api.rpa.model.InteractionNewRule v6_5 = v4_1.getInteractionNewRule();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_5);
                kotlinx.coroutines.m0 v8_2 = ((kotlinx.coroutines.m0) this.f.getValue());
                v5_2 = this;
                com.yunke.rpa.business.newinteraction.producer.old.a v3_8 = new com.yunke.rpa.business.newinteraction.producer.old.a(v4_1, this, v6_5, this.m, v8_2);
                if (v6_5.isAIWarmupOpen()) {
                    kotlinx.coroutines.u1 v14_9 = v3_8.f;
                    if (v14_9 != null) {
                        kotlinx.coroutines.u1$a.b(v14_9, 0, 1, 0);
                    }
                    v3_8.f = 0;
                    v3_8.f = kotlinx.coroutines.g.b(v8_2, 0, 0, new com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$startTimerToWarmup$1(v3_8, 0), 3, 0);
                }
                this.i = v3_8;
            }
            kotlinx.coroutines.u1 v14_12 = v5_2.a.getHumanRoomId();
            if ((v14_12 != null) && (v14_12.length() != 0)) {
                kotlinx.coroutines.u1 v14_16;
                if (!v5_2.a.isBaiduDigitalType()) {
                    v14_16 = 0;
                } else {
                    v14_16 = new com.yunke.rpa.business.newinteraction.producer.c;
                    Object v0_20 = v5_2.a.getHumanRoomId();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_20);
                    v14_16(Integer.parseInt(v0_20), v5_2.a.getTaskInfo().getLivePlatform(), ((kotlinx.coroutines.m0) v5_2.f.getValue()));
                }
                v5_2.l = v14_16;
                if (v14_16 != null) {
                    v14_16.b();
                }
            }
            kotlinx.coroutines.g.b(((kotlinx.coroutines.m0) v5_2.f.getValue()), 0, 0, new com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$start$3(v5_2, 0), 3, 0);
            kotlinx.coroutines.g.b(((kotlinx.coroutines.m0) v5_2.f.getValue()), 0, 0, new com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$listenNewTask$1(v5_2, 0), 3, 0);
            kotlinx.coroutines.g.b(((kotlinx.coroutines.m0) v5_2.f.getValue()), 0, 0, new com.yunke.rpa.business.newinteraction.producer.old.OldInteractionProducer$listenNewTask$2(v5_2, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void i()
    {
        int v1_1 = 0;
        int v2_0 = new Object[0];
        timber.log.Timber.a.v("InteractionProducer").a("stop", v2_0);
        java.util.ArrayList v0_6 = this.i;
        if (v0_6 != null) {
            int v4_0 = v0_6.f;
            if (v4_0 != 0) {
                kotlinx.coroutines.u1$a.b(v4_0, 0, 1, 0);
            }
            v0_6.f = 0;
        }
        this.i = 0;
        java.util.ArrayList v0_1 = this.l;
        if (v0_1 != null) {
            v0_1.a = 0;
            int v4_1 = v0_1.f;
            if (v4_1 != 0) {
                kotlinx.coroutines.u1$a.b(v4_1, 0, 1, 0);
            }
            v0_1.f = 0;
        }
        this.l = 0;
        java.util.ArrayList v0_2 = this.j;
        if (v0_2 != null) {
            int v4_2 = v0_2.d;
            if (v4_2 != 0) {
                kotlinx.coroutines.u1$a.b(v4_2, 0, 1, 0);
            }
            v0_2.d = 0;
            int v4_3 = v0_2.e;
            if (v4_3 != 0) {
                kotlinx.coroutines.u1$a.b(v4_3, 0, 1, 0);
            }
            v0_2.e = 0;
        }
        this.j = 0;
        java.util.ArrayList v0_4 = this.g;
        if (v0_4 != null) {
            int v4_4 = v0_4.size();
            while (v1_1 < v4_4) {
                com.yunke.rpa.business.interaction.dataengine.x v5_0 = v0_4.get(v1_1);
                v1_1++;
                ((com.yunke.rpa.business.interaction.dataengine.x) v5_0).b();
            }
        }
        java.util.ArrayList v0_5 = this.g;
        if (v0_5 != null) {
            v0_5.clear();
        }
        kotlinx.coroutines.n0.c(((kotlinx.coroutines.m0) this.f.getValue()), 0, 1, 0);
        return;
    }
}
