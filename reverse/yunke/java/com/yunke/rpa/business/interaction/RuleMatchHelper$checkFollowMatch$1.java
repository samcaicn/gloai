package com.yunke.rpa.business.interaction;
final class RuleMatchHelper$checkFollowMatch$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    synthetic Object result;
    final synthetic com.yunke.rpa.business.interaction.a this$0;

    public RuleMatchHelper$checkFollowMatch$1(com.yunke.rpa.business.interaction.a p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p29)
    {
        Object v0_0 = this;
        this.result = p29;
        this.label = (this.label | -2147483648);
        String v1_6 = this.this$0;
        v1_6.getClass();
        Object v3_2 = this.label;
        if ((v3_2 & -2147483648) == 0) {
            v0_0 = new com.yunke.rpa.business.interaction.RuleMatchHelper$checkFollowMatch$1(v1_6, this);
        } else {
            this.label = (v3_2 - -2147483648);
        }
        int v4_6;
        String v1_3;
        String v6_1;
        int v2_6 = v0_0.result;
        Object v3_1 = kotlin.coroutines.intrinsics.a.e();
        int v4_1 = v0_0.label;
        if (v4_1 == 0) {
            kotlin.e.b(v2_6);
            int v2_8 = v1_6.a.getInteractionNewRule();
            if (v2_8 != 0) {
                int v2_9 = v2_8.getFollowRule();
                if (v2_9 != 0) {
                    String v8_1 = v1_6.a.getTaskInfo().getTaskId();
                    v0_0.L$0 = v1_6;
                    v0_0.L$1 = 0;
                    v0_0.L$2 = v2_9;
                    v0_0.label = 1;
                    int v4_5 = com.yunke.rpa.data.e.a(v8_1, "incre_follow", v0_0);
                    if (v4_5 != v3_1) {
                        v6_1 = v1_6;
                        v1_3 = v2_9;
                        v2_6 = v4_5;
                        v4_6 = 0;
                        String v8_2;
                        int v2_11 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v2_6);
                        if (v2_11 == 0) {
                            v8_2 = 0;
                        } else {
                            int v2_12 = v2_11.getMsg();
                            if (v2_12 == 0) {
                            } else {
                                int v2_13 = kotlin.text.s.n(v2_12);
                                if (v2_13 == 0) {
                                } else {
                                    v8_2 = v2_13.longValue();
                                }
                            }
                        }
                        if ((v4_6.getTotal() - v8_2) >= ((long) v1_3.getTriggerNum())) {
                            String v8_0;
                            int v2_16 = v1_3.getNextVoiceReply();
                            if (v2_16 == 0) {
                                v8_0 = 0;
                            } else {
                                v8_0 = v2_16.getReply();
                            }
                            int v2_18;
                            if (v2_16 == 0) {
                                v2_18 = 0;
                            } else {
                                int v2_17 = v2_16.getDuration();
                                if (v2_17 == 0) {
                                } else {
                                    v2_18 = v2_17.intValue();
                                }
                            }
                            int v24;
                            int v21 = v2_18;
                            int v2_19 = v1_3.getNextTextReply();
                            if (v2_19 == 0) {
                                v24 = 0;
                            } else {
                                v24 = v2_19.getReply();
                            }
                            if (((v8_0 != null) && (v8_0.length() != 0)) || ((v24 != 0) && (v24.length() != 0))) {
                                long v11 = v6_1.a.getTaskInfo().getTaskId();
                                String v16 = String.valueOf(v4_6.getTotal());
                                if (v8_0 == null) {
                                    v8_0 = "";
                                }
                                com.yunke.rpa.model.db.MatchingRuleRecordEntity v9_2 = new com.yunke.rpa.model.db.MatchingRuleRecordEntity(0, v11, "incre_follow", "data", 0, v16, 0, "", "", v8_0, v21, 0, v1_3.getTriggerCoolDownTime(), v24, 0, 18512, 0);
                                v0_0.L$0 = v9_2;
                                v0_0.L$1 = 0;
                                v0_0.L$2 = 0;
                                v0_0.label = 2;
                                if (com.yunke.rpa.data.e.c(v9_2, v0_0) != v3_1) {
                                    return v9_2;
                                } else {
                                    return v3_1;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_1 == 1) {
                v1_3 = ((com.yunke.api.rpa.model.CommonInteractionRule) v0_0.L$2);
                v4_6 = ((com.yunke.rpa.model.db.FollowEntity) v0_0.L$1);
                v6_1 = ((com.yunke.rpa.business.interaction.a) v0_0.L$0);
                kotlin.e.b(v2_6);
            } else {
                if (v4_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    Object v0_5 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v0_0.L$0);
                    kotlin.e.b(v2_6);
                    return v0_5;
                }
            }
        }
        return 0;
    }
}
