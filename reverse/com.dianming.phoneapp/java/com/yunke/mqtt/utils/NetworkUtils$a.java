package com.yunke.mqtt.utils;
final class NetworkUtils$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;

    NetworkUtils$a(String p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.mqtt.utils.NetworkUtils$a(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.mqtt.utils.NetworkUtils$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p6);
            boolean v6_10 = this.b;
            String v0_1 = new StringBuilder();
            v0_1.append("https://mqtt-broker.yunkecn.com/mqtt-broker/api/risk-control/blacklist/check/");
            v0_1.append(v6_10);
            try {
                boolean v6_2 = new java.net.URL(v0_1.toString()).openConnection();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_2, "null cannot be cast to non-null type java.net.HttpURLConnection");
                boolean v6_3 = ((java.net.HttpURLConnection) v6_2);
                v6_3.setRequestMethod("GET");
                v6_3.setConnectTimeout(5000);
                v6_3.setReadTimeout(5000);
                v6_3.setRequestProperty("User-Agent", "YunkeMqttClient/1.0");
                v6_3.setRequestProperty("Accept", "application/json");
            } catch (Exception) {
                return 0;
            }
            if (v6_3.getResponseCode() != 200) {
                v6_3.disconnect();
                return 0;
            } else {
                com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse v1_10 = new java.io.BufferedReader(new java.io.InputStreamReader(v6_3.getInputStream()));
                try {
                    Throwable v2_5 = kotlin.io.TextStreamsKt.readText(v1_10);
                } catch (boolean v6_5) {
                    try {
                        throw v6_5;
                    } catch (Throwable v2_6) {
                        kotlin.io.CloseableKt.closeFinally(v1_10, v6_5);
                        throw v2_6;
                    }
                }
                kotlin.io.CloseableKt.closeFinally(v1_10, 0);
                v6_3.disconnect();
                boolean v6_8 = new org.json.JSONObject(v2_5);
                Throwable v2_8 = v6_8.getBoolean("isBlacklisted");
                String v3_2 = v6_8.getString("clientId");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "jsonObject.getString(\"clientId\")");
                com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse v1_12 = new com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse(v2_8, v3_2, v6_8.getBoolean("success"));
                v1_12.h();
                return v1_12;
            }
        }
    }
}
