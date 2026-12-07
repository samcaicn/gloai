package com.yunke.util;
final class FunctionClickStatisticsHelper$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.content.Context b;
    final synthetic com.yunke.util.FunctionClickStatisticsHelper$ListCallback c;

    FunctionClickStatisticsHelper$b(android.content.Context p1, com.yunke.util.FunctionClickStatisticsHelper$ListCallback p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.util.FunctionClickStatisticsHelper$b(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.util.FunctionClickStatisticsHelper$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        com.yunke.util.FunctionClickStatisticsHelper$ListCallback v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        android.content.Context v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            kotlin.Unit v4_6 = com.yunke.util.FunctionClickStatisticsHelper.a(com.yunke.util.FunctionClickStatisticsHelper.a, this.b);
            this.a = 1;
            p4 = v4_6.getAll(this);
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
        this.c.onResult(((java.util.List) p4));
        return kotlin.Unit.INSTANCE;
    }
}
