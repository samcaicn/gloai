package com.android.internal.telephony;

import android.net.TrafficStats;
import android.os.SystemClock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class TelephonyFacade {
    public long getElapsedSinceBootMillis() {
        return SystemClock.elapsedRealtime();
    }

    public long getMobileTxBytes() {
        return TrafficStats.getMobileTxBytes();
    }

    public long getMobileRxBytes() {
        return TrafficStats.getMobileRxBytes();
    }
}
