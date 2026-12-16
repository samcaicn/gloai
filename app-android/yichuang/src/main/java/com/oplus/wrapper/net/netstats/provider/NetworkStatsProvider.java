package com.oplus.wrapper.net.netstats.provider;

import android.net.NetworkStats;
import android.util.Log;
import com.oplus.wrapper.net.NetworkStatsWrapper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworkStatsProvider {
    public static final int QUOTA_UNLIMITED = -1;
    private static final String TAG = "NetworkStatsProvider";
    private NetworkStatsProviderCallback mCallback;
    private BpfTetherStatsProvider mProvider = new BpfTetherStatsProvider();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public enum StatsType {
        STATS_PER_IFACE,
        STATS_PER_UID
    }

    public NetworkStatsProvider(NetworkStatsProviderCallback callback) {
        this.mCallback = callback;
    }

    public android.net.netstats.provider.NetworkStatsProvider getProvider() {
        return this.mProvider;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    class BpfTetherStatsProvider extends android.net.netstats.provider.NetworkStatsProvider {
        private NetworkStats mIfaceStats = new NetworkStats(0, 0);
        private NetworkStats mUidStats = new NetworkStats(0, 0);

        BpfTetherStatsProvider() {
        }

        public void onRequestStatsUpdate(int token) {
            try {
                notifyStatsUpdated(0, this.mIfaceStats, this.mUidStats);
                this.mIfaceStats = new NetworkStats(0L, 0);
                this.mUidStats = new NetworkStats(0L, 0);
            } catch (RuntimeException e) {
                Log.e(NetworkStatsProvider.TAG, "Cannot report network stats: ", e);
            }
        }

        public void onSetAlert(long quotaBytes) {
            if (NetworkStatsProvider.this.mCallback != null) {
                NetworkStatsProvider.this.mCallback.onSetAlert(quotaBytes);
            }
        }

        public void onSetLimit(String iface, long quotaBytes) {
            if (NetworkStatsProvider.this.mCallback != null) {
                NetworkStatsProvider.this.mCallback.onSetLimit(iface, quotaBytes);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void accumulateDiff(NetworkStats ifaceDiff, NetworkStats uidDiff) {
            this.mIfaceStats = this.mIfaceStats.add(ifaceDiff);
            this.mUidStats = this.mUidStats.add(uidDiff);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface NetworkStatsProviderCallback {
        default void onSetAlert(long quotaBytes) {
        }

        default void onSetLimit(String iface, long quotaBytes) {
        }
    }

    public NetworkStatsWrapper buildNetworkStats(String iface, StatsType type, long rxBytes, long rxPackets, long txBytes, long txPackets) {
        NetworkStats stats = new NetworkStats(0L, 0);
        if (iface == null) {
            return new NetworkStatsWrapper(stats);
        }
        int uid = type == StatsType.STATS_PER_UID ? -5 : -1;
        return new NetworkStatsWrapper(stats.addEntry(new NetworkStats.Entry(iface, uid, 0, 0, 0, 0, 0, rxBytes, rxPackets, txBytes, txPackets, 0L)));
    }

    public void accumulateDiff(NetworkStatsWrapper ifaceDiff, NetworkStatsWrapper uidDiff) {
        if (this.mProvider != null) {
            this.mProvider.accumulateDiff(ifaceDiff.getNetworkStats(), uidDiff.getNetworkStats());
        }
    }

    public void notifyAlertReached() {
        if (this.mProvider != null) {
            this.mProvider.notifyAlertReached();
        }
    }
}
