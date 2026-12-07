package com.yunke.rpa.business.newinteraction;
final class RemoteRuleChangeManager$loadNewRule$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.g this$0;

    public RemoteRuleChangeManager$loadNewRule$1(com.yunke.rpa.business.newinteraction.g p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$loadNewRule$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$loadNewRule$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p25)
    {
        java.util.Iterator v2_3;
        com.yunke.api.rpa.model.InteractionNewRule v1_2 = kotlin.coroutines.intrinsics.a.e();
        java.util.Iterator v2_5 = this.label;
        int v3_6 = 1;
        Object[] v4_2 = 0;
        try {
            if (v2_5 == null) {
                kotlin.e.b(p25);
                java.util.Iterator v2_0 = new com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$loadNewRule$1$response$1(this.this$0, 0);
                this.label = 1;
                v2_3 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v2_0, this, 1, 0);
                if (v2_3 == v1_2) {
                    return v1_2;
                }
            } else {
                if (v2_5 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.e.b(p25);
                    v2_3 = p25;
                }
            }
        } catch (j4.a v0_3) {
            timber.log.Timber.a.s(v0_3);
            return kotlin.l.a;
        }
        int v5_0;
        java.util.Iterator v2_4 = ((com.yunke.api.live.model.CurrentTaskResponse) v2_3);
        com.yunke.api.rpa.model.InteractionNewRule v1_7 = this.this$0.a.getLiveTaskId();
        if (v2_4 == null) {
            v5_0 = 0;
        } else {
            v5_0 = v2_4.getId();
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_7, v5_0)) {
            if (v2_4 != null) {
                Integer v6_1;
                com.yunke.api.rpa.model.InteractionNewRule v1_0 = this.this$0.a.getInteractionNewRule();
                if (v1_0 == null) {
                    v6_1 = 0;
                } else {
                    Integer v6_0 = v1_0.getFollowRule();
                    if (v6_0 == null) {
                    } else {
                        v6_1 = Integer.valueOf(v6_0.getTriggerMaxNum());
                    }
                }
                Integer v7_1;
                if (v1_0 == null) {
                    v7_1 = 0;
                } else {
                    Integer v7_0 = v1_0.getLikeRule();
                    if (v7_0 == null) {
                    } else {
                        v7_1 = Integer.valueOf(v7_0.getTriggerMaxNum());
                    }
                }
                Integer v8_1;
                if (v1_0 == null) {
                    v8_1 = 0;
                } else {
                    Integer v8_0 = v1_0.getEnterRule();
                    if (v8_0 == null) {
                    } else {
                        v8_1 = Integer.valueOf(v8_0.getTriggerMaxNum());
                    }
                }
                if (v1_0 != null) {
                    v1_0.setFollowRule(0);
                    v1_0.setDanmuRule(0);
                    v1_0.setLikeRule(0);
                    v1_0.setDurationRule(0);
                    v1_0.setEnterRule(0);
                    v1_0.setBeforeCloseRule(0);
                }
                int v9_6 = v2_4.getReplyRules();
                if ((v9_6 != 0) && (!v9_6.isEmpty())) {
                    if (v1_0 == null) {
                        v1_0 = new com.yunke.api.rpa.model.InteractionNewRule(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1023, 0);
                    }
                    java.util.Iterator v2_1 = v2_4.getReplyRules();
                    if (v2_1 != null) {
                        java.util.Iterator v2_2 = v2_1.iterator();
                        while (v2_2.hasNext()) {
                            int v9_2 = ((com.yunke.api.live.model.InteractionNewResponse) v2_2.next());
                            if (v9_2.getStatus() == v3_6) {
                                com.yunke.api.rpa.model.CommonInteractionRule v10_2 = v9_2.getRuleKey();
                                switch (v10_2.hashCode()) {
                                    case -224019169:
                                        if ((!v10_2.equals("incre_follow")) || (v1_0.getFollowRule() != null)) {
                                        } else {
                                            int v3_5;
                                            com.yunke.api.rpa.model.ReplyDetail v15_8 = com.yunke.rpa.business.newinteraction.g.a(v9_2);
                                            com.yunke.api.rpa.model.CommonInteractionRule v11_17 = v9_2.getTriggerCoolDownTime();
                                            java.util.List v14_6 = v9_2.getReplyType();
                                            Object[] v12_11 = v9_2.getTriggerNum();
                                            if (v6_1 == null) {
                                                v3_5 = v9_2.getTriggerNum();
                                            } else {
                                                v3_5 = v6_1.intValue();
                                            }
                                            v1_0.setFollowRule(new com.yunke.api.rpa.model.CommonInteractionRule(v11_17, v12_11, v3_5, v14_6, v15_8));
                                        }
                                    case 95351033:
                                        if ((v10_2.equals("danmu")) && (v1_0.getDanmuRule() == null)) {
                                            com.yunke.api.rpa.model.CommonInteractionRule v10_14 = new java.util.ArrayList();
                                            com.yunke.api.rpa.model.CommonInteractionRule v11_14 = v9_2.getInteractions();
                                            if (v11_14 != null) {
                                                com.yunke.api.rpa.model.CommonInteractionRule v11_15 = v11_14.iterator();
                                                while (v11_15.hasNext()) {
                                                    Object[] v12_8 = ((com.yunke.api.live.model.InteractionAction) v11_15.next());
                                                    com.yunke.api.live.model.InteractionActionDetail v13_4 = v12_8.getValue();
                                                    if ((v13_4 != null) && (v13_4.length() > 0)) {
                                                        java.util.List v14_5;
                                                        java.util.List v14_4 = v12_8.getValue();
                                                        if (v14_4 == null) {
                                                            v14_5 = kotlin.collections.o.j();
                                                        } else {
                                                            v14_5 = kotlin.text.StringsKt__StringsKt.z0(v14_4, new String[] {","}), 0, 0, 6, 0);
                                                            if (v14_5 == null) {
                                                            }
                                                        }
                                                        int v3_1;
                                                        java.util.List v16_5 = v12_8.getTextDetails();
                                                        if (v16_5 == null) {
                                                            v3_1 = 0;
                                                        } else {
                                                            v3_1 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v16_5);
                                                        }
                                                        Object[] v12_10;
                                                        Object[] v12_9 = v12_8.getVoiceDetails();
                                                        if (v12_9 == null) {
                                                            v12_10 = 0;
                                                        } else {
                                                            v12_10 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v12_9);
                                                        }
                                                        v10_14.add(new com.yunke.api.live.model.InteractionActionDetail(v14_5, new com.yunke.api.rpa.model.ReplyDetail(v3_1, v12_10)));
                                                    }
                                                }
                                            }
                                            v1_0.setDanmuRule(new com.yunke.api.rpa.model.KeywordRule(v9_2.getTriggerCoolDownTime(), v9_2.getTriggerMatch(), v9_2.getReplyType(), v10_14));
                                        }
                                        break;
                                    case 1058659366:
                                        if ((v10_2.equals("incre_before_close")) && (v1_0.getBeforeCloseRule() == null)) {
                                            v1_0.setBeforeCloseRule(new com.yunke.api.rpa.model.CommonInteractionRule(v9_2.getTriggerCoolDownTime(), v9_2.getTriggerNum(), v9_2.getTriggerNum(), v9_2.getReplyType(), com.yunke.rpa.business.newinteraction.g.a(v9_2)));
                                        }
                                        break;
                                    case 1407759493:
                                        if ((v10_2.equals("incre_like")) && (v1_0.getLikeRule() == null)) {
                                            int v9_4;
                                            java.util.List v16_2 = com.yunke.rpa.business.newinteraction.g.a(v9_2);
                                            Object[] v12_2 = v9_2.getTriggerCoolDownTime();
                                            com.yunke.api.rpa.model.ReplyDetail v15_2 = v9_2.getReplyType();
                                            com.yunke.api.live.model.InteractionActionDetail v13_2 = v9_2.getTriggerNum();
                                            if (v7_1 == null) {
                                                v9_4 = v9_2.getTriggerNum();
                                            } else {
                                                v9_4 = v7_1.intValue();
                                            }
                                            v1_0.setLikeRule(new com.yunke.api.rpa.model.CommonInteractionRule(v12_2, v13_2, v9_4, v15_2, v16_2));
                                        }
                                        break;
                                    case 1408037049:
                                        if ((v10_2.equals("incre_user")) && (v1_0.getEnterRule() == null)) {
                                            int v9_3;
                                            java.util.List v16_1 = com.yunke.rpa.business.newinteraction.g.a(v9_2);
                                            Object[] v12_1 = v9_2.getTriggerCoolDownTime();
                                            com.yunke.api.rpa.model.ReplyDetail v15_1 = v9_2.getReplyType();
                                            com.yunke.api.live.model.InteractionActionDetail v13_1 = v9_2.getTriggerNum();
                                            if (v8_1 == null) {
                                                v9_3 = v9_2.getTriggerNum();
                                            } else {
                                                v9_3 = v8_1.intValue();
                                            }
                                            v1_0.setEnterRule(new com.yunke.api.rpa.model.CommonInteractionRule(v12_1, v13_1, v9_3, v15_1, v16_1));
                                        }
                                        break;
                                    case 1467100034:
                                        if ((v10_2.equals("incre_duration")) && (v1_0.getDurationRule() == null)) {
                                            v1_0.setDurationRule(new com.yunke.api.rpa.model.CommonInteractionRule(10, v9_2.getTriggerCoolDownTime(), v9_2.getTriggerNum(), v9_2.getReplyType(), com.yunke.rpa.business.newinteraction.g.a(v9_2)));
                                        }
                                        break;
                                    default:
                                }
                                v3_6 = 1;
                            }
                        }
                    }
                }
                int v3_8 = new StringBuilder();
                v3_8.append("New interaction rule loaded: ");
                v3_8.append(v1_0);
                Object[] v4_1 = new Object[0];
                timber.log.Timber.a.k(v3_8.toString(), v4_1);
                this.this$0.a.setInteractionNewRule(v1_0);
                this.this$0.b();
                this.this$0.c.invoke();
            }
            return kotlin.l.a;
        } else {
            j4.a v0_10 = this.this$0.a.getLiveTaskId();
            if (v2_4 != null) {
                v4_2 = v2_4.getId();
            }
            java.util.Iterator v2_10 = new StringBuilder();
            v2_10.append("Live task ID mismatch: ");
            v2_10.append(v0_10);
            v2_10.append(" != ");
            v2_10.append(v4_2);
            java.util.Iterator v2_11 = new Object[0];
            timber.log.Timber.a.r(v2_10.toString(), v2_11);
            return kotlin.l.a;
        }
    }
}
