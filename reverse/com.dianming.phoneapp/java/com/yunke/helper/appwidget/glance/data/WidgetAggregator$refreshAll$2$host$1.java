package com.yunke.helper.appwidget.glance.data;
final class WidgetAggregator$refreshAll$2$host$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic long $gen;
    private synthetic Object L$0;
    int label;

    WidgetAggregator$refreshAll$2$host$1(long p1, kotlin.coroutines.Continuation p3)
    {
        this.$gen = p1;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$2$host$1 v0_1 = new com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$2$host$1(this.$gen, p5);
        v0_1.L$0 = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.glance.data.WidgetAggregator$refreshAll$2$host$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.Result$Companion v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v1_1 = this.label;
        try {
            if (!v1_1) {
                kotlin.ResultKt.throwOnFailure(p6);
                long v3 = this.$gen;
                kotlin.Result v6_1 = com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE;
                if (v6_1.getHostingBusy()) {
                    kotlin.Result v6_7 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    this.label = 1;
                    if (v6_1.refreshHost(v3, this) != v0_0) {
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        } catch (kotlin.Result v6_5) {
            v6_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_5));
        }
        return kotlin.Result.box-impl(v6_7);
    }
}
