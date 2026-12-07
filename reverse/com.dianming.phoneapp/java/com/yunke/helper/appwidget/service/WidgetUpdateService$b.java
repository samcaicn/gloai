package com.yunke.helper.appwidget.service;
final class WidgetUpdateService$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.appwidget.service.WidgetUpdateService b;

    WidgetUpdateService$b(com.yunke.helper.appwidget.service.WidgetUpdateService p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.appwidget.service.WidgetUpdateService$b(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.service.WidgetUpdateService$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.a;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p9);
            while(true) {
                long v4_2 = ((com.yunke.helper.appwidget.service.WidgetUpdateService.access$getTimeSleep$p(this.b) * ((long) 60)) * ((long) 1000));
                this.a = 1;
                if (kotlinx.coroutines.DelayKt.delay(v4_2, this) != v0_0) {
                    break;
                }
            }
            Object v9_7 = this.b;
            this.a = 2;
            if (com.yunke.helper.appwidget.service.WidgetUpdateService.access$fetchAndUpdateData(v9_7, this) == v0_0) {
            }
        } else {
            if (v1 == 1) {
                kotlin.ResultKt.throwOnFailure(p9);
            } else {
                if (v1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p9);
                }
            }
        }
        return v0_0;
    }
}
