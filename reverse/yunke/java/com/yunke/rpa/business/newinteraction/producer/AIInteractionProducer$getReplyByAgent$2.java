package com.yunke.rpa.business.newinteraction.producer;
final class AIInteractionProducer$getReplyByAgent$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.b this$0;

    public AIInteractionProducer$getReplyByAgent$2(com.yunke.rpa.business.newinteraction.producer.b p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.newinteraction.producer.AIInteractionProducer$getReplyByAgent$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.AIInteractionProducer$getReplyByAgent$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        try {
            if (v1_1 == 0) {
                kotlin.e.b(p9);
                Object v9_1 = this.this$0;
                if (v9_1.g != null) {
                    Object v9_8 = this.this$0.g;
                    if (v9_8 != null) {
                        if (v9_8.length() != 0) {
                            int v1_8;
                            Object v9_10 = this.this$0;
                            int v1_5 = v9_10.a;
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_5, "livePlatform");
                            int v1_7 = i.a.a[v1_5.ordinal()];
                            if ((v1_7 == 1) || (v1_7 == 2)) {
                                v1_8 = 49;
                            } else {
                                if ((v1_7 == 3) || (v1_7 == 5)) {
                                    v1_8 = 39;
                                } else {
                                    v1_8 = 149;
                                }
                            }
                            Object v9_11 = v9_10.b(v1_8);
                            int v1_12 = ((com.yunke.rpa.data.g) this.this$0.h.getValue());
                            int v5_4 = this.this$0.g;
                            if (v5_4 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("agentId");
                                v5_4 = 0;
                            }
                            this.label = 2;
                            p9 = v1_12.b(v5_4, v9_11, this);
                            if (p9 != v0_0) {
                            } else {
                                return v0_0;
                            }
                        } else {
                        }
                    }
                    return 0;
                } else {
                    Object v9_4 = ((com.yunke.rpa.data.h) v9_1.i.getValue());
                    this.label = 1;
                    p9 = v9_4.m(this);
                    if (p9 != v0_0) {
                        if (((com.yunke.api.home.model.PostInsertNumber) p9) != null) {
                            if (((com.yunke.api.home.model.PostInsertNumber) p9).getRobotId().length() != 0) {
                                this.this$0.g = ((com.yunke.api.home.model.PostInsertNumber) p9).getRobotId();
                            } else {
                            }
                        }
                        Object[] v0_1 = new Object[0];
                        timber.log.Timber.a.v("AIInteractionProducer").r("postInsertNumber error", v0_1);
                        return 0;
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(p9);
                } else {
                    if (v1_1 != 2) {
                        timber.log.Timber$b v8_3 = new IllegalStateException;
                        v8_3("call to \'resume\' before \'invoke\' with coroutine");
                        throw v8_3;
                    } else {
                        kotlin.e.b(p9);
                    }
                }
            }
        } catch (timber.log.Timber$b v8_4) {
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.v("AIInteractionProducer").t(v8_4, "getReplyByAgent error", v0_2);
            return 0;
        }
        return ((String) p9);
    }
}
