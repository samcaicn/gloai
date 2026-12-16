package com.kwai.opensdk.sdk.utils;

import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class LogUtil {
    public static final int LOG_LEVEL_ALL = 5;
    public static final int LOG_LEVEL_DEBUG = 1;
    public static final int LOG_LEVEL_ERROR = 4;
    public static final int LOG_LEVEL_INFO = 2;
    public static final int LOG_LEVEL_NONE = 0;
    public static final int LOG_LEVEL_WARN = 3;
    private static int mLogLevel;

    public static void d(String str, String str2) {
        if (getLogLevel() >= 1) {
            Log.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (getLogLevel() >= 4) {
            Log.e(str, str2);
        }
    }

    public static int getLogLevel() {
        return mLogLevel;
    }

    public static void i(String str, String str2) {
        if (getLogLevel() >= 2) {
            Log.i(str, str2);
        }
    }

    public static void setLogLevel(int i) {
        mLogLevel = i;
    }

    public static void v(String str, String str2) {
        if (getLogLevel() >= 5) {
            Log.v(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (getLogLevel() >= 3) {
            Log.w(str, str2);
        }
    }
}
