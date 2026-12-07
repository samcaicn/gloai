package com.yunke.helper.script;
final class CoroutineScriptExecutor$t$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic Object b;
    final synthetic String c;
    final synthetic Boolean d;
    final synthetic kotlin.jvm.functions.Function2 e;

    CoroutineScriptExecutor$t$a(Object p1, String p2, Boolean p3, kotlin.jvm.functions.Function2 p4, kotlin.coroutines.Continuation p5)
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
        return new com.yunke.helper.script.CoroutineScriptExecutor$t$a(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.CoroutineScriptExecutor$t$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            kotlin.Unit v4_5 = com.yunke.helper.script.Script.a;
            if (!v4_5.u().get()) {
                Object v0_3 = this.b;
                String v1_1 = new StringBuilder();
                v1_1.append("任务正常完成，结果：");
                v1_1.append(v0_3);
                com.yunke.util.j.a("AutoTaskQueueService", v1_1.toString());
                v4_5.Z(this.c, this.b, this.d);
                this.e.invoke(this.b, this.c);
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
