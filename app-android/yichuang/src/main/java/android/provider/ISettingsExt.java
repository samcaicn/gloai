package android.provider;

import android.content.ContentResolver;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface ISettingsExt {
    public static final String ACCELEROMETER_ROTATION_SECONDARY = "accelerometer_rotation_secondary";
    public static final String PACKAGE_DEVICE_POLICY_NAME = "android.devicepolicy";
    public static final String PACKAGE_GOOGLE_ASSISTAN_NAME = "com.google.android.googlequicksearchbox";
    public static final String PACKAGE_TALKBACK_NAME = "com.google.android.marvin.talkback";
    public static final String SCREEN_AUTO_BRIGHTNESS_ADJ_TALKBACK = "screen_auto_brightness_adj_talkback";
    public static final int SCREEN_BRIGHTNESS_ASSISTAN_MAX = 100;
    public static final int SCREEN_BRIGHTNESS_ASSISTAN_MIN = 0;
    public static final String SCREEN_BRIGHTNESS_TALKBACK_MAX = "sys.internal.screen_brightness_talkback_max";
    public static final String SCREEN_BRIGHTNESS_TALKBACK_MIN = "sys.internal.screen_brightness_talkback_min";
    public static final int T_SCREEN_BRIGHTNESS_TALKBACK_MAX = 255;
    public static final int T_SCREEN_BRIGHTNESS_TALKBACK_MIN = 1;

    default void addKeyToPublicSettings(Set<String> pulbicSettings) {
    }

    default int getAutoBrightnessValueForUserWithDef(ContentResolver cr, String name, String value, int def) {
        if (name == null || value == null) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }

    default int getAutoBrightnessValueForUser(ContentResolver cr, String name, String value) {
        if (name == null || value == null) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }

    default int putAutoBrightnessValueForUser(ContentResolver cr, String packageName, String name, int value) {
        return value;
    }

    default String putStringForAssistant(ContentResolver cr, String name, String value) {
        return value;
    }

    default int redirectUserIfNeeded(int userHandle, String name) {
        return userHandle;
    }
}
