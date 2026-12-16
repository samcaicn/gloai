package android.util;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.provider.DeviceConfig;
import com.android.internal.accessibility.common.ShortcutConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class SafetyProtectionUtils {
    private static final String SAFETY_PROTECTION_RESOURCES_ENABLED = "safety_protection_enabled";

    public static boolean shouldShowSafetyProtectionResources(Context context) {
        try {
            if (DeviceConfig.getBoolean("privacy", SAFETY_PROTECTION_RESOURCES_ENABLED, false) && context.getResources().getBoolean(Resources.getSystem().getIdentifier("config_safetyProtectionEnabled", "bool", ShortcutConstants.CHOOSER_PACKAGE_NAME)) && context.getDrawable(R.drawable.$ic_accessibility_color_inversion__0) != null) {
                return !context.getString(R.string.PERSOSUBSTATE_RUIM_CORPORATE_PUK_ENTRY).isEmpty();
            }
            return false;
        } catch (Resources.NotFoundException e) {
            return false;
        }
    }
}
