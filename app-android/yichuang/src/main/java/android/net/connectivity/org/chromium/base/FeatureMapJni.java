package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.FeatureMap;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class FeatureMapJni implements FeatureMap.Natives {
    public static final JniStaticTestMocker<FeatureMap.Natives> TEST_HOOKS = new JniStaticTestMocker<FeatureMap.Natives>() { // from class: android.net.connectivity.org.chromium.base.FeatureMapJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(FeatureMap.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            FeatureMapJni.testInstance = instance;
        }
    };
    private static FeatureMap.Natives testInstance;

    FeatureMapJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.FeatureMap.Natives
    public String getFieldTrialParamByFeature(long featureMap, String featureName, String paramName) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FeatureMap_getFieldTrialParamByFeature(featureMap, featureName, paramName);
    }

    @Override // android.net.connectivity.org.chromium.base.FeatureMap.Natives
    public boolean getFieldTrialParamByFeatureAsBoolean(long featureMap, String featureName, String paramName, boolean defaultValue) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FeatureMap_getFieldTrialParamByFeatureAsBoolean(featureMap, featureName, paramName, defaultValue);
    }

    @Override // android.net.connectivity.org.chromium.base.FeatureMap.Natives
    public double getFieldTrialParamByFeatureAsDouble(long featureMap, String featureName, String paramName, double defaultValue) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FeatureMap_getFieldTrialParamByFeatureAsDouble(featureMap, featureName, paramName, defaultValue);
    }

    @Override // android.net.connectivity.org.chromium.base.FeatureMap.Natives
    public int getFieldTrialParamByFeatureAsInt(long featureMap, String featureName, String paramName, int defaultValue) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FeatureMap_getFieldTrialParamByFeatureAsInt(featureMap, featureName, paramName, defaultValue);
    }

    @Override // android.net.connectivity.org.chromium.base.FeatureMap.Natives
    public String[] getFlattedFieldTrialParamsForFeature(long featureMap, String featureName) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FeatureMap_getFlattedFieldTrialParamsForFeature(featureMap, featureName);
    }

    @Override // android.net.connectivity.org.chromium.base.FeatureMap.Natives
    public boolean isEnabled(long featureMap, String featureName) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FeatureMap_isEnabled(featureMap, featureName);
    }

    public static FeatureMap.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of FeatureMap.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new FeatureMapJni();
    }
}
