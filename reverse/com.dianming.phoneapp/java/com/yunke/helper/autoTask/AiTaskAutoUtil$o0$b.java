package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$o0$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.content.Context b;

    AiTaskAutoUtil$o0$b(android.content.Context p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.autoTask.AiTaskAutoUtil$o0$b(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiTaskAutoUtil$o0$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            com.yunke.util.TaskAutoManager.a.u(0);
            IllegalStateException v5_1 = this.b;
            String v0_2 = new android.content.Intent();
            android.content.Context v1 = this.b;
            v0_2.putExtra("taskKey", "auto_add_send_message");
            v0_2.putExtra("type", "remove");
            v0_2.setClass(v1, com.yunke.helper.autoTask.AutoTaskQueueService);
            v5_1.startService(v0_2);
            return kotlin.Unit.INSTANCE;
        }
    }
}
