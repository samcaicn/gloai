package com.yunke.helper.appwidget.widget;
final class GroupWidget$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.content.Context b;
    final synthetic int[] c;
    final synthetic com.yunke.helper.appwidget.widget.GroupWidget d;
    final synthetic android.appwidget.AppWidgetManager e;

    GroupWidget$b(android.content.Context p1, int[] p2, com.yunke.helper.appwidget.widget.GroupWidget p3, android.appwidget.AppWidgetManager p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.appwidget.widget.GroupWidget$b(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.widget.GroupWidget$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        int[] v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.appwidget.widget.GroupWidget v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p13);
            kotlin.Unit v13_5 = this.b;
            com.yunke.helper.appwidget.widget.GroupWidget v1_2 = this.c;
            this.a = 1;
            p13 = com.yunke.helper.appwidget.service.WidgetUpdateServiceKt.loadWidgetData(v13_5, "GroupWidget", v1_2, this);
            if (p13 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p13);
            }
        }
        int[] v0_2 = this.c;
        com.yunke.helper.appwidget.widget.GroupWidget v1_1 = this.d;
        android.content.Context v3_0 = this.b;
        android.appwidget.AppWidgetManager v4 = this.e;
        int v5 = v0_2.length;
        int v6 = 0;
        while (v6 < v5) {
            android.widget.RemoteViews v9_3;
            String v7_0 = v0_2[v6];
            kotlin.Pair v8_0 = com.yunke.helper.appwidget.widget.GroupWidget.a;
            android.widget.RemoteViews v9_2 = ((kotlin.Pair) v8_0.a().get("GroupWidget"));
            String v10 = com.yunke.helper.appwidget.widget.GroupWidget.b(v1_1, ((java.util.List) p13));
            if (v9_2 == null) {
                v9_3 = 0;
            } else {
                v9_3 = ((String) v9_2.getFirst());
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(v9_3, v10)) {
                com.yunke.util.j.a("widget-----0000", "数据没有变化");
            } else {
                com.yunke.util.j.a("widget-----0000", "数据有变化");
                v4.updateAppWidget(v7_0, com.yunke.helper.appwidget.widget.GroupWidget.a(v1_1, v3_0, ((java.util.List) p13), v7_0));
                v8_0.a().put("GroupWidget", kotlin.TuplesKt.to(v10, kotlin.coroutines.jvm.internal.Boxing.boxLong(System.currentTimeMillis())));
            }
            v6++;
        }
        return kotlin.Unit.INSTANCE;
    }
}
