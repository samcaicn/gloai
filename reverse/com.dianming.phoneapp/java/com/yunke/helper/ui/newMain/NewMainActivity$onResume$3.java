package com.yunke.helper.ui.newMain;
final class NewMainActivity$onResume$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.newMain.NewMainActivity c;

    NewMainActivity$onResume$3(com.yunke.helper.ui.newMain.NewMainActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.newMain.NewMainActivity$onResume$3 v0_1 = new com.yunke.helper.ui.newMain.NewMainActivity$onResume$3(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.NewMainActivity$onResume$3) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        kotlin.Result$Companion v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.a;
        try {
            if (v1 == 0) {
                kotlin.ResultKt.throwOnFailure(p10);
                com.yunke.helper.ui.newMain.NewMainActivity v4 = this.c;
                this.a = 1;
                if (com.yunke.helper.appwidget.glance.data.WidgetAggregator.refreshHostingStandalone$default(com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE, v4, 0, this, 2, 0) != v0_0) {
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v0_0;
                }
            } else {
                if (v1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p10);
                }
            }
        } catch (kotlin.Result$Companion v0_2) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_2));
        }
        return kotlin.Unit.INSTANCE;
    }
}
