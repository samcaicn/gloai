package com.ttnet.org.chromium.base;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class FieldTrialList {
    private FieldTrialList() {
    }

    public static String findFullName(String str) {
        return nativeFindFullName(str);
    }

    public static String getVariationParameter(String str, String str2) {
        return nativeGetVariationParameter(str, str2);
    }

    public static void logActiveTrials() {
        nativeLogActiveTrials();
    }

    private static native String nativeFindFullName(String str);

    private static native String nativeGetVariationParameter(String str, String str2);

    private static native void nativeLogActiveTrials();

    private static native boolean nativeTrialExists(String str);

    public static boolean trialExists(String str) {
        return nativeTrialExists(str);
    }
}
