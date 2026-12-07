package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$n0$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;

    AiTaskAutoUtil$n0$a(com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.autoTask.AiTaskAutoUtil$n0$a(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiTaskAutoUtil$n0$a) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.model.TiktokGrowUpSettingEntity v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            com.yunke.repository.model.TiktokGrowUpSettingEntity v1_2 = this.b.getFarmConfig();
            com.yunke.common.net.entity.TaskEntity v3 = this.b;
            this.a = 1;
            IllegalStateException v5_1 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.Z(v1_2, 0, v3, this);
            if (v5_1 != v0_0) {
                return v5_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
                return p5;
            }
        }
    }
}
