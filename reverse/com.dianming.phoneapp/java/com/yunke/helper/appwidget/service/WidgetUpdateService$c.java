package com.yunke.helper.appwidget.service;
final class WidgetUpdateService$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.appwidget.service.WidgetUpdateService b;

    WidgetUpdateService$c(com.yunke.helper.appwidget.service.WidgetUpdateService p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.appwidget.service.WidgetUpdateService$c(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.service.WidgetUpdateService$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.appwidget.service.WidgetUpdateService$c$a v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            int v5_2 = ((com.yunke.helper.appwidget.service.WidgetUpdateService.access$getSleepTime$p(this.b) * ((long) 60)) * ((long) 1000));
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(v5_2, this) != v0_0) {
                Object v10_7 = kotlinx.coroutines.Dispatchers.getIO();
                com.yunke.helper.appwidget.service.WidgetUpdateService$c$a v1_2 = new com.yunke.helper.appwidget.service.WidgetUpdateService$c$a(0);
                this.a = 2;
                if (kotlinx.coroutines.BuildersKt.withContext(v10_7, v1_2, this) != v0_0) {
                    Object v10_9 = this.b;
                    this.a = 3;
                    if (com.yunke.helper.appwidget.service.WidgetUpdateService.access$getQuickMsgConfigSetting(v10_9, this) == v0_0) {
                    }
                }
            }
        } else {
            if (v1_0 == 1) {
                kotlin.ResultKt.throwOnFailure(p10);
            } else {
                if (v1_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(p10);
                } else {
                    if (v1_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }
        return v0_0;
    }
}
