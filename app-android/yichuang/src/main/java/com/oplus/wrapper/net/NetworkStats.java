package com.oplus.wrapper.net;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworkStats {
    private final android.net.NetworkStats mNetworkStats;

    public NetworkStats(long elapsedRealtime, int initialSize) {
        this.mNetworkStats = new android.net.NetworkStats(elapsedRealtime, initialSize);
    }

    public NetworkStats(android.net.NetworkStats networkStats) {
        this.mNetworkStats = networkStats;
    }

    public long getTotalBytes() {
        return this.mNetworkStats.getTotalBytes();
    }

    public android.net.NetworkStats getNetworkStats() {
        return this.mNetworkStats;
    }
}
