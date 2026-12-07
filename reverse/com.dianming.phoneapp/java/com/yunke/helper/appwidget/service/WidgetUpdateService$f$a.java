package com.yunke.helper.appwidget.service;
final class WidgetUpdateService$f$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.appwidget.service.WidgetUpdateService b;

    WidgetUpdateService$f$a(com.yunke.helper.appwidget.service.WidgetUpdateService p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.appwidget.service.WidgetUpdateService$f$a(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.service.WidgetUpdateService$f$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(10000, this) != v0_0) {
                if (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("KEY_CUSTODY_CLOSED_TYPE", ""))) {
                    kotlin.Unit v6_5 = this.b;
                    this.a = 2;
                    if (com.yunke.helper.appwidget.service.WidgetUpdateService.access$getWorkDetails(v6_5, "", this) == v0_0) {
                        return v0_0;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p6);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
