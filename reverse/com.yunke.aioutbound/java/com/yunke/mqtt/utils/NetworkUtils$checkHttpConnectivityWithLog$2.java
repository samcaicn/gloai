package com.yunke.mqtt.utils;
final class NetworkUtils$checkHttpConnectivityWithLog$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $siteName;
    final synthetic String $urlString;
    int label;

    public NetworkUtils$checkHttpConnectivityWithLog$2(String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.$siteName = p1;
        this.$urlString = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.mqtt.utils.NetworkUtils$checkHttpConnectivityWithLog$2(this.$siteName, this.$urlString, p3);
    }

    public final Object invoke(Object p1, Object p2)
    {
        return ((com.yunke.mqtt.utils.NetworkUtils$checkHttpConnectivityWithLog$2) this.create(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2))).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            br2.j("call to \'resume\' before \'invoke\' with coroutine");
            return 0;
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            System.currentTimeMillis();
            Object[] v5_4 = wk4.a;
            v5_4.g("NetworkUtils");
            Boolean v1 = 0;
            int v2_0 = new Object[0];
            mi4.a(v2_0);
            Boolean v4_6;
            Boolean v4_2 = new java.net.URL(this.$urlString).openConnection();
            v4_2.getClass();
            Boolean v4_3 = ((java.net.HttpURLConnection) v4_2);
            v4_3.setRequestMethod("HEAD");
            v4_3.setConnectTimeout(2000);
            v4_3.setReadTimeout(2000);
            v4_3.setInstanceFollowRedirects(0);
            v4_3.setRequestProperty("User-Agent", "YunkeMqttClient/1.0");
            int v2_6 = v4_3.getResponseCode();
            System.currentTimeMillis();
            v4_3.disconnect();
            if (v2_6 != 200) {
                v4_6 = 0;
            } else {
                v4_6 = 1;
            }
            if (v4_6 == null) {
                v5_4.g("NetworkUtils");
                Object[] v5_1 = new Object[0];
                mi4.h(v5_1);
            } else {
                v5_4.g("NetworkUtils");
                Object[] v5_2 = new Object[0];
                mi4.d(v5_2);
            }
            v1 = v4_6;
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1);
        }
    }
}
