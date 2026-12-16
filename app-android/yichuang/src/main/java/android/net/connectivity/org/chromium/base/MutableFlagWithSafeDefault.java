package android.net.connectivity.org.chromium.base;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class MutableFlagWithSafeDefault extends Flag {
    private final boolean mDefaultValue;
    private final FeatureMap mFeatureMap;
    private Boolean mInMemoryCachedValue;

    public MutableFlagWithSafeDefault(FeatureMap featureMap, String featureName, boolean defaultValue) {
        super(featureName);
        this.mFeatureMap = featureMap;
        this.mDefaultValue = defaultValue;
    }

    @Override // android.net.connectivity.org.chromium.base.Flag
    public boolean isEnabled() {
        if (this.mInMemoryCachedValue != null) {
            return this.mInMemoryCachedValue.booleanValue();
        }
        if (FeatureList.hasTestFeature(this.mFeatureName)) {
            return this.mFeatureMap.isEnabledInNative(this.mFeatureName);
        }
        if (FeatureList.isNativeInitialized()) {
            this.mInMemoryCachedValue = Boolean.valueOf(this.mFeatureMap.isEnabledInNative(this.mFeatureName));
            return this.mInMemoryCachedValue.booleanValue();
        }
        return this.mDefaultValue;
    }

    @Override // android.net.connectivity.org.chromium.base.Flag
    protected void clearInMemoryCachedValueForTesting() {
        this.mInMemoryCachedValue = null;
    }
}
