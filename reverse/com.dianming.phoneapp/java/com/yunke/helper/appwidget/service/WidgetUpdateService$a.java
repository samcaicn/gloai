package com.yunke.helper.appwidget.service;
final class WidgetUpdateService$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.content.Context b;
    final synthetic com.yunke.helper.appwidget.service.WidgetUpdateService c;

    WidgetUpdateService$a(android.content.Context p1, com.yunke.helper.appwidget.service.WidgetUpdateService p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.appwidget.service.WidgetUpdateService$a(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.service.WidgetUpdateService$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Class v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p13);
            java.util.List v4 = kotlin.collections.CollectionsKt.listOf(new Class[] {com.yunke.helper.appwidget.widget.GroupWidget, com.yunke.helper.appwidget.widget.GroupWidgetTwo}));
            android.appwidget.AppWidgetManager v5_1 = ((android.appwidget.AppWidgetManager) this.b.getSystemService(android.appwidget.AppWidgetManager));
            if (v5_1.isRequestPinAppWidgetSupported()) {
                java.util.ArrayList v7_1 = new java.util.ArrayList();
                java.util.ArrayList v8_1 = new java.util.ArrayList();
                kotlin.jvm.internal.Ref$BooleanRef v10_1 = new kotlin.jvm.internal.Ref$BooleanRef();
                kotlin.Unit v13_4 = kotlinx.coroutines.Dispatchers.getIO();
                com.yunke.helper.appwidget.service.WidgetUpdateService$a$a v3_1 = new com.yunke.helper.appwidget.service.WidgetUpdateService$a$a(v4, v5_1, this.b, v7_1, v8_1, this.c, v10_1, 0);
                this.a = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v13_4, v3_1, this) == v0_0) {
                    return v0_0;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p13);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
