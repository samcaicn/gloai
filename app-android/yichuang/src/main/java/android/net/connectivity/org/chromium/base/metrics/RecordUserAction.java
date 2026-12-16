package android.net.connectivity.org.chromium.base.metrics;

import android.net.connectivity.org.chromium.base.TimeUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class RecordUserAction {
    public static void record(String action) {
        UmaRecorderHolder.get().recordUserAction(action, TimeUtils.elapsedRealtimeMillis());
    }
}
