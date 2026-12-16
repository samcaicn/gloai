package android.hardware.display;

import android.R;
import android.content.Context;
import android.os.Build;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.SparseArray;
import com.android.internal.util.ArrayUtils;
import java.util.Map;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public class AmbientDisplayConfiguration {
    private static final String[] DOZE_SETTINGS = {"doze_enabled", "doze_always_on", "doze_pulse_on_pick_up", "doze_pulse_on_long_press", "doze_pulse_on_double_tap", "doze_wake_screen_gesture", "doze_wake_display_gesture", "doze_tap_gesture"};
    private static final String[] NON_USER_CONFIGURABLE_DOZE_SETTINGS = {"doze_quick_pickup_gesture"};
    private static final String TAG = "AmbientDisplayConfig";
    private final boolean mAlwaysOnByDefault;
    private final Context mContext;
    private final boolean mPickupGestureEnabledByDefault;
    final SparseArray<Map<String, String>> mUsersInitialValues = new SparseArray<>();
    private IOplusAmbientDisplayConfigurationExt mExt = (IOplusAmbientDisplayConfigurationExt) ExtLoader.type(IOplusAmbientDisplayConfigurationExt.class).base(this).create();

    public AmbientDisplayConfiguration(Context context) {
        this.mContext = context;
        this.mAlwaysOnByDefault = this.mContext.getResources().getBoolean(17891663);
        this.mPickupGestureEnabledByDefault = this.mContext.getResources().getBoolean(17891664);
    }

    public boolean enabled(int user) {
        return pulseOnNotificationEnabled(user) || pulseOnLongPressEnabled(user) || alwaysOnEnabled(user) || wakeLockScreenGestureEnabled(user) || wakeDisplayGestureEnabled(user) || pickupGestureEnabled(user) || tapGestureEnabled(user) || doubleTapGestureEnabled(user) || quickPickupSensorEnabled(user) || oplusAodEnabled(user) || screenOffUdfpsEnabled(user);
    }

    public boolean pulseOnNotificationEnabled(int user) {
        return boolSettingDefaultOn("doze_enabled", user) && pulseOnNotificationAvailable();
    }

    public boolean pulseOnNotificationAvailable() {
        return this.mContext.getResources().getBoolean(17891840) && ambientDisplayAvailable();
    }

    public boolean pickupGestureEnabled(int i) {
        return boolSetting("doze_pulse_on_pick_up", i, this.mPickupGestureEnabledByDefault ? 1 : 0) && dozePickupSensorAvailable();
    }

    public boolean dozePickupSensorAvailable() {
        return this.mContext.getResources().getBoolean(17891665);
    }

    public boolean tapGestureEnabled(int user) {
        return boolSettingDefaultOn("doze_tap_gesture", user) && tapSensorAvailable();
    }

    public boolean tapSensorAvailable() {
        for (String tapType : tapSensorTypeMapping()) {
            if (!TextUtils.isEmpty(tapType)) {
                return true;
            }
        }
        return false;
    }

    public boolean doubleTapGestureEnabled(int user) {
        return boolSettingDefaultOn("doze_pulse_on_double_tap", user) && doubleTapSensorAvailable();
    }

    public boolean doubleTapSensorAvailable() {
        return !TextUtils.isEmpty(doubleTapSensorType());
    }

    public boolean quickPickupSensorEnabled(int user) {
        return boolSettingDefaultOn("doze_quick_pickup_gesture", user) && !TextUtils.isEmpty(quickPickupSensorType()) && pickupGestureEnabled(user) && !alwaysOnEnabled(user);
    }

    public boolean screenOffUdfpsEnabled(int user) {
        return !TextUtils.isEmpty(udfpsLongPressSensorType()) && boolSettingDefaultOff("screen_off_udfps_enabled", user);
    }

    public boolean wakeScreenGestureAvailable() {
        return this.mContext.getResources().getBoolean(17891667);
    }

    public boolean wakeLockScreenGestureEnabled(int user) {
        return boolSettingDefaultOn("doze_wake_screen_gesture", user) && wakeScreenGestureAvailable();
    }

    public boolean wakeDisplayGestureEnabled(int user) {
        return boolSettingDefaultOn("doze_wake_display_gesture", user) && wakeScreenGestureAvailable();
    }

    public long getWakeLockScreenDebounce() {
        return this.mContext.getResources().getInteger(R.integer.config_multiuserMaximumUsers);
    }

    public String doubleTapSensorType() {
        return this.mContext.getResources().getString(R.string.data_saver_description);
    }

    public String[] tapSensorTypeMapping() {
        String[] postureMapping = this.mContext.getResources().getStringArray(R.array.config_screenThresholdLevels);
        if (ArrayUtils.isEmpty(postureMapping)) {
            return new String[]{this.mContext.getResources().getString(R.string.data_saver_enable_title)};
        }
        return postureMapping;
    }

    public String longPressSensorType() {
        return this.mContext.getResources().getString(R.string.data_saver_enable_button);
    }

    public String udfpsLongPressSensorType() {
        return this.mContext.getResources().getString(R.string.data_usage_limit_body);
    }

    public String quickPickupSensorType() {
        return this.mContext.getResources().getString(R.string.dump_heap_notification_detail);
    }

    public boolean pulseOnLongPressEnabled(int user) {
        return pulseOnLongPressAvailable() && boolSettingDefaultOff("doze_pulse_on_long_press", user);
    }

    private boolean pulseOnLongPressAvailable() {
        return !TextUtils.isEmpty(longPressSensorType());
    }

    public boolean alwaysOnEnabled(int i) {
        return boolSetting("doze_always_on", i, this.mAlwaysOnByDefault ? 1 : 0) && alwaysOnAvailable() && !accessibilityInversionEnabled(i);
    }

    public boolean alwaysOnAvailable() {
        return (alwaysOnDisplayDebuggingEnabled() || alwaysOnDisplayAvailable()) && ambientDisplayAvailable();
    }

    public boolean alwaysOnAvailableForUser(int user) {
        return alwaysOnAvailable() && !accessibilityInversionEnabled(user);
    }

    public String ambientDisplayComponent() {
        if (this.mContext != null && this.mExt != null && this.mExt.hasFeatureIPC("oplus.software.display.aod_support")) {
            return this.mContext.getResources().getString(R.string.create_contact_using);
        }
        return "";
    }

    public boolean accessibilityInversionEnabled(int user) {
        return boolSettingDefaultOff("accessibility_display_inversion_enabled", user);
    }

    public boolean ambientDisplayAvailable() {
        return !TextUtils.isEmpty(ambientDisplayComponent());
    }

    public boolean dozeSuppressed(int user) {
        return boolSettingDefaultOff("suppress_doze", user);
    }

    private boolean alwaysOnDisplayAvailable() {
        return this.mContext.getResources().getBoolean(17891662);
    }

    private boolean alwaysOnDisplayDebuggingEnabled() {
        return SystemProperties.getBoolean("debug.doze.aod", false) && Build.IS_DEBUGGABLE;
    }

    private boolean boolSettingDefaultOn(String name, int user) {
        return boolSetting(name, user, 1);
    }

    private boolean boolSettingDefaultOff(String name, int user) {
        return boolSetting(name, user, 0);
    }

    private boolean boolSetting(String name, int user, int def) {
        return Settings.Secure.getIntForUser(this.mContext.getContentResolver(), name, def, user) != 0;
    }

    public void disableDozeSettings(int userId) {
        disableDozeSettings(false, userId);
    }

    public void disableDozeSettings(boolean shouldDisableNonUserConfigurable, int userId) {
        Map<String, String> initialValues = this.mUsersInitialValues.get(userId);
        if (initialValues != null && !initialValues.isEmpty()) {
            throw new IllegalStateException("Don't call #disableDozeSettings more than once,without first calling #restoreDozeSettings");
        }
        Map<String, String> initialValues2 = new ArrayMap<>();
        for (String name : DOZE_SETTINGS) {
            initialValues2.put(name, getDozeSetting(name, userId));
            putDozeSetting(name, "0", userId);
        }
        if (shouldDisableNonUserConfigurable) {
            for (String name2 : NON_USER_CONFIGURABLE_DOZE_SETTINGS) {
                initialValues2.put(name2, getDozeSetting(name2, userId));
                putDozeSetting(name2, "0", userId);
            }
        }
        this.mUsersInitialValues.put(userId, initialValues2);
    }

    public void restoreDozeSettings(int userId) {
        Map<String, String> initialValues = this.mUsersInitialValues.get(userId);
        if (initialValues != null && !initialValues.isEmpty()) {
            for (String name : DOZE_SETTINGS) {
                putDozeSetting(name, initialValues.get(name), userId);
            }
            this.mUsersInitialValues.remove(userId);
        }
    }

    private String getDozeSetting(String name, int userId) {
        return Settings.Secure.getStringForUser(this.mContext.getContentResolver(), name, userId);
    }

    private void putDozeSetting(String name, String value, int userId) {
        Settings.Secure.putStringForUser(this.mContext.getContentResolver(), name, value, userId);
    }

    public boolean oplusAodEnabled(int user) {
        return boolSettingDefaultOff("Setting_AodEnable", user);
    }
}
