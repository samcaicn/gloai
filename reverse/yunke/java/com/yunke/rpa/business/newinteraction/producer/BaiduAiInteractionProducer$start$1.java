package com.yunke.rpa.business.newinteraction.producer;
final class BaiduAiInteractionProducer$start$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.c this$0;

    public BaiduAiInteractionProducer$start$1(com.yunke.rpa.business.newinteraction.producer.c p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$start$1 v0_1 = new com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$start$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.BaiduAiInteractionProducer$start$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlinx.coroutines.m0 v1_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.m0 v1_3 = this.label;
        try {
            if (v1_3 == null) {
                kotlin.e.b(p9);
                v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                if ((!this.this$0.a) || (!kotlinx.coroutines.n0.e(v1_1))) {
                    return kotlin.l.a;
                } else {
                    timber.log.Timber$a v4_1 = kotlin.random.Random.Default.nextLong(600000, 1200000);
                    this.L$0 = v1_1;
                    this.label = 1;
                    if (kotlinx.coroutines.DelayKt.b(v4_1, this) != v0) {
                        Object v9_7 = i.b.a();
                        int v5_1 = new StringBuilder();
                        v5_1.append("播报内容：");
                        v5_1.append(v9_7);
                        long v6_3 = new Object[0];
                        timber.log.Timber.a.a(v5_1.toString(), v6_3);
                        timber.log.Timber$a v4_6 = ((com.yunke.rpa.data.b) this.this$0.e.getValue());
                        int v5_4 = this.this$0.b;
                        this.L$0 = v1_1;
                        this.label = 2;
                        if (v4_6.c(v5_4, v9_7, this) == v0) {
                        }
                    } else {
                    }
                }
            } else {
                if (v1_3 == 1) {
                    v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p9);
                } else {
                    if (v1_3 != 2) {
                        kotlin.l v8_1 = new IllegalStateException;
                        v8_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v8_1;
                    } else {
                        v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                        kotlin.e.b(p9);
                    }
                }
            }
        } catch (java.util.concurrent.CancellationException) {
            return kotlin.l.a;
        } catch (Object v9_9) {
            timber.log.Timber.a.s(v9_9);
        }
        return v0;
    }
}
