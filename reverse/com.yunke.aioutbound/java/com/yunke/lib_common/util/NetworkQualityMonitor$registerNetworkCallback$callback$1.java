package com.yunke.lib_common.util;
public final class NetworkQualityMonitor$registerNetworkCallback$callback$1 extends android.net.ConnectivityManager$NetworkCallback {

    public NetworkQualityMonitor$registerNetworkCallback$callback$1()
    {
        return;
    }

    public void onAvailable(android.net.Network p7)
    {
        p7.getClass();
        kotlinx.coroutines.CoroutineScope v0 = com.yunke.lib_common.util.NetworkQualityMonitor.access$getScope$p();
        if (v0 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(v0, 0, 0, new com.yunke.lib_common.util.NetworkQualityMonitor$registerNetworkCallback$callback$1$onAvailable$1(0), 3, 0);
        }
        return;
    }

    public void onCapabilitiesChanged(android.net.Network p7, android.net.NetworkCapabilities p8)
    {
        p7.getClass();
        p8.getClass();
        kotlinx.coroutines.CoroutineScope v0 = com.yunke.lib_common.util.NetworkQualityMonitor.access$getScope$p();
        if (v0 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(v0, 0, 0, new com.yunke.lib_common.util.NetworkQualityMonitor$registerNetworkCallback$callback$1$onCapabilitiesChanged$1(0), 3, 0);
        }
        return;
    }

    public void onLost(android.net.Network p8)
    {
        p8.getClass();
        com.yunke.lib_common.util.NetworkQualityMonitor.access$get_networkQuality$p().setValue(new com.yunke.lib_common.util.NetworkQualityInfo("", com.yunke.lib_common.util.NetworkQuality.NO_NETWORK, 0, -1, ""));
        return;
    }
}
