package com.yunke.live.interaction;
final class LiveMetricsTracker$startTracking$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.live.interaction.LiveMetricsTracker this$0;

    public LiveMetricsTracker$startTracking$1(com.yunke.live.interaction.LiveMetricsTracker p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.live.interaction.LiveMetricsTracker$startTracking$1 v0_1 = new com.yunke.live.interaction.LiveMetricsTracker$startTracking$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.interaction.LiveMetricsTracker$startTracking$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlinx.coroutines.m0 v1_0;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.m0 v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p9);
                v1_0 = ((kotlinx.coroutines.m0) this.L$0);
                if (kotlinx.coroutines.n0.e(v1_0)) {
                    this.L$0 = v1_0;
                    this.label = 1;
                    if (kotlinx.coroutines.DelayKt.b(60000, this) == v0_0) {
                        return v0_0;
                    } else {
                        com.yunke.live.interaction.LiveMetricsTracker.a(this.this$0);
                    }
                }
            } else {
                if (v1_2 != 1) {
                    timber.log.Timber$b v8_1 = new IllegalStateException;
                    v8_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_1;
                } else {
                    v1_0 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p9);
                }
            }
        } catch (java.util.concurrent.CancellationException) {
            com.yunke.live.interaction.LiveMetricsTracker v9_6 = new Object[0];
            timber.log.Timber.a.v("LiveMetricsTracker").a("Metrics tracking cancelled", v9_6);
        } catch (com.yunke.live.interaction.LiveMetricsTracker v9_5) {
            Object[] v6 = new Object[0];
            timber.log.Timber.a.v("LiveMetricsTracker").f(v9_5, "Error recording metrics", v6);
        }
        return kotlin.l.a;
    }
}
