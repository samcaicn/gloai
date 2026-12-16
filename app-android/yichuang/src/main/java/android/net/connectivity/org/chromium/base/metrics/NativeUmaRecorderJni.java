package android.net.connectivity.org.chromium.base.metrics;

import android.net.connectivity.org.chromium.base.Callback;
import android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class NativeUmaRecorderJni implements NativeUmaRecorder.Natives {
    public static final JniStaticTestMocker<NativeUmaRecorder.Natives> TEST_HOOKS = new JniStaticTestMocker<NativeUmaRecorder.Natives>() { // from class: android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorderJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(NativeUmaRecorder.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            NativeUmaRecorderJni.testInstance = instance;
        }
    };
    private static NativeUmaRecorder.Natives testInstance;

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public long addActionCallbackForTesting(Callback callback) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_addActionCallbackForTesting(callback);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public long createHistogramSnapshotForTesting() {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_createHistogramSnapshotForTesting();
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public void destroyHistogramSnapshotForTesting(long snapshotPtr) {
        GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_destroyHistogramSnapshotForTesting(snapshotPtr);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public long[] getHistogramSamplesForTesting(String name) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_getHistogramSamplesForTesting(name);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public int getHistogramTotalCountForTesting(String name, long snapshotPtr) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_getHistogramTotalCountForTesting(name, snapshotPtr);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public int getHistogramValueCountForTesting(String name, int sample, long snapshotPtr) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_getHistogramValueCountForTesting(name, sample, snapshotPtr);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public long recordBooleanHistogram(String name, long nativeHint, boolean sample) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordBooleanHistogram(name, nativeHint, sample);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public long recordExponentialHistogram(String name, long nativeHint, int sample, int min, int max, int numBuckets) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordExponentialHistogram(name, nativeHint, sample, min, max, numBuckets);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public long recordLinearHistogram(String name, long nativeHint, int sample, int min, int max, int numBuckets) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordLinearHistogram(name, nativeHint, sample, min, max, numBuckets);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public long recordSparseHistogram(String name, long nativeHint, int sample) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordSparseHistogram(name, nativeHint, sample);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public void recordUserAction(String name, long millisSinceEvent) {
        GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_recordUserAction(name, millisSinceEvent);
    }

    @Override // android.net.connectivity.org.chromium.base.metrics.NativeUmaRecorder.Natives
    public void removeActionCallbackForTesting(long callbackId) {
        GEN_JNI.android_net_connectivity_org_chromium_base_metrics_NativeUmaRecorder_removeActionCallbackForTesting(callbackId);
    }

    public static NativeUmaRecorder.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of NativeUmaRecorder.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new NativeUmaRecorderJni();
    }
}
