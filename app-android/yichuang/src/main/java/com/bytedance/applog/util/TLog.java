package com.bytedance.applog.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TLog {
    public static boolean DEBUG = false;
    public static final int SDK_VERSION = 506100590;
    public static final int SDK_VERSION_CODE;
    public static final String SDK_VERSION_NAME = "5.6.10-bugfix.5";
    private static final String TAG = "AppLog";
    public static final boolean USE_ID = true;
    private static final String USNP = "U SHALL NOT PASS!";
    public static volatile boolean sEnableEventTraceLog = false;

    @Deprecated
    public static void d(String str) {
    }

    @Deprecated
    public static void d(String str, Throwable th) {
    }

    @Deprecated
    public static void e(String str, Throwable th) {
    }

    @Deprecated
    public static void i(String str, Throwable th) {
    }

    @Deprecated
    public static void r(String str) {
    }

    @Deprecated
    public static void r(String str, Throwable th) {
    }

    @Deprecated
    public static void w(String str, Throwable th) {
    }

    static {
        if (String.valueOf(506100590).charAt(0) >= '4') {
            SDK_VERSION_CODE = 516100189;
        } else {
            SDK_VERSION_CODE = 506100590;
        }
    }
}
