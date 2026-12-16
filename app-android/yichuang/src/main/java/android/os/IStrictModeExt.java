package android.os;

import android.content.pm.ApplicationInfo;
import android.os.StrictMode;
import android.os.strictmode.Violation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IStrictModeExt {
    public static final int DETECT_THREAD_BINDER_CALL = 2048;
    public static final int DETECT_THREAD_BIND_SERVICE = 512;
    public static final int DETECT_THREAD_CONTENT_PROVIDER = 1024;
    public static final int DETECT_THREAD_LONG_BINDER_CALL = 16384;
    public static final int DETECT_THREAD_LONG_MONITOR_LOCK = 32768;
    public static final int DETECT_THREAD_LOOPER_MSG = 4096;
    public static final int DETECT_THREAD_REGISTER_RECEIVER = 256;
    public static final int DETECT_THREAD_SLOW_LOOPER_MSG = 8192;
    public static final int FLAG_ANDROID_LOG = 1;
    public static final int FLAG_SYSTRACE = 2;
    public static final String LOCAL_MAX_PER_LOOP_PROPERTY = "persist.sys.max.per.loop";
    public static final String LOCAL_MSG_DELIVERY_PROPERTY = "persist.sys.msg.delivery.threshold";
    public static final String LOCAL_MSG_DISPATCH_PROPERTY = "persist.sys.msg.dispatch.threshold";
    public static final String LOCAL_PERFMONITOR_PROPERTY = "persist.sys.strictmode.LocalPerfMonitor";
    public static final String LOCAL_STRICTMODE_DEBUG_PROPERTY = "persist.sys.strictmode.debug";
    public static final String LOCAL_STRICTMODE_MONITOR_PACKAGE_PROPERTY = "persist.sys.strictmode.monitor.package";
    public static final String PKG_START_WITH_COLOROS = "com.coloros.";
    public static final String PKG_START_WITH_HEYTAP = "com.heytap.";
    public static final String PKG_START_WITH_NEARME = "com.nearme.";
    public static final String PKG_START_WITH_OPLUS = "com.oplus.";
    public static final String PKG_START_WITH_OPPO = "com.oppo.";
    public static final String SCEN_STRICTMODE = "strictmode";
    public static final int SCEN_TYPE_BINDER = 512;
    public static final int SCEN_TYPE_BROADCAST = 4;
    public static final int SCEN_TYPE_DOFRAME = 2048;
    public static final int SCEN_TYPE_INPUT = 1024;
    public static final int SCEN_TYPE_IO = 1;
    public static final int SCEN_TYPE_LOCK = 128;
    public static final int SCEN_TYPE_LONGBINDER = 32;
    public static final int SCEN_TYPE_MSG = 256;
    public static final int SCEN_TYPE_NETWORK = 2;
    public static final int SCEN_TYPE_PROVIDER = 16;
    public static final int SCEN_TYPE_SERVICE = 8;
    public static final int SCEN_TYPE_SLOWMSG = 64;

    default void initStrictModeExt(IStrictModeWrapper smw) {
    }

    default void setAnimating(boolean animating) {
    }

    default boolean isAnimating() {
        return false;
    }

    default boolean isPerfMonitorEnable() {
        return false;
    }

    default void onWriteToDisk() {
    }

    default void onReadFromDisk() {
    }

    default void onNetwork() {
    }

    default void onRegisterReceiver() {
    }

    default void onBindService() {
    }

    default void onContentProvider() {
    }

    default void onLongBinderCall(String msg) {
    }

    default void onBinderCall() {
    }

    default void onSlowLooperMsg(String msg) {
    }

    default void onLooperMsg(String msg) {
    }

    default void onLongMonitorLock(String msg) {
    }

    default int getXmlPolicyMask() {
        return 0;
    }

    default String getSceneDescription() {
        return null;
    }

    default void setMonitorSettings(StrictMode.ThreadPolicy.Builder builder, ApplicationInfo ai) {
    }

    default boolean isCustomSlowCallEnable() {
        return false;
    }

    default boolean isMatchIgnoredWarning(Violation e) {
        return false;
    }
}
