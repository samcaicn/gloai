package com.android.i18n.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class Log {
    private static int VERBOSE = 2;
    private static int DEBUG = 3;
    private static int INFO = 4;
    private static int WARN = 5;
    private static int ERROR = 6;
    private static int FATAL = 7;

    private static native void log(int i, String str, Throwable th);

    private Log() {
    }

    public static void e(String msg, Throwable e) {
        log(ERROR, msg, e);
    }

    public static void w(String msg) {
        w(msg, null);
    }

    public static void w(String msg, Throwable e) {
        log(WARN, msg, e);
    }
}
