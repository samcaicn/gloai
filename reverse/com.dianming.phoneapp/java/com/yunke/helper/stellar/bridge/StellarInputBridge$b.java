package com.yunke.helper.stellar.bridge;
final class StellarInputBridge$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic String c;
    final synthetic kotlin.jvm.functions.Function2 d;

    StellarInputBridge$b(String p1, String p2, kotlin.jvm.functions.Function2 p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.stellar.bridge.StellarInputBridge$b(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.stellar.bridge.StellarInputBridge$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.yunke.util.InjectSdkHelper$InjectActionResult v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            String v1_6 = this.b;
            this.a = 1;
            p5 = com.yunke.helper.stellar.StellarManager.a.l(v1_6, this);
            if (p5 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        String v1_1;
        kotlin.Unit v5_4 = ((Boolean) p5).booleanValue();
        if (v5_4 == null) {
            v1_1 = "submit failed";
        } else {
            v1_1 = "submitted (fire-and-forget)";
        }
        com.yunke.util.InjectSdkHelper$InjectActionResult v0_3 = new com.yunke.util.InjectSdkHelper$InjectActionResult(0, v5_4, v1_1, 0);
        String v1_2 = this.c;
        StringBuilder v2_3 = new StringBuilder();
        v2_3.append("submit done task=");
        v2_3.append(v1_2);
        v2_3.append(" submitted=");
        v2_3.append(v5_4);
        com.yunke.util.j.c("StellarInputBridge", v2_3.toString());
        this.d.invoke(this.c, v0_3);
        return kotlin.Unit.INSTANCE;
    }
}
