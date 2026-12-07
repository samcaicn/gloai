package com.yunke.helper.script.xhs;
final class XhsCombinedGuestStage$getAi$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic kotlin.jvm.internal.Ref$IntRef c;

    XhsCombinedGuestStage$getAi$2(String p1, kotlin.jvm.internal.Ref$IntRef p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.script.xhs.XhsCombinedGuestStage$getAi$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.xhs.XhsCombinedGuestStage$getAi$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            if (!com.yunke.helper.script.xhs.XhsCombinedGuestStage.i(com.yunke.helper.script.xhs.XhsCombinedGuestStage.a)) {
                com.yunke.common.net.d.witchNewWxz().q0(kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("executeId", this.b))).enqueue(new com.yunke.helper.script.xhs.XhsCombinedGuestStage$getAi$2$1(this.c, this.b));
                return kotlin.Unit.INSTANCE;
            } else {
                return kotlin.Unit.INSTANCE;
            }
        }
    }
}
