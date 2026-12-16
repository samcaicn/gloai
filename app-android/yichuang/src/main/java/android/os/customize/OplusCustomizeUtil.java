package android.os.customize;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusCustomizeUtil {
    public static final String ADD_POWER_SAVING_HIDDEN_PACKAGE = "ADD_POWER_SAVING_HIDDEN_PACKAGE";
    public static final int ADD_RECORDING_GREEN_DOT_HIDE_PKGS = 18009;
    public static final String APP_COMPAT_MODE = "APP_COMPAT_MODE";
    public static final String APP_PINNING_DISABLED_STATUS = "APP_PINNING_DISABLED_STATUS";
    public static final String APP_REFRESH_RATE = "APP_REFRESH_RATE";
    public static final String APP_REFRESH_RATE_FORCE = "APP_REFRESH_RATE_FORCE";
    public static final String AUTO_BRIGHTNESS_FORCE_MODE = "AUTO_BRIGHTNESS_FORCE_MODE";
    public static final String AUTO_BRIGHTNESS_SWITCH_STATUS = "AUTO_BRIGHTNESS_SWITCH_STATUS";
    public static final String BT_CONNECTABLE_DISABLED = "BT_CONNECTABLE_DISABLED";
    public static final String DISABLED_STATUS = "DISABLED_STATUS";
    public static final int DISABLE_WIFI_SAR = 18004;
    public static final String FLASHBACK_PUBLIC_CHECKSERVER = "FLASHBACK_PUBLIC_CHECKSERVER";
    public static final int FORCE_STOP_PACKAGE = 10000;
    public static final int GET_MIC_PERMISSION_POLICY = 18012;
    public static final String GET_POWER_SAVING_HIDDEN_PACKAGE = "GET_POWER_SAVING_HIDDEN_PACKAGE";
    public static final int GET_RECORDING_GREEN_DOT_HIDE_PKGS = 18010;
    public static final int GET_SAVED_WLAN_POLICY = 18022;
    public static final int GET_TOP_APP_PACKAGE_NAME = 10001;
    public static final int GET_WIFI_SAR_PWR_DBM = 18000;
    public static final int GET_WIFI_SAR_PWR_MW = 18002;
    public static final int GET_WLAN_SCAN_POLICY = 18024;
    public static final String HANDLE_CMD_RESULT = "HANDLE_CMD_RESULT";
    public static final int IS_APP_PINNING_DISABLED = 21001;
    public static final int IS_AUTO_BRIGHTNESS_DISABLED = 18020;
    public static final int IS_BT_CONNECTABLE_DISABLED = 18006;
    public static final int IS_FLASHBACK_PUBLIC_CHECKSERVER = 20000;
    public static final int IS_FORCE_SCREEN_REFRESH_RATE = 13001;
    public static final int IS_LOCATION_BT_SCANNING_DISABLED = 18008;
    public static final int IS_LOCATION_WLAN_SCANNING_DISABLED = 11008;
    public static final int IS_MULTIUSER_DISABLED = 21003;
    public static final int IS_NO_DISTURB_DISABLED = 21007;
    public static final int IS_TIMER_ON_OFF_DISABLED = 21005;
    public static final int IS_USER_PROFILES_DISABLED = 11001;
    public static final int IS_WLAN_PROXY_DISABLED = 11006;
    private static final String KEY_COMMON_CUSTOMIZE_CACHE = "sys.cache.common_customize_cache";
    public static final String LOCATION_BT_SCANNING_DISABLED = "LOCATION_BT_SCANNING_DISABLED";
    public static final String LOCATION_WLAN_SCANNING_DISABLED = "LOCATION_WLAN_SCANNING_DISABLED";
    public static final String MIC_PERMISSION_POLICY = "MIC_PERMISSION_POLICY";
    public static final int MMS_SEND_RECEIVE_DISABLE = 18016;
    public static final int MOBILE_COMMON_SETTINGS = 18017;
    public static final String MOBILE_COMMON_SETTINGS_BUSINESS = "BUSINESS";
    public static final String MOBILE_COMMON_SETTINGS_SETTING = "SETTING";
    public static final int MOBILE_DATA_MODE = 18013;
    public static final String MOBILE_DATA_MODE_RESULT = "DATA_MODE";
    public static final String MULTIUSER_DISABLED_STATUS = "MULTIUSER_DISABLED_STATUS";
    public static final String NO_DISTURB_DISABLED_STATUS = "NO_DISTURB_DISABLED_STATUS";
    public static final String PACKAGE_NAME = "PACKAGE_NAME";
    public static final String PACKAGE_NAMES = "PACKAGE_NAMES";
    public static final String RECORDING_GREEN_DOT_HIDE_PKGS = "RECORDING_GREEN_DOT_HIDE_PKGS";
    public static final String REMOVE_POWER_SAVING_HIDDEN_PACKAGE = "REMOVE_POWER_SAVING_HIDDEN_PACKAGE";
    public static final int REMOVE_WLAN_AP_CLIENT_WHITELIST = 11003;
    public static final String SAVED_WLAN_POLICY = "SAVED_WLAN_POLICY";
    public static final String SCREEN_REFRESH_RATE = "SCREEN_REFRESH_RATE";
    public static final String SCREEN_REFRESH_RATE_FORCE_MODE = "SCREEN_REFRESH_RATE_FORCE_MODE";
    public static final int SET_ADD_POWER_SAVING_HIDDEN_PACKAGE = 16000;
    public static final int SET_APP_COMPAT_MODE = 10002;
    public static final int SET_APP_PINNING_DISABLED = 21000;
    public static final int SET_AUTO_BRIGHTNESS_FORCE_MODE = 18019;
    public static final int SET_BT_CONNECTABLE_DISABLED = 18005;
    public static final int SET_FORCE_APP_REFRESH_RATE = 13002;
    public static final int SET_FORCE_SCREEN_REFRESH_RATE = 13000;
    public static final int SET_GET_POWER_SAVING_HIDDEN_PACKAGE = 16002;
    public static final int SET_LOCATION_BT_SCANNING_DISABLED = 18007;
    public static final int SET_LOCATION_WLAN_SCANNING_DISABLED = 11007;
    public static final int SET_MIC_PERMISSION_POLICY = 18011;
    public static final int SET_MULTIUSER_DISABLED = 21002;
    public static final int SET_NO_DISTURB_DISABLED = 21006;
    public static final int SET_REMOVE_POWER_SAVING_HIDDEN_PACKAGE = 16001;
    public static final int SET_SAVED_WLAN_POLICY = 18021;
    public static final int SET_TIMER_ON_OFF_DISABLED = 21004;
    public static final int SET_USER_PROFILES_DISABLED = 11000;
    public static final int SET_WIFI_SAR_PWR_DBM = 18001;
    public static final int SET_WIFI_SAR_PWR_MW = 18003;
    public static final int SET_WLAN_AP_CLIENT_CONTROL_BY_USER = 11004;
    public static final int SET_WLAN_AP_CLIENT_WHITELIST = 11002;
    public static final int SET_WLAN_PROXY_DISABLED = 11005;
    public static final int SET_WLAN_SCAN_POLICY = 18023;
    public static final int SLOT1_DATA_CONNECTIVITY_DISABLE = 18014;
    public static final int SLOT2_DATA_CONNECTIVITY_DISABLE = 18015;
    public static final int SLOT_DISABLED = 17000;
    public static final String SLOT_ID = "SLOT_ID";
    public static final int SMS_RECEIVE_DISABLED = 18018;
    public static final String TIMER_ON_OFF_DISABLED_STATUS = "TIMER_ON_OFF_DISABLED_STATUS";
    public static final String WIFI_DBM = "WIFI_DBM";
    public static final String WIFI_MW = "WIFI_MW";
    public static final String WLAN_AP_CLIENT_CONTROL_BY_USER = "WLAN_AP_CLIENT_CONTROL_BY_USER";
    public static final String WLAN_AP_CLIENT_WHITELIST = "WLAN_AP_CLIENT_WHITELIST";
    public static final String WLAN_PROXY_DISABLED = "WLAN_PROXY_DISABLED";
    public static final String WLAN_SCAN_POLICY = "WLAN_SCAN_POLICY";

    public static String cmdToCacheName(int cmd) {
        String valueOf;
        StringBuilder append = new StringBuilder().append(KEY_COMMON_CUSTOMIZE_CACHE);
        switch (cmd) {
            case 11000:
            case 11001:
                valueOf = String.valueOf(11001);
                break;
            case 11005:
            case 11006:
                valueOf = String.valueOf(11006);
                break;
            case 11007:
            case 11008:
                valueOf = String.valueOf(11008);
                break;
            case 18000:
            case 18001:
                valueOf = String.valueOf(18000);
                break;
            case 18002:
            case 18003:
                valueOf = String.valueOf(18002);
                break;
            case 18005:
            case 18006:
                valueOf = String.valueOf(18006);
                break;
            case 18007:
            case 18008:
                valueOf = String.valueOf(18008);
                break;
            case ADD_RECORDING_GREEN_DOT_HIDE_PKGS /* 18009 */:
            case GET_RECORDING_GREEN_DOT_HIDE_PKGS /* 18010 */:
                valueOf = String.valueOf(GET_RECORDING_GREEN_DOT_HIDE_PKGS);
                break;
            case SET_MIC_PERMISSION_POLICY /* 18011 */:
            case GET_MIC_PERMISSION_POLICY /* 18012 */:
                valueOf = String.valueOf(GET_MIC_PERMISSION_POLICY);
                break;
            default:
                valueOf = String.valueOf(cmd);
                break;
        }
        return append.append(valueOf).toString();
    }
}
