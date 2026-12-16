package com.bytedance.geckox;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Constants {
    public static final long CHECK_UPDATE_CHANNEL_INTERVAL = 600000;
    public static final int CHECK_UPDATE_FAIL_INTERVAL = 60000;
    public static final int CHECK_UPDATE_FAIL_MAX_COUNT = 3;
    public static final int CHECK_UPDATE_RETRY_DELAY = 60000;
    public static final String CUSTOM_KEY_BUSINESS_VERSION = "business_version";
    public static final String DEFAULT_GROUP = "default";
    public static final int DELAY_UNIT = 1000;
    public static final int GLOBAL_REQUEST_FAIL_INTERVAL = 1800000;
    public static final String KEY_SEPARATOR = "-";
    public static final String OCCASION_GECKO_REGISTER = "occasion_gecko_register";
    public static final String ON_DEMAND_GROUP = "on_demand";
    public static final int RESOURCE_ACCESS_STATISTIC_INTERVAL = 300000;
    public static final int RESOURCE_INFO_STATISTIC_INTERVAL = 300000;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface ApiVersion {
        public static final String COMBINE_V1 = "combine_v1";
        public static final String COMBINE_V2 = "combine_v2";
        public static final String SETTINGS_V1 = "settings_v1";
        public static final String UPDATE_V4 = "update_v4";
        public static final String UPDATE_V5 = "update_v5";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface CheckUpdateRequestError {
        public static final int NO_AVAILABLE_STORAGE = 800;
        public static final int NO_RESOURCE_UPDATE = 700;
        public static final int REQUEST_FAIL_INTERCEPT = 601;
        public static final int REQUEST_REPEAT = 600;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface CheckUpdateRequestType {
        public static final int CUSTOM_REQUEST = 7;
        public static final int FIRST_REQUEST = 1;
        public static final int LAZY_REQUEST = 5;
        public static final int LOOP_REQUEST = 3;
        public static final int QUEUE_REQUEST = 6;
        public static final int REGISTER_LATE = 0;
        public static final int RETRY_REQUEST = 2;
        public static final int SYNC_REQUEST = 4;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface CombineRequestInterval {
        public static final int LV1 = 600;
        public static final int LV2 = 1200;
        public static final int LV3 = 1800;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface Enable {
        public static final int DISABLE = 0;
        public static final int ENABLE = 1;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface EventMessageType {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public interface EventType {
            public static final int ACTIVE = 3;
            public static final int BLOCK = 4;
            public static final int DEBUG = 10;
            public static final int DOWNLOAD = 2;
            public static final int INIT = 1;
            public static final int SETTINGS = 5;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public interface SubType {
            public static final int ACTIVE_RENAME = 32;
            public static final int ACTIVE_UNZIP = 31;
            public static final int ACTIVE_UNZIP_MD5 = 310;
            public static final int BLOCK_DOWNLOAD_ERROR = 50;
            public static final int BLOCK_IO_ERROR = 49;
            public static final int BLOCK_UPDATE_INTERCEPT = 48;
            public static final int DEBUG_HANDLE_TIMER = 2000;
            public static final int DIFFERENT_PATH_FOR_AK = 11;
            public static final int DOWNLOAD_INTERRUPT = 21;
            public static final int OVERRIDE_PATH = 10;
            public static final int SERVICE_MANAGER = 12;
            public static final int SETTINGS_VERSION = 1001;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface PipelineBundleKey {
        public static final String REQ_TYPE = "req_type";
        public static final String SYNC_TASK_ID = "sync_task_id";
        public static final String UPDATE_PRIORITY = "update_priority";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface SettingsResponseCode {
        public static final int CODE_BLACK_LIST = 2103;
        public static final int CODE_NO_UPDATE = 2100;
        public static final int CODE_SUCCESS = 0;
        public static final int CODE_VERSION_ERROR = 1103;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface StatisticSyncType {
        public static final int RECEIVE_AND_ABANDON = 2;
        public static final int RECEIVE_AND_PROCESS = 1;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface TimerTaskType {
        public static final int CHECK_RETRY = 1;
        public static final int DELAY_TASK = 7;
        public static final int DELAY_TASK_RESUME = 8;
        public static final int EBR = 2;
        public static final int META_DATA = 5;
        public static final int REGISTER_TRIGGER_UPDATE = 6;
        public static final int SETTINGS = 0;
        public static final int V4 = 3;
        public static final int V4_NEW = 4;
    }
}
