package com.yunke.helper.appwidget.service;
final class WidgetUpdateService$h extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.appwidget.service.WidgetUpdateService b;
    final synthetic String c;

    WidgetUpdateService$h(com.yunke.helper.appwidget.service.WidgetUpdateService p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.appwidget.service.WidgetUpdateService$h(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.service.WidgetUpdateService$h) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        android.content.Intent v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        android.app.Application v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            kotlin.Unit v6_6 = this.b;
            android.app.Application v1_5 = new android.content.Intent();
            v1_5.addFlags(335544320);
            v1_5.putExtra("date", "");
            v1_5.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.appwidget.WidgetActivity);
            v6_6.startActivity(v1_5);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        kotlin.Unit v6_4 = this.b;
        android.content.Intent v0_3 = new android.content.Intent();
        android.app.Application v1_2 = this.c;
        v0_3.putExtra("type", "start");
        v0_3.putExtra("data", v1_2);
        v0_3.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.AutoOpenAiManagerService);
        v6_4.startService(v0_3);
        return kotlin.Unit.INSTANCE;
    }
}
