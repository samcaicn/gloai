package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$m0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;

    AiTaskAutoUtil$m0(com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.autoTask.AiTaskAutoUtil$m0(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiTaskAutoUtil$m0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.autoTask.AiTaskAutoUtil$m0$a(this.b, 0), "AI小红书成长", com.yunke.helper.autoTask.AiTaskAutoUtil$m0$b.a);
            return kotlin.Unit.INSTANCE;
        }
    }
}
