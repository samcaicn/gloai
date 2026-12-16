package com.android.ttcjpaysdk.base.log;

import com.ss.android.agilelogger.ALog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJLogger {
    private static String TAG_PREFIX = "cjpay";

    public static void i(String str, String str2, boolean z) {
        try {
            if (!z) {
                ALog.i(str, str2);
            } else {
                ALog.i(TAG_PREFIX + "-" + str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void i(String str, String str2) {
        try {
            ALog.i(TAG_PREFIX + "-" + str, str2);
        } catch (Throwable unused) {
        }
    }

    public static void d(String str, String str2) {
        try {
            ALog.d(TAG_PREFIX + "-" + str, str2);
        } catch (Throwable unused) {
        }
    }

    public static void e(String str, String str2) {
        try {
            ALog.e(TAG_PREFIX + "-" + str, str2);
        } catch (Throwable unused) {
        }
    }

    public static void w(String str, String str2) {
        try {
            ALog.w(TAG_PREFIX + "-" + str, str2);
        } catch (Throwable unused) {
        }
    }
}
