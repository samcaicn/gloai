package com.oplus.framework.flags;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class CustomFeatureFlags implements FeatureFlags {
    private BiPredicate<String, Predicate<FeatureFlags>> mGetValueImpl;
    private Set<String> mReadOnlyFlagsSet = new HashSet(Arrays.asList(""));

    public CustomFeatureFlags(BiPredicate<String, Predicate<FeatureFlags>> getValueImpl) {
        this.mGetValueImpl = getValueImpl;
    }

    @Override // com.oplus.framework.flags.FeatureFlags
    public boolean coloros1500Toggle() {
        return getValue(Flags.FLAG_COLOROS_1500_TOGGLE, new Predicate() { // from class: com.oplus.framework.flags.CustomFeatureFlags$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).coloros1500Toggle();
            }
        });
    }

    @Override // com.oplus.framework.flags.FeatureFlags
    public boolean coloros1501Toggle() {
        return getValue(Flags.FLAG_COLOROS_1501_TOGGLE, new Predicate() { // from class: com.oplus.framework.flags.CustomFeatureFlags$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).coloros1501Toggle();
            }
        });
    }

    @Override // com.oplus.framework.flags.FeatureFlags
    public boolean coloros1510Toggle() {
        return getValue(Flags.FLAG_COLOROS_1510_TOGGLE, new Predicate() { // from class: com.oplus.framework.flags.CustomFeatureFlags$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((FeatureFlags) obj).coloros1510Toggle();
            }
        });
    }

    public boolean isFlagReadOnlyOptimized(String flagName) {
        if (this.mReadOnlyFlagsSet.contains(flagName) && isOptimizationEnabled()) {
            return true;
        }
        return false;
    }

    private boolean isOptimizationEnabled() {
        return false;
    }

    protected boolean getValue(String flagName, Predicate<FeatureFlags> getter) {
        return this.mGetValueImpl.test(flagName, getter);
    }

    public List<String> getFlagNames() {
        return Arrays.asList(Flags.FLAG_COLOROS_1500_TOGGLE, Flags.FLAG_COLOROS_1501_TOGGLE, Flags.FLAG_COLOROS_1510_TOGGLE);
    }
}
