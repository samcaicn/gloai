package com.yunke.helper.appwidget.glance.push;
final class WidgetPushBridge$scheduleDebouncedRefresh$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic android.content.Context $context;
    final synthetic long $delayMs;
    int label;

    WidgetPushBridge$scheduleDebouncedRefresh$1(long p1, android.content.Context p3, kotlin.coroutines.Continuation p4)
    {
        this.$delayMs = p1;
        this.$context = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.appwidget.glance.push.WidgetPushBridge$scheduleDebouncedRefresh$1(this.$delayMs, this.$context, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.glance.push.WidgetPushBridge$scheduleDebouncedRefresh$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        android.content.Context v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p6);
            long v3 = this.$delayMs;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.delay(v3, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        com.yunke.helper.appwidget.glance.push.WidgetPushBridge.access$getFirstPushAt$p().set(0);
        com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler.INSTANCE.enqueueImmediate(this.$context);
        return kotlin.Unit.INSTANCE;
    }
}
