package android.net.connectivity.org.chromium.net;

import android.net.connectivity.org.chromium.net.X509Util;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class X509UtilJni implements X509Util.Natives {
    public static final JniStaticTestMocker<X509Util.Natives> TEST_HOOKS = new JniStaticTestMocker<X509Util.Natives>() { // from class: android.net.connectivity.org.chromium.net.X509UtilJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(X509Util.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            X509UtilJni.testInstance = instance;
        }
    };
    private static X509Util.Natives testInstance;

    X509UtilJni() {
    }

    @Override // android.net.connectivity.org.chromium.net.X509Util.Natives
    public void notifyClientCertStoreChanged() {
        GEN_JNI.android_net_connectivity_org_chromium_net_X509Util_notifyClientCertStoreChanged();
    }

    @Override // android.net.connectivity.org.chromium.net.X509Util.Natives
    public void notifyTrustStoreChanged() {
        GEN_JNI.android_net_connectivity_org_chromium_net_X509Util_notifyTrustStoreChanged();
    }

    public static X509Util.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of X509Util.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new X509UtilJni();
    }
}
