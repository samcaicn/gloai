package com.yunke.helper.autoTask;
final class AiOpenUtil$a$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic android.content.Context c;

    AiOpenUtil$a$a(android.content.Context p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.autoTask.AiOpenUtil$a$a(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiOpenUtil$a$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_2;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.b;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            String v1_4 = this.c;
            this.b = 1;
            p5 = com.yunke.helper.autoTask.AiOpenUtil.a.e(v1_4, this);
            if (p5 != v0_0) {
                if (!((Boolean) p5).booleanValue()) {
                    com.yunke.helper.task.TaskId.get().isDBTLive = 0;
                } else {
                    kotlin.Unit v5_4 = com.yunke.helper.task.TaskId.get();
                    this.a = v5_4;
                    this.b = 2;
                    String v1_2 = com.yunke.helper.autoTask.AiOpenUtil.a.g(this);
                    if (v1_2 != v0_0) {
                        v0_2 = v5_4;
                        p5 = v1_2;
                        v0_2.isDBTLive = ((Boolean) p5).booleanValue();
                    } else {
                        return v0_0;
                    }
                }
            }
        } else {
            if (v1_0 == 1) {
                kotlin.ResultKt.throwOnFailure(p5);
            } else {
                if (v1_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_2 = ((com.yunke.helper.task.TaskId) this.a);
                    kotlin.ResultKt.throwOnFailure(p5);
                }
            }
        }
        String v0_6 = new StringBuilder();
        v0_6.append("checkDBT===");
        v0_6.append(com.yunke.helper.task.TaskId.get().isDBTLive);
        com.yunke.util.j.a("AutoTaskQueueService", v0_6.toString());
        return kotlin.Unit.INSTANCE;
    }
}
