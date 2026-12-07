package com.yunke.util;
final class FunctionClickStatisticsHelper$l extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic int b;
    final synthetic String c;
    final synthetic android.content.Context d;
    final synthetic String e;

    FunctionClickStatisticsHelper$l(int p1, String p2, android.content.Context p3, String p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.util.FunctionClickStatisticsHelper$l(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.util.FunctionClickStatisticsHelper$l) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        android.content.Context v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(p13);
            IllegalStateException v13_7 = new StringBuilder();
            v13_7.append("----统计成功---clickType--");
            v13_7.append(this.b);
            v13_7.append("---functionKey--");
            v13_7.append(this.c);
            com.yunke.util.j.d(v13_7.toString());
            com.yunke.repository.db.dao.FunctionClickStatisticsDao v3 = com.yunke.util.FunctionClickStatisticsHelper.a(com.yunke.util.FunctionClickStatisticsHelper.a, this.d);
            int v4 = this.b;
            String v5 = this.c;
            String v8 = this.e;
            this.a = 1;
            IllegalStateException v13_3 = com.yunke.repository.db.dao.FunctionClickStatisticsDao$DefaultImpls.incrementSuccessCount$default(v3, v4, v5, 0, v8, this, 4, 0);
            if (v13_3 != v0_0) {
                return v13_3;
            } else {
                return v0_0;
            }
        } else {
            if (v1_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p13);
                return p13;
            }
        }
    }
}
