package android.net.connectivity.org.chromium.base;

import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public abstract class Flag {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static HashMap<String, Flag> sFlagsCreated = new HashMap<>();
    protected final String mFeatureName;
    protected Boolean mValue;

    protected abstract void clearInMemoryCachedValueForTesting();

    public abstract boolean isEnabled();

    /* JADX INFO: Access modifiers changed from: protected */
    public Flag(String featureName) {
        this.mFeatureName = featureName;
        sFlagsCreated.put(this.mFeatureName, this);
    }

    public String getFeatureName() {
        return this.mFeatureName;
    }

    public static void resetFlagsForTesting() {
        resetAllInMemoryCachedValuesForTesting();
        sFlagsCreated.clear();
    }

    public static void resetAllInMemoryCachedValuesForTesting() {
        for (Flag flag : sFlagsCreated.values()) {
            flag.clearInMemoryCachedValueForTesting();
        }
    }
}
