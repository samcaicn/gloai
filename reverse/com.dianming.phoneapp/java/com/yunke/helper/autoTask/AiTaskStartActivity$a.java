package com.yunke.helper.autoTask;
final class AiTaskStartActivity$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.autoTask.AiTaskStartActivity b;
    final synthetic com.yunke.common.net.entity.TaskEntity c;
    final synthetic com.yunke.repository.db.table.AppInstanceModel d;

    AiTaskStartActivity$a(com.yunke.helper.autoTask.AiTaskStartActivity p1, com.yunke.common.net.entity.TaskEntity p2, com.yunke.repository.db.table.AppInstanceModel p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.autoTask.AiTaskStartActivity$a(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiTaskStartActivity$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.entity.TaskEntity v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            kotlin.Unit v5_5 = this.b;
            com.yunke.common.net.entity.TaskEntity v1_1 = this.c;
            com.yunke.repository.db.table.AppInstanceModel v3 = this.d;
            this.a = 1;
            if (v5_5.e0(v1_1, v3, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
