package com.yunke.lib_call.window;
final class CallingWindow$showWarningView$1$onAnimationEnd$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int label;
    final synthetic com.yunke.lib_call.window.CallingWindow this$0;

    public CallingWindow$showWarningView$1$onAnimationEnd$1(com.yunke.lib_call.window.CallingWindow p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.lib_call.window.CallingWindow$showWarningView$1$onAnimationEnd$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.CallingWindow$showWarningView$1$onAnimationEnd$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p4);
            com.yunke.lib_call.window.CallingWindow v4_1 = this.this$0;
            this.label = 1;
            if (com.yunke.lib_call.window.CallingWindow.access$countDown(v4_1, this) == v0) {
                return v0;
            }
        } else {
            if (v1 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
