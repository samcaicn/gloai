package android.net.connectivity.org.chromium.base.metrics;

import android.net.connectivity.org.chromium.base.Callback;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
class NoopUmaRecorder implements UmaRecorder {
    NoopUmaRecorder() {
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public void recordBooleanHistogram(String name, boolean sample) {
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public void recordExponentialHistogram(String name, int sample, int min, int max, int numBuckets) {
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public void recordLinearHistogram(String name, int sample, int min, int max, int numBuckets) {
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public void recordSparseHistogram(String name, int sample) {
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public void recordUserAction(String name, long elapsedRealtimeMillis) {
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public int getHistogramValueCountForTesting(String name, int sample) {
        return 0;
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public int getHistogramTotalCountForTesting(String name) {
        return 0;
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public List<HistogramBucket> getHistogramSamplesForTesting(String name) {
        return Collections.emptyList();
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public void addUserActionCallbackForTesting(Callback<String> callback) {
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.UmaRecorder
    public void removeUserActionCallbackForTesting(Callback<String> callback) {
    }
}
