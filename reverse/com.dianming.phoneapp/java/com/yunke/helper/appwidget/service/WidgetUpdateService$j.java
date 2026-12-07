package com.yunke.helper.appwidget.service;
final class WidgetUpdateService$j extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic android.content.Context c;

    WidgetUpdateService$j(android.content.Context p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.appwidget.service.WidgetUpdateService$j(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.service.WidgetUpdateService$j) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        int v1_2;
        int v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = this.b;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(p8);
            v1_2 = new com.yunke.rpa.api.Device(this.c);
            com.yunke.util.LogUtils.a.c("---ssssssssss111111");
            this.a = v1_2;
            this.b = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_0) {
                v1_2.l();
                this.a = 0;
                this.b = 2;
                if (kotlinx.coroutines.DelayKt.delay(2000, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_0 == 1) {
                v1_2 = ((com.yunke.rpa.api.Device) this.a);
                kotlin.ResultKt.throwOnFailure(p8);
            } else {
                if (v1_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p8);
                }
            }
        }
        Boolean v8_8 = (com.blankj.utilcode.util.g1.g() / 10);
        int v0_3 = (com.blankj.utilcode.util.g1.i() / 2);
        int v1_4 = (v8_8 * 7);
        Boolean v8_9 = (v8_8 * 3);
        long v2_2 = new StringBuilder();
        v2_2.append("x: ");
        v2_2.append(v0_3);
        v2_2.append("--y: ");
        v2_2.append(v1_4);
        v2_2.append("---y1: ");
        v2_2.append(v8_9);
        com.yunke.util.j.d(v2_2.toString());
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("x: ");
        v6_1.append(v0_3);
        v6_1.append("--y: ");
        v6_1.append(v1_4);
        v6_1.append("---y1: ");
        v6_1.append(v8_9);
        com.yunke.util.LogUtils.a.c(v6_1.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.helper.accessibility.n.j1(v0_3, v1_4, v8_9, 400));
    }
}
