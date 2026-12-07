package com.yunke.helper.stellar;
final class StellarViewModel$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.stellar.StellarViewModel b;
    final synthetic String c;
    final synthetic String d;

    StellarViewModel$b(com.yunke.helper.stellar.StellarViewModel p1, String p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.stellar.StellarViewModel$b(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.stellar.StellarViewModel$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.Unit v8_4;
        Boolean v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p8);
            this.b.f().setValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
            kotlin.Unit v8_2 = this.b.g();
            Object v1_1 = v8_2.getValue();
            String v4_0 = this.c;
            String v5 = this.d;
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append(v1_1);
            v6_1.append("\n[");
            v6_1.append(v4_0);
            v6_1.append("] $ ");
            v6_1.append(v5);
            v6_1.append("\n");
            v8_2.setValue(v6_1.toString());
            Object v1_6 = this.d;
            this.a = 1;
            v8_4 = com.yunke.helper.stellar.StellarManager.a.d(v1_6, this);
            if (v8_4 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p8);
                v8_4 = ((kotlin.Result) p8).unbox-impl();
            }
        }
        kotlin.Unit v8_9;
        Boolean v0_3 = this.b.g();
        Object v1_7 = v0_3.getValue();
        StringBuilder v3_1 = kotlin.Result.exceptionOrNull-impl(v8_4);
        if (v3_1 != null) {
            kotlin.Unit v8_8 = v3_1.getMessage();
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append("执行失败: ");
            v3_3.append(v8_8);
            v8_9 = v3_3.toString();
        } else {
            v8_9 = ((String) v8_4);
        }
        StringBuilder v3_5 = new StringBuilder();
        v3_5.append(v1_7);
        v3_5.append(v8_9);
        v3_5.append("\n");
        v0_3.setValue(v3_5.toString());
        this.b.f().setValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
        return kotlin.Unit.INSTANCE;
    }
}
