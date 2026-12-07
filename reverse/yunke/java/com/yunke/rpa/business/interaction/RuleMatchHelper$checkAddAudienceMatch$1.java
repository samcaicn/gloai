package com.yunke.rpa.business.interaction;
final class RuleMatchHelper$checkAddAudienceMatch$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    synthetic Object result;
    final synthetic com.yunke.rpa.business.interaction.a this$0;

    public RuleMatchHelper$checkAddAudienceMatch$1(com.yunke.rpa.business.interaction.a p1, kotlin.coroutines.c p2)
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
        java.util.Date v1_9 = this.this$0;
        v1_9.getClass();
        Object v3_2 = this.label;
        if ((v3_2 & -2147483648) == 0) {
            v0_0 = new com.yunke.rpa.business.interaction.RuleMatchHelper$checkAddAudienceMatch$1(v1_9, this);
        } else {
            this.label = (v3_2 - -2147483648);
        }
        int v2_2 = v0_0.result;
        Object v3_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.model.db.AudienceEntity v4_1 = v0_0.label;
        if (v4_1 == null) {
            kotlin.e.b(v2_2);
            Object v0_7 = v1_9.a.getInteractionNewRule();
            if ((v0_7 != null) && (v0_7.getEnterRule() != null)) {
                v1_9.a.getTaskInfo().getLivePlatform();
                v1_9.a.getTaskInfo().getTaskId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9.b, "lastAudienceRecordTime");
                throw 0;
            } else {
                return 0;
            }
        } else {
            if (v4_1 == 1) {
                java.util.Date v1_7 = ((com.yunke.api.rpa.model.CommonInteractionRule) v0_0.L$2);
                com.yunke.rpa.model.db.AudienceEntity v4_3 = ((com.yunke.rpa.model.db.AudienceEntity) v0_0.L$1);
                com.yunke.rpa.business.interaction.a v7_1 = ((com.yunke.rpa.business.interaction.a) v0_0.L$0);
                kotlin.e.b(v2_2);
                if (((Number) v2_2).intValue() >= v1_7.getTriggerNum()) {
                    String v8_1;
                    int v2_6 = v1_7.getNextVoiceReply();
                    if (v2_6 == 0) {
                        v8_1 = 0;
                    } else {
                        v8_1 = v2_6.getReply();
                    }
                    int v2_8;
                    if (v2_6 == 0) {
                        v2_8 = 0;
                    } else {
                        int v2_7 = v2_6.getDuration();
                        if (v2_7 == 0) {
                        } else {
                            v2_8 = v2_7.intValue();
                        }
                    }
                    int v24;
                    int v21 = v2_8;
                    int v2_9 = v1_7.getNextTextReply();
                    if (v2_9 == 0) {
                        v24 = 0;
                    } else {
                        v24 = v2_9.getReply();
                    }
                    if (((v8_1 != null) && (v8_1.length() != 0)) || ((v24 != 0) && (v24.length() != 0))) {
                        long vtmp19 = v7_1.a.getTaskInfo().getTaskId();
                        if (v8_1 == null) {
                            v8_1 = "";
                        }
                        com.yunke.rpa.model.db.MatchingRuleRecordEntity v9_0 = new com.yunke.rpa.model.db.MatchingRuleRecordEntity(0, vtmp19, "incre_user", "data", 0, 0, 0, "", "", v8_1, v21, 0, v1_7.getTriggerCoolDownTime(), v24, 0, 18544, 0);
                        v7_1.b = v4_3.getRecordTime();
                        v0_0.L$0 = v9_0;
                        v0_0.L$1 = 0;
                        v0_0.L$2 = 0;
                        v0_0.label = 2;
                        if (com.yunke.rpa.data.e.c(v9_0, v0_0) != v3_1) {
                            return v9_0;
                        } else {
                            return v3_1;
                        }
                    }
                }
                return 0;
            } else {
                if (v4_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    Object v0_5 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v0_0.L$0);
                    kotlin.e.b(v2_2);
                    return v0_5;
                }
            }
        }
    }
}
