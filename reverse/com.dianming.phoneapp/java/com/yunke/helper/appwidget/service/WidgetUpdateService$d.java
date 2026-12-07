package com.yunke.helper.appwidget.service;
final class WidgetUpdateService$d extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.appwidget.service.WidgetUpdateService b;

    WidgetUpdateService$d(com.yunke.helper.appwidget.service.WidgetUpdateService p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.appwidget.service.WidgetUpdateService$d(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.service.WidgetUpdateService$d) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.appwidget.service.WidgetUpdateService$d$a v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            kotlin.Unit v6_5 = kotlinx.coroutines.Dispatchers.getIO();
            com.yunke.helper.appwidget.service.WidgetUpdateService$d$a v1_0 = new com.yunke.helper.appwidget.service.WidgetUpdateService$d$a(this.b, 0);
            this.a = 1;
            if (kotlinx.coroutines.BuildersKt.withContext(v6_5, v1_0, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
