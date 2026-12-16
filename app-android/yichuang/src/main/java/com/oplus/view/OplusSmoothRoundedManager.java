package com.oplus.view;

import android.os.SystemProperties;
import com.oplus.uah.info.UAHPerfConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSmoothRoundedManager {
    private static final int LIGHT_ANIM = 3;
    private static final float NON_WEIGHT = 2.0f;
    private static final boolean SMOOTH_ON;
    private static final float DEFAULT_WEIGHT = SystemProperties.getInt("persist.sys.oplus.default_smooth_weight", UAHPerfConstants.UAH_EVENT_CAMERA_CAPTURE_FILTER_BEAUTY) / 100.0f;
    private static final int ANIM_LEVEL = SystemProperties.getInt("persist.sys.oplus.anim_level", 3);
    private static final int UPGRADE_ANIM_LEVEL = SystemProperties.getInt("persist.sys.oplus.upgrade_anim_level", 3);

    static {
        SMOOTH_ON = (ANIM_LEVEL < 3 || UPGRADE_ANIM_LEVEL < 3) && DEFAULT_WEIGHT != 2.0f;
    }

    private OplusSmoothRoundedManager() {
    }

    public static float getDefaultWeight() {
        return DEFAULT_WEIGHT;
    }

    public static float getNonWight() {
        return 2.0f;
    }

    public static boolean isSmoothRadiusOn() {
        return SMOOTH_ON;
    }
}
