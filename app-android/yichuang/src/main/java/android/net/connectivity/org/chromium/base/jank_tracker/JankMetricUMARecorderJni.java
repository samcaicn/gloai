package android.net.connectivity.org.chromium.base.jank_tracker;

import android.net.connectivity.org.chromium.base.jank_tracker.JankMetricUMARecorder;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class JankMetricUMARecorderJni implements JankMetricUMARecorder.Natives {
    public static final JniStaticTestMocker<JankMetricUMARecorder.Natives> TEST_HOOKS = new JniStaticTestMocker<JankMetricUMARecorder.Natives>() { // from class: android.net.connectivity.org.chromium.base.jank_tracker.JankMetricUMARecorderJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(JankMetricUMARecorder.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            JankMetricUMARecorderJni.testInstance = instance;
        }
    };
    private static JankMetricUMARecorder.Natives testInstance;

    @Override // android.net.connectivity.org.chromium.base.jank_tracker.JankMetricUMARecorder.Natives
    public void recordJankMetrics(long[] durationsNs, int[] missedVsyncs, long reportingIntervalStartTime, long reportingIntervalDuration, int scenario) {
        GEN_JNI.android_net_connectivity_org_chromium_base_jank_1tracker_JankMetricUMARecorder_recordJankMetrics(durationsNs, missedVsyncs, reportingIntervalStartTime, reportingIntervalDuration, scenario);
    }

    public static JankMetricUMARecorder.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of JankMetricUMARecorder.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new JankMetricUMARecorderJni();
    }
}
