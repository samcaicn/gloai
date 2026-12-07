package com.yunke.lib_common.util;
public final class NetworkManager {
    public static final com.yunke.lib_common.util.NetworkManager INSTANCE;

    static NetworkManager()
    {
        com.yunke.lib_common.util.NetworkManager.INSTANCE = new com.yunke.lib_common.util.NetworkManager();
        return;
    }

    private NetworkManager()
    {
        return;
    }

    public final boolean isMobileDataConnected(android.content.Context p2)
    {
        p2.getClass();
        boolean v1_3 = p2.getSystemService("connectivity");
        v1_3.getClass();
        boolean v1_4 = ((android.net.ConnectivityManager) v1_3);
        android.net.Network v2_1 = v1_4.getActiveNetwork();
        if (v2_1 != null) {
            boolean v1_1 = v1_4.getNetworkCapabilities(v2_1);
            if (v1_1) {
                return v1_1.hasTransport(0);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean isNetworkAvailable(android.content.Context p2)
    {
        p2.getClass();
        boolean v1_3 = p2.getSystemService("connectivity");
        v1_3.getClass();
        boolean v1_4 = ((android.net.ConnectivityManager) v1_3);
        int v2_2 = v1_4.getActiveNetwork();
        if (v2_2 != 0) {
            boolean v1_1 = v1_4.getNetworkCapabilities(v2_2);
            if (v1_1) {
                return v1_1.hasCapability(12);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean isWifiConnected(android.content.Context p2)
    {
        p2.getClass();
        boolean v1_3 = p2.getSystemService("connectivity");
        v1_3.getClass();
        boolean v1_4 = ((android.net.ConnectivityManager) v1_3);
        int v2_2 = v1_4.getActiveNetwork();
        if (v2_2 != 0) {
            boolean v1_1 = v1_4.getNetworkCapabilities(v2_2);
            if (v1_1) {
                return v1_1.hasTransport(1);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
