package com.oplus.android.internal.util;

import android.util.StatsEvent;
import android.util.StatsLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public final class OplusFrameworkStatsLog {
    public static final byte ANNOTATION_ID_DEFAULT_STATE = 6;
    public static final byte ANNOTATION_ID_EXCLUSIVE_STATE = 4;
    public static final byte ANNOTATION_ID_IS_UID = 1;
    public static final byte ANNOTATION_ID_PRIMARY_FIELD = 3;
    public static final byte ANNOTATION_ID_PRIMARY_FIELD_FIRST_UID = 5;
    public static final byte ANNOTATION_ID_STATE_NESTED = 8;
    public static final byte ANNOTATION_ID_TRIGGER_STATE_RESET = 7;
    public static final byte ANNOTATION_ID_TRUNCATE_TIMESTAMP = 2;
    public static final int APP_BREADCRUMB_REPORTED = 47;
    public static final int APP_BREADCRUMB_REPORTED__STATE__START = 3;
    public static final int APP_BREADCRUMB_REPORTED__STATE__STOP = 2;
    public static final int APP_BREADCRUMB_REPORTED__STATE__UNKNOWN = 0;
    public static final int APP_BREADCRUMB_REPORTED__STATE__UNSPECIFIED = 1;
    public static final int BG_APP_COUNT_REPORTED = 100178;
    public static final int BIND_SERVICE_RESPOND_REPORTED = 100183;
    public static final int BIND_SERVICE_RESPOND_REPORTED__PROC_START_TYPE__PROCESS_START_TYPE_COLD = 3;
    public static final int BIND_SERVICE_RESPOND_REPORTED__PROC_START_TYPE__PROCESS_START_TYPE_HOT = 2;
    public static final int BIND_SERVICE_RESPOND_REPORTED__PROC_START_TYPE__PROCESS_START_TYPE_UNKNOWN = 0;
    public static final int BIND_SERVICE_RESPOND_REPORTED__PROC_START_TYPE__PROCESS_START_TYPE_WARM = 1;
    public static final int BLKSHED_STATS = 150142;
    public static final int BROADCAST_DELIVER_REPORTED = 100186;
    public static final int BROADCAST_DELIVER_REPORTED__PROC_START_TYPE__PROCESS_START_TYPE_COLD = 3;
    public static final int BROADCAST_DELIVER_REPORTED__PROC_START_TYPE__PROCESS_START_TYPE_HOT = 2;
    public static final int BROADCAST_DELIVER_REPORTED__PROC_START_TYPE__PROCESS_START_TYPE_UNKNOWN = 0;
    public static final int BROADCAST_DELIVER_REPORTED__PROC_START_TYPE__PROCESS_START_TYPE_WARM = 1;
    public static final int BROADCAST_ENQUEUE_REPORTED = 100185;
    public static final int DEFRAG_STATS = 150004;
    public static final int FASTDISCARD_STATS = 150001;
    public static final int FILEMONITOR_STATS = 150115;
    public static final int FSCK_STATS = 150003;
    public static final int GENERAL_FAULT = 101000;
    public static final int GFX_SCENE_LATENCY_REPORTED = 100180;
    public static final int LAUNCHER_CLICK_NO_RESP_FAULT = 101001;
    public static final int LAUNCHER_SWIPEUP_NO_RESPON_FAULT = 101002;
    public static final int MEMORY_LEAK_EVENT = 101071;
    public static final int MEMORY_LEAK_EVENT__ACTION__ADD = 1;
    public static final int MEMORY_LEAK_EVENT__ACTION__REMOVE = 3;
    public static final int MEMORY_LEAK_EVENT__ACTION__UPDATE = 2;
    public static final int MEMORY_LEAK_EVENT__EVENT_TYPE__ATHENA_FORCEKILL_TIP = 4;
    public static final int MEMORY_LEAK_EVENT__EVENT_TYPE__KERNEL_LEAK = 3;
    public static final int MEMORY_LEAK_EVENT__EVENT_TYPE__LMKD_FORCEKILL_TIP = 5;
    public static final int MEMORY_LEAK_EVENT__EVENT_TYPE__PACKAGE_LEAK = 2;
    public static final int MEMORY_LEAK_EVENT__EVENT_TYPE__PROCESS_LEAK = 1;
    public static final int MEMORY_LEAK_EVENT__LEAK_TYPE__ASHMEM_LIMIT = 5;
    public static final int MEMORY_LEAK_EVENT__LEAK_TYPE__DALVIK_LIMIT = 6;
    public static final int MEMORY_LEAK_EVENT__LEAK_TYPE__GPU_LIMIT = 4;
    public static final int MEMORY_LEAK_EVENT__LEAK_TYPE__ION_LIMIT = 3;
    public static final int MEMORY_LEAK_EVENT__LEAK_TYPE__KERNEL_KMALLOC_LIMIT = 10;
    public static final int MEMORY_LEAK_EVENT__LEAK_TYPE__KERNEL_STACK_LIMIT = 8;
    public static final int MEMORY_LEAK_EVENT__LEAK_TYPE__KERNEL_SUNRECLAIM_LIMIT = 9;
    public static final int MEMORY_LEAK_EVENT__LEAK_TYPE__KERNEL_UNACCOUNT_LIMIT = 12;
    public static final int MEMORY_LEAK_EVENT__LEAK_TYPE__KERNEL_VMALLOC_LIMIT = 11;
    public static final int MEMORY_LEAK_EVENT__LEAK_TYPE__PSS_LIMIT = 2;
    public static final int MEMORY_LEAK_EVENT__LEAK_TYPE__RSS_TREND = 1;
    public static final int MEMORY_LEAK_EVENT__LEAK_TYPE__VSS32_LIMIT = 7;
    public static final int OPLUS_ACTIVE_WAKEUP_SOURCE = 150020;
    public static final int OPLUS_AFTER_UNLOCK_REPORTED = 100006;
    public static final int OPLUS_ALLOCSTALL_UX = 150113;
    public static final int OPLUS_ALLOC_WAIT = 150103;
    public static final int OPLUS_AMBIENT_TEMPERATURE = 150127;
    public static final int OPLUS_AMBIENT_TEMPERATURE_CHANGED = 100081;
    public static final int OPLUS_ANIMATION_JANK_REPORTED = 100025;
    public static final int OPLUS_ANTI_DETERIORATION_REPORTED = 100071;
    public static final int OPLUS_ANTUTU_FINSH_DATA_COLLECTION = 100174;
    public static final int OPLUS_APP_ALARM_APPLY = 100059;
    public static final int OPLUS_APP_SWITCH_PKG = 100198;
    public static final int OPLUS_AP_WAKEUP_INFO = 100060;
    public static final int OPLUS_AUDIO_PA_POWER = 150112;
    public static final int OPLUS_AUDIO_SESSION_ID = 100015;
    public static final int OPLUS_BARRIER_TIMEOUT_ATOM_FAULT = 101361;
    public static final int OPLUS_BATTERY_CAPACITY_LOSS_RATIO = 150138;
    public static final int OPLUS_BATTERY_CURRENT_NOW = 150011;
    public static final int OPLUS_BATTERY_CYCLE_COUNT = 150009;
    public static final int OPLUS_BATTERY_DOD = 150006;
    public static final int OPLUS_BATTERY_FULL_CHARGED_CAPACITY = 150022;
    public static final int OPLUS_BATTERY_HEALTH = 150008;
    public static final int OPLUS_BATTERY_LEVEL = 150005;
    public static final int OPLUS_BATTERY_PASSED_CHG = 150025;
    public static final int OPLUS_BATTERY_PCHG_RESET_COUNT = 150026;
    public static final int OPLUS_BATTERY_TEMPERATURE = 150030;
    public static final int OPLUS_BATTERY_VOLTAGE_NOW = 150010;
    public static final int OPLUS_BINDER_STATS_INFO_REPORTED = 100068;
    public static final int OPLUS_BITMAP_COMPRESS_JANK_REPORTED = 100030;
    public static final int OPLUS_BLOCKED_MSG_REPORTED = 100004;
    public static final int OPLUS_BOARD_TEMPERATURE = 150128;
    public static final int OPLUS_BOARD_TEMPERATURE_CHANGED = 100080;
    public static final int OPLUS_BUFFERQUEUE_INFO = 100201;
    public static final int OPLUS_CAMERA_ACTION_INFO = 100066;
    public static final int OPLUS_CAMERA_AEDARK_MSG = 101151;
    public static final int OPLUS_CAMERA_EXCEPTION_MSG = 101147;
    public static final int OPLUS_CAMERA_FRAMESELETIMEOUT_MSG = 101149;
    public static final int OPLUS_CAMERA_LAUNCH_JANK_REPORTED = 100046;
    public static final int OPLUS_CAMERA_PHOTO_THUMBNAIL_JANK_REPORTED = 100065;
    public static final int OPLUS_CAMERA_PHOTO_TIME_JANK_REPORTED = 100064;
    public static final int OPLUS_CAMERA_REQTIMEOUT_MSG = 101150;
    public static final int OPLUS_CAMERA_SKIP_JANK_REPORTED = 100063;
    public static final int OPLUS_CAMERA_SOFTIMEOUT_MSG = 101148;
    public static final int OPLUS_CAMERA_SWITCH_LENS_JANK_REPORTED = 100061;
    public static final int OPLUS_CAMERA_SWITCH_MODEL_JANK_REPORTED = 100062;
    public static final int OPLUS_CHARGE_STATE = 150007;
    public static final int OPLUS_CHARGING_STATE = 150124;
    public static final int OPLUS_COLORX_DAPR_REPORTED = 100131;
    public static final int OPLUS_COLORX_EDR_REPORTED = 100132;
    public static final int OPLUS_COLORX_ROR_REPORTED = 100133;
    public static final int OPLUS_COMMON_DATA_REPORTED = 100103;
    public static final int OPLUS_COMMON_DATA_REPORTED__TYPE__NO_WINDOW_REASON = 2;
    public static final int OPLUS_COMMON_DATA_REPORTED__TYPE__TRANSITION_COST_INFO = 3;
    public static final int OPLUS_COMMON_DATA_REPORTED__TYPE__WMS_FPS_CHANGE = 1;
    public static final int OPLUS_CPU_HIGH_LOAD = 100104;
    public static final int OPLUS_CPU_IDLE = 150121;
    public static final int OPLUS_CPU_LEAKAGE_INFO = 150018;
    public static final int OPLUS_CPU_LOAD_REPORTED = 100094;
    public static final int OPLUS_CPU_TEMPERATURE = 150031;
    public static final int OPLUS_CPU_TIME_PER_TGID = 150130;
    public static final int OPLUS_CPU_TOP_TASK = 150122;
    public static final int OPLUS_DCS_FILE_STATE_MSG = 100152;
    public static final int OPLUS_DCS_FILE_STATE_MSG__FILE_STATE__COMPLETE = 1;
    public static final int OPLUS_DCS_FILE_STATE_MSG__FILE_STATE__DELETED = 4;
    public static final int OPLUS_DCS_FILE_STATE_MSG__FILE_STATE__INCOMPLETE = 0;
    public static final int OPLUS_DCS_FILE_STATE_MSG__FILE_STATE__UPLOAD = 2;
    public static final int OPLUS_DCS_FILE_STATE_MSG__FILE_STATE__UPLOAD_COMPLETE = 3;
    public static final int OPLUS_DDR_FREQ_TIME_INFO = 150027;
    public static final int OPLUS_DDR_LPM_STATS = 150013;
    public static final int OPLUS_DECODE_BITMAP_JANK_REPORTED = 100029;
    public static final int OPLUS_DETECTED_BLANK_SCREEN = 101108;
    public static final int OPLUS_DEX2OAT_INFO = 100089;
    public static final int OPLUS_DFT_TRIGGER_EVENT = 100192;
    public static final int OPLUS_DFT_TRIGGER_EVENT__ACTION__ACTION_UNKNOWN = 0;
    public static final int OPLUS_DFT_TRIGGER_EVENT__ACTION__LOG_CATCH = 1;
    public static final int OPLUS_DFT_TRIGGER_EVENT__ACTION__LOG_COMPRESS = 3;
    public static final int OPLUS_DFT_TRIGGER_EVENT__ACTION__LOG_COPY = 2;
    public static final int OPLUS_DFT_TRIGGER_EVENT__ACTION__LOG_DUMPSYS = 5;
    public static final int OPLUS_DFT_TRIGGER_EVENT__ACTION__LOG_UPLOAD = 4;
    public static final int OPLUS_DFT_TRIGGER_EVENT__SCENE__BUSINESS_AUTO_TYPE = 1;
    public static final int OPLUS_DFT_TRIGGER_EVENT__SCENE__CRASH_BOX = 3;
    public static final int OPLUS_DFT_TRIGGER_EVENT__SCENE__SCENE_UNKNOWN = 0;
    public static final int OPLUS_DFT_TRIGGER_EVENT__SCENE__USER_MANU_TYPE = 2;
    public static final int OPLUS_DFT_TRIGGER_EVENT__STATE__START = 1;
    public static final int OPLUS_DFT_TRIGGER_EVENT__STATE__STATE_UNKNOWN = 0;
    public static final int OPLUS_DFT_TRIGGER_EVENT__STATE__STOP = 2;
    public static final int OPLUS_DISPATCHER_SENSOR_EVENT = 100038;
    public static final int OPLUS_DISPATCHER_SENSOR_LEVEL = 100039;
    public static final int OPLUS_DISPLAYED_RGB_HISTOGRAM = 150014;
    public static final int OPLUS_DISPLAY_DEVICE_INFO = 150015;
    public static final int OPLUS_DISPLAY_EXCEPTION = 100138;
    public static final int OPLUS_DISPLAY_HBM_STATE_CHANGED = 100057;
    public static final int OPLUS_DISPLAY_HBM_STATE_CHANGED__STATE__HBM_OFF = 1;
    public static final int OPLUS_DISPLAY_HBM_STATE_CHANGED__STATE__HBM_ON_HDR = 2;
    public static final int OPLUS_DISPLAY_HBM_STATE_CHANGED__STATE__HBM_ON_SUNLIGHT = 3;
    public static final int OPLUS_DISPLAY_HBM_STATE_CHANGED__STATE__HBM_UNKNOWN = 0;
    public static final int OPLUS_EXIT_GARAGE_STATUS_CHANGED = 100217;
    public static final int OPLUS_F2FS_INFO = 150108;
    public static final int OPLUS_FINGERPRINT_UNLOCK_REPORTED = 100067;
    public static final int OPLUS_FOCUS_CHANGED = 100097;
    public static final int OPLUS_FOREGROUND_APP = 100041;
    public static final int OPLUS_FPSGO_MODE_REPORTED = 100128;
    public static final int OPLUS_FPSGO_STRATEGY_REPORTED = 100127;
    public static final int OPLUS_FRAMEWORK_TIME_CONSUMING_REPORTED = 100191;
    public static final int OPLUS_FRAMEWORK_TIME_CONSUMING_REPORTED__TYPE__WMS_FROZEN = 1;
    public static final int OPLUS_FREEZE_INFO = 100036;
    public static final int OPLUS_FREEZE_INFO__ACTION__FREEZE_EVENT_ID = 1;
    public static final int OPLUS_FREEZE_INFO__ACTION__IMPORTANT_EVENT_ID = 3;
    public static final int OPLUS_FREEZE_INFO__ACTION__UNFREEZE_EVENT_ID = 2;
    public static final int OPLUS_FREEZE_INFO__ACTION__UNKNOWN_ID = 0;
    public static final int OPLUS_FRTC_EXCEPTION_MONITORED = 100170;
    public static final int OPLUS_FRTC_POWER_MONITORED = 100171;
    public static final int OPLUS_FS_INFO = 150107;
    public static final int OPLUS_FS_TRIM_REPORTED = 100072;
    public static final int OPLUS_GAME_JANK_FAULT = 101381;
    public static final int OPLUS_GAME_OPT_ERROR_REPORTED = 100109;
    public static final int OPLUS_GAME_OPT_JANK_REPORTED = 100107;
    public static final int OPLUS_GAME_OPT_MESSAGE_PACKAGE_REPORTED = 100108;
    public static final int OPLUS_GAME_OPT_SCENE_STATE_REPORTED = 100110;
    public static final int OPLUS_GENERAL_SKIP_FRAME = 100027;
    public static final int OPLUS_GFX_INFO_REPORTED = 100092;
    public static final int OPLUS_GPU_FENCE_TIMEOUT = 101287;
    public static final int OPLUS_GPU_FREQ_TIME_INFO = 150029;
    public static final int OPLUS_HISTOGRAM_INFO = 150144;
    public static final int OPLUS_HMBIRD_FATAL_INFO_BACK = 100207;
    public static final int OPLUS_IMAGE_DECODE_REPORTED = 100105;
    public static final int OPLUS_INIT_HUNG = 101227;
    public static final int OPLUS_INPUT_DATA_REPORTED = 100146;
    public static final int OPLUS_INPUT_LATENCY_REPORTED = 100010;
    public static final int OPLUS_INSET_ANIMATION_JANK_REPORTED = 100026;
    public static final int OPLUS_ION_WAIT = 150104;
    public static final int OPLUS_IO_WAIT = 150102;
    public static final int OPLUS_JANK_COUNT_INFO_REPORTED = 100021;
    public static final int OPLUS_JANK_REPORTED = 100008;
    public static final int OPLUS_KERNEL_WORKQUEUE = 150117;
    public static final int OPLUS_LAUNCHER_RESPOND_JANK_REPORTED = 100044;
    public static final int OPLUS_LAUNCH_TIME_INFO_REPORTED = 100034;
    public static final int OPLUS_LAYER_INFO = 150134;
    public static final int OPLUS_LAYER_NUM_EXCEED = 101107;
    public static final int OPLUS_MOBILE_DATA_SWITCH_CHANGE = 100037;
    public static final int OPLUS_MODEM_ACTIVITY_INFO = 100056;
    public static final int OPLUS_MODEM_BYTES_TRANSFER = 150017;
    public static final int OPLUS_MODULE_DURATION = 100087;
    public static final int OPLUS_MODULE_ENERGY_CURVE = 100079;
    public static final int OPLUS_MODULE_USAGE = 100073;
    public static final int OPLUS_MOTION_STATE_REPORT = 100098;
    public static final int OPLUS_MP4_NAL_ABNORMAL = 100164;
    public static final int OPLUS_MTK_RESCUE_TARGET_FPS_REPORTED = 100126;
    public static final int OPLUS_NETWORK_JANK_REPORTED = 100047;
    public static final int OPLUS_NETWORK_TYPE_INFO = 100058;
    public static final int OPLUS_NO_BUFFER_COMMIT = 101106;
    public static final int OPLUS_PACKAGE_VERSION_INFO = 100074;
    public static final int OPLUS_PACKET_WAKEUP_INFO = 100069;
    public static final int OPLUS_PADL_INFO = 150106;
    public static final int OPLUS_PERF_SCHEDINFO = 150141;
    public static final int OPLUS_PHONE_CELL_INFO_CHANGED = 100054;
    public static final int OPLUS_PHONE_SERVICE_STATE_CHANGED = 100052;
    public static final int OPLUS_PHONE_SIGNAL_STRENGTHS_CHANGED = 100053;
    public static final int OPLUS_POWER_RAIL_INFO = 150019;
    public static final int OPLUS_PRELOAD_REPORTED = 100099;
    public static final int OPLUS_PROCS_CPU_USAGE = 100084;
    public static final int OPLUS_PULL_SCREEN_STATE = 150125;
    public static final int OPLUS_REMAINING_BATTERY_POWER = 150123;
    public static final int OPLUS_RENDERTHREAD_INFO = 101286;
    public static final int OPLUS_RENDER_THREAD_BLOCKED = 101311;
    public static final int OPLUS_RESOURCE_JANK_REPORTED = 100028;
    public static final int OPLUS_SCREEN_BRIGHTNESS_CHANGED = 100017;
    public static final int OPLUS_SCREEN_LATENCY_REPORTED = 100009;
    public static final int OPLUS_SCREEN_PANEL_BACKLIGHT = 150133;
    public static final int OPLUS_SCREEN_STATE_CHANGED = 100002;
    public static final int OPLUS_SCREEN_UNLOCK_TYPE = 100070;
    public static final int OPLUS_SF_HANG = 101109;
    public static final int OPLUS_SF_JANK_COUNT_INFO_REPORTED = 100022;
    public static final int OPLUS_SF_JANK_INFO_REPORTED = 100024;
    public static final int OPLUS_SF_JANK_RE_CACHE_MISS_COUNT_REPORTED = 100173;
    public static final int OPLUS_SF_JANK_RE_CACHE_MISS_REPORTED = 100172;
    public static final int OPLUS_SF_LAYER_INFO_REPORTED = 100023;
    public static final int OPLUS_SHELL_TEMPERATURE = 150129;
    public static final int OPLUS_SHORT_TIMER_COUNTER = 100042;
    public static final int OPLUS_SKIP_FRAME = 100000;
    public static final int OPLUS_SLOW_BINDER_REPORTED = 100007;
    public static final int OPLUS_SLOW_SQLITE_REPORTED = 100043;
    public static final int OPLUS_SLOW_VIEW_OPERATION_REPORTED = 100083;
    public static final int OPLUS_SMALL_WINDOW = 100096;
    public static final int OPLUS_SPLIT_SCREEN = 100095;
    public static final int OPLUS_SS_ANIM_SCENE_REPORTED = 100078;
    public static final int OPLUS_SS_LATENCY_SCENE_REPORTED = 100075;
    public static final int OPLUS_SS_PRE_WATCHDOG_INFO = 101229;
    public static final int OPLUS_SS_STATUS_REPORTED = 100082;
    public static final int OPLUS_STACK_INFO_REPORTED = 100005;
    public static final int OPLUS_STORAGE_INFO = 150109;
    public static final int OPLUS_STORAGE_IO_METRICES = 150114;
    public static final int OPLUS_STORAGE_MARKSCENE = 100163;
    public static final int OPLUS_SWITCH_TRACKING_REPORTED = 100101;
    public static final int OPLUS_SYSTEM_MEMORY = 150100;
    public static final int OPLUS_SYSTEM_SERVER_PRE_WATCHDOG = 101226;
    public static final int OPLUS_SYSUI_KEYGUARD_AODMODE_EVENT = 101314;
    public static final int OPLUS_SYSUI_KEYGUARD_SURFACE_EVENT = 101313;
    public static final int OPLUS_SYSUI_KEYGUARD_WINDOW_EVENT = 101312;
    public static final int OPLUS_SYSUI_UNLOCK_HUNG_EVENT = 101317;
    public static final int OPLUS_SYSUI_UNLOCK_UITIMEOUT_EVENT = 101316;
    public static final int OPLUS_TASK_ANIM_JANK_DATA_REPORTED = 100150;
    public static final int OPLUS_TELECOMM_ATOM_REPORTED = 100151;
    public static final int OPLUS_THEIA_COMMON_ANR = 101440;
    public static final int OPLUS_THEIA_EVENT_FRAMEWORK_BLOCK = 101228;
    public static final int OPLUS_THEIA_LAUNCHER_ANR = 101442;
    public static final int OPLUS_THEIA_LAUNCHER_CRASH = 101444;
    public static final int OPLUS_THEIA_SYSTEMUI_ANR = 101441;
    public static final int OPLUS_THEIA_SYSTEMUI_CRASH = 101443;
    public static final int OPLUS_THEIA_UITIMEOUT = 101445;
    public static final int OPLUS_THERMAL_CONTROL_STATS = 100088;
    public static final int OPLUS_THERMAL_NTCINFO = 100189;
    public static final int OPLUS_THERMAL_SHORT_TIMER_COUNTER = 100139;
    public static final int OPLUS_THERMAL_STATUS = 150126;
    public static final int OPLUS_THERMAL_STATUS_CHANGED = 100055;
    public static final int OPLUS_THERMAL_TEMPURATURE = 100001;
    public static final int OPLUS_TIMEZONE_CHANGE = 100032;
    public static final int OPLUS_TIME_CHANGE = 100033;
    public static final int OPLUS_TONEMAPPER_FILTER_REPORTED = 100165;
    public static final int OPLUS_TOUCH_DAEMON_MONITOR_FAULT = 101160;
    public static final int OPLUS_TOUCH_ESD_FAULT = 101158;
    public static final int OPLUS_TOUCH_FW_UPDATE_FAULT = 101159;
    public static final int OPLUS_TOUCH_KERNEL_FAULT = 101157;
    public static final int OPLUS_TOUCH_PANEL_INFO = 150105;
    public static final int OPLUS_TOUCH_RATE_REPORTED = 100040;
    public static final int OPLUS_TOUCH_REFRESH_RATE_LEVEL = 150131;
    public static final int OPLUS_TOUCH_STATE_MACHINE_FAULT = 101161;
    public static final int OPLUS_TRACE_BLACK_SCREEN_MONITOR = 101446;
    public static final int OPLUS_TRACE_BRIGHT_SCREEN_MONITOR = 101447;
    public static final int OPLUS_TRACE_POINT_BCL_STAT = 100102;
    public static final int OPLUS_TRACE_POINT_HUNGTASK_MONITOR = 101211;
    public static final int OPLUS_TRACE_POINT_I2C_READ = 100003;
    public static final int OPLUS_TRACE_POINT_I2C_RESULT = 100016;
    public static final int OPLUS_TRACE_POINT_THERMAL_ZONE_TRIP = 100100;
    public static final int OPLUS_TRACE_PWK_LONG_PRESS = 101450;
    public static final int OPLUS_TRACE_PWK_PANIC_PRESS = 101451;
    public static final int OPLUS_TRANSACTION_TIMEOUT_ATOM_FAULT = 101362;
    public static final int OPLUS_TRANSITION_LATENCY_DATA_REPORTED = 100147;
    public static final int OPLUS_UFS_FREQ_TIME_INFO = 150028;
    public static final int OPLUS_UFS_TOTAL_READ_WRITE_SIZE = 150135;
    public static final int OPLUS_UI_BINDER_REPORTED = 100077;
    public static final int OPLUS_USB_INPUT_CURRENT_NOW = 150023;
    public static final int OPLUS_USB_INPUT_VOLTAGE_NOW = 150024;
    public static final int OPLUS_VIDEO_BINDER_BLOCKED = 101391;
    public static final int OPLUS_VIDEO_CODEC_ERR_REPORTED = 100168;
    public static final int OPLUS_VIDEO_DECODE_INFO_REPORTED = 100177;
    public static final int OPLUS_VIDEO_ENCODE_INFO_REPORTED = 100179;
    public static final int OPLUS_VIDEO_FIRST_FRAME_REPORTED = 100106;
    public static final int OPLUS_VIDEO_HDR_INFO_REPORTED = 100176;
    public static final int OPLUS_VIDEO_JANK_REPORTED = 100045;
    public static final int OPLUS_VIDEO_LOST_FIRST_IRAP = 100166;
    public static final int OPLUS_VIDEO_MOSAIC_REPORTED = 100167;
    public static final int OPLUS_VIDEO_OVERLOAD_REPORTED = 100136;
    public static final int OPLUS_VIDEO_RESOINFO_REPORTED = 100175;
    public static final int OPLUS_VIDEO_THUMB_REPORT = 100137;
    public static final int OPLUS_VMSTAT = 150101;
    public static final int OPLUS_VPP_EFFECTIVE_DURATION = 100135;
    public static final int OPLUS_VRR_INFO = 150119;
    public static final int OPLUS_WIFI_AP_STATUS_CHANGE = 100031;
    public static final int OPLUS_WIFI_BYTES_TRANSFER = 150016;
    public static final int OPLUS_WIFI_CAPABILITIES_CHANGED = 100051;
    public static final int OPLUS_WIFI_RSSI_CHANGED = 100050;
    public static final int OPLUS_WIFI_STATE_CHANGED = 100049;
    public static final int OPLUS_WIFI_STATE_CHANGED__STATE__DISABLE = 0;
    public static final int OPLUS_WIFI_STATE_CHANGED__STATE__ENABLE = 1;
    public static final int PLUGGED_STATE_CHANGED = 32;
    public static final int PLUGGED_STATE_CHANGED__STATE__BATTERY_PLUGGED_AC = 1;
    public static final int PLUGGED_STATE_CHANGED__STATE__BATTERY_PLUGGED_DOCK = 8;
    public static final int PLUGGED_STATE_CHANGED__STATE__BATTERY_PLUGGED_NONE = 0;
    public static final int PLUGGED_STATE_CHANGED__STATE__BATTERY_PLUGGED_USB = 2;
    public static final int PLUGGED_STATE_CHANGED__STATE__BATTERY_PLUGGED_WIRELESS = 4;
    public static final int PROVIDER_ACQUISITION_DETAIL_REPORTED = 100188;
    public static final int PROVIDER_ACQUISITION_DETAIL_REPORTED__TYPE__START_TYPE_COLD = 4;
    public static final int PROVIDER_ACQUISITION_DETAIL_REPORTED__TYPE__START_TYPE_HOT = 3;
    public static final int PROVIDER_ACQUISITION_DETAIL_REPORTED__TYPE__START_TYPE_UNKNOWN = 0;
    public static final int PROVIDER_ACQUISITION_DETAIL_REPORTED__TYPE__START_TYPE_WARM = 2;
    public static final int PROVIDER_ACQUISITION_DETAIL_REPORTED__TYPE__START_TYPE_WARM_LOCAL = 1;
    public static final int PROVIDER_ACQUISITION_REPORTED = 100187;
    public static final int PSENSOR_SCREEN_EVENT = 101301;
    public static final int REGISTER_RECEIVER_REPORTED = 100184;
    public static final int REGISTER_RECEIVER_REPORTED__TYPE__REGISTER = 1;
    public static final int REGISTER_RECEIVER_REPORTED__TYPE__UNKNOWN = 0;
    public static final int REGISTER_RECEIVER_REPORTED__TYPE__UNREGSTER = 2;
    public static final int RENDER_ENGINE_COST_INFO = 100195;
    public static final int SCAN_INFO = 150116;
    public static final int SERVICE_REQUEST_REPORTED = 100182;
    public static final int SERVICE_REQUEST_REPORTED__REQUEST_TYPE__BIND_SERVICE = 4;
    public static final int SERVICE_REQUEST_REPORTED__REQUEST_TYPE__START_FOREGROUND_SERVICE = 2;
    public static final int SERVICE_REQUEST_REPORTED__REQUEST_TYPE__START_SERVICE = 1;
    public static final int SERVICE_REQUEST_REPORTED__REQUEST_TYPE__STOP_SELF = 6;
    public static final int SERVICE_REQUEST_REPORTED__REQUEST_TYPE__STOP_SERVICE = 3;
    public static final int SERVICE_REQUEST_REPORTED__REQUEST_TYPE__UNBIND_SERVICE = 5;
    public static final int SERVICE_REQUEST_REPORTED__REQUEST_TYPE__UNKNOWN = 0;
    public static final int THEIA_BACK_KEY_PANIC = 101449;
    public static final int THEIA_HOME_KEY_PANIC = 101448;
    public static final int THEIA_NO_BUFFER_COMMIT = 101373;
    public static final int THEIA_RESOLVER_BARRIER_MONITOR = 101194;
    public static final int THEIA_RESOLVER_CPU_HIGH_LOAD = 101177;
    public static final int THEIA_RESOLVER_FRAMEWORK_BLOCK = 101188;
    public static final int THEIA_RESOLVER_GPU = 101182;
    public static final int THEIA_RESOLVER_HARD_LOCKUP = 101180;
    public static final int THEIA_RESOLVER_HUNGTASK = 101178;
    public static final int THEIA_RESOLVER_INIT_HUNG = 101192;
    public static final int THEIA_RESOLVER_LAUNCHER_ANR = 101189;
    public static final int THEIA_RESOLVER_LCD = 101181;
    public static final int THEIA_RESOLVER_NO_BUFFER_COMMIT = 101195;
    public static final int THEIA_RESOLVER_NO_FOCUS_WINDOW = 101186;
    public static final int THEIA_RESOLVER_OPLUS_SF_HANG = 101191;
    public static final int THEIA_RESOLVER_PWK_LIGHT_UP_MONITOR = 101183;
    public static final int THEIA_RESOLVER_PWK_SHUT_DOWN_MONITOR = 101184;
    public static final int THEIA_RESOLVER_SOFT_LOCKUP = 101179;
    public static final int THEIA_RESOLVER_SS_PRE_WATCHDOG = 101193;
    public static final int THEIA_RESOLVER_SURFACE_NOT_DRAWN = 101196;
    public static final int THEIA_RESOLVER_SYSTEMUI_ANR = 101190;
    public static final int THEIA_RESOLVER_TRANSPARENT_WINDOW = 101187;
    public static final int THEIA_RESOLVER_UI_TIMEOUT = 101185;
    public static final int THEIA_SCREEN_BLACK = 101372;
    public static final int UFSHPB_STATS = 150111;
    public static final int URCC_REQUEST_REPORTED = 150136;
    public static final int VIEWPORT_NOT_ACTIVE = 101246;
    public static final int VIEWPORT_NOT_FOUND = 101247;
    public static final int WINDOW_NO_INPUT_CHANNEL = 101248;
    public static final int WMS_NO_FOCUS_WINDOW = 101054;
    public static final int WMS_SURFACE_INVISIBLE = 101052;
    public static final int WMS_SURFACE_NOT_DRAWN = 101051;
    public static final int WMS_TRANSPARENT_WINDOW = 101053;
    public static final int XCOPY_STATS = 150110;

    public static void write(int code, boolean arg1) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeBoolean(arg1);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        if (32 == code) {
            builder.addBooleanAnnotation((byte) 4, true);
            builder.addBooleanAnnotation((byte) 8, false);
        }
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, int arg2) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, int arg2, boolean arg3, long arg4, float arg5, long arg6, String arg7, String arg8, long arg9, boolean arg10) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        if (100000 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        builder.writeInt(arg2);
        builder.writeBoolean(arg3);
        builder.writeLong(arg4);
        builder.writeFloat(arg5);
        builder.writeLong(arg6);
        builder.writeString(arg7);
        builder.writeString(arg8);
        builder.writeLong(arg9);
        builder.writeBoolean(arg10);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, int arg2, int arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        if (47 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, int arg2, int arg3, int arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeInt(arg8);
        builder.writeInt(arg9);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeInt(arg8);
        builder.writeInt(arg9);
        builder.writeInt(arg10);
        builder.writeInt(arg11);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, long arg7, int arg8, int arg9, int arg10, int arg11) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeLong(arg7);
        builder.writeInt(arg8);
        builder.writeInt(arg9);
        builder.writeInt(arg10);
        builder.writeInt(arg11);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, String arg7, int arg8, int arg9, int arg10) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeString(arg7);
        builder.writeInt(arg8);
        builder.writeInt(arg9);
        builder.writeInt(arg10);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, int arg2, int arg3, int arg4, String arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeString(arg5);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, int arg2, int arg3, long arg4, boolean arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeLong(arg4);
        builder.writeBoolean(arg5);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, int arg2, int arg3, String arg4, byte[] arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeString(arg4);
        builder.writeByteArray(arg5 == null ? new byte[0] : arg5);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, int arg2, long arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        if (100055 == code) {
            builder.addBooleanAnnotation((byte) 4, true);
            builder.addBooleanAnnotation((byte) 8, false);
        }
        builder.writeLong(arg3);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, int arg2, String arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9, int arg10) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeString(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeInt(arg8);
        builder.writeBoolean(arg9);
        builder.writeInt(arg10);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, int arg2, String arg3, String arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, long arg2) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeLong(arg2);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, long arg2, int arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeLong(arg2);
        builder.writeInt(arg3);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, long arg2, long arg3, boolean arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeBoolean(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, long arg2, long arg3, long arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, long arg2, String arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeLong(arg2);
        builder.writeString(arg3);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        if (100175 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        builder.writeString(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeInt(arg8);
        builder.writeInt(arg9);
        builder.writeInt(arg10);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, int arg3, int arg4, int arg5, int arg6, String arg7, int arg8, int arg9) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        if (100179 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        builder.writeString(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeString(arg7);
        builder.writeInt(arg8);
        builder.writeInt(arg9);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, int arg3, int arg4, String arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        if (100095 == code) {
            builder.addBooleanAnnotation((byte) 4, true);
            builder.addBooleanAnnotation((byte) 8, false);
        }
        if (100096 == code) {
            builder.addBooleanAnnotation((byte) 4, true);
            builder.addBooleanAnnotation((byte) 8, false);
        }
        builder.writeString(arg2);
        builder.writeInt(arg3);
        if (100095 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        if (100096 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        builder.writeInt(arg4);
        builder.writeString(arg5);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, int arg3, String arg4, int arg5, float arg6) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeInt(arg3);
        builder.writeString(arg4);
        builder.writeInt(arg5);
        builder.writeFloat(arg6);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, boolean arg5, boolean arg6, String arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeBoolean(arg5);
        builder.writeBoolean(arg6);
        builder.writeString(arg7);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, int arg5, int arg6, int arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, int arg5, int arg6, int arg7, String arg8) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeString(arg8);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, int arg5, int arg6, int arg7, String arg8, String arg9) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeString(arg8);
        builder.writeString(arg9);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, int arg5, int arg6, String arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeString(arg7);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, int arg5, long arg6, int arg7, int arg8, String arg9, String arg10, int arg11, int arg12, String arg13) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeInt(arg5);
        builder.writeLong(arg6);
        builder.writeInt(arg7);
        builder.writeInt(arg8);
        builder.writeString(arg9);
        builder.writeString(arg10);
        builder.writeInt(arg11);
        builder.writeInt(arg12);
        builder.writeString(arg13);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, long arg5, long arg6, long arg7, long arg8) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, int arg6, int arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, int arg6, int arg7, String arg8) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeString(arg8);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, int arg6, int arg7, String arg8, String arg9, String arg10, String arg11) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeString(arg8);
        builder.writeString(arg9);
        builder.writeString(arg10);
        builder.writeString(arg11);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, int arg6, int arg7, String arg8, String arg9, String arg10, String arg11, String arg12) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeString(arg8);
        builder.writeString(arg9);
        builder.writeString(arg10);
        builder.writeString(arg11);
        builder.writeString(arg12);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, int arg6, float arg7, float arg8, float arg9) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeInt(arg6);
        builder.writeFloat(arg7);
        builder.writeFloat(arg8);
        builder.writeFloat(arg9);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, int arg6, String arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeInt(arg6);
        builder.writeString(arg7);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, int arg6, String arg7, int arg8) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeInt(arg6);
        builder.writeString(arg7);
        builder.writeInt(arg8);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, int arg6, String arg7, int arg8, String arg9) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeInt(arg6);
        builder.writeString(arg7);
        builder.writeInt(arg8);
        builder.writeString(arg9);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, int arg6, String arg7, String arg8, String arg9) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeInt(arg6);
        builder.writeString(arg7);
        builder.writeString(arg8);
        builder.writeString(arg9);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, long arg6) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeLong(arg6);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, String arg6) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, String arg6, int arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.writeInt(arg7);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, String arg6, int arg7, int arg8, String arg9) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.writeInt(arg7);
        builder.writeInt(arg8);
        builder.writeString(arg9);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, String arg6, String arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.writeString(arg7);
        builder.writeInt(arg8);
        builder.writeInt(arg9);
        builder.writeInt(arg10);
        builder.writeInt(arg11);
        builder.writeInt(arg12);
        builder.writeInt(arg13);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, String arg6, String arg7, long arg8, String arg9, int arg10, int arg11, int arg12) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.writeString(arg7);
        builder.writeLong(arg8);
        builder.writeString(arg9);
        builder.writeInt(arg10);
        builder.writeInt(arg11);
        builder.writeInt(arg12);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, long arg4, String arg5, String arg6, String arg7, long arg8, String arg9, int arg10, int arg11, long arg12, long arg13) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.writeString(arg7);
        builder.writeLong(arg8);
        builder.writeString(arg9);
        builder.writeInt(arg10);
        builder.writeInt(arg11);
        builder.writeLong(arg12);
        builder.writeLong(arg13);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, String arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, String arg4, int arg5, int arg6, int arg7, int arg8) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        if (100176 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeInt(arg8);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, String arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        if (100177 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeInt(arg8);
        builder.writeInt(arg9);
        builder.writeInt(arg10);
        builder.writeInt(arg11);
        builder.writeInt(arg12);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, String arg4, long arg5, long arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, String arg14) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeFloat(arg7);
        builder.writeFloat(arg8);
        builder.writeFloat(arg9);
        builder.writeFloat(arg10);
        builder.writeFloat(arg11);
        builder.writeFloat(arg12);
        builder.writeFloat(arg13);
        builder.writeString(arg14);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int arg1, String arg2, String arg3, String arg4, String arg5, String arg6) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, boolean arg2, int arg3, int arg4, int arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeBoolean(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, boolean arg2, int arg3, String arg4, long arg5, int arg6, long arg7, String arg8) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeBoolean(arg2);
        builder.writeInt(arg3);
        builder.writeString(arg4);
        builder.writeLong(arg5);
        builder.writeInt(arg6);
        builder.writeLong(arg7);
        builder.writeString(arg8);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, boolean arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeBoolean(arg3);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, boolean arg3, long arg4, float arg5, long arg6, String arg7, boolean arg8) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeBoolean(arg3);
        builder.writeLong(arg4);
        builder.writeFloat(arg5);
        builder.writeLong(arg6);
        builder.writeString(arg7);
        builder.writeBoolean(arg8);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, int arg3, int arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, long arg8) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeLong(arg8);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, int arg3, int arg4, String arg5, String arg6, String arg7, long arg8, long arg9, long arg10, long arg11, long arg12, long arg13, long arg14, boolean arg15, boolean arg16, boolean arg17, long arg18, long arg19, long arg20, long arg21, long arg22, long arg23) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.writeString(arg7);
        builder.writeLong(arg8);
        builder.writeLong(arg9);
        builder.writeLong(arg10);
        builder.writeLong(arg11);
        builder.writeLong(arg12);
        builder.writeLong(arg13);
        builder.writeLong(arg14);
        builder.writeBoolean(arg15);
        builder.writeBoolean(arg16);
        builder.writeBoolean(arg17);
        builder.writeLong(arg18);
        builder.writeLong(arg19);
        builder.writeLong(arg20);
        builder.writeLong(arg21);
        builder.writeLong(arg22);
        builder.writeLong(arg23);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, int arg3, long arg4, long arg5, long arg6, String arg7, String arg8, String arg9, String arg10, String arg11, String arg12, String arg13, boolean arg14, long arg15) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeString(arg7);
        builder.writeString(arg8);
        builder.writeString(arg9);
        builder.writeString(arg10);
        builder.writeString(arg11);
        builder.writeString(arg12);
        builder.writeString(arg13);
        builder.writeBoolean(arg14);
        builder.writeLong(arg15);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, int arg3, String arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeString(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, int arg3, String arg4, String arg5, String arg6, boolean arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeString(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.writeBoolean(arg7);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, long arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeLong(arg3);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, long arg3, String arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeLong(arg3);
        builder.writeString(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, String arg3, int arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, long arg11, long arg12, long arg13, long arg14, long arg15, long arg16, long arg17, long arg18, long arg19, long arg20, long arg21) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeString(arg3);
        builder.writeInt(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        builder.writeLong(arg9);
        builder.writeLong(arg10);
        builder.writeLong(arg11);
        builder.writeLong(arg12);
        builder.writeLong(arg13);
        builder.writeLong(arg14);
        builder.writeLong(arg15);
        builder.writeLong(arg16);
        builder.writeLong(arg17);
        builder.writeLong(arg18);
        builder.writeLong(arg19);
        builder.writeLong(arg20);
        builder.writeLong(arg21);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, String arg3, int arg4, String arg5, long arg6, String arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeString(arg3);
        builder.writeInt(arg4);
        builder.writeString(arg5);
        builder.writeLong(arg6);
        builder.writeString(arg7);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, String arg3, long arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, String arg3, long arg4, long arg5, long arg6, String arg7, String arg8, String arg9, String arg10) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeString(arg7);
        builder.writeString(arg8);
        builder.writeString(arg9);
        builder.writeString(arg10);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, String arg3, String arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, String arg3, String arg4, boolean arg5, int arg6, int arg7, String arg8, String arg9, String arg10, int arg11, String arg12, int arg13, String arg14, String arg15, String arg16, int arg17, int arg18, String arg19, String arg20, String arg21, String arg22, boolean arg23, float arg24, boolean arg25, long arg26, String arg27, String arg28, String arg29, String arg30, String arg31) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.writeBoolean(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeString(arg8);
        builder.writeString(arg9);
        builder.writeString(arg10);
        builder.writeInt(arg11);
        builder.writeString(arg12);
        builder.writeInt(arg13);
        builder.writeString(arg14);
        builder.writeString(arg15);
        builder.writeString(arg16);
        builder.writeInt(arg17);
        builder.writeInt(arg18);
        builder.writeString(arg19);
        builder.writeString(arg20);
        builder.writeString(arg21);
        builder.writeString(arg22);
        builder.writeBoolean(arg23);
        builder.writeFloat(arg24);
        builder.writeBoolean(arg25);
        builder.writeLong(arg26);
        builder.writeString(arg27);
        builder.writeString(arg28);
        builder.writeString(arg29);
        builder.writeString(arg30);
        builder.writeString(arg31);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int arg2, String arg3, String arg4, int arg5, int arg6, String arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeString(arg7);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, long arg2) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, long arg2, int arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeInt(arg3);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, long arg2, int arg3, int arg4, long arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeLong(arg5);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, long arg2, int arg3, int arg4, String arg5, String arg6, String arg7, String arg8, String arg9, long arg10) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.writeString(arg7);
        builder.writeString(arg8);
        builder.writeString(arg9);
        builder.writeLong(arg10);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, long arg2, int arg3, String arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, long arg11, long arg12, long arg13, boolean arg14, boolean arg15, boolean arg16) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeInt(arg3);
        builder.writeString(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        builder.writeLong(arg9);
        builder.writeLong(arg10);
        builder.writeLong(arg11);
        builder.writeLong(arg12);
        builder.writeLong(arg13);
        builder.writeBoolean(arg14);
        builder.writeBoolean(arg15);
        builder.writeBoolean(arg16);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, long arg2, long arg3, int arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeInt(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, long arg2, long arg3, int arg4, int arg5, int arg6, float arg7, String arg8, boolean arg9, boolean arg10, boolean arg11) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeFloat(arg7);
        builder.writeString(arg8);
        builder.writeBoolean(arg9);
        builder.writeBoolean(arg10);
        builder.writeBoolean(arg11);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, long arg2, long arg3, long arg4, long arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, long arg11, long arg12, long arg13, long arg14, long arg15, long arg16, long arg17, long arg18, long arg19, long arg20, long arg21, int arg22, int arg23, int arg24, int arg25, long arg26, long arg27, long arg28, long arg29) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        builder.writeLong(arg9);
        builder.writeLong(arg10);
        builder.writeLong(arg11);
        builder.writeLong(arg12);
        builder.writeLong(arg13);
        builder.writeLong(arg14);
        builder.writeLong(arg15);
        builder.writeLong(arg16);
        builder.writeLong(arg17);
        builder.writeLong(arg18);
        builder.writeLong(arg19);
        builder.writeLong(arg20);
        builder.writeLong(arg21);
        builder.writeInt(arg22);
        builder.writeInt(arg23);
        builder.writeInt(arg24);
        builder.writeInt(arg25);
        builder.writeLong(arg26);
        builder.writeLong(arg27);
        builder.writeLong(arg28);
        builder.writeLong(arg29);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, long arg2, long arg3, long arg4, String arg5, String arg6, String arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.writeString(arg7);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, long arg2, String arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeString(arg3);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, long arg2, String arg3, int arg4, int arg5, long arg6, String arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeString(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeLong(arg6);
        builder.writeString(arg7);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, long arg2, String arg3, String arg4, long arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.writeLong(arg5);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, int arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeInt(arg3);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, int arg3, int arg4, int arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, int arg3, int arg4, int arg5, long arg6, long arg7, String arg8) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeString(arg8);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, int arg3, int arg4, long arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeLong(arg5);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, int arg3, int arg4, long arg5, long arg6) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, int arg3, int arg4, long arg5, String arg6) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeLong(arg5);
        builder.writeString(arg6);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, int arg3, String arg4, long arg5, long arg6, int arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeInt(arg3);
        builder.writeString(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeInt(arg7);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, long arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeLong(arg3);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, long arg3, long arg4, long arg5, String arg6, String arg7, String arg8, String arg9, String arg10, int arg11, int arg12, String arg13) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeString(arg6);
        builder.writeString(arg7);
        builder.writeString(arg8);
        builder.writeString(arg9);
        builder.writeString(arg10);
        builder.writeInt(arg11);
        builder.writeInt(arg12);
        builder.writeString(arg13);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, long arg3, long arg4, String arg5, String arg6, String arg7, String arg8, int arg9) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.writeString(arg7);
        builder.writeString(arg8);
        builder.writeInt(arg9);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, long arg3, String arg4, int arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeLong(arg3);
        builder.writeString(arg4);
        builder.writeInt(arg5);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, long arg3, String arg4, String arg5, int arg6) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeLong(arg3);
        builder.writeString(arg4);
        builder.writeString(arg5);
        builder.writeInt(arg6);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, String arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, String arg3, int arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeInt(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, String arg3, int arg4, int arg5, int arg6, int arg7, int arg8, long arg9, long arg10, long arg11, int arg12, long arg13, long arg14, String arg15, String arg16) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeInt(arg8);
        builder.writeLong(arg9);
        builder.writeLong(arg10);
        builder.writeLong(arg11);
        builder.writeInt(arg12);
        builder.writeLong(arg13);
        builder.writeLong(arg14);
        builder.writeString(arg15);
        builder.writeString(arg16);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, String arg3, String arg4, String arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.writeString(arg5);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, String arg2, String arg3, String arg4, String arg5, String arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, int arg13, int arg14, int arg15, long arg16, long arg17, int arg18, int arg19, int arg20, int arg21, boolean arg22, boolean arg23, long arg24) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.writeFloat(arg7);
        builder.writeFloat(arg8);
        builder.writeFloat(arg9);
        builder.writeFloat(arg10);
        builder.writeFloat(arg11);
        builder.writeFloat(arg12);
        builder.writeInt(arg13);
        builder.writeInt(arg14);
        builder.writeInt(arg15);
        builder.writeLong(arg16);
        builder.writeLong(arg17);
        builder.writeInt(arg18);
        builder.writeInt(arg19);
        builder.writeInt(arg20);
        builder.writeInt(arg21);
        builder.writeBoolean(arg22);
        builder.writeBoolean(arg23);
        builder.writeLong(arg24);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, long arg1, int[] arg2, long[] arg3, int arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeIntArray(arg2 == null ? new int[0] : arg2);
        builder.writeLongArray(arg3 == null ? new long[0] : arg3);
        builder.writeInt(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2, int arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        if (100164 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        builder.writeInt(arg3);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2, int arg3, int arg4, String arg5, String arg6) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2, int arg3, float arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeFloat(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2, int arg3, String arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        if (100097 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        builder.writeInt(arg3);
        builder.writeString(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2, long arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        builder.writeLong(arg3);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2, long arg3, int arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        builder.writeLong(arg3);
        builder.writeInt(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2, long arg3, long arg4, long arg5, long arg6) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2, float arg3, int arg4, String arg5, String arg6, String arg7, String arg8, String arg9, int arg10, String arg11, String arg12, String arg13, String arg14, String arg15, String arg16, String arg17, int arg18, String arg19) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        builder.writeFloat(arg3);
        builder.writeInt(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.writeString(arg7);
        builder.writeString(arg8);
        builder.writeString(arg9);
        builder.writeInt(arg10);
        builder.writeString(arg11);
        builder.writeString(arg12);
        builder.writeString(arg13);
        builder.writeString(arg14);
        builder.writeString(arg15);
        builder.writeString(arg16);
        builder.writeString(arg17);
        builder.writeInt(arg18);
        builder.writeString(arg19);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2, String arg3, int arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        if (100168 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        builder.writeString(arg3);
        builder.writeInt(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2, String arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        if (100166 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        builder.writeString(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeInt(arg8);
        builder.writeInt(arg9);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2, String arg3, String arg4, int arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        if (100167 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.writeInt(arg5);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2, String arg3, String arg4, int arg5, String arg6, int arg7, String arg8) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.writeInt(arg5);
        builder.writeString(arg6);
        builder.writeInt(arg7);
        builder.writeString(arg8);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, int arg2, String arg3, String arg4, long arg5, String arg6, String arg7, String arg8) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.writeLong(arg5);
        builder.writeString(arg6);
        builder.writeString(arg7);
        builder.writeString(arg8);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, long arg2) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeLong(arg2);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, long arg2, int arg3, int arg4, String arg5, int arg6, int arg7, String arg8, int arg9, int arg10, String arg11, int arg12, int arg13, String arg14, int arg15, int arg16, String arg17) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeLong(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeString(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeString(arg8);
        builder.writeInt(arg9);
        builder.writeInt(arg10);
        builder.writeString(arg11);
        builder.writeInt(arg12);
        builder.writeInt(arg13);
        builder.writeString(arg14);
        builder.writeInt(arg15);
        builder.writeInt(arg16);
        builder.writeString(arg17);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, String arg2) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeString(arg2);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, String arg2, boolean arg3, int arg4, int arg5, boolean arg6, int arg7, int arg8, String arg9) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeString(arg2);
        builder.writeBoolean(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeBoolean(arg6);
        builder.writeInt(arg7);
        builder.writeInt(arg8);
        builder.writeString(arg9);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, String arg2, int arg3, int arg4, int arg5, int arg6) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeString(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, String arg2, int arg3, int arg4, int arg5, int arg6, int arg7, float arg8, float arg9, long arg10, int arg11, float arg12, float arg13, int arg14, float arg15, float arg16, float arg17) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeString(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeFloat(arg8);
        builder.writeFloat(arg9);
        builder.writeLong(arg10);
        builder.writeInt(arg11);
        builder.writeFloat(arg12);
        builder.writeFloat(arg13);
        builder.writeInt(arg14);
        builder.writeFloat(arg15);
        builder.writeFloat(arg16);
        builder.writeFloat(arg17);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, String arg2, long arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeString(arg2);
        builder.writeLong(arg3);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, String arg2, long arg3, long arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeString(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, String arg2, String arg3, int arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeInt(arg4);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, String arg2, String arg3, int arg4, int arg5, long arg6) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeLong(arg6);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, String arg2, String arg3, int arg4, int arg5, String arg6) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeString(arg6);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, String arg2, String arg3, long arg4, int arg5, int arg6, long arg7, long arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeLong(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        builder.writeInt(arg9);
        builder.writeInt(arg10);
        builder.writeInt(arg11);
        builder.writeInt(arg12);
        builder.writeInt(arg13);
        builder.writeInt(arg14);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, String arg2, String arg3, String arg4, int arg5, String arg6) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.writeInt(arg5);
        builder.writeString(arg6);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, String arg1, String arg2, String arg3, String arg4, String arg5, String arg6) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeString(arg2);
        builder.writeString(arg3);
        builder.writeString(arg4);
        builder.writeString(arg5);
        builder.writeString(arg6);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static void write(int code, int[] arg1) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeIntArray(arg1 == null ? new int[0] : arg1);
        builder.usePooledBuffer();
        StatsLog.write(builder.build());
    }

    public static StatsEvent buildStatsEvent(int code, boolean arg1, boolean arg2, boolean arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, long arg11, long arg12, long arg13, long arg14, long arg15, long arg16, long arg17, long arg18, long arg19, long arg20, long arg21, long arg22, long arg23, long arg24, long arg25, long arg26, long arg27, long arg28, long arg29, long arg30, long arg31, long arg32, long arg33, long arg34, long arg35, long arg36) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeBoolean(arg1);
        builder.writeBoolean(arg2);
        builder.writeBoolean(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        builder.writeLong(arg9);
        builder.writeLong(arg10);
        builder.writeLong(arg11);
        builder.writeLong(arg12);
        builder.writeLong(arg13);
        builder.writeLong(arg14);
        builder.writeLong(arg15);
        builder.writeLong(arg16);
        builder.writeLong(arg17);
        builder.writeLong(arg18);
        builder.writeLong(arg19);
        builder.writeLong(arg20);
        builder.writeLong(arg21);
        builder.writeLong(arg22);
        builder.writeLong(arg23);
        builder.writeLong(arg24);
        builder.writeLong(arg25);
        builder.writeLong(arg26);
        builder.writeLong(arg27);
        builder.writeLong(arg28);
        builder.writeLong(arg29);
        builder.writeLong(arg30);
        builder.writeLong(arg31);
        builder.writeLong(arg32);
        builder.writeLong(arg33);
        builder.writeLong(arg34);
        builder.writeLong(arg35);
        builder.writeLong(arg36);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, int arg1) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, int arg1, int arg2) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, int arg1, int arg2, int arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, int arg1, int arg2, int arg3, int arg4) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, int arg1, int arg2, int arg3, int arg4, int arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeInt(arg7);
        builder.writeInt(arg8);
        builder.writeInt(arg9);
        builder.writeInt(arg10);
        builder.writeInt(arg11);
        builder.writeInt(arg12);
        builder.writeInt(arg13);
        builder.writeInt(arg14);
        builder.writeInt(arg15);
        builder.writeInt(arg16);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, String arg7, String arg8, String arg9) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeInt(arg4);
        builder.writeInt(arg5);
        builder.writeInt(arg6);
        builder.writeString(arg7);
        builder.writeString(arg8);
        builder.writeString(arg9);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, int arg1, int arg2, int arg3, String arg4, long arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeString(arg4);
        builder.writeLong(arg5);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, int arg1, int arg2, int arg3, String[] arg4, int[] arg5, int[] arg6, int[] arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeStringArray(arg4 == null ? new String[0] : arg4);
        builder.writeIntArray(arg5 == null ? new int[0] : arg5);
        builder.writeIntArray(arg6 == null ? new int[0] : arg6);
        builder.writeIntArray(arg7 == null ? new int[0] : arg7);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, int arg1, long arg2) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeLong(arg2);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, int arg1, long arg2, long arg3, long arg4, long arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        if (150016 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        if (150017 == code) {
            builder.addBooleanAnnotation((byte) 1, true);
        }
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, int arg1, String arg2, int arg3, long arg4, long arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeInt(arg1);
        builder.writeString(arg2);
        builder.writeInt(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, long arg1) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, long arg1, int arg2, int arg3, String arg4, String arg5) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeString(arg4);
        builder.writeString(arg5);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, long arg1, long arg2) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        builder.writeLong(arg9);
        builder.writeLong(arg10);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, long arg11) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        builder.writeLong(arg9);
        builder.writeLong(arg10);
        builder.writeLong(arg11);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, long arg11, long arg12, boolean arg13, boolean arg14, boolean arg15) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        builder.writeLong(arg9);
        builder.writeLong(arg10);
        builder.writeLong(arg11);
        builder.writeLong(arg12);
        builder.writeBoolean(arg13);
        builder.writeBoolean(arg14);
        builder.writeBoolean(arg15);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, long arg11, long arg12, long arg13) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        builder.writeLong(arg9);
        builder.writeLong(arg10);
        builder.writeLong(arg11);
        builder.writeLong(arg12);
        builder.writeLong(arg13);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, long arg11, long arg12, long arg13, long arg14, long arg15, long arg16, long arg17, long arg18, long arg19, long arg20, long arg21, long arg22, long arg23, long arg24, long arg25, long arg26, long arg27, long arg28, long arg29, long arg30, long arg31, long arg32, long arg33, long arg34, long arg35, long arg36, long arg37, long arg38, long arg39) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        builder.writeLong(arg9);
        builder.writeLong(arg10);
        builder.writeLong(arg11);
        builder.writeLong(arg12);
        builder.writeLong(arg13);
        builder.writeLong(arg14);
        builder.writeLong(arg15);
        builder.writeLong(arg16);
        builder.writeLong(arg17);
        builder.writeLong(arg18);
        builder.writeLong(arg19);
        builder.writeLong(arg20);
        builder.writeLong(arg21);
        builder.writeLong(arg22);
        builder.writeLong(arg23);
        builder.writeLong(arg24);
        builder.writeLong(arg25);
        builder.writeLong(arg26);
        builder.writeLong(arg27);
        builder.writeLong(arg28);
        builder.writeLong(arg29);
        builder.writeLong(arg30);
        builder.writeLong(arg31);
        builder.writeLong(arg32);
        builder.writeLong(arg33);
        builder.writeLong(arg34);
        builder.writeLong(arg35);
        builder.writeLong(arg36);
        builder.writeLong(arg37);
        builder.writeLong(arg38);
        builder.writeLong(arg39);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, long arg11, long arg12, long arg13, long arg14, String arg15, long arg16, long arg17, long arg18, long arg19, long arg20, long arg21, long arg22, long arg23, long arg24, long arg25, long arg26, long arg27, String arg28, long arg29, long arg30, long arg31, long arg32, long arg33, long arg34, long arg35, long arg36, long arg37, long arg38, long arg39, long arg40, long arg41, long arg42, long arg43, String arg44, String arg45, String arg46, String arg47, String arg48, String arg49, String arg50, String arg51, String arg52, String arg53, String arg54) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        builder.writeLong(arg9);
        builder.writeLong(arg10);
        builder.writeLong(arg11);
        builder.writeLong(arg12);
        builder.writeLong(arg13);
        builder.writeLong(arg14);
        builder.writeString(arg15);
        builder.writeLong(arg16);
        builder.writeLong(arg17);
        builder.writeLong(arg18);
        builder.writeLong(arg19);
        builder.writeLong(arg20);
        builder.writeLong(arg21);
        builder.writeLong(arg22);
        builder.writeLong(arg23);
        builder.writeLong(arg24);
        builder.writeLong(arg25);
        builder.writeLong(arg26);
        builder.writeLong(arg27);
        builder.writeString(arg28);
        builder.writeLong(arg29);
        builder.writeLong(arg30);
        builder.writeLong(arg31);
        builder.writeLong(arg32);
        builder.writeLong(arg33);
        builder.writeLong(arg34);
        builder.writeLong(arg35);
        builder.writeLong(arg36);
        builder.writeLong(arg37);
        builder.writeLong(arg38);
        builder.writeLong(arg39);
        builder.writeLong(arg40);
        builder.writeLong(arg41);
        builder.writeLong(arg42);
        builder.writeLong(arg43);
        builder.writeString(arg44);
        builder.writeString(arg45);
        builder.writeString(arg46);
        builder.writeString(arg47);
        builder.writeString(arg48);
        builder.writeString(arg49);
        builder.writeString(arg50);
        builder.writeString(arg51);
        builder.writeString(arg52);
        builder.writeString(arg53);
        builder.writeString(arg54);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, String arg7) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeString(arg7);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, long arg1, int[] arg2, int[] arg3, int[] arg4, int[] arg5, int[] arg6, int[] arg7, int[] arg8) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeLong(arg1);
        builder.writeIntArray(arg2 == null ? new int[0] : arg2);
        builder.writeIntArray(arg3 == null ? new int[0] : arg3);
        builder.writeIntArray(arg4 == null ? new int[0] : arg4);
        builder.writeIntArray(arg5 == null ? new int[0] : arg5);
        builder.writeIntArray(arg6 == null ? new int[0] : arg6);
        builder.writeIntArray(arg7 == null ? new int[0] : arg7);
        builder.writeIntArray(arg8 == null ? new int[0] : arg8);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, float arg1) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeFloat(arg1);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, String arg1) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, String arg1, int arg2, int arg3, String arg4, int arg5, long arg6, long arg7, long arg8, long arg9, int arg10, int arg11, long arg12, int arg13, long arg14, String arg15, long arg16, int arg17) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        builder.writeInt(arg3);
        builder.writeString(arg4);
        builder.writeInt(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        builder.writeLong(arg9);
        builder.writeInt(arg10);
        builder.writeInt(arg11);
        builder.writeLong(arg12);
        builder.writeInt(arg13);
        builder.writeLong(arg14);
        builder.writeString(arg15);
        builder.writeLong(arg16);
        builder.writeInt(arg17);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, String arg1, int arg2, long arg3) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeInt(arg2);
        builder.writeLong(arg3);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, String arg1, long arg2) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeLong(arg2);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, String arg1, long arg2, long arg3, long arg4, long arg5, boolean arg6, long arg7, boolean arg8, int arg9, long arg10, long arg11, long arg12, long arg13) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeBoolean(arg6);
        builder.writeLong(arg7);
        builder.writeBoolean(arg8);
        builder.writeInt(arg9);
        builder.writeLong(arg10);
        builder.writeLong(arg11);
        builder.writeLong(arg12);
        builder.writeLong(arg13);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, String arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, String arg9) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeLong(arg2);
        builder.writeLong(arg3);
        builder.writeLong(arg4);
        builder.writeLong(arg5);
        builder.writeLong(arg6);
        builder.writeLong(arg7);
        builder.writeLong(arg8);
        builder.writeString(arg9);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, String arg1, String arg2) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeString(arg1);
        builder.writeString(arg2);
        return builder.build();
    }

    public static StatsEvent buildStatsEvent(int code, int[] arg1, int[] arg2, int[] arg3, int[] arg4, int[] arg5, int[] arg6, int[] arg7, int[] arg8, int[] arg9, int[] arg10, int[] arg11, int arg12, int arg13, int arg14, int arg15, int arg16, int arg17, int arg18, int[] arg19, int[] arg20) {
        StatsEvent.Builder builder = StatsEvent.newBuilder();
        builder.setAtomId(code);
        builder.writeIntArray(arg1 == null ? new int[0] : arg1);
        builder.writeIntArray(arg2 == null ? new int[0] : arg2);
        builder.writeIntArray(arg3 == null ? new int[0] : arg3);
        builder.writeIntArray(arg4 == null ? new int[0] : arg4);
        builder.writeIntArray(arg5 == null ? new int[0] : arg5);
        builder.writeIntArray(arg6 == null ? new int[0] : arg6);
        builder.writeIntArray(arg7 == null ? new int[0] : arg7);
        builder.writeIntArray(arg8 == null ? new int[0] : arg8);
        builder.writeIntArray(arg9 == null ? new int[0] : arg9);
        builder.writeIntArray(arg10 == null ? new int[0] : arg10);
        builder.writeIntArray(arg11 == null ? new int[0] : arg11);
        builder.writeInt(arg12);
        builder.writeInt(arg13);
        builder.writeInt(arg14);
        builder.writeInt(arg15);
        builder.writeInt(arg16);
        builder.writeInt(arg17);
        builder.writeInt(arg18);
        builder.writeIntArray(arg19 == null ? new int[0] : arg19);
        builder.writeIntArray(arg20 == null ? new int[0] : arg20);
        return builder.build();
    }
}
