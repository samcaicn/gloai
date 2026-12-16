package com.android.adservices;

import android.util.Log;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class LogUtil {
    public static final String TAG = "adservices";

    public static int v(String msg) {
        if (Log.isLoggable("adservices", 2)) {
            return Log.v("adservices", msg);
        }
        return 0;
    }

    public static int v(String format, Object... params) {
        if (Log.isLoggable("adservices", 2)) {
            String msg = format(format, params);
            return Log.v("adservices", msg);
        }
        return 0;
    }

    public static int d(String msg) {
        if (Log.isLoggable("adservices", 3)) {
            return Log.d("adservices", msg);
        }
        return 0;
    }

    public static int d(String format, Object... params) {
        if (Log.isLoggable("adservices", 3)) {
            String msg = format(format, params);
            return Log.d("adservices", msg);
        }
        return 0;
    }

    public static int d(Throwable tr, String format, Object... params) {
        if (Log.isLoggable("adservices", 3)) {
            String msg = format(format, params);
            return Log.d("adservices", msg, tr);
        }
        return 0;
    }

    public static int i(String msg) {
        if (Log.isLoggable("adservices", 4)) {
            return Log.i("adservices", msg);
        }
        return 0;
    }

    public static int i(String format, Object... params) {
        if (Log.isLoggable("adservices", 4)) {
            String msg = format(format, params);
            return Log.i("adservices", msg);
        }
        return 0;
    }

    public static int w(String msg) {
        if (Log.isLoggable("adservices", 5)) {
            return Log.w("adservices", msg);
        }
        return 0;
    }

    public static int w(String format, Object... params) {
        if (Log.isLoggable("adservices", 5)) {
            String msg = format(format, params);
            return Log.w("adservices", msg);
        }
        return 0;
    }

    public static int e(String msg) {
        if (Log.isLoggable("adservices", 6)) {
            return Log.e("adservices", msg);
        }
        return 0;
    }

    public static int e(String format, Object... params) {
        if (Log.isLoggable("adservices", 6)) {
            String msg = format(format, params);
            return Log.e("adservices", msg);
        }
        return 0;
    }

    public static int e(Throwable tr, String msg) {
        if (Log.isLoggable("adservices", 6)) {
            if (Log.isLoggable("adservices", 3)) {
                return Log.e("adservices", msg, tr);
            }
            return Log.e("adservices", msg + ": " + tr);
        }
        return 0;
    }

    public static int e(Throwable tr, String format, Object... params) {
        if (Log.isLoggable("adservices", 6)) {
            return e(tr, format(format, params));
        }
        return 0;
    }

    public static int w(Throwable tr, String format, Object... params) {
        if (Log.isLoggable("adservices", 5)) {
            if (Log.isLoggable("adservices", 3)) {
                String msg = format(format, params);
                return Log.w("adservices", msg, tr);
            }
            String msg2 = format(format, params) + ": " + tr;
            return Log.w("adservices", msg2);
        }
        return 0;
    }

    @Deprecated
    public static int d(String msg, Throwable tr) {
        int result = d(tr, msg, new Object[0]);
        return result;
    }

    @Deprecated
    public static int w(String msg, Throwable tr) {
        int result = w(tr, msg, new Object[0]);
        return result;
    }

    @Deprecated
    public static int e(String msg, Throwable tr) {
        return e(tr, msg);
    }

    private static String format(String format, Object... args) {
        return String.format(Locale.US, format, args);
    }
}
