package com.yunke.helper.assistreply;
final class AssistReplyManager$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;

    AssistReplyManager$b(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.helper.assistreply.AssistReplyManager$b v0_1 = new com.yunke.helper.assistreply.AssistReplyManager$b(p3);
        v0_1.b = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistReplyManager$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.flow.SharedFlow v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            kotlin.KotlinNothingValueException v5_7 = ((kotlinx.coroutines.CoroutineScope) this.b);
            kotlinx.coroutines.flow.SharedFlow v1_0 = com.yunke.helper.accessibility.screenstate.ScreenStateDelegate.d.a();
            com.yunke.helper.assistreply.AssistReplyManager$b$a v3_1 = new com.yunke.helper.assistreply.AssistReplyManager$b$a(v5_7);
            this.a = 1;
            if (v1_0.collect(v3_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p5);
            } else {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new kotlin.KotlinNothingValueException();
    }
}
