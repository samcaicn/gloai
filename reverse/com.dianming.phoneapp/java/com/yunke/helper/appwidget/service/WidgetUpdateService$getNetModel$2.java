package com.yunke.helper.appwidget.service;
final class WidgetUpdateService$getNetModel$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.appwidget.service.WidgetUpdateService b;
    final synthetic boolean c;

    WidgetUpdateService$getNetModel$2(com.yunke.helper.appwidget.service.WidgetUpdateService p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.appwidget.service.WidgetUpdateService$getNetModel$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.service.WidgetUpdateService$getNetModel$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            com.yunke.util.j.a("widget-----", "准备请求 ");
            com.yunke.common.net.d.witchNewWxz().I1(kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("packageName", com.blankj.utilcode.util.h.n()))).enqueue(new com.yunke.helper.appwidget.service.WidgetUpdateService$getNetModel$2$1(this.b, this.c));
            return kotlin.Unit.INSTANCE;
        }
    }
}
