package android.net.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class KeepaliveUtils {
    public static final String TAG = "KeepaliveUtils";

    @Deprecated
    public static int[] getSupportedKeepalives(Context context) {
        return ((ConnectivityManager) context.getSystemService(ConnectivityManager.class)).getSupportedKeepalives();
    }

    public static int getSupportedKeepalivesForNetworkCapabilities(int[] supportedKeepalives, NetworkCapabilities nc) {
        int[] transports = nc.getTransportTypes();
        if (transports.length == 0) {
            return 0;
        }
        int supportedCount = supportedKeepalives[transports[0]];
        for (int transport : transports) {
            if (supportedCount > supportedKeepalives[transport]) {
                supportedCount = supportedKeepalives[transport];
            }
        }
        return supportedCount;
    }
}
