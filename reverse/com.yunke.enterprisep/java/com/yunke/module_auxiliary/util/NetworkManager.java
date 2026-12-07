package com.yunke.module_auxiliary.util;
public final class NetworkManager {
    public static final com.yunke.module_auxiliary.util.NetworkManager INSTANCE;

    public static NetworkManager()
    {
        com.yunke.module_auxiliary.util.NetworkManager.INSTANCE = new com.yunke.module_auxiliary.util.NetworkManager();
        return;
    }

    private NetworkManager()
    {
        return;
    }

    public final boolean isMobileDataConnected(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        boolean v3_3 = p3.getSystemService("connectivity");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3, "null cannot be cast to non-null type android.net.ConnectivityManager");
        boolean v3_4 = ((android.net.ConnectivityManager) v3_3);
        android.net.Network v0_3 = v3_4.getActiveNetwork();
        if (v0_3 != null) {
            boolean v3_1 = v3_4.getNetworkCapabilities(v0_3);
            if (v3_1) {
                return v3_1.hasTransport(0);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean isNetworkAvailable(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        boolean v3_3 = p3.getSystemService("connectivity");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3, "null cannot be cast to non-null type android.net.ConnectivityManager");
        boolean v3_4 = ((android.net.ConnectivityManager) v3_3);
        int v0_4 = v3_4.getActiveNetwork();
        if (v0_4 != 0) {
            boolean v3_1 = v3_4.getNetworkCapabilities(v0_4);
            if (v3_1) {
                return v3_1.hasCapability(12);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean isWifiConnected(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        boolean v3_3 = p3.getSystemService("connectivity");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3, "null cannot be cast to non-null type android.net.ConnectivityManager");
        boolean v3_4 = ((android.net.ConnectivityManager) v3_3);
        int v0_4 = v3_4.getActiveNetwork();
        if (v0_4 != 0) {
            boolean v3_1 = v3_4.getNetworkCapabilities(v0_4);
            if (v3_1) {
                return v3_1.hasTransport(1);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
