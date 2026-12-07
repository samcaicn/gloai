package com.yunke.mqtt.utils;
public final class NetworkUtils {
    public static final com.yunke.mqtt.utils.NetworkUtils a;
    public static final java.util.concurrent.ExecutorService b;

    static NetworkUtils()
    {
        com.yunke.mqtt.utils.NetworkUtils.a = new com.yunke.mqtt.utils.NetworkUtils();
        com.yunke.mqtt.utils.NetworkUtils.b = java.util.concurrent.Executors.newSingleThreadExecutor(new pi(9));
        return;
    }

    private NetworkUtils()
    {
        return;
    }

    public static Object a(String p3, kotlin.coroutines.Continuation p4)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.mqtt.utils.NetworkUtils$checkBlacklist$2(p3, 0), p4);
    }

    public static boolean b(android.content.Context p1)
    {
        p1.getClass();
        int v1_5 = p1.getSystemService("connectivity");
        v1_5.getClass();
        int v1_6 = ((android.net.ConnectivityManager) v1_5);
        int v0_4 = v1_6.getActiveNetwork();
        if (v0_4 != 0) {
            int v1_1 = v1_6.getNetworkCapabilities(v0_4);
            if ((v1_1 != 0) && ((v1_1.hasCapability(12)) && (v1_1.hasCapability(16)))) {
                return 1;
            }
        }
        return 0;
    }
}
