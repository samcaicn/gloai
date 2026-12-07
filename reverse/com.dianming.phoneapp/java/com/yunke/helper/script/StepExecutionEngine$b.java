package com.yunke.helper.script;
final class StepExecutionEngine$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    synthetic Object b;
    final synthetic kotlin.jvm.functions.Function2 c;

    StepExecutionEngine$b(kotlin.jvm.functions.Function2 p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.script.StepExecutionEngine$b v0_1 = new com.yunke.helper.script.StepExecutionEngine$b(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(p1, ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(Object p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.StepExecutionEngine$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        com.yunke.helper.script.StepExecutionEngine$StepResult$Failure v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.jvm.functions.Function2 v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            com.yunke.helper.script.StepExecutionEngine$StepResult$Success v4_5 = this.b;
            kotlin.jvm.functions.Function2 v1_1 = this.c;
            this.a = 1;
            p4 = v1_1.invoke(v4_5, this);
            if (p4 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        if (((String) p4).length() != 0) {
            return new com.yunke.helper.script.StepExecutionEngine$StepResult$Failure(((String) p4));
        } else {
            return com.yunke.helper.script.StepExecutionEngine$StepResult$Success.b;
        }
    }
}
