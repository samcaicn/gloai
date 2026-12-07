package com.yunke.helper.script.xhs;
final class XhsCombinedGuestStage$getAi$2$1$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic kotlin.jvm.internal.Ref$IntRef c;

    XhsCombinedGuestStage$getAi$2$1$b(String p1, kotlin.jvm.internal.Ref$IntRef p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.script.xhs.XhsCombinedGuestStage$getAi$2$1$b(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.xhs.XhsCombinedGuestStage$getAi$2$1$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            String v1_1 = this.b;
            int v3_1 = this.c.element;
            this.a = 1;
            if (com.yunke.helper.script.xhs.XhsCombinedGuestStage.r(com.yunke.helper.script.xhs.XhsCombinedGuestStage.a, v1_1, v3_1, this) == v0_0) {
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
