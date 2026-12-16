package android.net.connectivity.org.chromium.net;

import android.net.connectivity.org.chromium.net.NetworkActiveNotifier;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class NetworkActiveNotifierJni implements NetworkActiveNotifier.Natives {
    public static final JniStaticTestMocker<NetworkActiveNotifier.Natives> TEST_HOOKS = new JniStaticTestMocker<NetworkActiveNotifier.Natives>() { // from class: android.net.connectivity.org.chromium.net.NetworkActiveNotifierJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(NetworkActiveNotifier.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            NetworkActiveNotifierJni.testInstance = instance;
        }
    };
    private static NetworkActiveNotifier.Natives testInstance;

    NetworkActiveNotifierJni() {
    }

    @Override // android.net.connectivity.org.chromium.net.NetworkActiveNotifier.Natives
    public void notifyOfDefaultNetworkActive(long nativePtr) {
        GEN_JNI.android_net_connectivity_org_chromium_net_NetworkActiveNotifier_notifyOfDefaultNetworkActive(nativePtr);
    }

    public static NetworkActiveNotifier.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of NetworkActiveNotifier.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new NetworkActiveNotifierJni();
    }
}
