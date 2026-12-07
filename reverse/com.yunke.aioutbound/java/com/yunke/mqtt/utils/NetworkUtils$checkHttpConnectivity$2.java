package com.yunke.mqtt.utils;
final class NetworkUtils$checkHttpConnectivity$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $urlString;
    int label;

    public NetworkUtils$checkHttpConnectivity$2(String p1, kotlin.coroutines.Continuation p2)
    {
        this.$urlString = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.mqtt.utils.NetworkUtils$checkHttpConnectivity$2(this.$urlString, p2);
    }

    public final Object invoke(Object p1, Object p2)
    {
        return ((com.yunke.mqtt.utils.NetworkUtils$checkHttpConnectivity$2) this.create(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2))).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            br2.j("call to \'resume\' before \'invoke\' with coroutine");
            return 0;
        } else {
            kotlin.ResultKt.throwOnFailure(p3);
            int v3_1 = 0;
            try {
                Boolean v2_2 = new java.net.URL(this.$urlString).openConnection();
                v2_2.getClass();
                Boolean v2_3 = ((java.net.HttpURLConnection) v2_2);
                v2_3.setRequestMethod("HEAD");
                v2_3.setConnectTimeout(1000);
                v2_3.setReadTimeout(1000);
                v2_3.setInstanceFollowRedirects(0);
                v2_3.setRequestProperty("User-Agent", "YunkeMqttClient/1.0");
                int v0_5 = v2_3.getResponseCode();
                v2_3.disconnect();
            } catch (Exception) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_1);
            }
            if (v0_5 != 200) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_1);
            } else {
                v3_1 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_1);
            }
        }
    }
}
