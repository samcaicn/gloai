package com.mediatek.internal.os;

import android.os.SystemProperties;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class PolicySelector {
    private static final String PROP_APP32_BOOST_MODE = "ro.vendor.mtk.app32_boost_support";
    private static final String PROP_HBT_DYN_MODE = "ro.vendor.mtk.hbt_dyn_type";
    private static final String PROP_HBT_DYN_MODE2 = "persist.vendor.mtk.hbt_dyn_type";
    public static final boolean MTK_HBT_ON_64BIT_ONLY_CHIP = SystemProperties.getBoolean("ro.vendor.mtk.hbt_binfmt_misc_support", false);
    public static final String PROP_HBT_SUPPORT = "persist.sys.hbt_onoff";
    private static final boolean IS_HBT_SUPPORT = SystemProperties.getBoolean(PROP_HBT_SUPPORT, false);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    private class BoostMode {
        public static final int ALWAYS_ON = 1;
        public static final int BLACKLIST = 3;
        public static final int CUSTOM = 4;
        public static final int DISABLED = 0;
        public static final int WHITELIST = 2;

        private BoostMode() {
        }
    }

    private static int getBoostMode() {
        if (BoardApiLevelChecker.check(33)) {
            int boostMode = SystemProperties.getInt(PROP_APP32_BOOST_MODE, 0);
            return boostMode;
        }
        return 0;
    }

    public static int getDyn() {
        int dynmode = SystemProperties.getInt(PROP_HBT_DYN_MODE, 1);
        if (dynmode == 1) {
            return SystemProperties.getInt(PROP_HBT_DYN_MODE2, 1);
        }
        return dynmode;
    }

    private static boolean isHbtSupport() {
        if (BoardApiLevelChecker.check(33)) {
            return IS_HBT_SUPPORT;
        }
        return false;
    }

    public static AppDispatchPolicy get() {
        if (!isHbtSupport()) {
            return null;
        }
        switch (getBoostMode()) {
            case 1:
                return new AlwaysOnPolicy();
            case 2:
                return new WhitelistPolicy();
            case 3:
                return new BlacklistPolicy();
            case 4:
                return new CustomPolicy();
            default:
                return null;
        }
    }
}
