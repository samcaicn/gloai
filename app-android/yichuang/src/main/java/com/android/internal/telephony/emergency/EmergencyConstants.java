package com.android.internal.telephony.emergency;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class EmergencyConstants {
    public static final int MODE_EMERGENCY_CALLBACK = 3;
    public static final int MODE_EMERGENCY_NONE = 0;
    public static final int MODE_EMERGENCY_WLAN = 2;
    public static final int MODE_EMERGENCY_WWAN = 1;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public @interface EmergencyMode {
    }

    public static String emergencyModeToString(int i) {
        if (i == 0) {
            return "NONE";
        }
        if (i == 1) {
            return "WWAN";
        }
        if (i == 2) {
            return "WLAN";
        }
        if (i == 3) {
            return "CALLBACK";
        }
        return "UNKNOWN(" + i + ")";
    }
}
