package com.yunke.lib_common.livedata;
public final class EventConstant {
    public static final String EVENT_APP_UPGRADE_AVAILABLE = "event_app_upgrade_available";
    public static final String EVENT_BACKCHANNEL_SOURCE_UPDATED = "event_backchannel_source_updated";
    public static final String EVENT_BAIRONG_JOIN_PREPARING = "event_bairong_join_preparing";
    public static final String EVENT_BROADCAST_ADD_CUSTOMER = "event_broadcast_add_customer";
    public static final String EVENT_BROADCAST_DELETE_CUSTOMER = "event_broadcast_delete_customer";
    public static final String EVENT_CALL_END = "event_call_end";
    public static final String EVENT_CALL_PHONE = "event_call_phone";
    public static final String EVENT_CHECK_ACCOUNT = "event_check_account";
    public static final String EVENT_CLUE_FLOW_SEA = "event_clue_flow_sea";
    public static final String EVENT_CLUE_FLOW_USER = "event_clue_flow_user";
    public static final String EVENT_CLUE_FLOW_USER_IDS = "event_clue_flow_user_ids";
    public static final String EVENT_COSTOMER_LIST = "event_costomer_list";
    public static final String EVENT_CUSTOM_TASK_RESULT = "event_custom_task_result";
    public static final String EVENT_DEVICE_MODE_CHANGED = "event_device_mode_changed";
    public static final String EVENT_DIAL_COUNTDOWN_TICK = "event_dial_countdown_tick";
    public static final String EVENT_DIAL_FETCH_RESULT = "event_dial_fetch_result";
    public static final String EVENT_DOUDOU_CLONE_SUCCESS = "event_doudou_clone_success";
    public static final String EVENT_ENTER_TAKEOVER_TIME = "event_enter_takeover_time";
    public static final String EVENT_GET_SUB_TASK_STATUS = "event_get_sub_task_status";
    public static final String EVENT_GET_UNCALL_LIST = "event_get_uncall_list";
    public static final String EVENT_GLM = "event_glm";
    public static final String EVENT_IDLE_ANALYZE_INCOMPLETE_EXIT = "event_idle_analyze_incomplete_exit";
    public static final String EVENT_IMPORT_FILE_RESULT = "event_import_file_result";
    public static final String EVENT_IMPORT_SCRIPT = "event_import_script";
    public static final String EVENT_KHB_BIND_INVALID = "event_khb_bind_invalid";
    public static final String EVENT_LOGIN_INFO_READY = "event_login_info_ready";
    public static final String EVENT_LOGOUT = "event_logout";
    public static final String EVENT_MAIN_TAB = "event_main_tab";
    public static final String EVENT_NOT_IN_TAKEOVER_TIME_TIP = "event_not_in_takeover_time_tip";
    public static final String EVENT_OWNER_TYPE = "event_owner_type";
    public static final String EVENT_PAUSE_TASK = "event_pause_task";
    public static final String EVENT_PAY_SUCCESS = "event_pay_success";
    public static final String EVENT_PHONE_INFO = "event_phone_info";
    public static final String EVENT_PHONE_LIST = "event_phone_list";
    public static final String EVENT_PRECISE_CLUE_TASK = "event_precise_clue_task";
    public static final String EVENT_PROMPT_TO_SCRIPT = "event_prompt_to_script";
    public static final String EVENT_RECHARGE_PAY_SUCCESS = "event_recharge_pay_success";
    public static final String EVENT_REFRESH_MODEL_LIST = "event_refresh_model_list";
    public static final String EVENT_REFRESH_SCRIPT_LIST = "event_refresh_script_list";
    public static final String EVENT_REFRESH_TASK_DETAIL_LIST = "event_refresh_task_detail_list";
    public static final String EVENT_REFRESH_TASK_LIST = "event_refresh_task_list";
    public static final String EVENT_SAVE_PROMPT = "event_save_prompt";
    public static final String EVENT_SELECT_PERSONNEL = "event_select_personnel";
    public static final String EVENT_SHOW_WX_QUEUE = "event_show_wx_queue";
    public static final String EVENT_SIP_ACCOUNT_CHANGED = "event_sip_account_changed";
    public static final String EVENT_SIP_MODE_CHANGED = "event_sip_mode_changed";
    public static final String EVENT_SOUND_CLONING = "event_sound_cloning";
    public static final String EVENT_START_TASK_CALL = "event_start_task_call";
    public static final String EVENT_STOP_CALL = "event_stop_call";
    public static final String EVENT_STOP_TASK_CALL = "event_stop_task_call";
    public static final String EVENT_TOKEN_ERROR = "EVENT_TOKEN_ERROR";
    public static final String EVENT_UPDATE_DOUBAO_VOICE = "event_update_doubao_voice";
    public static final String EVENT_UPDATE_HANGUP_TASK_CONFIG = "event_update_hangup_task_config";
    public static final String EVENT_UPDATE_LOCAL_VOICE = "event_update_local_voice";
    public static final String EVENT_UPDATE_NAME = "event_update_name";
    public static final String EVENT_UPDATE_SPEECH_STYLE = "event_update_speech_style";
    public static final String EVENT_UPDATE_TAKEOVER_BANNER = "event_update_takeover_banner";
    public static final String EVENT_UPDATE_USER = "event_update_user";
    public static final String EVENT_UPDATE_XIAOMI_VOICE = "event_update_xiaomi_voice";
    public static final String EVENT_UPDATE_XIAOOU_VOICE = "event_update_xiaoou_voice";
    public static final String EVENT_UPDATE_XIAOTIAN_VOICE = "event_update_xiaotian_voice";
    public static final String EVENT_WINDOW_GET_TASK = "event_window_get_task";
    public static final com.yunke.lib_common.livedata.EventConstant INSTANCE;

    static EventConstant()
    {
        com.yunke.lib_common.livedata.EventConstant.INSTANCE = new com.yunke.lib_common.livedata.EventConstant();
        return;
    }

    private EventConstant()
    {
        return;
    }
}
