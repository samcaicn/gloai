package com.oplus.wrapper.provider;

import android.content.ContentResolver;
import android.provider.Settings;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Settings {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Global {
        public static final int ZEN_MODE_IMPORTANT_INTERRUPTIONS = getZenModeImportantInterruptions();
        public static final int ZEN_MODE_OFF = getZenModeOff();
        public static final String DEVICE_PROVISIONING_MOBILE_DATA_ENABLED = getDeviceProvisioningMobileDataEnabled();
        public static final String LOW_POWER_MODE = getLowPowerMode();
        public static final String DEVELOPMENT_ENABLE_FREEFORM_WINDOWS_SUPPORT = getDevelopmentEnableFreeformWindowsSupport();
        public static final String ZEN_MODE = getZenMode();

        private static int getZenModeImportantInterruptions() {
            return 1;
        }

        private static int getZenModeOff() {
            return 0;
        }

        private static String getDevelopmentEnableFreeformWindowsSupport() {
            return "enable_freeform_support";
        }

        public static boolean putString(ContentResolver resolver, String name, String value, String tag, boolean makeDefault, boolean overrideableByRestore) {
            return Settings.Global.putString(resolver, name, value, tag, makeDefault, overrideableByRestore);
        }

        private static String getDeviceProvisioningMobileDataEnabled() {
            return "device_provisioning_mobile_data";
        }

        private static String getLowPowerMode() {
            return "low_power";
        }

        private static String getZenMode() {
            return "zen_mode";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Secure {
        public static final int LOCATION_CHANGER_SYSTEM_SETTINGS = getLocationChangerSystemSettings();
        public static final String LOCATION_CHANGER = getLocationChanger();
        public static final String ACCESSIBILITY_DISPLAY_MAGNIFICATION_ENABLED = getAccessibilityDisplayMagnificationEnabled();
        public static final String MANAGED_PROVISIONING_DPC_DOWNLOADED = getManagedProvisioningDpcDownloaded();
        public static final String USER_SETUP_COMPLETE = getUserSetupComplete();
        public static final String DOZE_ALWAYS_ON = getDozeAlwaysOn();
        public static final String SMS_DEFAULT_APPLICATION = getSmsDefaultApplication();
        public static final String LAUNCHER_TASKBAR_EDUCATION_SHOWING = getLauncherTaskbarEducationShowing();
        public static final String NAV_BAR_KIDS_MODE = getNavBarKidsMode();
        public static final String NAV_BAR_FORCE_VISIBLE = getNavBarForceVisible();
        public static final String ONE_HANDED_MODE_ENABLED = getOneHandedModeEnabled();
        public static final String NUM_ROTATION_SUGGESTIONS_ACCEPTED = getNumRotationSuggestionsAccepted();
        public static final String ONE_HANDED_MODE_ACTIVATED = getOneHandedModeActivated();

        public static int getIntForUser(ContentResolver resolver, String name, int userHandle) throws Settings.SettingNotFoundException {
            return Settings.Secure.getIntForUser(resolver, name, userHandle);
        }

        public static int getIntForUser(ContentResolver cr, String name, int def, int userHandle) {
            return Settings.Secure.getIntForUser(cr, name, def, userHandle);
        }

        public static boolean putStringForUser(ContentResolver cr, String name, String value, int userHandle) {
            return Settings.Secure.putStringForUser(cr, name, value, userHandle);
        }

        public static String getStringForUser(ContentResolver resolver, String name, int userHandle) {
            return Settings.Secure.getStringForUser(resolver, name, userHandle);
        }

        public static boolean putIntForUser(ContentResolver cr, String name, int value, int userHandle) {
            return Settings.Secure.putIntForUser(cr, name, value, userHandle);
        }

        private static int getLocationChangerSystemSettings() {
            return 1;
        }

        private static String getLocationChanger() {
            return "location_changer";
        }

        private static String getAccessibilityDisplayMagnificationEnabled() {
            return "accessibility_display_magnification_enabled";
        }

        private static String getManagedProvisioningDpcDownloaded() {
            return "managed_provisioning_dpc_downloaded";
        }

        private static String getUserSetupComplete() {
            return "user_setup_complete";
        }

        private static String getDozeAlwaysOn() {
            return "doze_always_on";
        }

        private static String getSmsDefaultApplication() {
            return "sms_default_application";
        }

        private static String getLauncherTaskbarEducationShowing() {
            return "launcher_taskbar_education_showing";
        }

        private static String getNavBarKidsMode() {
            return "nav_bar_kids_mode";
        }

        private static String getNavBarForceVisible() {
            return "nav_bar_force_visible";
        }

        private static String getOneHandedModeEnabled() {
            return "one_handed_mode_enabled";
        }

        private static String getNumRotationSuggestionsAccepted() {
            return "num_rotation_suggestions_accepted";
        }

        private static String getOneHandedModeActivated() {
            return "one_handed_mode_activated";
        }

        public static long getLongForUser(ContentResolver cr, String name, long def, int userHandle) {
            return Settings.Secure.getLongForUser(cr, name, def, userHandle);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class System {
        public static final String LOCK_TO_APP_ENABLED = getLockToAppEnabled();

        public static int getIntForUser(ContentResolver cr, String name, int def, int userHandle) {
            return Settings.System.getIntForUser(cr, name, def, userHandle);
        }

        public static int getIntForUser(ContentResolver cr, String name, int userHandle) throws Settings.SettingNotFoundException {
            return Settings.System.getIntForUser(cr, name, userHandle);
        }

        public static boolean putIntForUser(ContentResolver cr, String name, int value, int userHandle) {
            return Settings.System.putIntForUser(cr, name, value, userHandle);
        }

        public static String getStringForUser(ContentResolver resolver, String name, int userHandle) {
            return Settings.System.getStringForUser(resolver, name, userHandle);
        }

        public static boolean putStringForUser(ContentResolver resolver, String name, String value, int userHandle) {
            return Settings.System.putStringForUser(resolver, name, value, userHandle);
        }

        private static String getLockToAppEnabled() {
            return "lock_to_app_enabled";
        }

        public static long getLongForUser(ContentResolver cr, String name, long def, int userHandle) {
            return Settings.System.getLongForUser(cr, name, def, userHandle);
        }
    }
}
