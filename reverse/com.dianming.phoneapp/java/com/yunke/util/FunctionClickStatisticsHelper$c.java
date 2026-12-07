package com.yunke.util;
final class FunctionClickStatisticsHelper$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.content.Context b;
    final synthetic Integer c;
    final synthetic String d;

    FunctionClickStatisticsHelper$c(android.content.Context p1, Integer p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.util.FunctionClickStatisticsHelper$c(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.util.FunctionClickStatisticsHelper$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            com.yunke.repository.db.table.FunctionClickStatisticsModel v5_1 = com.yunke.util.FunctionClickStatisticsHelper.a(com.yunke.util.FunctionClickStatisticsHelper.a, this.b);
            String v1_0 = this.c;
            if (v1_0 == null) {
                String v1_1 = this.d;
                this.a = 2;
                p5 = v5_1.getLatestRecord(v1_1, this);
                if (p5 != v0_0) {
                    return ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p5);
                }
            } else {
                String v1_2 = v1_0.intValue();
                String v2_0 = this.d;
                this.a = 1;
                p5 = v5_1.getLatestRecordByClickType(v1_2, v2_0, this);
                if (p5 != v0_0) {
                    return ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p5);
                }
            }
            return v0_0;
        } else {
            if (v1_3 == 1) {
                kotlin.ResultKt.throwOnFailure(p5);
                return ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p5);
            } else {
                if (v1_3 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p5);
                }
            }
        }
        return ((com.yunke.repository.db.table.FunctionClickStatisticsModel) p5);
    }
}
