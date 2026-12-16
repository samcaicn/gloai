package com.oplus.module.services;

import android.content.Context;
import com.oplus.network.stats.StatsValueTotal;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusNetworkService {
    default void startOplusNetworkService(Context context) {
    }

    default void systemReady() {
    }

    default StatsValueTotal getUidStatsTotal() {
        return null;
    }
}
