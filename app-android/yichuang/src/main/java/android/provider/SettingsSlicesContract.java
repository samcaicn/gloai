package android.provider;

import android.net.Uri;
import android.os.IncidentManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class SettingsSlicesContract {
    public static final String AUTHORITY = "android.settings.slices";
    public static final Uri BASE_URI = new Uri.Builder().scheme(IncidentManager.URI_SCHEME).authority(AUTHORITY).build();
    public static final String KEY_AIRPLANE_MODE = "airplane_mode";
    public static final String KEY_BATTERY_SAVER = "battery_saver";
    public static final String KEY_BLUETOOTH = "bluetooth";
    public static final String KEY_LOCATION = "location";
    public static final String KEY_WIFI = "wifi";
    public static final String PATH_SETTING_ACTION = "action";
    public static final String PATH_SETTING_INTENT = "intent";

    private SettingsSlicesContract() {
    }
}
