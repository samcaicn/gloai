package com.yunke.live.interaction;
public final class BarrageKeywordReplyHandler {
    public static final com.yunke.live.interaction.BarrageKeywordReplyHandler$Companion Companion;
    public final com.yunke.api.live.model.LiveInfo a;
    public final j4.l b;
    public final j4.l c;
    public final long d;
    public com.yunke.rpa.business.newinteraction.producer.d e;
    public final kotlin.c f;

    static BarrageKeywordReplyHandler()
    {
        com.yunke.live.interaction.BarrageKeywordReplyHandler.Companion = new com.yunke.live.interaction.BarrageKeywordReplyHandler$Companion(0);
        return;
    }

    public BarrageKeywordReplyHandler(com.yunke.api.live.model.LiveInfo p2, j4.l p3, j4.l p4, long p5, com.yunke.rpa.business.newinteraction.producer.d p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onAddRpaTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onAddAudioTask");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p7;
        this.f = kotlin.d.a(new com.yunke.live.interaction.BarrageKeywordReplyHandler$ruleMatchHelper$2(this));
        return;
    }

    public synthetic BarrageKeywordReplyHandler(com.yunke.api.live.model.LiveInfo p8, j4.l p9, j4.l p10, long p11, com.yunke.rpa.business.newinteraction.producer.d p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 8) != 0) {
            p11 = 120000;
        }
        if ((p14 & 16) != 0) {
            p13 = 0;
        }
        this(p8, p9, p10, p11, p13);
        return;
    }

    public static final synthetic com.yunke.api.live.model.LiveInfo a(com.yunke.live.interaction.BarrageKeywordReplyHandler p0)
    {
        return p0.a;
    }

    public static final synthetic Object b(com.yunke.live.interaction.BarrageKeywordReplyHandler p0, com.yunke.rpa.model.db.MatchingRuleRecordEntity p1, com.yunke.rpa.model.db.BarrageEntity p2, kotlin.coroutines.c p3)
    {
        return p0.d(p1, p2, p3);
    }

    public final com.yunke.rpa.business.interaction.a c()
    {
        return ((com.yunke.rpa.business.interaction.a) this.f.getValue());
    }

    public final Object d(com.yunke.rpa.model.db.MatchingRuleRecordEntity p30, com.yunke.rpa.model.db.BarrageEntity p31, kotlin.coroutines.c p32)
    {
        String v2_2;
        kotlin.l v0_0 = this;
        if (!(p32 instanceof com.yunke.live.interaction.BarrageKeywordReplyHandler$pushReply$1)) {
            v2_2 = new com.yunke.live.interaction.BarrageKeywordReplyHandler$pushReply$1(this, p32);
        } else {
            v2_2 = ((com.yunke.live.interaction.BarrageKeywordReplyHandler$pushReply$1) p32);
            Object[] v3_10 = ((com.yunke.live.interaction.BarrageKeywordReplyHandler$pushReply$1) p32).label;
            if ((v3_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.interaction.BarrageKeywordReplyHandler$pushReply$1) p32).label = (v3_10 - -2147483648);
            }
        }
        String v12_1;
        String v4_2;
        com.yunke.rpa.model.db.BarrageEntity v13_3;
        Object[] v3_2;
        String v11_3;
        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v10_3;
        com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v1_4 = v2_2.result;
        Object[] v3_3 = kotlin.coroutines.intrinsics.a.e();
        String v4_6 = v2_2.label;
        if (v4_6 == null) {
            com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v1_25;
            kotlin.e.b(v1_4);
            if (p30.getMatch_rule_reply_url().length() <= 0) {
                v1_25 = 0;
            } else {
                v1_25 = 1;
            }
            String v4_15;
            String v4_13 = p30.getReplayContent();
            if ((v4_13 != null) && (v4_13.length() != 0)) {
                v4_15 = 0;
            } else {
                v4_15 = 1;
            }
            if ((v1_25 != null) || (v4_15 == null)) {
                if (v1_25 == null) {
                    String v4_20;
                    v10_3 = com.yunke.live.interaction.InteractionReplyDecider.a.a(this.a.getInteractionReplyVoiceRatio());
                    com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v1_27 = this.e;
                    if (v1_27 != null) {
                        v4_20 = 1;
                    } else {
                        String v4_18 = com.yunke.rpa.business.d.h;
                        if ((v4_18 == null) || (v4_18.d() != 1)) {
                            v4_20 = 0;
                        }
                    }
                    String v4_24;
                    v11_3 = p30.getReplayContent();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v11_3);
                    v12_1 = kotlin.text.StringsKt__StringsKt.m0(p31.getNickname(), "* ");
                    if ((v4_20 == null) || ((v10_3 != com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.VOICE) && (v10_3 != com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH))) {
                        v4_24 = 0;
                    } else {
                        v4_24 = 1;
                    }
                    if ((v4_24 == null) || (v1_27 == null)) {
                        v13_3 = p31;
                        if (v4_24 != null) {
                            com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v1_28 = com.yunke.rpa.business.d.h;
                            if ((v1_28 != null) && (v1_28.d() == 1)) {
                                com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v1_30 = com.yunke.rpa.business.d.h;
                                if (v1_30 != null) {
                                    v1_30.f(v11_3, v12_1);
                                }
                                com.yunke.rpa.business.newinteraction.a.c(d4.a.d(p31.getId()), "tts", v11_3);
                                com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v1_34 = timber.log.Timber.a.v("BarrageKeywordReply");
                                String v2_25 = p30.getReplayContent();
                                Object[] v3_12 = new StringBuilder();
                                v3_12.append("关键词命中，互动口播：");
                                v3_12.append(v12_1);
                                v3_12.append(" ");
                                v3_12.append(v2_25);
                                Object[] v3_0 = new Object[0];
                                v1_34.a(v3_12.toString(), v3_0);
                                if (v10_3 != com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH) {
                                    return kotlin.l.a;
                                }
                            }
                        }
                    } else {
                        String v4_1 = com.yunke.live.interaction.e.a.b(v12_1);
                        if (v4_1.length() <= 0) {
                            v4_2 = v11_3;
                        } else {
                            com.yunke.rpa.model.db.BarrageEntity v13_2 = new StringBuilder();
                            v13_2.append(v4_1);
                            v13_2.append("，");
                            v13_2.append(v11_3);
                            v4_2 = v13_2.toString();
                        }
                        v2_2.L$0 = this;
                        v13_3 = p31;
                        v2_2.L$1 = p31;
                        v2_2.L$2 = v10_3;
                        v2_2.L$3 = v11_3;
                        v2_2.L$4 = v12_1;
                        v2_2.L$5 = v4_2;
                        v2_2.label = 1;
                        if (v1_27.a(v4_2, v2_2) != v3_3) {
                            v3_2 = v12_1;
                            com.yunke.rpa.business.newinteraction.a.c(d4.a.d(v13_3.getId()), "tts", v11_3);
                            com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v1_10 = timber.log.Timber.a.v("BarrageKeywordReply");
                            String v2_11 = new StringBuilder();
                            v2_11.append("关键词命中， 数字人口播：");
                            v2_11.append(v4_2);
                            String v4_9 = new Object[0];
                            v1_10.a(v2_11.toString(), v4_9);
                            if (v10_3 == com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH) {
                                v12_1 = v3_2;
                            } else {
                                return kotlin.l.a;
                            }
                        } else {
                            return v3_3;
                        }
                    }
                } else {
                    this.c.invoke(new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_MATCH, 0, (System.currentTimeMillis() + this.d), 0, 0, new com.yunke.rpa.business.newinteraction.model.AudioData(p30.getMatch_rule_reply_url(), (((long) p30.getMatch_rule_replay_duration()) * 1000), 0, d4.a.d(p31.getId()), 4, 0), 105, 0));
                    com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v1_5 = new Object[0];
                    timber.log.Timber.a.v("BarrageKeywordReply").a("关键词命中， 音频回复", v1_5);
                    return kotlin.l.a;
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            if (v4_6 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.l v0_10 = ((String) v2_2.L$5);
                v3_2 = ((String) v2_2.L$4);
                String v4_8 = ((String) v2_2.L$3);
                v10_3 = ((com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel) v2_2.L$2);
                String v11_2 = ((com.yunke.rpa.model.db.BarrageEntity) v2_2.L$1);
                String v2_8 = ((com.yunke.live.interaction.BarrageKeywordReplyHandler) v2_2.L$0);
                kotlin.e.b(v1_4);
                v13_3 = v11_2;
                v11_3 = v4_8;
                v4_2 = v0_10;
                v0_0 = v2_8;
            }
        }
        if ((v10_3 == com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.SCREEN) || (v10_3 == com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel.BOTH)) {
            com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v1_19;
            com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v1_16 = v0_0.a.getTaskInfo().getLivePlatform();
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v11_3, "content");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_16, "livePlatform");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_16, "livePlatform");
            com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v1_18 = i.a.a[v1_16.ordinal()];
            if ((v1_18 == 1) || (v1_18 == 2)) {
                v1_19 = 49;
            } else {
                if ((v1_18 == 3) || (v1_18 == 5)) {
                    v1_19 = 39;
                } else {
                    v1_19 = 149;
                }
            }
            String v2_19;
            if (v12_1 == null) {
                v2_19 = 0;
            } else {
                v2_19 = v12_1.length();
            }
            if (v2_19 > null) {
                v2_19 += 2;
            }
            Object[] v3_6 = kotlin.ranges.a.d((v1_19 - v2_19), 0);
            if ((v11_3.length() + v2_19) > v1_19) {
                v11_3 = kotlin.text.v.d1(v11_3, v3_6);
            }
            String v15_1 = v11_3;
            com.yunke.live.interaction.InteractionReplyDecider$ReplyChannel v1_22 = timber.log.Timber.a.v("BarrageKeywordReply");
            String v2_21 = new StringBuilder();
            v2_21.append("关键词命中， 公屏回复：");
            v2_21.append(v12_1);
            v2_21.append(" ");
            v2_21.append(v15_1);
            Object[] v3_8 = new Object[0];
            v1_22.a(v2_21.toString(), v3_8);
            v0_0.b.invoke(new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_MATCH, 0, (System.currentTimeMillis() + v0_0.d), 0, 0, new com.yunke.rpa.business.newinteraction.model.CommentData(v15_1, v12_1, 0, d4.a.d(v13_3.getId()), 0, 0, 4, 0), 105, 0));
        }
        return kotlin.l.a;
    }

    public final Object e(com.yunke.rpa.model.db.BarrageEntity p6, kotlin.coroutines.c p7)
    {
        com.yunke.live.interaction.BarrageKeywordReplyHandler$tryReply$1 v0_2;
        if (!(p7 instanceof com.yunke.live.interaction.BarrageKeywordReplyHandler$tryReply$1)) {
            v0_2 = new com.yunke.live.interaction.BarrageKeywordReplyHandler$tryReply$1(this, p7);
        } else {
            v0_2 = ((com.yunke.live.interaction.BarrageKeywordReplyHandler$tryReply$1) p7);
            Object v1_2 = ((com.yunke.live.interaction.BarrageKeywordReplyHandler$tryReply$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.interaction.BarrageKeywordReplyHandler$tryReply$1) p7).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.model.db.MatchingRuleRecordEntity v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v7_1);
            com.yunke.rpa.model.db.MatchingRuleRecordEntity v7_2 = this.c();
            v0_2.L$0 = this;
            v0_2.L$1 = p6;
            v0_2.label = 1;
            v7_1 = v7_2.d(p6, v0_2);
            if (v7_1 != v1_1) {
                com.yunke.rpa.model.db.MatchingRuleRecordEntity v7_3 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v7_1);
                if (v7_3 != null) {
                    v0_2.L$0 = 0;
                    v0_2.L$1 = 0;
                    v0_2.label = 2;
                    if (this.d(v7_3, p6, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return d4.a.a(0);
                }
            }
        } else {
            if (v2_0 == 1) {
                p6 = ((com.yunke.rpa.model.db.BarrageEntity) v0_2.L$1);
                this = ((com.yunke.live.interaction.BarrageKeywordReplyHandler) v0_2.L$0);
                kotlin.e.b(v7_1);
            } else {
                if (v2_0 != 2) {
                    Boolean v5_6 = new IllegalStateException;
                    v5_6("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_6;
                } else {
                    kotlin.e.b(v7_1);
                }
            }
        }
        return d4.a.a(1);
    }
}
