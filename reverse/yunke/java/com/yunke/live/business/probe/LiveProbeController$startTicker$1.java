package com.yunke.live.business.probe;
final class LiveProbeController$startTicker$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int I$0;
    private synthetic Object L$0;
    int label;

    public LiveProbeController$startTicker$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.live.business.probe.LiveProbeController$startTicker$1;
        this(p2);
        this.L$0 = p1;
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.probe.LiveProbeController$startTicker$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        int v1_0;
        kotlinx.coroutines.m0 v4_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p9);
            v4_1 = ((kotlinx.coroutines.m0) this.L$0);
            v1_0 = 0;
            if (kotlinx.coroutines.n0.e(v4_1)) {
                this.L$0 = v4_1;
                this.I$0 = v1_0;
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(1000, this) == v0) {
                    return v0;
                } else {
                    if (com.yunke.live.business.probe.LiveProbeController.d()) {
                        try {
                            Throwable v9_3 = com.yunke.live.business.probe.LiveProbeController.a;
                            com.yunke.live.business.probe.LiveProbeController.c(v9_3);
                            v1_0++;
                        } catch (Throwable v9_4) {
                            Object[] v6_1 = new Object[0];
                            timber.log.Timber.a.v("LiveProbeController").t(v9_4, "tick failed", v6_1);
                        }
                        if ((v1_0 % 5) != 0) {
                        } else {
                            com.yunke.live.business.probe.LiveProbeController.e(v9_3);
                        }
                    }
                }
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v8_1 = new IllegalStateException;
                v8_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_1;
            } else {
                v1_0 = this.I$0;
                v4_1 = ((kotlinx.coroutines.m0) this.L$0);
                kotlin.e.b(p9);
            }
        }
        return kotlin.l.a;
    }
}
