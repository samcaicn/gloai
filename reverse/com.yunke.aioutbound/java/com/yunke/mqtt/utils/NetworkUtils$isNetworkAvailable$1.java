package com.yunke.mqtt.utils;
final class NetworkUtils$isNetworkAvailable$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int label;

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        this = new com.yunke.mqtt.utils.NetworkUtils$isNetworkAvailable$1;
        super(2, p2);
        return super;
    }

    public final Object invoke(Object p1, Object p2)
    {
        return ((com.yunke.mqtt.utils.NetworkUtils$isNetworkAvailable$1) this.create(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2))).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        Object v0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_2 = this.label;
        boolean v5 = 0;
        try {
            if (v1_2 == 0) {
                kotlin.ResultKt.throwOnFailure(p9);
                long v6 = kotlin.time.DurationKt.toDuration(2500, kotlin.time.DurationUnit.MILLISECONDS);
                mi4 v9_3 = new com.yunke.mqtt.utils.NetworkUtils$isNetworkAvailable$1$1(2, 0);
                this.label = 1;
                p9 = kotlinx.coroutines.TimeoutKt.withTimeout-KLykuaI(v6, v9_3, this);
                if (p9 != v0) {
                    v5 = ((Boolean) p9).booleanValue();
                } else {
                    return v0;
                }
            } else {
                if (v1_2 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(p9);
                }
            }
        } catch (kotlinx.coroutines.TimeoutCancellationException) {
            wk4.a.g("NetworkUtils");
            Object[] v8_5 = new Object[0];
            mi4.h(v8_5);
        } catch (Object[] v8_2) {
            wk4.a.g("NetworkUtils");
            v8_2.getMessage();
            Object[] v8_3 = new Object[0];
            mi4.b(v8_3);
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5);
    }
}
