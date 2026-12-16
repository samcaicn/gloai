package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.library_loader.LibraryLoader;
import android.net.connectivity.org.jni_zero.JNINamespace;
import android.util.ArrayMap;
import java.util.HashMap;
import java.util.Map;

@JNINamespace("base::android")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class FeatureList {
    private static boolean sTestCanUseDefaults;
    private static TestValues sTestFeatures;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface Natives {
        boolean isInitialized();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class TestValues {
        private Map<String, Boolean> mFeatureFlags = new HashMap();
        private Map<String, Map<String, String>> mFieldTrialParams = new HashMap();

        public void setFeatureFlagsOverride(Map<String, Boolean> featureFlags) {
            this.mFeatureFlags = featureFlags;
        }

        public void addFeatureFlagOverride(String featureName, boolean testValue) {
            this.mFeatureFlags.put(featureName, Boolean.valueOf(testValue));
        }

        public void addFieldTrialParamOverride(String featureName, String paramName, String testValue) {
            Map<String, String> featureParams = this.mFieldTrialParams.get(featureName);
            if (featureParams == null) {
                featureParams = new ArrayMap();
                this.mFieldTrialParams.put(featureName, featureParams);
            }
            featureParams.put(paramName, testValue);
        }

        Boolean getFeatureFlagOverride(String featureName) {
            return this.mFeatureFlags.get(featureName);
        }

        String getFieldTrialParamOverride(String featureName, String paramName) {
            Map<String, String> featureParams = this.mFieldTrialParams.get(featureName);
            if (featureParams == null) {
                return null;
            }
            return featureParams.get(paramName);
        }

        Map<String, String> getAllFieldTrialParamOverridesForFeature(String featureName) {
            return this.mFieldTrialParams.get(featureName);
        }
    }

    private FeatureList() {
    }

    public static boolean isInitialized() {
        return hasTestFeatures() || isNativeInitialized();
    }

    public static boolean isNativeInitialized() {
        if (LibraryLoader.getInstance().isInitialized()) {
            return FeatureListJni.get().isInitialized();
        }
        return false;
    }

    public static void setTestCanUseDefaultsForTesting() {
        sTestCanUseDefaults = true;
        ResettersForTesting.register(new Runnable() { // from class: android.net.connectivity.org.chromium.base.FeatureList$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FeatureList.sTestCanUseDefaults = false;
            }
        });
    }

    public static void resetTestCanUseDefaultsForTesting() {
        sTestCanUseDefaults = false;
    }

    public static void setTestFeatures(Map<String, Boolean> testFeatures) {
        if (testFeatures == null) {
            setTestValues(null);
            return;
        }
        TestValues testValues = new TestValues();
        testValues.setFeatureFlagsOverride(testFeatures);
        setTestValues(testValues);
    }

    public static void setTestValues(TestValues testFeatures) {
        sTestFeatures = testFeatures;
        ResettersForTesting.register(new Runnable() { // from class: android.net.connectivity.org.chromium.base.FeatureList$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                FeatureList.sTestFeatures = null;
            }
        });
    }

    public static void mergeTestValues(TestValues testValuesToMerge, boolean replace) {
        TestValues newTestValues;
        if (sTestFeatures == null) {
            newTestValues = new TestValues();
        } else {
            newTestValues = sTestFeatures;
        }
        if (replace) {
            newTestValues.mFeatureFlags.putAll(testValuesToMerge.mFeatureFlags);
        } else {
            for (Map.Entry<String, Boolean> toMerge : testValuesToMerge.mFeatureFlags.entrySet()) {
                newTestValues.mFeatureFlags.putIfAbsent(toMerge.getKey(), toMerge.getValue());
            }
        }
        for (Map.Entry<String, Map<String, String>> e : testValuesToMerge.mFieldTrialParams.entrySet()) {
            String featureName = e.getKey();
            Map<String, String> fieldTrialParamsForFeature = (Map) newTestValues.mFieldTrialParams.get(featureName);
            if (fieldTrialParamsForFeature == null) {
                fieldTrialParamsForFeature = new ArrayMap<>();
                newTestValues.mFieldTrialParams.put(featureName, fieldTrialParamsForFeature);
            }
            if (replace) {
                fieldTrialParamsForFeature.putAll(e.getValue());
            } else {
                for (Map.Entry<String, String> toMerge2 : e.getValue().entrySet()) {
                    fieldTrialParamsForFeature.putIfAbsent(toMerge2.getKey(), toMerge2.getValue());
                }
            }
        }
        setTestValues(newTestValues);
    }

    public static boolean hasTestFeatures() {
        return sTestFeatures != null;
    }

    public static boolean hasTestFeature(String featureName) {
        TestValues testValues = sTestFeatures;
        return testValues != null && testValues.mFeatureFlags.containsKey(featureName);
    }

    public static Boolean getTestValueForFeature(String featureName) {
        TestValues testValues = sTestFeatures;
        if (testValues != null) {
            Boolean override = testValues.getFeatureFlagOverride(featureName);
            if (override != null) {
                return override;
            }
            if (!sTestCanUseDefaults) {
                throw new IllegalArgumentException("No test value configured for " + featureName + " and native is not available to provide a default value. Use @EnableFeatures or @DisableFeatures to provide test values for the flag.");
            }
            return null;
        }
        return null;
    }

    public static String getTestValueForFieldTrialParam(String featureName, String paramName) {
        TestValues testValues = sTestFeatures;
        if (testValues != null) {
            return testValues.getFieldTrialParamOverride(featureName, paramName);
        }
        return null;
    }

    public static Map<String, String> getTestValuesForAllFieldTrialParamsForFeature(String featureName) {
        TestValues testValues = sTestFeatures;
        if (testValues != null) {
            return testValues.getAllFieldTrialParamOverridesForFeature(featureName);
        }
        return null;
    }
}
