package android.provider;

import android.content.ContentResolver;
import android.os.OplusPropertyList;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.view.OplusWindowUtils;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SettingsExtImpl implements ISettingsExt {
    private static final int INITIAL_VALUE = 0;
    private static final int USER_MULTI_APP = 999;
    private static final int USER_SYSTEM = 0;
    public static String TAG = "SettingsExtImpl";
    private static final Set<String> USE_USER_SYSTEM_SETTINGS = new HashSet(4);
    private static volatile int sMAXBRIGHTNESS = 0;
    private static volatile int sACTUALMAXBRIGHTNESS = 0;
    private static volatile int sACTUALMINBRIGHTNESS = 0;
    private static volatile int sTALKBACKMAX = 0;
    private static volatile int sTALKBACKMIN = 0;
    private static volatile SettingsExtImpl sInstance = null;

    static {
        USE_USER_SYSTEM_SETTINGS.add("default_input_method");
        USE_USER_SYSTEM_SETTINGS.add("accelerometer_rotation");
        USE_USER_SYSTEM_SETTINGS.add("screen_brightness");
        USE_USER_SYSTEM_SETTINGS.add("screen_brightness_mode");
    }

    private SettingsExtImpl(Object base) {
    }

    public static SettingsExtImpl getInstance(Object base) {
        if (sInstance == null) {
            synchronized (SettingsExtImpl.class) {
                if (sInstance == null) {
                    sInstance = new SettingsExtImpl(base);
                }
            }
        }
        return sInstance;
    }

    public int getAutoBrightnessValueForUserWithDef(ContentResolver cr, String name, String value, int def) {
        if (isDevicePolicyTestBrightness(cr, name)) {
            return parseIntSettingWithDefault(value, def);
        }
        if (isAssistan(cr, name)) {
            return getBrightnessForAssistan(cr, name, Integer.parseInt(value));
        }
        try {
            if (sMAXBRIGHTNESS == 0 && "screen_brightness".equals(name)) {
                sMAXBRIGHTNESS = SystemProperties.getInt(OplusPropertyList.PROPERTY_MULTI_BRIGHTNESS, 0);
            }
            if ("screen_brightness".equals(name) && sMAXBRIGHTNESS > 255) {
                int valueChanged = def;
                if (value != null) {
                    int brightnessValue = Integer.parseInt(value) * 256;
                    valueChanged = Math.round(brightnessValue / (sMAXBRIGHTNESS + 1));
                }
                if (valueChanged > 255) {
                    return 255;
                }
                return valueChanged;
            }
            return Integer.MIN_VALUE;
        } catch (NumberFormatException e) {
            return def;
        }
    }

    public int getAutoBrightnessValueForUser(ContentResolver cr, String name, String value) {
        int valueChanged = Integer.MIN_VALUE;
        try {
            if (isTalkback(cr, name)) {
                return getBrightnessFortalkback(cr, name, Integer.parseInt(value));
            }
            if (isAssistan(cr, name)) {
                return getBrightnessForAssistan(cr, name, Integer.parseInt(value));
            }
            if (sMAXBRIGHTNESS == 0 && ("screen_brightness".equals(name) || "screen_auto_brightness_adj".equals(name))) {
                sMAXBRIGHTNESS = SystemProperties.getInt(OplusPropertyList.PROPERTY_MULTI_BRIGHTNESS, 0);
            }
            if ((!"screen_brightness".equals(name) && !"screen_auto_brightness_adj".equals(name)) || sMAXBRIGHTNESS <= 255) {
                return Integer.MIN_VALUE;
            }
            if (value != null) {
                valueChanged = Math.round((Float.parseFloat(value) * 255.0f) / sMAXBRIGHTNESS);
            }
            if (valueChanged > 255) {
                return 255;
            }
            return valueChanged;
        } catch (NumberFormatException e) {
            Log.e(TAG, "NumberFormatException: " + e.getMessage());
            return Integer.MIN_VALUE;
        }
    }

    public int putAutoBrightnessValueForUser(ContentResolver cr, String packageName, String name, int value) {
        if (isTalkback(cr, name)) {
            return putBrightnessFortalkback(cr, name, value);
        }
        if (isAssistan(cr, name)) {
            return putBrightnessForAssistant(cr, name, value);
        }
        if (sMAXBRIGHTNESS == 0 && "screen_brightness".equals(name)) {
            sMAXBRIGHTNESS = SystemProperties.getInt(OplusPropertyList.PROPERTY_MULTI_BRIGHTNESS, 0);
        }
        if ("screen_brightness".equals(name) && sMAXBRIGHTNESS > 255) {
            int brightnessValue = Math.round((sMAXBRIGHTNESS * value) / 255.0f);
            return brightnessValue;
        }
        return value;
    }

    public void addKeyToPublicSettings(Set<String> publicSettings) {
        publicSettings.add("screen_auto_brightness_adj_talkback");
    }

    public String putStringForAssistant(ContentResolver cr, String name, String value) {
        if (isAssistan(cr, name) && value != null) {
            String temp = Integer.toString(putBrightnessForAssistant(cr, name, Integer.parseInt(value)));
            return temp;
        }
        return value;
    }

    private int getBrightnessFortalkback(ContentResolver cr, String name, int value) {
        if (sTALKBACKMAX == 0 || sTALKBACKMIN == 0) {
            sTALKBACKMAX = SystemProperties.getInt("sys.internal.screen_brightness_talkback_max", 255);
            sTALKBACKMIN = SystemProperties.getInt("sys.internal.screen_brightness_talkback_min", 1);
        }
        if (sACTUALMINBRIGHTNESS == 0 || sACTUALMAXBRIGHTNESS == 0) {
            sACTUALMAXBRIGHTNESS = SystemProperties.getInt(OplusPropertyList.PROPERTY_MULTI_BRIGHTNESS, sTALKBACKMAX);
            sACTUALMINBRIGHTNESS = SystemProperties.getInt(OplusPropertyList.PROPERTY_MULTI_BRIGHTNESS_MIN, sTALKBACKMIN);
        }
        double brightnessStep = (sACTUALMAXBRIGHTNESS - sACTUALMINBRIGHTNESS) / (sTALKBACKMAX - sTALKBACKMIN);
        int val = Math.max(value, sACTUALMINBRIGHTNESS);
        int result = ((int) Math.round((val - sACTUALMINBRIGHTNESS) / brightnessStep)) + sTALKBACKMIN;
        if (result == sTALKBACKMIN) {
            result++;
        }
        Log.d(TAG, "getBrightnessFortalkback: ( " + val + "->" + result + "); brightnessStep = " + brightnessStep + " Talkback Range (" + sTALKBACKMIN + " ~ " + sTALKBACKMAX + "); Actual Range (" + sACTUALMINBRIGHTNESS + " ~ " + sACTUALMAXBRIGHTNESS + ")");
        return result;
    }

    private int putBrightnessFortalkback(ContentResolver cr, String name, int value) {
        if (sTALKBACKMAX == 0 || sTALKBACKMIN == 0) {
            sTALKBACKMAX = SystemProperties.getInt("sys.internal.screen_brightness_talkback_max", 255);
            sTALKBACKMIN = SystemProperties.getInt("sys.internal.screen_brightness_talkback_min", 1);
        }
        if (sACTUALMINBRIGHTNESS == 0 || sACTUALMAXBRIGHTNESS == 0) {
            sACTUALMAXBRIGHTNESS = SystemProperties.getInt(OplusPropertyList.PROPERTY_MULTI_BRIGHTNESS, sTALKBACKMAX);
            sACTUALMINBRIGHTNESS = SystemProperties.getInt(OplusPropertyList.PROPERTY_MULTI_BRIGHTNESS_MIN, sTALKBACKMIN);
        }
        double brightnessStep = (sACTUALMAXBRIGHTNESS - sACTUALMINBRIGHTNESS) / (sTALKBACKMAX - sTALKBACKMIN);
        int result = ((int) Math.round((value - sTALKBACKMIN) * brightnessStep)) + sACTUALMINBRIGHTNESS;
        int mode = Settings.System.getInt(cr, "screen_brightness_mode", 0);
        if (1 == mode) {
            if (result < 0) {
                Log.w(TAG, "putBrightnessFortalkback input wrong value " + result);
            }
            result = Math.max(result, sTALKBACKMIN);
            Settings.System.putInt(cr, "screen_auto_brightness_adj_talkback", result);
        }
        Log.d(TAG, "putBrightnessFortalkback: ( " + value + "->" + result + "); brightnessStep = " + brightnessStep + " Talkback Range (" + sTALKBACKMIN + " ~ " + sTALKBACKMAX + "); Actual Range (" + sACTUALMINBRIGHTNESS + " ~ " + sACTUALMAXBRIGHTNESS + ")");
        return result;
    }

    private int getBrightnessForAssistan(ContentResolver cr, String name, int value) {
        if (sACTUALMINBRIGHTNESS == 0 || sACTUALMAXBRIGHTNESS == 0) {
            sACTUALMAXBRIGHTNESS = SystemProperties.getInt(OplusPropertyList.PROPERTY_MULTI_BRIGHTNESS, 100);
            sACTUALMINBRIGHTNESS = SystemProperties.getInt(OplusPropertyList.PROPERTY_MULTI_BRIGHTNESS_MIN, 0);
        }
        double brightnessStep = (sACTUALMAXBRIGHTNESS - sACTUALMINBRIGHTNESS) / 100.0d;
        Math.max(value, sACTUALMINBRIGHTNESS);
        int val = Math.min(value, sACTUALMAXBRIGHTNESS);
        int result = Math.min((int) Math.round((val - sACTUALMINBRIGHTNESS) / brightnessStep), 100);
        Log.d(TAG, "getBrightnessForAssistan: ( " + val + "->" + result + "); brightnessStep = " + brightnessStep + " Assistan Range (0 ~ 100); Actual Range (" + sACTUALMINBRIGHTNESS + " ~ " + sACTUALMAXBRIGHTNESS + ")");
        return result;
    }

    private int putBrightnessForAssistant(ContentResolver cr, String name, int value) {
        if (sACTUALMINBRIGHTNESS == 0 || sACTUALMAXBRIGHTNESS == 0) {
            sACTUALMAXBRIGHTNESS = SystemProperties.getInt(OplusPropertyList.PROPERTY_MULTI_BRIGHTNESS, 100);
            sACTUALMINBRIGHTNESS = SystemProperties.getInt(OplusPropertyList.PROPERTY_MULTI_BRIGHTNESS_MIN, 0);
        }
        double brightnessStep = (sACTUALMAXBRIGHTNESS - sACTUALMINBRIGHTNESS) / 100.0d;
        int result = Math.min(((int) Math.round(value * brightnessStep)) + sACTUALMINBRIGHTNESS, sACTUALMAXBRIGHTNESS);
        int mode = Settings.System.getInt(cr, "screen_brightness_mode", 0);
        if (1 == mode) {
            if (result < 0) {
                Log.w(TAG, "putBrightnessForAssistant input wrong value " + result);
            }
            result = Math.max(result, 0);
            Settings.System.putInt(cr, "screen_auto_brightness_adj_talkback", result);
        }
        Log.d(TAG, "putBrightnessForAssistant: ( " + value + "->" + result + "); brightnessStep = " + brightnessStep + " Assistant Range (0 ~ 100); Actual Range (" + sACTUALMINBRIGHTNESS + " ~ " + sACTUALMAXBRIGHTNESS + ")");
        return result;
    }

    private boolean isAssistan(ContentResolver cr, String name) {
        if (cr != null && cr.getPackageName().equals("com.google.android.googlequicksearchbox") && name != null && "screen_brightness".equals(name)) {
            return true;
        }
        return false;
    }

    private boolean isTalkback(ContentResolver cr, String name) {
        if (cr != null && OplusWindowUtils.PACKAGE_TALKBACK.equals(cr.getPackageName()) && name != null && "screen_brightness".equals(name)) {
            return true;
        }
        return false;
    }

    private boolean isDevicePolicyTestBrightness(ContentResolver cr, String name) {
        if (cr != null && cr.getPackageName().contains("android.devicepolicy") && name != null && "screen_brightness".equals(name)) {
            return true;
        }
        return false;
    }

    private int parseIntSettingWithDefault(String settingValue, int defaultValue) {
        if (settingValue == null) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(settingValue);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public int redirectUserIfNeeded(int userHandle, String name) {
        if (userHandle == 999 && !TextUtils.isEmpty(name) && USE_USER_SYSTEM_SETTINGS.contains(name)) {
            return 0;
        }
        return userHandle;
    }
}
