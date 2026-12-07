package com.yunke.mqtt.utils;
final class NetworkUtils$d extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    NetworkUtils$d(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.mqtt.utils.NetworkUtils$d(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.mqtt.utils.NetworkUtils$d) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = this.a;
        boolean v2 = 0;
        try {
            if (v1_0 == 0) {
                kotlin.ResultKt.throwOnFailure(p6);
                Boolean v6_7 = new com.yunke.mqtt.utils.NetworkUtils$d$a(0);
                this.a = 1;
                p6 = kotlinx.coroutines.TimeoutKt.withTimeout(2500, v6_7, this);
                if (p6 != v0_0) {
                    v2 = ((Boolean) p6).booleanValue();
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        } catch (kotlinx.coroutines.TimeoutCancellationException) {
        } catch (Boolean v6_3) {
            v6_3.getMessage();
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2);
    }
}
