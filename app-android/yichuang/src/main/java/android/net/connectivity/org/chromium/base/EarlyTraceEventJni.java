package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.EarlyTraceEvent;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class EarlyTraceEventJni implements EarlyTraceEvent.Natives {
    public static final JniStaticTestMocker<EarlyTraceEvent.Natives> TEST_HOOKS = new JniStaticTestMocker<EarlyTraceEvent.Natives>() { // from class: android.net.connectivity.org.chromium.base.EarlyTraceEventJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(EarlyTraceEvent.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            EarlyTraceEventJni.testInstance = instance;
        }
    };
    private static EarlyTraceEvent.Natives testInstance;

    EarlyTraceEventJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.EarlyTraceEvent.Natives
    public void recordEarlyAsyncBeginEvent(String name, long id, long timeNanos) {
        GEN_JNI.android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyAsyncBeginEvent(name, id, timeNanos);
    }

    @Override // android.net.connectivity.org.chromium.base.EarlyTraceEvent.Natives
    public void recordEarlyAsyncEndEvent(long id, long timeNanos) {
        GEN_JNI.android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyAsyncEndEvent(id, timeNanos);
    }

    @Override // android.net.connectivity.org.chromium.base.EarlyTraceEvent.Natives
    public void recordEarlyBeginEvent(String name, long timeNanos, int threadId, long threadMillis) {
        GEN_JNI.android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyBeginEvent(name, timeNanos, threadId, threadMillis);
    }

    @Override // android.net.connectivity.org.chromium.base.EarlyTraceEvent.Natives
    public void recordEarlyEndEvent(String name, long timeNanos, int threadId, long threadMillis) {
        GEN_JNI.android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyEndEvent(name, timeNanos, threadId, threadMillis);
    }

    @Override // android.net.connectivity.org.chromium.base.EarlyTraceEvent.Natives
    public void recordEarlyToplevelBeginEvent(String name, long timeNanos, int threadId, long threadMillis) {
        GEN_JNI.android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyToplevelBeginEvent(name, timeNanos, threadId, threadMillis);
    }

    @Override // android.net.connectivity.org.chromium.base.EarlyTraceEvent.Natives
    public void recordEarlyToplevelEndEvent(String name, long timeNanos, int threadId, long threadMillis) {
        GEN_JNI.android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyToplevelEndEvent(name, timeNanos, threadId, threadMillis);
    }

    public static EarlyTraceEvent.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of EarlyTraceEvent.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new EarlyTraceEventJni();
    }
}
