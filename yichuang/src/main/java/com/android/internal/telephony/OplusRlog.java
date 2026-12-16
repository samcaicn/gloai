package com.android.internal.telephony;

import android.os.SystemProperties;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public final class OplusRlog {
    private OplusRlog() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class Rlog {
        public static final boolean DBG = SystemProperties.getBoolean("persist.sys.assert.panic", false);

        public static boolean isLoggable(String str, int i) {
            return false;
        }

        private Rlog() {
        }

        public static void v(String str, String str2) {
            if (!DBG || str == null || str2 == null) {
                return;
            }
            android.telephony.Rlog.v(str, str2);
        }

        public static void d(String str, String str2) {
            if (!DBG || str == null || str2 == null) {
                return;
            }
            android.telephony.Rlog.d(str, str2);
        }

        public static void i(String str, String str2) {
            if (!DBG || str == null || str2 == null) {
                return;
            }
            android.telephony.Rlog.i(str, str2);
        }

        public static void w(String str, String str2) {
            if (!DBG || str == null || str2 == null) {
                return;
            }
            android.telephony.Rlog.w(str, str2);
        }

        public static void e(String str, String str2) {
            if (str == null || str2 == null) {
                return;
            }
            android.telephony.Rlog.e(str, str2);
        }

        public static int e(String str, String str2, Throwable th) {
            if (str == null || str2 == null || th == null) {
                return 0;
            }
            return android.telephony.Rlog.e(str, str2, th);
        }

        public static String pii(String str, Object obj) {
            return "[unknown]";
        }

        public static String pii(boolean z, Object obj) {
            return "[unknown]";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class Log {
        public static final int ASSERT = 7;
        public static final boolean DBG = OemConstant.SWITCH_LOG;
        public static final int DEBUG = 3;
        public static final int ERROR = 6;
        public static final int INFO = 4;
        public static final int VERBOSE = 2;
        public static final int WARN = 5;

        public static boolean isLoggable(String str, int i) {
            return false;
        }

        private Log() {
        }

        public static void v(String str, String str2) {
            if (!DBG || str == null || str2 == null) {
                return;
            }
            android.util.Log.v(str, str2);
        }

        public static void d(String str, String str2) {
            if (!DBG || str == null || str2 == null) {
                return;
            }
            android.util.Log.d(str, str2);
        }

        public static void i(String str, String str2) {
            if (!DBG || str == null || str2 == null) {
                return;
            }
            android.util.Log.i(str, str2);
        }

        public static int i(String str, String str2, Throwable th) {
            if (!DBG || str == null || str2 == null || th == null) {
                return 0;
            }
            return android.util.Log.i(str, str2, th);
        }

        public static void w(String str, String str2) {
            if (!DBG || str == null || str2 == null) {
                return;
            }
            android.util.Log.w(str, str2);
        }

        public static int w(String str, String str2, Throwable th) {
            if (!DBG || str == null || str2 == null || th == null) {
                return 0;
            }
            return android.util.Log.w(str, str2, th);
        }

        public static void e(String str, String str2) {
            if (str == null || str2 == null) {
                return;
            }
            android.util.Log.e(str, str2);
        }

        public static int e(String str, String str2, Throwable th) {
            if (str == null || str2 == null || th == null) {
                return 0;
            }
            return android.util.Log.e(str, str2, th);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class Build {
        public static final boolean IS_DEBUGGABLE = false;

        private Build() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class TelephonyUtils {
        public static final boolean IS_DEBUGGABLE = false;

        private TelephonyUtils() {
        }
    }
}
