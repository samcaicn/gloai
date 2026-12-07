package com.yunke.helper.appwidget.glance.worker;
final class WidgetTimerRefresher$ensureStarted$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic android.content.Context $appContext;
    private synthetic Object L$0;
    int label;

    WidgetTimerRefresher$ensureStarted$1$1(android.content.Context p1, kotlin.coroutines.Continuation p2)
    {
        this.$appContext = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher$ensureStarted$1$1 v0_1 = new com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher$ensureStarted$1$1(this.$appContext, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher$ensureStarted$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlinx.coroutines.CoroutineScope v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.CoroutineScope v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            v1_1 = ((kotlinx.coroutines.CoroutineScope) this.L$0);
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v1_1 = ((kotlinx.coroutines.CoroutineScope) this.L$0);
                kotlin.ResultKt.throwOnFailure(p6);
                if (com.yunke.helper.appwidget.glance.WidgetGate.INSTANCE.isWidgetEnabled()) {
                    android.content.Context v3_0 = this.$appContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "appContext");
                    if (com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher.access$hasAnyBoundWidget(com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher.INSTANCE, v3_0)) {
                        com.yunke.util.j.a("GlanceWidgetTimer", "timer tick, enqueue refresh");
                        android.content.Context v3_2 = this.$appContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "appContext");
                        com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler.INSTANCE.enqueueImmediate(v3_2);
                    }
                }
            }
        }
        if (!kotlinx.coroutines.CoroutineScopeKt.isActive(v1_1)) {
            return kotlin.Unit.INSTANCE;
        } else {
            this.L$0 = v1_1;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.delay(180000, this) != v0_0) {
            } else {
                return v0_0;
            }
        }
    }
}
