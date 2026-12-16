package android.net.connectivity.org.chromium.base.jank_tracker;

import android.net.connectivity.org.jni_zero.JNINamespace;

@JNINamespace("base::android")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class JankMetricUMARecorder {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface Natives {
        void recordJankMetrics(long[] jArr, int[] iArr, long j, long j2, int i);
    }

    public static void recordJankMetricsToUMA(JankMetrics metric, long reportingIntervalStartTime, long reportingIntervalDuration, int scenario) {
        if (metric == null) {
            return;
        }
        JankMetricUMARecorderJni.get().recordJankMetrics(metric.durationsNs, metric.missedVsyncs, reportingIntervalStartTime, reportingIntervalDuration, scenario);
    }
}
