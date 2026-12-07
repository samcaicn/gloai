package com.yunke.helper.stellar;
final class StellarBridgeInitializer$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    synthetic Object b;
    final synthetic android.content.Context c;

    StellarBridgeInitializer$a(android.content.Context p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final Object a(com.yunke.helper.stellar.StellarState p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.stellar.StellarBridgeInitializer$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.stellar.StellarBridgeInitializer$a v0_1 = new com.yunke.helper.stellar.StellarBridgeInitializer$a(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((com.yunke.helper.stellar.StellarState) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            if ((((com.yunke.helper.stellar.StellarState) this.b) instanceof com.yunke.helper.stellar.StellarState$Connected)) {
                com.yunke.util.j.c("StellarBridgeInitializer", "Stellar 已连接，注册手势 bridge");
                com.yunke.helper.stellar.StellarBridgeInitializer.a.a(this.c);
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
