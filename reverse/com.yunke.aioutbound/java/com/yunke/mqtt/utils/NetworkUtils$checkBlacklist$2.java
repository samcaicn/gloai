package com.yunke.mqtt.utils;
final class NetworkUtils$checkBlacklist$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $clientId;
    int label;

    public NetworkUtils$checkBlacklist$2(String p1, kotlin.coroutines.Continuation p2)
    {
        this.$clientId = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.mqtt.utils.NetworkUtils$checkBlacklist$2(this.$clientId, p2);
    }

    public final Object invoke(Object p1, Object p2)
    {
        return ((com.yunke.mqtt.utils.NetworkUtils$checkBlacklist$2) this.create(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2))).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            br2.j("call to \'resume\' before \'invoke\' with coroutine");
            return 0;
        } else {
            kotlin.ResultKt.throwOnFailure(p8);
            Object[] v7_1 = ee.h("https://mqtt-broker.yunkecn.com/mqtt-broker/api/risk-control/blacklist/check/", this.$clientId);
            Throwable v8_1 = wk4.a;
            v8_1.g("NetworkUtils");
            com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse v3_0 = new Object[0];
            mi4.a(v3_0);
            try {
                Object[] v7_2 = new java.net.URL(v7_1).openConnection();
                v7_2.getClass();
                Object[] v7_3 = ((java.net.HttpURLConnection) v7_2);
                v7_3.setRequestMethod("GET");
                v7_3.setConnectTimeout(5000);
                v7_3.setReadTimeout(5000);
                v7_3.setRequestProperty("User-Agent", "YunkeMqttClient/1.0");
                v7_3.setRequestProperty("Accept", "application/json");
                com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse v3_7 = v7_3.getResponseCode();
                v8_1.g("NetworkUtils");
                boolean v4_2 = new Object[0];
                mi4.a(v4_2);
            } catch (Exception) {
                wk4.a.g("NetworkUtils");
                Object[] v7_12 = new Object[0];
                mi4.c(v7_12);
                return 0;
            }
            if (v3_7 != 200) {
                v8_1.g("NetworkUtils");
                Throwable v8_2 = new Object[0];
                mi4.h(v8_2);
                v7_3.disconnect();
                return 0;
            } else {
                com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse v3_9 = new java.io.BufferedReader(new java.io.InputStreamReader(v7_3.getInputStream()));
                try {
                    boolean v4_6 = kotlin.io.TextStreamsKt.readText(v3_9);
                } catch (Object[] v7_5) {
                    try {
                        throw v7_5;
                    } catch (Throwable v8_3) {
                        kotlin.io.CloseableKt.closeFinally(v3_9, v7_5);
                        throw v8_3;
                    }
                }
                kotlin.io.CloseableKt.closeFinally(v3_9, 0);
                v7_3.disconnect();
                v8_1.g("NetworkUtils");
                Object[] v7_6 = new Object[0];
                mi4.a(v7_6);
                Object[] v7_7 = new org.json.JSONObject;
                v7_7(v4_6);
                boolean v4_8 = v7_7.getBoolean("isBlacklisted");
                String v5_2 = v7_7.getString("clientId");
                v5_2.getClass();
                com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse v3_11 = new com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse(v5_2, v4_8, v7_7.getBoolean("success"));
                v8_1.g("NetworkUtils");
                Object[] v7_10 = new Object[0];
                mi4.d(v7_10);
                return v3_11;
            }
        }
    }
}
