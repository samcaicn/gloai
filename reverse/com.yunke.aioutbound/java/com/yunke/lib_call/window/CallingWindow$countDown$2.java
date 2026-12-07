package com.yunke.lib_call.window;
final class CallingWindow$countDown$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int label;
    final synthetic com.yunke.lib_call.window.CallingWindow this$0;

    public CallingWindow$countDown$2(com.yunke.lib_call.window.CallingWindow p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.lib_call.window.CallingWindow$countDown$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.CallingWindow$countDown$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            br2.j("call to \'resume\' before \'invoke\' with coroutine");
            return 0;
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            com.yunke.lib_call.window.CallingWindow.access$showFloating(this.this$0);
            return kotlin.Unit.INSTANCE;
        }
    }
}
