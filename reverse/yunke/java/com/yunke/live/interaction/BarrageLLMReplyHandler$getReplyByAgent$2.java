package com.yunke.live.interaction;
final class BarrageLLMReplyHandler$getReplyByAgent$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.BarrageEntity $barrage;
    final synthetic String $prompt;
    int label;
    final synthetic com.yunke.live.interaction.BarrageLLMReplyHandler this$0;

    public BarrageLLMReplyHandler$getReplyByAgent$2(com.yunke.live.interaction.BarrageLLMReplyHandler p1, com.yunke.rpa.model.db.BarrageEntity p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$barrage = p2;
        this.$prompt = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.live.interaction.BarrageLLMReplyHandler$getReplyByAgent$2(this.this$0, this.$barrage, this.$prompt, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.interaction.BarrageLLMReplyHandler$getReplyByAgent$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p11);
                if (com.yunke.live.interaction.BarrageLLMReplyHandler.a(this.this$0) != null) {
                    if (com.yunke.live.interaction.BarrageLLMReplyHandler.a(this.this$0) == null) {
                    } else {
                        Object v11_10 = com.yunke.live.interaction.BarrageLLMReplyHandler.a(this.this$0);
                        if (v11_10 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("agentId");
                            v11_10 = 0;
                        }
                        if (v11_10.length() != 0) {
                            Object v11_14 = kotlin.text.StringsKt__StringsKt.m0(this.$barrage.getNickname(), "* ");
                            com.yunke.rpa.data.g v5_2 = com.yunke.live.interaction.BarrageLLMReplyHandler.b(this.this$0);
                            int v7_1 = com.yunke.live.interaction.BarrageLLMReplyHandler.a(this.this$0);
                            if (v7_1 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("agentId");
                                v7_1 = 0;
                            }
                            String v1_6 = this.$prompt;
                            String v8_1 = this.$barrage.getMsg();
                            StringBuilder v9_1 = new StringBuilder();
                            v9_1.append(v1_6);
                            v9_1.append(v11_14);
                            v9_1.append(":");
                            v9_1.append(v8_1);
                            Object v11_16 = v9_1.toString();
                            this.label = 2;
                            p11 = v5_2.b(v7_1, v11_16, this);
                            if (p11 != v0_0) {
                                if (((String) p11) != null) {
                                    return com.yunke.live.interaction.BarrageLLMReplyHandler.d(this.this$0, ((String) p11));
                                }
                            } else {
                                return v0_0;
                            }
                        } else {
                        }
                    }
                    Object[] v0_2 = new Object[0];
                    timber.log.Timber.a.v("BarrageLLMReply").r("postInsertNumber error", v0_2);
                    return 0;
                } else {
                    Object v11_4 = com.yunke.live.interaction.BarrageLLMReplyHandler.c(this.this$0);
                    this.label = 1;
                    p11 = v11_4.m(this);
                    if (p11 != v0_0) {
                        if (((com.yunke.api.home.model.PostInsertNumber) p11) != null) {
                            if (((com.yunke.api.home.model.PostInsertNumber) p11).getRobotId().length() != 0) {
                                com.yunke.live.interaction.BarrageLLMReplyHandler.e(this.this$0, ((com.yunke.api.home.model.PostInsertNumber) p11).getRobotId());
                            } else {
                            }
                        }
                        v0_2 = new Object[0];
                        timber.log.Timber.a.v("BarrageLLMReply").r("postInsertNumber error", v0_2);
                        return 0;
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(p11);
                } else {
                    if (v1_1 != 2) {
                        String v10_5 = new IllegalStateException;
                        v10_5("call to \'resume\' before \'invoke\' with coroutine");
                        throw v10_5;
                    } else {
                        kotlin.e.b(p11);
                    }
                }
            }
        } catch (String v10_6) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.v("BarrageLLMReply").t(v10_6, "getReplyByAgent error", v0_1);
            return 0;
        }
        return 0;
    }
}
