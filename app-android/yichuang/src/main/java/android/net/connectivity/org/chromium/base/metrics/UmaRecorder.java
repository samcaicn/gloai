package android.net.connectivity.org.chromium.base.metrics;

import android.net.connectivity.org.chromium.base.Callback;
import com.google.errorprone.annotations.DoNotMock;
import java.util.List;

@DoNotMock("Use HistogramWatcher for histograms or UserActionTester for user actions instead.")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface UmaRecorder {
    void addUserActionCallbackForTesting(Callback<String> callback);

    List<HistogramBucket> getHistogramSamplesForTesting(String str);

    int getHistogramTotalCountForTesting(String str);

    int getHistogramValueCountForTesting(String str, int i);

    void recordBooleanHistogram(String str, boolean z);

    void recordExponentialHistogram(String str, int i, int i2, int i3, int i4);

    void recordLinearHistogram(String str, int i, int i2, int i3, int i4);

    void recordSparseHistogram(String str, int i);

    void recordUserAction(String str, long j);

    void removeUserActionCallbackForTesting(Callback<String> callback);
}
