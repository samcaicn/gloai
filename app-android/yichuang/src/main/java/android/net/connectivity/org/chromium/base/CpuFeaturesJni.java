package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.CpuFeatures;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class CpuFeaturesJni implements CpuFeatures.Natives {
    public static final JniStaticTestMocker<CpuFeatures.Natives> TEST_HOOKS = new JniStaticTestMocker<CpuFeatures.Natives>() { // from class: android.net.connectivity.org.chromium.base.CpuFeaturesJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(CpuFeatures.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            CpuFeaturesJni.testInstance = instance;
        }
    };
    private static CpuFeatures.Natives testInstance;

    CpuFeaturesJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.CpuFeatures.Natives
    public int getCoreCount() {
        return GEN_JNI.android_net_connectivity_org_chromium_base_CpuFeatures_getCoreCount();
    }

    @Override // android.net.connectivity.org.chromium.base.CpuFeatures.Natives
    public long getCpuFeatures() {
        return GEN_JNI.android_net_connectivity_org_chromium_base_CpuFeatures_getCpuFeatures();
    }

    public static CpuFeatures.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of CpuFeatures.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new CpuFeaturesJni();
    }
}
