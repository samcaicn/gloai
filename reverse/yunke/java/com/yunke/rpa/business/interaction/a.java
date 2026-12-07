package com.yunke.rpa.business.interaction;
public final class a {
    public final com.yunke.api.live.model.LiveInfo a;
    public java.util.Date b;
    public long c;
    public int d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;

    public a(com.yunke.api.live.model.LiveInfo p2, com.yunke.rpa.data.e p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "matchRuleDataRepository");
        this.a = p2;
        long v2_3 = java.util.Calendar.getInstance();
        v2_3.set(11, 0);
        v2_3.set(12, 0);
        v2_3.set(13, 0);
        v2_3.set(14, 0);
        this.b = v2_3.getTime();
        this.c = System.currentTimeMillis();
        return;
    }

    public final long a()
    {
        long v1_0;
        int v5_2 = this.a.getInteractionNewRule();
        if (v5_2 == 0) {
            long v1_3 = new Object[0];
            timber.log.Timber.a.r("进场规则未设置，使用默认值", v1_3);
            v1_0 = 9223372036854775807;
        } else {
            int v5_7 = v5_2.getEnterRule();
            if (v5_7 == 0) {
            } else {
                int v5_5;
                if (v5_7.getTriggerNum() < v5_7.getTriggerMaxNum()) {
                    v5_5 = kotlin.random.Random.Default.nextInt(v5_7.getTriggerNum(), (v5_7.getTriggerMaxNum() + 1));
                } else {
                    v5_5 = v5_7.getTriggerNum();
                }
                v1_0 = ((long) v5_5);
            }
        }
        String v3_1 = new StringBuilder();
        v3_1.append("下次进场触发数量: ");
        v3_1.append(v1_0);
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a(v3_1.toString(), v0_1);
        return v1_0;
    }

    public final Object b(com.yunke.rpa.model.db.AudienceEntity p36, int p37, kotlin.coroutines.jvm.internal.ContinuationImpl p38)
    {
        com.yunke.rpa.model.db.MatchingRuleRecordEntity v2_1;
        Object v0_0 = this;
        if (!(p38 instanceof com.yunke.rpa.business.interaction.RuleMatchHelper$checkAddAudienceMatch$3)) {
            v2_1 = new com.yunke.rpa.business.interaction.RuleMatchHelper$checkAddAudienceMatch$3(this, p38);
        } else {
            v2_1 = ((com.yunke.rpa.business.interaction.RuleMatchHelper$checkAddAudienceMatch$3) p38);
            long v3_10 = ((com.yunke.rpa.business.interaction.RuleMatchHelper$checkAddAudienceMatch$3) p38).label;
            if ((v3_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.RuleMatchHelper$checkAddAudienceMatch$3) p38).label = (v3_10 - -2147483648);
            }
        }
        com.yunke.rpa.model.db.MatchingRuleRecordEntity v2_4;
        Object v0_2;
        long v3_4;
        long v3_11;
        com.yunke.rpa.model.db.AudienceEntity v14;
        com.yunke.rpa.model.db.MatchingRuleRecordEntity v15_4;
        com.yunke.rpa.business.interaction.RuleMatchHelper$checkAddAudienceMatch$3 v8 = v2_1;
        java.util.Date v1_1 = v8.result;
        com.yunke.rpa.model.db.MatchingRuleRecordEntity v2_2 = kotlin.coroutines.intrinsics.a.e();
        long v3_1 = v8.label;
        if (v3_1 == 0) {
            kotlin.e.b(v1_1);
            java.util.Date v1_5 = this.a.getInteractionNewRule();
            if (v1_5 == null) {
                return 0;
            } else {
                java.util.Date v1_6 = v1_5.getEnterRule();
                if (v1_6 != null) {
                    long v3_8 = this.a.getTaskInfo().getLivePlatform();
                    long v12_0 = this.a.getTaskInfo().getTaskId();
                    int v6_1 = this.b;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "lastAudienceRecordTime");
                    int v7_2 = p36.getRecordTime();
                    v8.L$0 = this;
                    v14 = p36;
                    v8.L$1 = p36;
                    v8.L$2 = v1_6;
                    v15_4 = p37;
                    v8.I$0 = p37;
                    v8.label = 1;
                    long v3_9 = com.yunke.rpa.data.e.b(v3_8, v12_0, v6_1, v7_2, v8);
                    if (v3_9 != v2_2) {
                        v3_11 = v1_6;
                        v1_1 = v3_9;
                        java.util.Date v1_8 = ((Number) v1_1).intValue();
                        int v4_21 = ((long) v1_8);
                        if (v0_0.i == 0) {
                            v0_0.i = v0_0.a();
                        }
                        int v6_0 = 0;
                        if (v4_21 < v0_0.i) {
                            if (((v1_8 - v0_0.d) <= 5) || (v15_4 >= 2)) {
                                return 0;
                            } else {
                                int v7_0;
                                int v7_4 = new Object[0];
                                timber.log.Timber.a.k("进场超过5人，且队列为空，触发一次进场互动", v7_4);
                                int v4_0 = v3_11.getNextVoiceReply();
                                if (v4_0 == 0) {
                                    v7_0 = 0;
                                } else {
                                    v7_0 = v4_0.getReply();
                                }
                                if (v4_0 != 0) {
                                    int v4_1 = v4_0.getDuration();
                                    if (v4_1 != 0) {
                                        v6_0 = v4_1.intValue();
                                    }
                                }
                                int v30_0;
                                int v27_0 = v6_0;
                                int v4_2 = v3_11.getNextTextReply();
                                if (v4_2 == 0) {
                                    v30_0 = 0;
                                } else {
                                    v30_0 = v4_2.getReply();
                                }
                                if (((v7_0 != 0) && (v7_0.length() != 0)) || ((v30_0 != 0) && (v30_0.length() != 0))) {
                                    int v26_0;
                                    long vtmp34 = v0_0.a.getTaskInfo().getTaskId();
                                    if (v7_0 != 0) {
                                        v26_0 = v7_0;
                                    } else {
                                        v26_0 = "";
                                    }
                                    com.yunke.rpa.model.db.MatchingRuleRecordEntity v15_1 = new com.yunke.rpa.model.db.MatchingRuleRecordEntity(0, vtmp34, "incre_user", "data", 0, 0, 0, "", "", v26_0, v27_0, 0, v3_11.getTriggerCoolDownTime(), v30_0, 0, 18544, 0);
                                    v0_0.d = v1_8;
                                    v0_0.b = v14.getRecordTime();
                                    v8.L$0 = v15_1;
                                    v8.L$1 = 0;
                                    v8.L$2 = 0;
                                    v8.label = 3;
                                    if (com.yunke.rpa.data.e.c(v15_1, v8) != v2_2) {
                                        return v15_1;
                                    } else {
                                        return v2_2;
                                    }
                                }
                            }
                        } else {
                            int v7_1;
                            int v4_8 = v3_11.getNextVoiceReply();
                            if (v4_8 == 0) {
                                v7_1 = 0;
                            } else {
                                v7_1 = v4_8.getReply();
                            }
                            if (v4_8 != 0) {
                                int v4_9 = v4_8.getDuration();
                                if (v4_9 != 0) {
                                    v6_0 = v4_9.intValue();
                                }
                            }
                            int v30_1;
                            int v27_1 = v6_0;
                            int v4_10 = v3_11.getNextTextReply();
                            if (v4_10 == 0) {
                                v30_1 = 0;
                            } else {
                                v30_1 = v4_10.getReply();
                            }
                            if (((v7_1 != 0) && (v7_1.length() != 0)) || ((v30_1 != 0) && (v30_1.length() != 0))) {
                                int v26_1;
                                long vtmp27 = v0_0.a.getTaskInfo().getTaskId();
                                if (v7_1 != 0) {
                                    v26_1 = v7_1;
                                } else {
                                    v26_1 = "";
                                }
                                com.yunke.rpa.model.db.MatchingRuleRecordEntity v15_3 = new com.yunke.rpa.model.db.MatchingRuleRecordEntity(0, vtmp27, "incre_user", "data", 0, 0, 0, "", "", v26_1, v27_1, 0, v3_11.getTriggerCoolDownTime(), v30_1, 0, 18544, 0);
                                v0_0.b = v14.getRecordTime();
                                v8.L$0 = v0_0;
                                v8.L$1 = v15_3;
                                v8.L$2 = 0;
                                v8.I$0 = v1_8;
                                v8.label = 2;
                                if (com.yunke.rpa.data.e.c(v15_3, v8) != v2_2) {
                                    v3_4 = v0_0;
                                    v0_2 = v1_8;
                                    v2_4 = v15_3;
                                }
                            } else {
                                return 0;
                            }
                        }
                    }
                }
            }
        } else {
            if (v3_1 == 1) {
                Object v0_8 = v8.I$0;
                v3_11 = ((com.yunke.api.rpa.model.CommonInteractionRule) v8.L$2);
                int v4_19 = ((com.yunke.rpa.model.db.AudienceEntity) v8.L$1);
                String v5_5 = ((com.yunke.rpa.business.interaction.a) v8.L$0);
                kotlin.e.b(v1_1);
                v15_4 = v0_8;
                v14 = v4_19;
                v0_0 = v5_5;
            } else {
                if (v3_1 == 2) {
                    v0_2 = v8.I$0;
                    v2_4 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v8.L$1);
                    v3_4 = ((com.yunke.rpa.business.interaction.a) v8.L$0);
                    kotlin.e.b(v1_1);
                } else {
                    if (v3_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        Object v0_7 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v8.L$0);
                        kotlin.e.b(v1_1);
                        return v0_7;
                    }
                }
            }
        }
        v3_4.d = v0_2;
        v3_4.i = v3_4.a();
        return v2_4;
    }

    public final Object c(com.yunke.rpa.model.db.BarrageEntity p28, com.yunke.api.rpa.model.KeywordRule p29, com.yunke.api.rpa.model.ReplyDetail p30, kotlin.coroutines.jvm.internal.ContinuationImpl p31)
    {
        com.yunke.rpa.business.interaction.RuleMatchHelper$saveKeywordMatchRecord$1 v2_1;
        if (!(p31 instanceof com.yunke.rpa.business.interaction.RuleMatchHelper$saveKeywordMatchRecord$1)) {
            v2_1 = new com.yunke.rpa.business.interaction.RuleMatchHelper$saveKeywordMatchRecord$1(this, p31);
        } else {
            v2_1 = ((com.yunke.rpa.business.interaction.RuleMatchHelper$saveKeywordMatchRecord$1) p31);
            Object v3_2 = ((com.yunke.rpa.business.interaction.RuleMatchHelper$saveKeywordMatchRecord$1) p31).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.RuleMatchHelper$saveKeywordMatchRecord$1) p31).label = (v3_2 - -2147483648);
            }
        }
        String v1_3 = v2_1.result;
        Object v3_1 = kotlin.coroutines.intrinsics.a.e();
        Object[] v4_0 = v2_1.label;
        if (v4_0 == null) {
            long v6_1;
            kotlin.e.b(v1_3);
            String v1_4 = p29.getNextVoiceReply(p30);
            if (v1_4 == null) {
                v6_1 = 0;
            } else {
                v6_1 = v1_4.getReply();
            }
            int v20;
            if (v1_4 == null) {
                v20 = 0;
            } else {
                String v1_5 = v1_4.getDuration();
                if (v1_5 == null) {
                } else {
                    v20 = v1_5.intValue();
                }
            }
            int v23;
            String v1_7 = p29.getNextTextReply(p30);
            if (v1_7 == null) {
                v23 = 0;
            } else {
                v23 = v1_7.getReply();
            }
            if (((v6_1 != 0) && (v6_1.length() != 0)) || ((v23 != 0) && (v23.length() != 0))) {
                long v10 = this.a.getTaskInfo().getTaskId();
                String v14 = p28.getNickname();
                String v16 = p28.getUid();
                String v15 = p28.getMsg();
                if (v6_1 == 0) {
                    v6_1 = "";
                }
                com.yunke.rpa.model.db.MatchingRuleRecordEntity v8_1 = new com.yunke.rpa.model.db.MatchingRuleRecordEntity(0, v10, "danmu", "keyword", v14, v15, v16, "", "", v6_1, v20, 0, p29.getTriggerCoolDownTime(), v23, 0, 18432, 0);
                long v9_1 = p28.getId();
                String v1_11 = p28.getMsg();
                Object[] v4_4 = new StringBuilder();
                v4_4.append("barrageEntity  id = ");
                v4_4.append(v9_1);
                v4_4.append("  msg = ");
                v4_4.append(v1_11);
                Object[] v4_5 = new Object[0];
                timber.log.Timber.a.a(v4_4.toString(), v4_5);
                com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().liveBarrageDao().updateMessageKey(p28.getId(), p28.getMsg());
                v2_1.L$0 = v8_1;
                v2_1.label = 1;
                if (com.yunke.rpa.data.e.c(v8_1, v2_1) != v3_1) {
                    return v8_1;
                } else {
                    return v3_1;
                }
            } else {
                return 0;
            }
        } else {
            if (v4_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                Object v0_6 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v2_1.L$0);
                kotlin.e.b(v1_3);
                return v0_6;
            }
        }
    }

    public final Object d(com.yunke.rpa.model.db.BarrageEntity p11, kotlin.coroutines.jvm.internal.ContinuationImpl p12)
    {
        com.yunke.api.rpa.model.KeywordRule v0_1 = this.a.getInteractionNewRule();
        if (v0_1 != null) {
            com.yunke.api.rpa.model.KeywordRule v0_2 = v0_1.getDanmuRule();
            if (v0_2 != null) {
                if (!v0_2.isKeywordMatchAccurate()) {
                    int v2_0 = v0_2.getInteractions();
                    java.util.ArrayList v4_1 = new java.util.ArrayList();
                    int v2_1 = v2_0.iterator();
                    while (v2_1.hasNext()) {
                        int v5_3 = v2_1.next();
                        com.yunke.api.rpa.model.ReplyDetail v6_10 = ((com.yunke.api.live.model.InteractionActionDetail) v5_3).getKeyword().iterator();
                        while (v6_10.hasNext()) {
                            com.yunke.api.rpa.model.ReplyDetail v7_3 = v6_10.next();
                            if (kotlin.text.StringsKt__StringsKt.I(p11.getMsg(), ((String) v7_3), 1)) {
                            }
                            if (v7_3 != null) {
                                v4_1.add(v5_3);
                            }
                        }
                        v7_3 = 0;
                    }
                    int v2_3 = new java.util.ArrayList(kotlin.collections.p.t(v4_1, 10));
                    int v3_3 = v4_1.size();
                    int v5_2 = 0;
                    while (v5_2 < v3_3) {
                        com.yunke.api.rpa.model.ReplyDetail v6_4 = v4_1.get(v5_2);
                        v5_2++;
                        v2_3.add(((com.yunke.api.live.model.InteractionActionDetail) v6_4).getReplyDetail());
                    }
                    if (!v2_3.isEmpty()) {
                        return this.c(p11, v0_2, ((com.yunke.api.rpa.model.ReplyDetail) v2_3.get(kotlin.random.Random.Default.nextInt(v2_3.size()))), p12);
                    } else {
                        return 0;
                    }
                } else {
                    int v2_4 = v0_2.getInteractions();
                    java.util.ArrayList v4_3 = new java.util.ArrayList();
                    int v2_5 = v2_4.iterator();
                    while (v2_5.hasNext()) {
                        int v5_0 = v2_5.next();
                        com.yunke.api.rpa.model.ReplyDetail v6_3 = ((com.yunke.api.live.model.InteractionActionDetail) v5_0).getKeyword().iterator();
                        while (v6_3.hasNext()) {
                            com.yunke.api.rpa.model.ReplyDetail v7_1 = v6_3.next();
                            if (kotlin.text.t.u(((String) v7_1), p11.getMsg(), 1)) {
                            }
                            if (v7_1 != null) {
                                v4_3.add(v5_0);
                            }
                        }
                        v7_1 = 0;
                    }
                    if (!v4_3.isEmpty()) {
                        return this.c(p11, v0_2, ((com.yunke.api.live.model.InteractionActionDetail) v4_3.get(kotlin.random.Random.Default.nextInt(v4_3.size()))).getReplyDetail(), p12);
                    } else {
                        return 0;
                    }
                }
            }
        }
        return 0;
    }

    public final Object e(com.yunke.rpa.model.db.FollowEntity p34, int p35, kotlin.coroutines.jvm.internal.ContinuationImpl p36)
    {
        com.yunke.rpa.business.interaction.RuleMatchHelper$checkFollowMatch$3 v2_1;
        Object v0_0 = this;
        if (!(p36 instanceof com.yunke.rpa.business.interaction.RuleMatchHelper$checkFollowMatch$3)) {
            v2_1 = new com.yunke.rpa.business.interaction.RuleMatchHelper$checkFollowMatch$3(this, p36);
        } else {
            v2_1 = ((com.yunke.rpa.business.interaction.RuleMatchHelper$checkFollowMatch$3) p36);
            Object v3_2 = ((com.yunke.rpa.business.interaction.RuleMatchHelper$checkFollowMatch$3) p36).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.RuleMatchHelper$checkFollowMatch$3) p36).label = (v3_2 - -2147483648);
            }
        }
        long v4_2;
        String v1_7;
        int v6_4;
        int v11_0;
        String v1_1 = v2_1.result;
        Object v3_1 = kotlin.coroutines.intrinsics.a.e();
        long v4_0 = v2_1.label;
        if (v4_0 == 0) {
            kotlin.e.b(v1_1);
            String v1_4 = this.a.getInteractionNewRule();
            if (v1_4 == null) {
                return 0;
            } else {
                v4_2 = v1_4.getFollowRule();
                if (v4_2 != 0) {
                    String v9_0 = this.a.getTaskInfo().getTaskId();
                    v2_1.L$0 = this;
                    v1_7 = p34;
                    v2_1.L$1 = p34;
                    v2_1.L$2 = v4_2;
                    v11_0 = p35;
                    v2_1.I$0 = p35;
                    v2_1.label = 1;
                    v6_4 = com.yunke.rpa.data.e.a(v9_0, "incre_follow", v2_1);
                    if (v6_4 != v3_1) {
                        long v12;
                        int v6_7 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v6_4);
                        if (v6_7 == 0) {
                            v12 = 0;
                        } else {
                            int v6_8 = v6_7.getMsg();
                            if (v6_8 == 0) {
                            } else {
                                int v6_9 = kotlin.text.s.n(v6_8);
                                if (v6_9 == 0) {
                                } else {
                                    v12 = v6_9.longValue();
                                }
                            }
                        }
                        com.yunke.rpa.model.db.MatchingRuleRecordEntity v14_5 = (v1_7.getTotal() - v12);
                        if (v0_0.h == 0) {
                            v0_0.h = v0_0.g();
                        }
                        long v10_0 = 0;
                        if (v14_5 < v0_0.h) {
                            if (((v14_5 - v0_0.f) <= 3) || (v11_0 >= 2)) {
                                return 0;
                            } else {
                                int v6_0;
                                int v6_12 = new Object[0];
                                timber.log.Timber.a.k("关注超过3人，且队列为空，触发一次进场互动", v6_12);
                                int v5_21 = v4_2.getNextVoiceReply();
                                if (v5_21 == 0) {
                                    v6_0 = 0;
                                } else {
                                    v6_0 = v5_21.getReply();
                                }
                                if (v5_21 != 0) {
                                    int v5_0 = v5_21.getDuration();
                                    if (v5_0 != 0) {
                                        v10_0 = v5_0.intValue();
                                    }
                                }
                                int v29_0;
                                int v26_0 = v10_0;
                                int v5_1 = v4_2.getNextTextReply();
                                if (v5_1 == 0) {
                                    v29_0 = 0;
                                } else {
                                    v29_0 = v5_1.getReply();
                                }
                                if (((v6_0 != 0) && (v6_0.length() != 0)) || ((v29_0 != 0) && (v29_0.length() != 0))) {
                                    int v25_0;
                                    long v16_0 = v0_0.a.getTaskInfo().getTaskId();
                                    String v21_0 = String.valueOf(v1_7.getTotal());
                                    if (v6_0 != 0) {
                                        v25_0 = v6_0;
                                    } else {
                                        v25_0 = "";
                                    }
                                    com.yunke.rpa.model.db.MatchingRuleRecordEntity v14_1 = new com.yunke.rpa.model.db.MatchingRuleRecordEntity(0, v16_0, "incre_follow", "data", 0, v21_0, 0, "", "", v25_0, v26_0, 0, v4_2.getTriggerCoolDownTime(), v29_0, 0, 18512, 0);
                                    v0_0.f = v12;
                                    v2_1.L$0 = v14_1;
                                    v2_1.L$1 = 0;
                                    v2_1.L$2 = 0;
                                    v2_1.label = 3;
                                    if (com.yunke.rpa.data.e.c(v14_1, v2_1) != v3_1) {
                                        return v14_1;
                                    }
                                }
                            }
                        } else {
                            int v6_1;
                            int v5_7 = v4_2.getNextVoiceReply();
                            if (v5_7 == 0) {
                                v6_1 = 0;
                            } else {
                                v6_1 = v5_7.getReply();
                            }
                            if (v5_7 != 0) {
                                int v5_8 = v5_7.getDuration();
                                if (v5_8 != 0) {
                                    v10_0 = v5_8.intValue();
                                }
                            }
                            int v29_1;
                            int v26_1 = v10_0;
                            int v5_9 = v4_2.getNextTextReply();
                            if (v5_9 == 0) {
                                v29_1 = 0;
                            } else {
                                v29_1 = v5_9.getReply();
                            }
                            if (((v6_1 != 0) && (v6_1.length() != 0)) || ((v29_1 != 0) && (v29_1.length() != 0))) {
                                int v25_1;
                                long v16_1 = v0_0.a.getTaskInfo().getTaskId();
                                String v21_1 = String.valueOf(v1_7.getTotal());
                                if (v6_1 != 0) {
                                    v25_1 = v6_1;
                                } else {
                                    v25_1 = "";
                                }
                                com.yunke.rpa.model.db.MatchingRuleRecordEntity v14_3 = new com.yunke.rpa.model.db.MatchingRuleRecordEntity(0, v16_1, "incre_follow", "data", 0, v21_1, 0, "", "", v25_1, v26_1, 0, v4_2.getTriggerCoolDownTime(), v29_1, 0, 18512, 0);
                                v0_0.f = v12;
                                v0_0.h = v0_0.g();
                                v2_1.L$0 = v14_3;
                                v2_1.L$1 = 0;
                                v2_1.L$2 = 0;
                                v2_1.label = 2;
                                if (com.yunke.rpa.data.e.c(v14_3, v2_1) != v3_1) {
                                    return v14_3;
                                }
                            } else {
                                return 0;
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                Object v0_8 = v2_1.I$0;
                v4_2 = ((com.yunke.api.rpa.model.CommonInteractionRule) v2_1.L$2);
                int v6_6 = ((com.yunke.rpa.model.db.FollowEntity) v2_1.L$1);
                String v9_2 = ((com.yunke.rpa.business.interaction.a) v2_1.L$0);
                kotlin.e.b(v1_1);
                v6_4 = v1_1;
                v1_7 = v6_6;
                v11_0 = v0_8;
                v0_0 = v9_2;
            } else {
                if ((v4_0 != 2) && (v4_0 != 3)) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    Object v0_7 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v2_1.L$0);
                    kotlin.e.b(v1_1);
                    return v0_7;
                }
            }
        }
        return v3_1;
    }

    public final Object f(com.yunke.rpa.model.db.LikeEntity p34, int p35, kotlin.coroutines.jvm.internal.ContinuationImpl p36)
    {
        com.yunke.rpa.business.interaction.RuleMatchHelper$checkLikeMatch$3 v2_1;
        Object v0_0 = this;
        if (!(p36 instanceof com.yunke.rpa.business.interaction.RuleMatchHelper$checkLikeMatch$3)) {
            v2_1 = new com.yunke.rpa.business.interaction.RuleMatchHelper$checkLikeMatch$3(this, p36);
        } else {
            v2_1 = ((com.yunke.rpa.business.interaction.RuleMatchHelper$checkLikeMatch$3) p36);
            Object v3_2 = ((com.yunke.rpa.business.interaction.RuleMatchHelper$checkLikeMatch$3) p36).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.interaction.RuleMatchHelper$checkLikeMatch$3) p36).label = (v3_2 - -2147483648);
            }
        }
        long v4_2;
        String v1_7;
        int v6_4;
        int v11_0;
        String v1_1 = v2_1.result;
        Object v3_1 = kotlin.coroutines.intrinsics.a.e();
        long v4_0 = v2_1.label;
        if (v4_0 == 0) {
            kotlin.e.b(v1_1);
            String v1_4 = this.a.getInteractionNewRule();
            if (v1_4 == null) {
                return 0;
            } else {
                v4_2 = v1_4.getLikeRule();
                if (v4_2 != 0) {
                    String v9_0 = this.a.getTaskInfo().getTaskId();
                    v2_1.L$0 = this;
                    v1_7 = p34;
                    v2_1.L$1 = p34;
                    v2_1.L$2 = v4_2;
                    v11_0 = p35;
                    v2_1.I$0 = p35;
                    v2_1.label = 1;
                    v6_4 = com.yunke.rpa.data.e.a(v9_0, "incre_like", v2_1);
                    if (v6_4 != v3_1) {
                        long v12;
                        int v6_7 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v6_4);
                        if (v6_7 == 0) {
                            v12 = 0;
                        } else {
                            int v6_8 = v6_7.getMsg();
                            if (v6_8 == 0) {
                            } else {
                                int v6_9 = kotlin.text.s.n(v6_8);
                                if (v6_9 == 0) {
                                } else {
                                    v12 = v6_9.longValue();
                                }
                            }
                        }
                        com.yunke.rpa.model.db.MatchingRuleRecordEntity v14_5 = (v1_7.getTotal() - v12);
                        if (v0_0.g == 0) {
                            v0_0.g = v0_0.h();
                        }
                        long v10_0 = 0;
                        if (v14_5 < v0_0.g) {
                            if (((v14_5 - v0_0.e) <= 3) || (v11_0 >= 2)) {
                                return 0;
                            } else {
                                int v6_0;
                                int v6_12 = new Object[0];
                                timber.log.Timber.a.k("点赞超过3人，且队列为空，触发一次进场互动", v6_12);
                                int v5_21 = v4_2.getNextVoiceReply();
                                if (v5_21 == 0) {
                                    v6_0 = 0;
                                } else {
                                    v6_0 = v5_21.getReply();
                                }
                                if (v5_21 != 0) {
                                    int v5_0 = v5_21.getDuration();
                                    if (v5_0 != 0) {
                                        v10_0 = v5_0.intValue();
                                    }
                                }
                                int v29_0;
                                int v26_0 = v10_0;
                                int v5_1 = v4_2.getNextTextReply();
                                if (v5_1 == 0) {
                                    v29_0 = 0;
                                } else {
                                    v29_0 = v5_1.getReply();
                                }
                                if (((v6_0 != 0) && (v6_0.length() != 0)) || ((v29_0 != 0) && (v29_0.length() != 0))) {
                                    int v25_0;
                                    long v16_0 = v0_0.a.getTaskInfo().getTaskId();
                                    String v21_0 = String.valueOf(v1_7.getTotal());
                                    if (v6_0 != 0) {
                                        v25_0 = v6_0;
                                    } else {
                                        v25_0 = "";
                                    }
                                    com.yunke.rpa.model.db.MatchingRuleRecordEntity v14_1 = new com.yunke.rpa.model.db.MatchingRuleRecordEntity(0, v16_0, "incre_like", "data", 0, v21_0, 0, "", "", v25_0, v26_0, 0, v4_2.getTriggerCoolDownTime(), v29_0, 0, 18512, 0);
                                    v0_0.e = v12;
                                    v2_1.L$0 = v14_1;
                                    v2_1.L$1 = 0;
                                    v2_1.L$2 = 0;
                                    v2_1.label = 3;
                                    if (com.yunke.rpa.data.e.c(v14_1, v2_1) != v3_1) {
                                        return v14_1;
                                    }
                                }
                            }
                        } else {
                            int v6_1;
                            int v5_7 = v4_2.getNextVoiceReply();
                            if (v5_7 == 0) {
                                v6_1 = 0;
                            } else {
                                v6_1 = v5_7.getReply();
                            }
                            if (v5_7 != 0) {
                                int v5_8 = v5_7.getDuration();
                                if (v5_8 != 0) {
                                    v10_0 = v5_8.intValue();
                                }
                            }
                            int v29_1;
                            int v26_1 = v10_0;
                            int v5_9 = v4_2.getNextTextReply();
                            if (v5_9 == 0) {
                                v29_1 = 0;
                            } else {
                                v29_1 = v5_9.getReply();
                            }
                            if (((v6_1 != 0) && (v6_1.length() != 0)) || ((v29_1 != 0) && (v29_1.length() != 0))) {
                                int v25_1;
                                long v16_1 = v0_0.a.getTaskInfo().getTaskId();
                                String v21_1 = String.valueOf(v1_7.getTotal());
                                if (v6_1 != 0) {
                                    v25_1 = v6_1;
                                } else {
                                    v25_1 = "";
                                }
                                com.yunke.rpa.model.db.MatchingRuleRecordEntity v14_3 = new com.yunke.rpa.model.db.MatchingRuleRecordEntity(0, v16_1, "incre_like", "data", 0, v21_1, 0, "", "", v25_1, v26_1, 0, v4_2.getTriggerCoolDownTime(), v29_1, 0, 18512, 0);
                                v0_0.e = v12;
                                v0_0.g = v0_0.h();
                                v2_1.L$0 = v14_3;
                                v2_1.L$1 = 0;
                                v2_1.L$2 = 0;
                                v2_1.label = 2;
                                if (com.yunke.rpa.data.e.c(v14_3, v2_1) != v3_1) {
                                    return v14_3;
                                }
                            } else {
                                return 0;
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                Object v0_8 = v2_1.I$0;
                v4_2 = ((com.yunke.api.rpa.model.CommonInteractionRule) v2_1.L$2);
                int v6_6 = ((com.yunke.rpa.model.db.LikeEntity) v2_1.L$1);
                String v9_2 = ((com.yunke.rpa.business.interaction.a) v2_1.L$0);
                kotlin.e.b(v1_1);
                v6_4 = v1_1;
                v1_7 = v6_6;
                v11_0 = v0_8;
                v0_0 = v9_2;
            } else {
                if ((v4_0 != 2) && (v4_0 != 3)) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    Object v0_7 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v2_1.L$0);
                    kotlin.e.b(v1_1);
                    return v0_7;
                }
            }
        }
        return v3_1;
    }

    public final long g()
    {
        long v1_0;
        int v5_2 = this.a.getInteractionNewRule();
        if (v5_2 == 0) {
            long v1_3 = new Object[0];
            timber.log.Timber.a.r("关注规则未设置，使用默认值", v1_3);
            v1_0 = 9223372036854775807;
        } else {
            int v5_7 = v5_2.getFollowRule();
            if (v5_7 == 0) {
            } else {
                int v5_5;
                if (v5_7.getTriggerNum() < v5_7.getTriggerMaxNum()) {
                    v5_5 = kotlin.random.Random.Default.nextInt(v5_7.getTriggerNum(), (v5_7.getTriggerMaxNum() + 1));
                } else {
                    v5_5 = v5_7.getTriggerNum();
                }
                v1_0 = ((long) v5_5);
            }
        }
        String v3_1 = new StringBuilder();
        v3_1.append("下次关注触发数量: ");
        v3_1.append(v1_0);
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a(v3_1.toString(), v0_1);
        return v1_0;
    }

    public final long h()
    {
        long v1_0;
        int v5_2 = this.a.getInteractionNewRule();
        if (v5_2 == 0) {
            long v1_3 = new Object[0];
            timber.log.Timber.a.r("点赞规则未设置，使用默认值", v1_3);
            v1_0 = 9223372036854775807;
        } else {
            int v5_7 = v5_2.getLikeRule();
            if (v5_7 == 0) {
            } else {
                int v5_5;
                if (v5_7.getTriggerNum() < v5_7.getTriggerMaxNum()) {
                    v5_5 = kotlin.random.Random.Default.nextInt(v5_7.getTriggerNum(), (v5_7.getTriggerMaxNum() + 1));
                } else {
                    v5_5 = v5_7.getTriggerNum();
                }
                v1_0 = ((long) v5_5);
            }
        }
        String v3_1 = new StringBuilder();
        v3_1.append("下次点赞触发数量: ");
        v3_1.append(v1_0);
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a(v3_1.toString(), v0_1);
        return v1_0;
    }
}
