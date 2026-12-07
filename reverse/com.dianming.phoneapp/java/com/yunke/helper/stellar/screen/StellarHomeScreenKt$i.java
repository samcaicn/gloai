package com.yunke.helper.stellar.screen;
final class StellarHomeScreenKt$i extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic androidx.compose.runtime.State b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic com.yunke.helper.stellar.StellarViewModel d;

    StellarHomeScreenKt$i(androidx.compose.runtime.State p1, kotlin.jvm.functions.Function1 p2, com.yunke.helper.stellar.StellarViewModel p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.stellar.screen.StellarHomeScreenKt$i(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.stellar.screen.StellarHomeScreenKt$i) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p3);
            kotlin.Unit v3_1 = com.yunke.helper.stellar.screen.StellarHomeScreenKt.access$StellarHomeScreen$lambda$4(this.b);
            if (v3_1 != null) {
                com.yunke.helper.stellar.StellarViewModel v1 = this.d;
                this.c.invoke(v3_1);
                v1.a();
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
