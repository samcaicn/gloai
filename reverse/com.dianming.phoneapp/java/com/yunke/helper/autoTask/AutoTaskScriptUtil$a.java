package com.yunke.helper.autoTask;
final class AutoTaskScriptUtil$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic boolean b;
    final synthetic com.yunke.repository.db.table.NotificationMessageModel c;
    final synthetic int d;

    AutoTaskScriptUtil$a(boolean p1, com.yunke.repository.db.table.NotificationMessageModel p2, int p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.autoTask.AutoTaskScriptUtil$a(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AutoTaskScriptUtil$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p6);
            if (!this.b) {
                com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.autoTask.AutoTaskScriptUtil$a$c(this.c, this.d, 0), "自动打招呼", com.yunke.helper.autoTask.AutoTaskScriptUtil$a$d.a);
            } else {
                com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.autoTask.AutoTaskScriptUtil$a$a(0), "自动打招呼", com.yunke.helper.autoTask.AutoTaskScriptUtil$a$b.a);
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
