package android.content.res;

import android.content.pm.ApplicationInfo;
import android.util.DisplayMetrics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
interface ICompatibilityInfoExt {
    default int getCompatDensity(ApplicationInfo ai, int defaultDensity) {
        return defaultDensity;
    }

    default int updateCompatFlagsIfNeed(ApplicationInfo ai, int compatFlags) {
        return compatFlags;
    }

    default boolean enableOverrideScaling(ApplicationInfo ai) {
        return false;
    }

    default boolean hasOverrideScaling(int compatFlags) {
        return false;
    }

    default void overrideDisplayMetricsIfNeed(DisplayMetrics inoutDm, CompatibilityInfo compat, int compatFlags) {
    }

    default void applyToConfiguration(Configuration inoutConfig, CompatibilityInfo compat, int compatFlags) {
    }
}
