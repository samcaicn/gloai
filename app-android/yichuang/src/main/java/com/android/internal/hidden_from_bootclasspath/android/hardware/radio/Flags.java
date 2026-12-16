package com.android.internal.hidden_from_bootclasspath.android.hardware.radio;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public final class Flags {
    private static FeatureFlags FEATURE_FLAGS = new FeatureFlagsImpl();
    public static final String FLAG_HD_RADIO_IMPROVED = "android.hardware.radio.hd_radio_improved";

    public static boolean hdRadioImproved() {
        return FEATURE_FLAGS.hdRadioImproved();
    }
}
