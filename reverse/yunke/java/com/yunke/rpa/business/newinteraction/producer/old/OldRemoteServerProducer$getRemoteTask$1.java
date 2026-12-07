package com.yunke.rpa.business.newinteraction.producer.old;
final class OldRemoteServerProducer$getRemoteTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.old.g this$0;

    public OldRemoteServerProducer$getRemoteTask$1(com.yunke.rpa.business.newinteraction.producer.old.g p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.rpa.business.newinteraction.producer.old.OldRemoteServerProducer$getRemoteTask$1 v0_1 = new com.yunke.rpa.business.newinteraction.producer.old.OldRemoteServerProducer$getRemoteTask$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.old.OldRemoteServerProducer$getRemoteTask$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object[] v1_0 = kotlin.coroutines.intrinsics.a.e();
        Exception v0_4 = this.label;
        try {
            if (v0_4 == null) {
                kotlin.e.b(p12);
                timber.log.Timber$a v12_11 = ((kotlinx.coroutines.m0) this.L$0);
                Exception v0_3 = ((com.yunke.rpa.data.h) this.this$0.c.getValue());
                int v6_2 = this.this$0.b.getLiveTaskId();
                if (v6_2 != 0) {
                    kotlinx.coroutines.m0 v5_1 = new com.yunke.rpa.model.TopPriorityRequest(v6_2);
                    this.L$0 = v12_11;
                    this.label = 1;
                    p12 = v0_3.e(v5_1, this);
                    if (p12 != v1_0) {
                        timber.log.Timber$a v12_2 = ((com.yunke.rpa.model.TopPriorityInfo) p12);
                        if (v12_2 != null) {
                            try {
                                this.this$0.a(v12_2);
                                this.L$0 = 0;
                                this.label = 2;
                            } catch (Exception v0_9) {
                                timber.log.Timber.a.s(v0_9);
                                return kotlin.l.a;
                            }
                            if (kotlinx.coroutines.DelayKt.b(1500, this) == v1_0) {
                                return v1_0;
                            }
                        } else {
                            kotlin.l v11_3 = this.this$0;
                            Object[] v1_1 = new Object[0];
                            timber.log.Timber.a.a("暂无任务", v1_1);
                            v11_3.d.set(0);
                            return kotlin.l.a;
                        }
                    } else {
                        return v1_0;
                    }
                } else {
                    this = kotlin.l.a;
                    return this;
                }
            } else {
                if (v0_4 == 1) {
                    kotlin.e.b(p12);
                } else {
                    if (v0_4 != 2) {
                        kotlin.l v11_6 = new IllegalStateException;
                        v11_6("call to \'resume\' before \'invoke\' with coroutine");
                        throw v11_6;
                    } else {
                        kotlin.e.b(p12);
                    }
                }
            }
        } catch (Exception v0_6) {
            timber.log.Timber.a.s(v0_6);
            v12_2 = 0;
        }
        kotlin.l v11_7 = this.this$0;
        kotlinx.coroutines.g.b(((kotlinx.coroutines.m0) v11_7.a.f.getValue()), 0, 0, new com.yunke.rpa.business.newinteraction.producer.old.OldRemoteServerProducer$getRemoteTask$1(v11_7, 0), 3, 0);
        return kotlin.l.a;
    }
}
