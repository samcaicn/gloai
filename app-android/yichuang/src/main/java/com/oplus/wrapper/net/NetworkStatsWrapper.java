package com.oplus.wrapper.net;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworkStatsWrapper {
    public static final int DEFAULT_NETWORK_NO = 0;
    public static final int METERED_NO = 0;
    public static final int ROAMING_NO = 0;
    public static final int SET_DEFAULT = 0;
    public static final int TAG_NONE = 0;
    public static final int UID_ALL = -1;
    public static final int UID_TETHERING = -5;
    private final android.net.NetworkStats mNetworkStats;

    public NetworkStatsWrapper(android.net.NetworkStats networkStats) {
        this.mNetworkStats = networkStats;
    }

    public android.net.NetworkStats getNetworkStats() {
        return this.mNetworkStats;
    }
}
