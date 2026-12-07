package com.yunke.helper.assistreply;
final class AssistOverlayCoordinator$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    AssistOverlayCoordinator$a(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.assistreply.AssistOverlayCoordinator$a(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistOverlayCoordinator$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.assistreply.AssistOverlayCoordinator$a$a v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            kotlin.KotlinNothingValueException v4_1 = com.yunke.helper.assistreply.AssistOverlayCoordinator.f(com.yunke.helper.assistreply.AssistOverlayCoordinator.a).a0();
            this.a = 1;
            if (v4_1.collect(com.yunke.helper.assistreply.AssistOverlayCoordinator$a$a.a, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p4);
            } else {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new kotlin.KotlinNothingValueException();
    }
}
