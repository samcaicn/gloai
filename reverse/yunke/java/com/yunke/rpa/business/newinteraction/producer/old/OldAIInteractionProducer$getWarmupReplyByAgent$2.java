package com.yunke.rpa.business.newinteraction.producer.old;
final class OldAIInteractionProducer$getWarmupReplyByAgent$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.old.a this$0;

    public OldAIInteractionProducer$getWarmupReplyByAgent$2(com.yunke.rpa.business.newinteraction.producer.old.a p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$getWarmupReplyByAgent$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.old.OldAIInteractionProducer$getWarmupReplyByAgent$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_2 = this.label;
        try {
            if (v1_2 == 0) {
                kotlin.e.b(p9);
                Object v9_1 = this.this$0;
                if (v9_1.h != null) {
                    Object v9_9 = this.this$0.h;
                    if (v9_9 != null) {
                        if (v9_9.length() != 0) {
                            int v1_11;
                            Object v9_11 = this.this$0;
                            int v1_8 = v9_11.a.getTaskInfo().getLivePlatform();
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_8, "livePlatform");
                            int v1_10 = i.a.a[v1_8.ordinal()];
                            if ((v1_10 == 1) || (v1_10 == 2)) {
                                v1_11 = 49;
                            } else {
                                if ((v1_10 == 3) || (v1_10 == 5)) {
                                    v1_11 = 39;
                                } else {
                                    v1_11 = 149;
                                }
                            }
                            Object v9_12 = v9_11.c(v1_11);
                            int v1_15 = ((com.yunke.rpa.data.g) this.this$0.j.getValue());
                            int v5_4 = this.this$0.h;
                            if (v5_4 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("agentId");
                                v5_4 = 0;
                            }
                            this.label = 2;
                            p9 = v1_15.b(v5_4, v9_12, this);
                            if (p9 != v0_0) {
                            } else {
                                return v0_0;
                            }
                        } else {
                        }
                    }
                    return 0;
                } else {
                    Object v9_5 = ((com.yunke.rpa.data.h) v9_1.i.getValue());
                    this.label = 1;
                    p9 = v9_5.m(this);
                    if (p9 != v0_0) {
                        if (((com.yunke.api.home.model.PostInsertNumber) p9) != null) {
                            if (((com.yunke.api.home.model.PostInsertNumber) p9).getRobotId().length() != 0) {
                                this.this$0.h = ((com.yunke.api.home.model.PostInsertNumber) p9).getRobotId();
                            } else {
                            }
                        }
                        int v1_16 = new Object[0];
                        timber.log.Timber.a.v("OldAIInteractionProducer").r("postInsertNumber error", v1_16);
                        this.this$0.h = "";
                        return 0;
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_2 == 1) {
                    kotlin.e.b(p9);
                } else {
                    if (v1_2 != 2) {
                        com.yunke.rpa.business.newinteraction.producer.old.a v8_2 = new IllegalStateException;
                        v8_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v8_2;
                    } else {
                        kotlin.e.b(p9);
                    }
                }
            }
        } catch (com.yunke.rpa.business.newinteraction.producer.old.a v8_3) {
            String v0_1 = new Object[0];
            timber.log.Timber.a.v("OldAIInteractionProducer").t(v8_3, "getReplyByAgent error", v0_1);
            return 0;
        }
        return ((String) p9);
    }
}
