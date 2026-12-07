package com.yunke.helper.script;
final class CoroutineScriptExecutor$t$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic Exception b;
    final synthetic String c;
    final synthetic Boolean d;
    final synthetic kotlin.jvm.functions.Function1 e;

    CoroutineScriptExecutor$t$b(Exception p1, String p2, Boolean p3, kotlin.jvm.functions.Function1 p4, kotlin.coroutines.Continuation p5)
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
        return new com.yunke.helper.script.CoroutineScriptExecutor$t$b(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.CoroutineScriptExecutor$t$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            com.yunke.util.j.a("AutoTaskQueueService", "协程任务执行发生错误");
            IllegalStateException v5_1 = com.yunke.helper.script.Script.a;
            String v0_1 = v5_1.n();
            StringBuilder v1_1 = this.b.getMessage();
            Boolean v2_1 = new StringBuilder();
            v2_1.append("CoroutineScriptExecutor 执行发生错误: ");
            v2_1.append(v1_1);
            com.yunke.util.j.c(v0_1, v2_1.toString());
            v5_1.Z(this.c, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), this.d);
            IllegalStateException v5_3 = this.e;
            String v0_4 = this.b.getMessage();
            StringBuilder v1_6 = new StringBuilder();
            v1_6.append("CoroutineScriptExecutor 执行发生错误: ");
            v1_6.append(v0_4);
            v5_3.invoke(v1_6.toString());
            return kotlin.Unit.INSTANCE;
        }
    }
}
