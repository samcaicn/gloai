package com.yunke.util;
final class FunctionClickStatisticsHelper$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.content.Context b;
    final synthetic long c;
    final synthetic String d;
    final synthetic com.yunke.util.FunctionClickStatisticsHelper$IntCallback e;

    FunctionClickStatisticsHelper$a(android.content.Context p1, long p2, String p4, com.yunke.util.FunctionClickStatisticsHelper$IntCallback p5, kotlin.coroutines.Continuation p6)
    {
        this.b = p1;
        this.c = p2;
        this.d = p4;
        this.e = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p8, kotlin.coroutines.Continuation p9)
    {
        return new com.yunke.util.FunctionClickStatisticsHelper$a(this.b, this.c, this.d, this.e, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.util.FunctionClickStatisticsHelper$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.yunke.util.FunctionClickStatisticsHelper$IntCallback v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            kotlin.Unit v6_7 = com.yunke.util.FunctionClickStatisticsHelper.a(com.yunke.util.FunctionClickStatisticsHelper.a, this.b);
            long v3 = this.c;
            String v1_0 = this.d;
            this.a = 1;
            p6 = v6_7.deleteRecordsBeforeTime(v3, v1_0, this);
            if (p6 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        this.e.a(((Number) p6).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
