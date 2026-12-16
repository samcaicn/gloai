package com.oplus.wrapper.content.pm;

import android.content.res.TypedArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ActivityInfo {
    public static final int FLAG_ALLOW_EMBEDDED = getFlagAllowEmbedded();
    public static final int CONFIG_ASSETS_PATHS = getConfigAssetsPaths();
    public static final int CONFIG_WINDOW_CONFIGURATION = getConfigWindowConfiguration();

    private static int getFlagAllowEmbedded() {
        return Integer.MIN_VALUE;
    }

    private static int getConfigAssetsPaths() {
        return Integer.MIN_VALUE;
    }

    private static int getConfigWindowConfiguration() {
        return 536870912;
    }

    public static boolean isFixedOrientationLandscape(int orientation) {
        return android.content.pm.ActivityInfo.isFixedOrientationLandscape(orientation);
    }

    public static boolean isTranslucentOrFloating(TypedArray attributes) {
        return android.content.pm.ActivityInfo.isTranslucentOrFloating(attributes);
    }

    public static String screenOrientationToString(int orientation) {
        return android.content.pm.ActivityInfo.screenOrientationToString(orientation);
    }
}
