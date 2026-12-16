package com.oplus.wrapper.util;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class LatencyTracker {
    private final com.android.internal.util.LatencyTracker mLatencyTracker;

    private LatencyTracker(com.android.internal.util.LatencyTracker latencyTracker) {
        this.mLatencyTracker = latencyTracker;
    }

    public static LatencyTracker getInstance(Context context) {
        return new LatencyTracker(com.android.internal.util.LatencyTracker.getInstance(context));
    }

    public void logAction(int action, int duration) {
        this.mLatencyTracker.logAction(action, duration);
    }
}
