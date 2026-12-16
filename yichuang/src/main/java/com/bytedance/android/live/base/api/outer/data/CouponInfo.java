package com.bytedance.android.live.base.api.outer.data;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class CouponInfo {
    public long amount;
    public boolean applied;
    public long threshold;
    public long type;

    public CouponInfo(long j, long j2, long j3, boolean z) {
        this.type = j;
        this.threshold = j2;
        this.amount = j3;
        this.applied = z;
    }

    public long getAmount() {
        return this.amount;
    }

    public long getThreshold() {
        return this.threshold;
    }

    public long getType() {
        return this.type;
    }

    public boolean isApplied() {
        return this.applied;
    }
}
