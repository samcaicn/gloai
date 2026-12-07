package com.yunke.helper.stellar;
final class StellarManager$f extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;

    StellarManager$f(String p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.stellar.StellarManager$f(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.stellar.StellarManager$f) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            try {
                roro.stellar.Stellar.a.m0(new String[] {"sh", "-c", this.b}), 0, 0);
                Boolean v5_1 = this.b;
                StringBuilder v1_3 = new StringBuilder();
                v1_3.append("submitCommand已提交: ");
                v1_3.append(v5_1);
                com.yunke.util.j.c("Stellar", v1_3.toString());
                Boolean v5_3 = 1;
            } catch (Boolean v5_4) {
                Boolean v5_5 = v5_4.getMessage();
                StringBuilder v1_6 = new StringBuilder();
                v1_6.append("submitCommand提交失败: ");
                v1_6.append(v5_5);
                com.yunke.util.j.c("Stellar", v1_6.toString());
                v5_3 = 0;
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_3);
        }
    }
}
