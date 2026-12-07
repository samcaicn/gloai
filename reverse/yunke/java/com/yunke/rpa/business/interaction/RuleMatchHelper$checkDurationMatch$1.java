package com.yunke.rpa.business.interaction;
final class RuleMatchHelper$checkDurationMatch$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.rpa.business.interaction.a this$0;

    public RuleMatchHelper$checkDurationMatch$1(com.yunke.rpa.business.interaction.a p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p28)
    {
        Object v0_0 = this;
        this.result = p28;
        this.label = (this.label | -2147483648);
        String v1_4 = this.this$0;
        v1_4.getClass();
        Object v3_2 = this.label;
        if ((v3_2 & -2147483648) == 0) {
            v0_0 = new com.yunke.rpa.business.interaction.RuleMatchHelper$checkDurationMatch$1(v1_4, this);
        } else {
            this.label = (v3_2 - -2147483648);
        }
        com.yunke.api.rpa.model.CommonInteractionRule v2_2 = v0_0.result;
        Object v3_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.model.TaskInfo v4_1 = v0_0.label;
        if (v4_1 == null) {
            kotlin.e.b(v2_2);
            com.yunke.api.rpa.model.CommonInteractionRule v2_4 = v1_4.a.getInteractionNewRule();
            if (v2_4 != null) {
                com.yunke.api.rpa.model.CommonInteractionRule v2_5 = v2_4.getDurationRule();
                if ((v2_5 != null) && (((new java.util.Date().getTime() - v1_4.c) / ((long) 1000)) >= ((long) v2_5.getTriggerNum()))) {
                    String v7;
                    long v6_7 = v2_5.getNextVoiceReply();
                    if (v6_7 == 0) {
                        v7 = 0;
                    } else {
                        v7 = v6_7.getReply();
                    }
                    long v6_9;
                    if (v6_7 == 0) {
                        v6_9 = 0;
                    } else {
                        long v6_8 = v6_7.getDuration();
                        if (v6_8 == 0) {
                        } else {
                            v6_9 = v6_8.intValue();
                        }
                    }
                    int v23;
                    int v20 = v6_9;
                    long v6_10 = v2_5.getNextTextReply();
                    if (v6_10 == 0) {
                        v23 = 0;
                    } else {
                        v23 = v6_10.getReply();
                    }
                    if (((v7 != null) && (v7.length() != 0)) || ((v23 != 0) && (v23.length() != 0))) {
                        long v10 = v1_4.a.getTaskInfo().getTaskId();
                        String v15 = String.valueOf(System.currentTimeMillis());
                        if (v7 == null) {
                            v7 = "";
                        }
                        com.yunke.rpa.model.db.MatchingRuleRecordEntity v8_0 = new com.yunke.rpa.model.db.MatchingRuleRecordEntity(0, v10, "incre_duration", "data", 0, v15, 0, "", "", v7, v20, 0, v2_5.getTriggerCoolDownTime(), v23, 0, 18512, 0);
                        v1_4.c = System.currentTimeMillis();
                        v0_0.L$0 = v8_0;
                        v0_0.label = 1;
                        if (com.yunke.rpa.data.e.c(v8_0, v0_0) != v3_1) {
                            return v8_0;
                        } else {
                            return v3_1;
                        }
                    }
                }
            }
            return 0;
        } else {
            if (v4_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                Object v0_5 = ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) v0_0.L$0);
                kotlin.e.b(v2_2);
                return v0_5;
            }
        }
    }
}
