package com.yunke.helper.service;
final class AutoOpenAiManagerService$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    AutoOpenAiManagerService$a(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.service.AutoOpenAiManagerService$a(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.service.AutoOpenAiManagerService$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p3);
            try {
                com.hjq.window.n.m("msg_deposit_ai");
                com.hjq.window.n.J("msg_deposit_ai");
                com.yunke.util.j.a("AutoOpenAiManagerService", "关闭悬浮窗");
            } catch (Exception) {
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
