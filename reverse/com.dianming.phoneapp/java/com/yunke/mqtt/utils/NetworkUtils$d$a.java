package com.yunke.mqtt.utils;
final class NetworkUtils$d$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    boolean a;
    int b;
    private synthetic Object c;

    NetworkUtils$d$a(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.mqtt.utils.NetworkUtils$d$a v0_1 = new com.yunke.mqtt.utils.NetworkUtils$d$a(p3);
        v0_1.c = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.mqtt.utils.NetworkUtils$d$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        IllegalStateException v0_1;
        Object v1_1;
        IllegalStateException v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_0 = this.b;
        int v4 = 1;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p12);
            kotlinx.coroutines.CoroutineScope v5_0 = ((kotlinx.coroutines.CoroutineScope) this.c);
            Boolean v12_1 = kotlinx.coroutines.BuildersKt.async$default(v5_0, 0, 0, new com.yunke.mqtt.utils.NetworkUtils$d$a$b(0), 3, 0);
            v1_1 = kotlinx.coroutines.BuildersKt.async$default(v5_0, 0, 0, new com.yunke.mqtt.utils.NetworkUtils$d$a$a(0), 3, 0);
            this.c = v1_1;
            this.b = 1;
            p12 = v12_1.await(this);
            if (p12 != v0_0) {
                Boolean v12_3 = ((Boolean) p12).booleanValue();
                this.c = 0;
                this.a = v12_3;
                this.b = 2;
                Object v1_3 = v1_1.await(this);
                if (v1_3 != v0_0) {
                    v0_1 = v12_3;
                    p12 = v1_3;
                } else {
                    return v0_0;
                }
            }
        } else {
            if (v1_0 == 1) {
                v1_1 = ((kotlinx.coroutines.Deferred) this.c);
                kotlin.ResultKt.throwOnFailure(p12);
            } else {
                if (v1_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_1 = this.a;
                    kotlin.ResultKt.throwOnFailure(p12);
                }
            }
        }
        boolean vtmp7 = ((Boolean) p12).booleanValue();
        if ((v0_1 == null) && (!vtmp7)) {
            v4 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4);
    }
}
