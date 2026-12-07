package com.yunke.mqtt.utils;
final class NetworkUtils$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic String c;

    NetworkUtils$c(String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.mqtt.utils.NetworkUtils$c(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.mqtt.utils.NetworkUtils$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            System.currentTimeMillis();
            Boolean v4_2 = 0;
            try {
                Exception v0_3 = new java.net.URL(this.c).openConnection();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3, "null cannot be cast to non-null type java.net.HttpURLConnection");
                Exception v0_4 = ((java.net.HttpURLConnection) v0_3);
                v0_4.setRequestMethod("HEAD");
                v0_4.setConnectTimeout(2000);
                v0_4.setReadTimeout(2000);
                v0_4.setInstanceFollowRedirects(0);
                v0_4.setRequestProperty("User-Agent", "YunkeMqttClient/1.0");
                int v1_5 = v0_4.getResponseCode();
                System.currentTimeMillis();
                v0_4.disconnect();
            } catch (Exception v0_6) {
                System.currentTimeMillis();
                v0_6.getMessage();
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_2);
            }
            if (v1_5 != 200) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_2);
            } else {
                v4_2 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_2);
            }
        }
    }
}
