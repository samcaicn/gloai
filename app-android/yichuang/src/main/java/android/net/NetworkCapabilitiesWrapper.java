package android.net;

import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworkCapabilitiesWrapper {
    public static final int TRANSPORT_TEST = 7;

    public static int[] getTransportTypes(NetworkCapabilities networkCapabilities) {
        return networkCapabilities.getTransportTypes();
    }

    public static void setTransportTypes(NetworkCapabilities networkCapabilities, int[] transportTypes) {
        networkCapabilities.setTransportTypes(transportTypes);
    }

    public static void clearAll(NetworkCapabilities networkCapabilities) {
        networkCapabilities.clearAll();
    }

    public static Set<Integer> getSubscriptionIds(NetworkCapabilities networkCapabilities) {
        return networkCapabilities.getSubscriptionIds();
    }

    public static String getSsid(NetworkCapabilities networkCapabilities) {
        return networkCapabilities.getSsid();
    }

    public static String transportNameOf(int transport) {
        return NetworkCapabilities.transportNameOf(transport);
    }
}
