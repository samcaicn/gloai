package com.yunke.mqtt.utils;
public final class NetworkUtils {
    public static final com.yunke.mqtt.utils.NetworkUtils a = None;
    private static final String b = "NetworkUtils";
    private static final java.util.concurrent.ExecutorService c;

    static NetworkUtils()
    {
        com.yunke.mqtt.utils.NetworkUtils.a = new com.yunke.mqtt.utils.NetworkUtils();
        com.yunke.mqtt.utils.NetworkUtils.c = java.util.concurrent.Executors.newSingleThreadExecutor(new com.yunke.mqtt.utils.a());
        return;
    }

    private NetworkUtils()
    {
        return;
    }

    public static synthetic void a(String p0, String p1)
    {
        com.yunke.mqtt.utils.NetworkUtils.n(p0, p1);
        return;
    }

    public static synthetic Thread b(Runnable p0)
    {
        return com.yunke.mqtt.utils.NetworkUtils.l(p0);
    }

    public static final synthetic Object c(com.yunke.mqtt.utils.NetworkUtils p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f(p1, p2);
    }

    public static final synthetic Object d(com.yunke.mqtt.utils.NetworkUtils p0, String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.g(p1, p2, p3);
    }

    private final Object f(String p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.mqtt.utils.NetworkUtils$b(p4, 0), p5);
    }

    private final Object g(String p4, String p5, kotlin.coroutines.Continuation p6)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.mqtt.utils.NetworkUtils$c(p4, p5, 0), p6);
    }

    public static synthetic boolean j(com.yunke.mqtt.utils.NetworkUtils p0, String p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 5000;
        }
        return p0.i(p1, p2, p3);
    }

    private static final Thread l(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "MqttNetworkThread");
        v0_1.setDaemon(0);
        return v0_1;
    }

    private static final void n(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$payload");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$clientId");
        com.yunke.mqtt.utils.NetworkUtils.a.o(p1, p2);
        return;
    }

    private final void o(String p6, String p7)
    {
        java.net.HttpURLConnection v2 = 0;
        try {
            java.net.HttpURLConnection v1_1 = new java.net.URL("https://mqtt-broker.yunkecn.com/mqtt-broker/api/messages/receive").openConnection();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type java.net.HttpURLConnection");
            java.net.HttpURLConnection v1_2 = ((java.net.HttpURLConnection) v1_1);
            try {
                v1_2.setRequestMethod("POST");
                v1_2.setConnectTimeout(5000);
                v1_2.setReadTimeout(5000);
                v1_2.setRequestProperty("User-Agent", "YunkeMqttClient/1.0");
                v1_2.setRequestProperty("Content-Type", "application/json");
                v1_2.setRequestProperty("Accept", "application/json");
                v1_2.setDoOutput(1);
                Throwable v0_3 = new org.json.JSONObject();
                v0_3.put("payload", p6);
                v0_3.put("clientId", p7);
                java.io.BufferedReader v6_4 = new java.io.OutputStreamWriter(v1_2.getOutputStream());
                v6_4.write(v0_3.toString());
                v6_4.flush();
                v6_4.close();
            } catch (Exception) {
                v2 = v1_2;
                if (v2 == null) {
                    return;
                } else {
                    v2.disconnect();
                    return;
                }
                v1_2.disconnect();
                return;
            } catch (java.io.BufferedReader v6_1) {
                v2 = v1_2;
                try {
                    if (v2 != null) {
                        v2.disconnect();
                    }
                } catch (Exception) {
                }
                throw v6_1;
            }
            if (v1_2.getResponseCode() == 200) {
                java.io.BufferedReader v6_7 = new java.io.BufferedReader(new java.io.InputStreamReader(v1_2.getInputStream()));
                try {
                    kotlin.io.TextStreamsKt.readText(v6_7);
                } catch (Throwable v7_6) {
                    try {
                        throw v7_6;
                    } catch (Throwable v0_5) {
                        kotlin.io.CloseableKt.closeFinally(v6_7, v7_6);
                        throw v0_5;
                    }
                }
                kotlin.io.CloseableKt.closeFinally(v6_7, 0);
            }
        } catch (Exception) {
        } catch (java.io.BufferedReader v6_1) {
        } catch (Exception) {
            return;
        }
    }

    public final Object e(String p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.mqtt.utils.NetworkUtils$a(p4, 0), p5);
    }

    public final String h(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        String v2_9 = p2.getSystemService("connectivity");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_9, "null cannot be cast to non-null type android.net.ConnectivityManager");
        String v2_10 = ((android.net.ConnectivityManager) v2_9);
        int v0_8 = v2_10.getActiveNetwork();
        if (v0_8 != 0) {
            String v2_1 = v2_10.getNetworkCapabilities(v0_8);
            if (v2_1 != null) {
                if (!v2_1.hasTransport(1)) {
                    if (!v2_1.hasTransport(0)) {
                        if (!v2_1.hasTransport(3)) {
                            return "其他";
                        } else {
                            return "以太网";
                        }
                    } else {
                        return "移动网络";
                    }
                } else {
                    return "WiFi";
                }
            } else {
                return "未知";
            }
        } else {
            return "无网络";
        }
    }

    public final boolean i(String p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "host");
        try {
            java.net.Socket v0_2 = new java.net.Socket();
            try {
                v0_2.connect(new java.net.InetSocketAddress(p3, p4), p5);
            } catch (Throwable v3_3) {
                try {
                    throw v3_3;
                } catch (Throwable v4_1) {
                    kotlin.io.CloseableKt.closeFinally(v0_2, v3_3);
                    throw v4_1;
                }
            }
            kotlin.io.CloseableKt.closeFinally(v0_2, 0);
            return 1;
        } catch (java.io.IOException) {
            return 0;
        }
    }

    public final boolean k(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        boolean v3_8 = p3.getSystemService("connectivity");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_8, "null cannot be cast to non-null type android.net.ConnectivityManager");
        boolean v3_9 = ((android.net.ConnectivityManager) v3_8);
        int v0_7 = v3_9.getActiveNetwork();
        if (v0_7 != 0) {
            boolean v3_1 = v3_9.getNetworkCapabilities(v0_7);
            if (v3_1) {
                if ((!v3_1.hasCapability(12)) || (!v3_1.hasCapability(16))) {
                    return 0;
                } else {
                    return ((Boolean) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new com.yunke.mqtt.utils.NetworkUtils$d(0), 1, 0)).booleanValue();
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void m(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "payload");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "clientId");
        com.yunke.mqtt.utils.NetworkUtils.c.execute(new com.yunke.mqtt.utils.b(p3, p4));
        return;
    }
}
