package android.net.connectivity.com.android.net.module.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class NetworkIdentityUtils {
    public static String scrubSubscriberId(String subscriberId) {
        if (subscriberId != null) {
            return subscriberId.substring(0, Math.min(6, subscriberId.length())) + "...";
        }
        return "null";
    }

    public static String[] scrubSubscriberIds(String[] subscriberIds) {
        if (subscriberIds == null) {
            return null;
        }
        String[] res = new String[subscriberIds.length];
        for (int i = 0; i < res.length; i++) {
            res[i] = scrubSubscriberId(subscriberIds[i]);
        }
        return res;
    }
}
