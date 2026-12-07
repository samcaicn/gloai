package com.yunke.helper.appwidget.glance.data;
final class WidgetAggregator$refreshAll$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic long $gen;
    private synthetic Object L$0;
    int label;

    WidgetAggregator$refreshAll$2(long p1, kotlin.coroutines.Continuation p3)
    {
        this.$gen = p1;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$2 v0_1 = new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$2(this.$gen, p5);
        v0_1.L$0 = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        java.util.Iterator v2_3;
        Object v1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.Iterator v2_0 = this.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(p13);
            java.util.Iterator v2_6 = ((kotlinx.coroutines.CoroutineScope) this.L$0);
            kotlinx.coroutines.Deferred v8 = kotlinx.coroutines.BuildersKt.async$default(v2_6, 0, 0, new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$2$overview$1(this.$gen, 0), 3, 0);
            kotlinx.coroutines.Deferred v9 = kotlinx.coroutines.BuildersKt.async$default(v2_6, 0, 0, new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$2$material$1(this.$gen, 0), 3, 0);
            kotlinx.coroutines.Deferred v10 = kotlinx.coroutines.BuildersKt.async$default(v2_6, 0, 0, new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$2$todo$1(this.$gen, 0), 3, 0);
            kotlinx.coroutines.Deferred v11 = kotlinx.coroutines.BuildersKt.async$default(v2_6, 0, 0, new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$2$tools$1(this.$gen, 0), 3, 0);
            String v13_2 = kotlinx.coroutines.BuildersKt.async$default(v2_6, 0, 0, new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$2$host$1(this.$gen, 0), 3, 0);
            java.util.Iterator v2_2 = new kotlinx.coroutines.Deferred[5];
            v2_2[0] = v8;
            v2_2[1] = v9;
            v2_2[2] = v10;
            v2_2[3] = v11;
            v2_2[4] = v13_2;
            v2_3 = kotlin.collections.CollectionsKt.listOf(v2_2).iterator();
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_3 = ((java.util.Iterator) this.L$0);
                kotlin.ResultKt.throwOnFailure(p13);
                String v13_10 = kotlin.Result.exceptionOrNull-impl(((kotlin.Result) p13).unbox-impl());
                if (v13_10 != null) {
                    if ((v13_10 instanceof java.util.concurrent.CancellationException)) {
                        throw v13_10;
                    } else {
                        String v13_11 = v13_10.getMessage();
                        String v3_16 = new StringBuilder();
                        v3_16.append("refresh failed: ");
                        v3_16.append(v13_11);
                        com.yunke.util.j.c("GlanceWidgetAggregator", v3_16.toString());
                    }
                }
            }
        }
        if (!v2_3.hasNext()) {
            return kotlin.Unit.INSTANCE;
        } else {
            String v13_16 = ((kotlinx.coroutines.Deferred) v2_3.next());
            this.L$0 = v2_3;
            this.label = 1;
            p13 = v13_16.await(this);
            if (p13 != v1) {
            } else {
                return v1;
            }
        }
    }
}
