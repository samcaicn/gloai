package com.oplus.wrapper.net;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NetworkPolicy {
    public static final int CYCLE_NONE = -1;
    public static final long LIMIT_DISABLED = -1;
    public static final long SNOOZE_NEVER = -1;
    public static final long WARNING_DISABLED = -1;
    private final android.net.NetworkPolicy mNetworkPolicy;
    public NetworkTemplateWrapper template;

    public NetworkPolicy(android.net.NetworkPolicy networkPolicy) {
        this.mNetworkPolicy = networkPolicy;
        this.template = new NetworkTemplateWrapper(this.mNetworkPolicy.template);
    }

    public android.net.NetworkPolicy getPolicy() {
        return this.mNetworkPolicy;
    }

    public boolean isMonthly() {
        if (this.mNetworkPolicy != null) {
            return this.mNetworkPolicy.cycleRule.isMonthly();
        }
        return false;
    }

    public int getDayOfMonth() {
        if (this.mNetworkPolicy != null) {
            return this.mNetworkPolicy.cycleRule.start.getDayOfMonth();
        }
        return 0;
    }

    public long getLimitBytes() {
        if (this.mNetworkPolicy != null) {
            return this.mNetworkPolicy.limitBytes;
        }
        return 0L;
    }

    public boolean hasCycle() {
        return this.mNetworkPolicy.hasCycle();
    }

    public long getLastWarningSnooze() {
        if (this.mNetworkPolicy != null) {
            return this.mNetworkPolicy.lastWarningSnooze;
        }
        return 0L;
    }

    public long getLastLimitSnooze() {
        if (this.mNetworkPolicy != null) {
            return this.mNetworkPolicy.lastLimitSnooze;
        }
        return 0L;
    }

    public long getLastRapidSnooze() {
        if (this.mNetworkPolicy != null) {
            return this.mNetworkPolicy.lastRapidSnooze;
        }
        return 0L;
    }

    public long getWarningBytes() {
        if (this.mNetworkPolicy != null) {
            return this.mNetworkPolicy.warningBytes;
        }
        return 0L;
    }

    public boolean isOverWarning(long totalBytes) {
        return this.mNetworkPolicy.isOverWarning(totalBytes);
    }

    public boolean isOverLimit(long totalBytes) {
        return this.mNetworkPolicy.isOverLimit(totalBytes);
    }
}
