package android.telephony;

import android.os.PersistableBundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface ICarrierConfigManagerExt {
    public static final String KEY_CALL_PRESENTATION_MAPPING_STRING_ARRAY = "call_presentation_mapping_string_array";
    public static final String KEY_CARRIER_CUSTOMIZED_ESM_CONFIG = "carrier_oplus_esm_reject";
    public static final String KEY_CARRIER_CUSTOMIZED_NRICON_CONFIG = "carrier_customized_nricon_config";
    public static final String KEY_CARRIER_SA_BACKOFF = "carrier_sa_backoff";
    public static final String KEY_CARRIER_SHOW_IMS_CONFERENCE_LIST_WITHOUT_CEP_CONFIG = "carrier_show_ims_conference_list_without_cep_config";
    public static final String KEY_CARRIER_SUPPORT_BWP = "carrier_support_bwp";
    public static final String KEY_CARRIER_SUPPORT_NRCA = "carrier_support_nrca";
    public static final String KEY_CARRIER_VONR_BACKOFF = "carrier_vonr_backoff";
    public static final String KEY_CS_SMS_IN_CIWLAN_ONLY_MODE = "cs_sms_in_ciwlan_only_mode";
    public static final String KEY_DISABLE_SA_TIMER = "carrier_diasble_sa_timer";
    public static final String KEY_DISABLE_VONR_TIMER = "carrier_diasble_vonr_timer";
    public static final String KEY_DOMESTIC_ROAMING_ENABLED_ONLY_BY_MOBILE_DATA_SETTING = "mtk_domestic_roaming_enabled_only_by_mobile_data_setting";
    public static final String KEY_DOMESTIC_ROAMING_ENABLED_ONLY_BY_MOBILE_DATA_SETTING_CHECK_NW_PLMN = "mtk_domestic_roaming_enabled_only_by_mobile_data_setting_check_nw_plmn";
    public static final String KEY_DPM_FD_DELAY_IDLE_TIME = "dpmFdDelayIdleTime";
    public static final String KEY_DPM_FD_SCREEN_OFF_IDLE_TIME = "dpmFdmScreenOffIdleTime";
    public static final String KEY_DPM_FD_SCREEN_ON_IDLE_TIME = "dpmFdScreenOnIdleTime";
    public static final String KEY_DPM_FD_TETHERING_IDLE_TIME = "dpmFdTetheringIdleTime";
    public static final String KEY_ERLVT_MT_OFF = "config_oplus_erlvt_mt_off_bool";
    public static final String KEY_FORCE_BUILD_MMS_OVER_WIFI_APNS = "force_build_mms_over_wifi_apns";
    public static final String KEY_FR1_SIG_INT_ARRAY = "carrier_volte_fr1_int_array";
    public static final String KEY_FR1_SWITCH_BOOL = "carrier_volte_fr1_bool";
    public static final String KEY_HANDLE_EUISINFO_AFTER_ACTIVE = "carrier_config_handle_euisinfo_after_active_bool";
    public static final String KEY_INTL_ROAMING_ENABLED_ONLY_BY_ROAMING_DATA_SETTING = "mtk_intl_roaming_enabled_only_by_roaming_data_setting";
    public static final String KEY_SA_CALL_FAIL_THRESHOLD = "carrier_sa_call_fail_threshold";
    public static final String KEY_SUPPORT_1X_INCALL_MMI = "support_1x_incall_mmi";
    public static final String KEY_UNIQUE_SETTINGS_FOR_DOMESTIC_AND_INTL_ROAMING = "mtk_unique_settings_for_domestic_and_intl_roaming";
    public static final String KEY_VONR_CALL_FAIL_THRESHOLD = "carrier_vonr_call_fail_threshold";
    public static final String KEY_WFC_DISABLE_NRSA_CONFIG = "wfc_disable_nrsa_config";
    public static final String MTK_KEY_CARRIER_VOLTE_IOT_FIREWALL_BOOL = "mtk_volte_iot_firewall_enable_bool";
    public static final String MTK_KEY_DATA_FDN_SUPPORTED_BOOL = "mtk_data_fdn_supported_bool";
    public static final String MTK_KEY_HANDLE_DIALING_DATA_DURING_CALL_BOOL = "mtk_handle_dialing_data_during_call_bool";
    public static final String MTK_KEY_SKIP_DATA_STALL_APN_LIST_STRINGS = "mtk_skip_data_stall_apn_list_strings";
    public static final String MTK_KEY_SKIP_ROAMING_DATA_ON_IWLAN_APN_TYPES_INT_ARRAY = "mtk_skip_roaming_data_on_iwlan_apn_types_int_array";
    public static final String MTK_KEY_TEST_SIM_MTU_VALUE_INT = "mtk_test_sim_mtu_value_int";
    public static final String OPLUS_DUAL_LTE_AVAILABLE = "config_oplus_dual_lte_available_bool";
    public static final String OPLUS_KEY_CFU_ENABLED_BOOL = "oplus_cfu_enabled_bool";

    default void putDefault(PersistableBundle defaults) {
    }
}
