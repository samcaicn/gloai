package android.os;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface ITheiaManagerExt {
    public static final String TAG = "ITheiaManagerExt";
    public static final int THEIA_DCS_APPID = 20120;
    public static final String THEIA_DCS_EVENTID = "Theia";
    public static final String THEIA_DCS_LOGTAG = "CriticalLog";
    public static final long THEIA_EVENT_ACTIVITY_PAUSE_TIMEOUT = 2;
    public static final long THEIA_EVENT_ALLOW_BFS_SHOW = 268435971;
    public static final long THEIA_EVENT_ALL_WIN_DRAW_TIMEOUT = 260;
    public static final long THEIA_EVENT_ANR = 3;
    public static final long THEIA_EVENT_APP_BOOT_TIMEOUT = 1;
    public static final long THEIA_EVENT_APP_TRANSITION_TIMEOUT = 259;
    public static final long THEIA_EVENT_BACKKEY_PANIC = 3843;
    public static final long THEIA_EVENT_COMMON_CRASH = 5;
    public static final long THEIA_EVENT_CPU_HIGH_LOAD = 536870913;
    public static final long THEIA_EVENT_FDLEAK = 2051;
    public static final long THEIA_EVENT_FRAMEWORK_BLOCK = 770;
    public static final long THEIA_EVENT_HARDWARE_ERROR = 2066;
    public static final long THEIA_EVENT_HECATE_PIXEL = 1041;
    public static final long THEIA_EVENT_HECATE_VISIBLERECT = 1042;
    public static final long THEIA_EVENT_HOMEKEY_PANIC = 3842;
    public static final long THEIA_EVENT_HUNGTASK = 1281;
    public static final long THEIA_EVENT_INIT_HANG = 1283;
    public static final long THEIA_EVENT_INVAILD = -1;
    public static final long THEIA_EVENT_KPDPWR_RESIN_BARK = 3586;
    public static final long THEIA_EVENT_LAUNCHER_ANR = 1538;
    public static final long THEIA_EVENT_LAUNCHER_CRASH = 1537;
    public static final long THEIA_EVENT_NFW = 257;
    public static final long THEIA_EVENT_PTR_TIMEOUT_BLACKSCREEN = 2050;
    public static final long THEIA_EVENT_PTR_TIMEOUT_HANG = 2049;
    public static final long THEIA_EVENT_PWK_LIGHT_UP_MONITOR = 513;
    public static final long THEIA_EVENT_PWK_LONGPRESS = 3844;
    public static final long THEIA_EVENT_PWK_PANIC = 3841;
    public static final long THEIA_EVENT_PWK_SHUTDOWN_MONITOR = 514;
    public static final long THEIA_EVENT_REBOOT = 2052;
    public static final long THEIA_EVENT_SCREEN_FROZEN = 261;
    public static final long THEIA_EVENT_SENSOR_MONITOR_FAR = 516;
    public static final long THEIA_EVENT_SENSOR_MONITOR_NEAR = 515;
    public static final long THEIA_EVENT_SF_HANG = 1026;
    public static final long THEIA_EVENT_SF_HANG_WARNING = 1025;
    public static final long THEIA_EVENT_SYSTEMUI_ANR = 1794;
    public static final long THEIA_EVENT_SYSTEMUI_CRASH = 1793;
    public static final long THEIA_EVENT_SYSTEMUI_HUNG_WHEN_UNLOCK = 1797;
    public static final long THEIA_EVENT_SYSTEMUI_UITIMEOUT_STATUSBAR = 1795;
    public static final long THEIA_EVENT_SYSTEMUI_UITIMEOUT_WHEN_UNLOCK = 1796;
    public static final long THEIA_EVENT_SYSTEM_SERVER_HALF_WATCHDOG = 769;
    public static final long THEIA_EVENT_TOUCHPANEL_PANIC = 3845;
    public static final long THEIA_EVENT_TRANSPARENT_WINDOW = 258;
    public static final long THEIA_EVENT_TRIGGER_ERROR_UPLOAD = 3585;
    public static final long THEIA_EVENT_UITIMEOUT = 4;
    public static final long THEIA_EVENT_WIN_STATE_TIMEOUT = 262;
    public static final int THEIA_LOGINFO_ANDROID_LOG = 1;
    public static final int THEIA_LOGINFO_ANR_TRACES = 4;
    public static final int THEIA_LOGINFO_ANR_TRACES_ONLY_CP = 268435456;
    public static final int THEIA_LOGINFO_APP_CRASH_HISTORY = 128;
    public static final int THEIA_LOGINFO_BINDER_INFO = 32;
    public static final int THEIA_LOGINFO_CPU_INFO = 256;
    public static final int THEIA_LOGINFO_CPU_INFO_NUM_RAW = 512;
    public static final int THEIA_LOGINFO_CPU_INFO_OVERALL_RAW = 1024;
    public static final int THEIA_LOGINFO_CPU_INFO_PER_PROCESS_RAW = 2048;
    public static final int THEIA_LOGINFO_DUMPSYS_ACTIVITY = 67108864;
    public static final int THEIA_LOGINFO_DUMPSYS_INPUT = 4194304;
    public static final int THEIA_LOGINFO_DUMPSYS_MEMINFO = 16;
    public static final int THEIA_LOGINFO_DUMPSYS_POWER = 64;
    public static final int THEIA_LOGINFO_DUMPSYS_SF = 8;
    public static final int THEIA_LOGINFO_DUMPSYS_WINDOW = 134217728;
    public static final int THEIA_LOGINFO_EVENTS_LOG = 4096;
    public static final int THEIA_LOGINFO_FROZEN_INFO = 8192;
    public static final int THEIA_LOGINFO_INTERRUPTS_LOG = 16384;
    public static final int THEIA_LOGINFO_IO_INFO = 32768;
    public static final int THEIA_LOGINFO_IRQ_INFO = 65536;
    public static final int THEIA_LOGINFO_KERNEL_LOG = 2;
    public static final int THEIA_LOGINFO_NULL = 0;
    public static final int THEIA_LOGINFO_PACKAGE_INFO = 131072;
    public static final int THEIA_LOGINFO_PROC_MEM_INFO = 262144;
    public static final int THEIA_LOGINFO_PROP_LOG = 524288;
    public static final int THEIA_LOGINFO_RADIO_LOG = 1048576;
    public static final int THEIA_LOGINFO_SF_BACKTRACE = 2097152;
    public static final int THEIA_LOGINFO_SYSTEM_SERVER_TRACES = 1073741824;
    public static final int THEIA_LOGINFO_SYSTRACE = 536870912;
    public static final int THEIA_LOGINFO_THREAD_LIST_INFO = 8388608;
    public static final int THEIA_LOGINFO_TOP_INFO = 16777216;
    public static final int THEIA_LOGINFO_VMALLOC_INFO = 33554432;
    public static final long THEIA_RECOVER_EVENT_APP_BOOT_TIMEOUT = 268435457;
    public static final long THEIA_RECOVER_EVENT_PWK_KERNEL_MONITOR = 268435970;
    public static final long THEIA_RECOVER_EVENT_PWK_SYSTEM_MONITOR = 268435969;
    public static final String OTA_VERSION = SystemProperties.get("ro.build.version.ota");
    public static final String ANDROID_VERSION = SystemProperties.get("ro.build.version.release");

    default boolean sendEvent(long theiaID, long timeStamp, int pid, int uid, long logInfo, String extraInfo) {
        return false;
    }

    default boolean sendEventToGaia(long theiaID, long timeStamp, int pid, int uid, String extraInfo) {
        return false;
    }

    default long getTheiaEventTypeWhenANR(String pkgName) {
        return -1L;
    }

    default long getTheiaEventTypeWhenAppCrash(String pkgName) {
        return -1L;
    }

    default void analysisInputEvent(Context context, String eventString, String allow) {
    }

    default void setKeyEvents(boolean interactive, int keyCode, String bfsFaultDefault) {
    }
}
