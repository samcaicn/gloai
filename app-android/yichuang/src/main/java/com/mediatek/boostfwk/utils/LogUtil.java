package com.mediatek.boostfwk.utils;

import android.os.Trace;
import android.util.Log;
import android.util.Slog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public final class LogUtil {
    public static final boolean DEBUG = Config.isBoostFwkLogEnable();
    private static final String DEBUG_TAG_HEAD = "SBE-";

    public static void slogi(String tag, String msg) {
        Slog.i(tag, msg);
    }

    public static void slogw(String tag, String msg) {
        Slog.w(tag, msg);
    }

    public static void slogd(String tag, String msg) {
        if (DEBUG) {
            Slog.d(DEBUG_TAG_HEAD + tag, msg);
        }
    }

    public static void sloge(String tag, String msg) {
        Slog.e(tag, msg);
    }

    public static void slogeDebug(String tag, String msg) {
        if (DEBUG) {
            Slog.e(DEBUG_TAG_HEAD + tag, msg);
        }
    }

    public static void traceAndLog(String tag, String msg) {
        if (DEBUG) {
            Trace.traceBegin(8L, msg);
            Slog.d(DEBUG_TAG_HEAD + tag, msg);
            Trace.traceEnd(8L);
        }
    }

    public static void traceBeginAndLog(String tag, String msg) {
        if (DEBUG) {
            Trace.traceBegin(8L, msg);
            Slog.d(DEBUG_TAG_HEAD + tag, msg);
        }
    }

    public static void mLogi(String tag, String msg) {
        Log.i(tag, msg);
    }

    public static void mLogw(String tag, String msg) {
        Log.w(tag, msg);
    }

    public static void mLogd(String tag, String msg) {
        if (DEBUG) {
            Log.d(DEBUG_TAG_HEAD + tag, msg);
        }
    }

    public static void mLoge(String tag, String msg) {
        Log.e(tag, msg);
    }

    public static void mLogeDebug(String tag, String msg) {
        if (DEBUG) {
            Log.e(DEBUG_TAG_HEAD + tag, msg);
        }
    }

    public static void traceAndMLogd(String tag, String msg) {
        if (DEBUG) {
            Trace.traceBegin(8L, msg);
            Log.d(DEBUG_TAG_HEAD + tag, msg);
            Trace.traceEnd(8L);
        }
    }

    public static void traceBeginAndMLogd(String tag, String msg) {
        if (DEBUG) {
            Trace.traceBegin(8L, msg);
            Log.d(DEBUG_TAG_HEAD + tag, msg);
        }
    }

    public static void traceBegin(String msg) {
        if (DEBUG) {
            Trace.traceBegin(8L, msg);
        }
    }

    public static void traceEnd() {
        if (DEBUG) {
            Trace.traceEnd(8L);
        }
    }

    public static void trace(String msg) {
        if (DEBUG) {
            Trace.traceBegin(8L, msg);
            Trace.traceEnd(8L);
        }
    }

    public static void traceMessage(String msg) {
        Trace.traceBegin(8L, msg);
        Trace.traceEnd(8L);
    }

    public static String getStackTraceAsString() {
        StackTraceElement[] elements = new Throwable().getStackTrace();
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement element : elements) {
            sb.append(element.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
