package android.app.usage;

import com.oplus.wrapper.net.netstats.provider.NetworkStatsProvider;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworkStatsManagerWrapper {
    public static void registerNetworkStatsProvider(NetworkStatsManager manager, String tag, NetworkStatsProvider provider) {
        manager.registerNetworkStatsProvider(tag, provider.getProvider());
    }
}
