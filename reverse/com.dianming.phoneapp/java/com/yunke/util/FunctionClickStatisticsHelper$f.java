package com.yunke.util;
final class FunctionClickStatisticsHelper$f extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.content.Context b;
    final synthetic com.yunke.repository.db.table.FunctionClickStatisticsModel c;
    final synthetic com.yunke.util.FunctionClickStatisticsHelper$Callback d;

    FunctionClickStatisticsHelper$f(android.content.Context p1, com.yunke.repository.db.table.FunctionClickStatisticsModel p2, com.yunke.util.FunctionClickStatisticsHelper$Callback p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.util.FunctionClickStatisticsHelper$f(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.util.FunctionClickStatisticsHelper$f) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        Long v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.db.table.FunctionClickStatisticsModel v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            kotlin.Unit v4_7 = com.yunke.util.FunctionClickStatisticsHelper.a(com.yunke.util.FunctionClickStatisticsHelper.a, this.b);
            com.yunke.repository.db.table.FunctionClickStatisticsModel v1_0 = this.c;
            this.a = 1;
            p4 = v4_7.insertOrUpdate(v1_0, this);
            if (p4 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        this.d.onResult(kotlin.coroutines.jvm.internal.Boxing.boxLong(((Number) p4).longValue()));
        return kotlin.Unit.INSTANCE;
    }
}
