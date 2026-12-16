package com.android.internal.telephony;

import android.os.SystemProperties;
import android.telephony.Rlog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class OplusTelephonyUtils {
    private static final String PROPERTY_LAST_OTA_VERSION = "persist.sys.oplus.radio.last_ota_version_slot_";
    private static final String TAG = "OplusTelephonyUtils";
    public static final boolean isQcomPlatform = SystemProperties.get("ro.boot.hardware", "unknow").toLowerCase().startsWith("qcom");
    public static final boolean isMTKPlatform = SystemProperties.get("ro.boot.hardware", "unknow").toLowerCase().startsWith("mt");
    private static final boolean isUSSUnifyDevice = SystemProperties.get("ro.boot.opcarrier").equals("sprint");
    private static final boolean isUSTUnifyDevice = SystemProperties.get("ro.boot.opcarrier").equals("tmo");

    public static boolean isMTKPlatform() {
        return isMTKPlatform;
    }

    public static boolean isQcomPlatform() {
        return isQcomPlatform;
    }

    public static boolean isOTAUpdate(int phoneId) {
        try {
            String lastVersion = SystemProperties.get(PROPERTY_LAST_OTA_VERSION + phoneId, "");
            String otaVersion = SystemProperties.get("ro.build.version.ota", "");
            if (otaVersion == "") {
                return false;
            }
            if (lastVersion == "" || !otaVersion.equals(lastVersion)) {
                Rlog.d(TAG, "isOTAUpdate ");
                SystemProperties.set(PROPERTY_LAST_OTA_VERSION + phoneId, otaVersion);
                return true;
            }
            return false;
        } catch (Exception e) {
            Rlog.e(TAG, "isOTAUpdate exception:" + e.getMessage());
            return false;
        }
    }
}
