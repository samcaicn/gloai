package com.yunke.util;
final class FunctionClickStatisticsHelper$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic android.content.Context c;
    final synthetic int d;
    final synthetic String e;
    final synthetic String f;
    final synthetic com.yunke.util.FunctionClickStatisticsHelper$Callback g;

    FunctionClickStatisticsHelper$e(String p1, android.content.Context p2, int p3, String p4, String p5, com.yunke.util.FunctionClickStatisticsHelper$Callback p6, kotlin.coroutines.Continuation p7)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        this.g = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p9, kotlin.coroutines.Continuation p10)
    {
        return new com.yunke.util.FunctionClickStatisticsHelper$e(this.b, this.c, this.d, this.e, this.f, this.g, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.util.FunctionClickStatisticsHelper$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        com.yunke.util.FunctionClickStatisticsHelper$e v8;
        com.yunke.util.FunctionClickStatisticsHelper$Callback v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        android.content.Context v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            kotlin.Unit v10_6 = this.b;
            if (v10_6 == null) {
                v10_6 = com.yunke.util.FunctionClickStatisticsHelper.d();
            }
            String v6 = v10_6;
            com.yunke.repository.db.dao.FunctionClickStatisticsDao v3 = com.yunke.util.FunctionClickStatisticsHelper.a(com.yunke.util.FunctionClickStatisticsHelper.a, this.c);
            int v4 = this.d;
            String v5 = this.e;
            String v7 = this.f;
            this.a = 1;
            v8 = this;
            p10 = v3.getByClickTypeKeyAndDate(v4, v5, v6, v7, this);
            if (p10 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
                v8 = this;
            }
        }
        v8.g.onResult(((com.yunke.repository.db.table.FunctionClickStatisticsModel) p10));
        return kotlin.Unit.INSTANCE;
    }
}
