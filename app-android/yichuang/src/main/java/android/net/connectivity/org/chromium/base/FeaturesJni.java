package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.Features;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class FeaturesJni implements Features.Natives {
    public static final JniStaticTestMocker<Features.Natives> TEST_HOOKS = new JniStaticTestMocker<Features.Natives>() { // from class: android.net.connectivity.org.chromium.base.FeaturesJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(Features.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            FeaturesJni.testInstance = instance;
        }
    };
    private static Features.Natives testInstance;

    FeaturesJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.Features.Natives
    public boolean getFieldTrialParamByFeatureAsBoolean(long featurePointer, String paramName, boolean defaultValue) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_Features_getFieldTrialParamByFeatureAsBoolean(featurePointer, paramName, defaultValue);
    }

    @Override // android.net.connectivity.org.chromium.base.Features.Natives
    public String getFieldTrialParamByFeatureAsString(long featurePointer, String paramName) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_Features_getFieldTrialParamByFeatureAsString(featurePointer, paramName);
    }

    @Override // android.net.connectivity.org.chromium.base.Features.Natives
    public boolean isEnabled(long featurePointer) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_Features_isEnabled(featurePointer);
    }

    public static Features.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of Features.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new FeaturesJni();
    }
}
