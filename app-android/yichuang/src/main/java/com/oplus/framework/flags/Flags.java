package com.oplus.framework.flags;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public final class Flags {
    private static FeatureFlags FEATURE_FLAGS = new FeatureFlagsImpl();
    public static final String FLAG_COLOROS_1500_TOGGLE = "com.oplus.framework.flags.coloros_1500_toggle";
    public static final String FLAG_COLOROS_1501_TOGGLE = "com.oplus.framework.flags.coloros_1501_toggle";
    public static final String FLAG_COLOROS_1510_TOGGLE = "com.oplus.framework.flags.coloros_1510_toggle";

    public static boolean coloros1500Toggle() {
        return FEATURE_FLAGS.coloros1500Toggle();
    }

    public static boolean coloros1501Toggle() {
        return FEATURE_FLAGS.coloros1501Toggle();
    }

    public static boolean coloros1510Toggle() {
        return FEATURE_FLAGS.coloros1510Toggle();
    }
}
