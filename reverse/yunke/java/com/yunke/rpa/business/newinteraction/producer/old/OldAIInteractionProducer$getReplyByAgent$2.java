package com.yunke.rpa.business.newinteraction.producer.old;
final class OldAIInteractionProducer$getReplyByAgent$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $content;
    final synthetic String $nickname;
    final synthetic String $prompt;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.old.a this$0;

    public OldAIInteractionProducer$getReplyByAgent$2(com.yunke.rpa.business.newinteraction.producer.old.a p1, String p2, String p3, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$nickname = p2;
        this.$prompt = p3;
        this.$content = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$getReplyByAgent$2(this.this$0, this.$nickname, this.$prompt, this.$content, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$getReplyByAgent$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.data.g v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p11);
                Object v11_1 = this.this$0;
                if (v11_1.h != null) {
                    Object v11_8 = this.this$0.h;
                    if (v11_8 != null) {
                        if (v11_8.length() != 0) {
                            Object v11_11;
                            Object v11_10 = this.$nickname;
                            if (v11_10 == null) {
                                v11_11 = 0;
                            } else {
                                v11_11 = kotlin.text.StringsKt__StringsKt.m0(v11_10, "* ");
                            }
                            com.yunke.rpa.data.g v1_9 = ((com.yunke.rpa.data.g) this.this$0.j.getValue());
                            int v5_1 = this.this$0.h;
                            if (v5_1 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("agentId");
                                v5_1 = 0;
                            }
                            String v7 = this.$prompt;
                            String v8 = this.$content;
                            StringBuilder v9_1 = new StringBuilder();
                            v9_1.append(v7);
                            v9_1.append(v11_11);
                            v9_1.append(":");
                            v9_1.append(v8);
                            Object v11_13 = v9_1.toString();
                            this.label = 2;
                            p11 = v1_9.b(v5_1, v11_13, this);
                            if (p11 != v0_0) {
                            } else {
                                return v0_0;
                            }
                        } else {
                        }
                    }
                    return 0;
                } else {
                    Object v11_4 = ((com.yunke.rpa.data.h) v11_1.i.getValue());
                    this.label = 1;
                    p11 = v11_4.m(this);
                    if (p11 != v0_0) {
                        if (((com.yunke.api.home.model.PostInsertNumber) p11) != null) {
                            if (((com.yunke.api.home.model.PostInsertNumber) p11).getRobotId().length() != 0) {
                                this.this$0.h = ((com.yunke.api.home.model.PostInsertNumber) p11).getRobotId();
                            } else {
                            }
                        }
                        com.yunke.rpa.data.g v1_10 = new Object[0];
                        timber.log.Timber.a.v("OldAIInteractionProducer").r("postInsertNumber error", v1_10);
                        this.this$0.h = "";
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
                        com.yunke.rpa.business.newinteraction.producer.old.a v10_2 = new IllegalStateException;
                        v10_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v10_2;
                    } else {
                        kotlin.e.b(p11);
                    }
                }
            }
        } catch (com.yunke.rpa.business.newinteraction.producer.old.a v10_3) {
            String v0_2 = new Object[0];
            timber.log.Timber.a.v("OldAIInteractionProducer").t(v10_3, "getReplyByAgent error", v0_2);
            return 0;
        }
        return ((String) p11);
    }
}
