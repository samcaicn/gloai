package system.ext.module.loader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class ModuleLogger {
    public static final String TAG = "ModuleLoader";
    private static ILogger sLogger;

    public static void init(ILogger logger) {
        sLogger = logger;
    }

    public static void v(String tag, String msg) {
        if (sLogger != null) {
            sLogger.v(tag, msg);
        }
    }

    public static void i(String tag, String msg) {
        if (sLogger != null) {
            sLogger.i(tag, msg);
        }
    }

    public static void d(String tag, String msg) {
        if (sLogger != null) {
            sLogger.d(tag, msg);
        }
    }

    public static void w(String tag, String msg) {
        if (sLogger != null) {
            sLogger.w(tag, msg);
        }
    }

    public static void e(String tag, String msg) {
        if (sLogger != null) {
            sLogger.e(tag, msg);
        }
    }

    public static void e(String tag, String msg, Throwable e) {
        if (sLogger != null) {
            sLogger.e(tag, msg, e);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public interface ILogger {
        default void v(String tag, String msg) {
        }

        default void i(String tag, String msg) {
        }

        default void d(String tag, String msg) {
        }

        default void w(String tag, String msg) {
        }

        default void e(String tag, String msg, Throwable e) {
        }

        default void e(String tag, String msg) {
        }
    }
}
