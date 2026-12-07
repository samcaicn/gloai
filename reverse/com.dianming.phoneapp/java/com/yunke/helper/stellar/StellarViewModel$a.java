package com.yunke.helper.stellar;
final class StellarViewModel$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.stellar.StellarViewModel b;
    final synthetic String c;

    StellarViewModel$a(com.yunke.helper.stellar.StellarViewModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.stellar.StellarViewModel$a(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.stellar.StellarViewModel$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.Unit v6_4;
        Boolean v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            this.b.f().setValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
            kotlin.Unit v6_2 = this.b.g();
            Object v1_1 = this.c;
            String v3_1 = new StringBuilder();
            v3_1.append("$ ");
            v3_1.append(v1_1);
            v3_1.append("\n");
            v6_2.setValue(v3_1.toString());
            Object v1_5 = this.c;
            this.a = 1;
            v6_4 = com.yunke.helper.stellar.StellarManager.a.d(v1_5, this);
            if (v6_4 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
                v6_4 = ((kotlin.Result) p6).unbox-impl();
            }
        }
        kotlin.Unit v6_9;
        Boolean v0_3 = this.b.g();
        Object v1_6 = v0_3.getValue();
        StringBuilder v2_1 = kotlin.Result.exceptionOrNull-impl(v6_4);
        if (v2_1 != null) {
            kotlin.Unit v6_8 = v2_1.getMessage();
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append("执行失败: ");
            v2_3.append(v6_8);
            v6_9 = v2_3.toString();
        } else {
            v6_9 = ((String) v6_4);
        }
        StringBuilder v2_5 = new StringBuilder();
        v2_5.append(v1_6);
        v2_5.append(v6_9);
        v0_3.setValue(v2_5.toString());
        this.b.f().setValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
        return kotlin.Unit.INSTANCE;
    }
}
