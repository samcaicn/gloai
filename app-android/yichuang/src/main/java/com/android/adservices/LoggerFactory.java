package com.android.adservices;

import android.util.Log;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class LoggerFactory {
    public static final String ADID_TAG = "adservices.adid";
    public static final String APPSETID_TAG = "adservices.appsetid";
    public static final String FLEDGE_TAG = "adservices.fledge";
    public static final String KANON_TAG = "adservices.kanon";
    public static final String MEASUREMENT_TAG = "adservices.measurement";
    public static final String TAG = "adservices";
    public static final String TOPICS_TAG = "adservices.topics";
    public static final String UI_TAG = "adservices.ui";
    private static final Logger sAdIDLogger;
    private static final Logger sAppSetIDLogger;
    private static final Logger sFledgeLogger;
    private static final Logger sKAnonLogger;
    private static final Logger sLogger;
    private static final Logger sMeasurementLogger;
    private static final Logger sTopicsLogger;
    private static final Logger sUILogger;

    static {
        sLogger = new Logger("adservices");
        sTopicsLogger = new Logger(TOPICS_TAG);
        sFledgeLogger = new Logger(FLEDGE_TAG);
        sKAnonLogger = new Logger(KANON_TAG);
        sMeasurementLogger = new Logger(MEASUREMENT_TAG);
        sUILogger = new Logger(UI_TAG);
        sAdIDLogger = new Logger(ADID_TAG);
        sAppSetIDLogger = new Logger(APPSETID_TAG);
    }

    public static Logger getLogger() {
        return sLogger;
    }

    public static Logger getTopicsLogger() {
        return sTopicsLogger;
    }

    public static Logger getFledgeLogger() {
        return sFledgeLogger;
    }

    public static Logger getKAnonLogger() {
        return sKAnonLogger;
    }

    public static Logger getMeasurementLogger() {
        return sMeasurementLogger;
    }

    public static Logger getUILogger() {
        return sUILogger;
    }

    public static Logger getAdIDLogger() {
        return sAdIDLogger;
    }

    public static Logger getAppSetIDLogger() {
        return sAppSetIDLogger;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Logger {
        private final String mTag;

        private Logger(String mTag) {
            this.mTag = mTag;
        }

        public int v(String msg) {
            if (Log.isLoggable(this.mTag, 2)) {
                return Log.v(this.mTag, msg);
            }
            return 0;
        }

        public int v(String format, Object... params) {
            if (Log.isLoggable(this.mTag, 2)) {
                String msg = format(format, params);
                return Log.v(this.mTag, msg);
            }
            return 0;
        }

        public int d(String msg) {
            if (Log.isLoggable(this.mTag, 3)) {
                return Log.d(this.mTag, msg);
            }
            return 0;
        }

        public int d(String format, Object... params) {
            if (Log.isLoggable(this.mTag, 3)) {
                String msg = format(format, params);
                return Log.d(this.mTag, msg);
            }
            return 0;
        }

        public int d(Throwable tr, String format, Object... params) {
            if (Log.isLoggable(this.mTag, 3)) {
                String msg = format(format, params);
                return Log.d(this.mTag, msg, tr);
            }
            return 0;
        }

        public int i(String msg) {
            if (Log.isLoggable(this.mTag, 4)) {
                return Log.i(this.mTag, msg);
            }
            return 0;
        }

        public int i(String format, Object... params) {
            if (Log.isLoggable(this.mTag, 4)) {
                String msg = format(format, params);
                return Log.i(this.mTag, msg);
            }
            return 0;
        }

        public int w(String msg) {
            if (Log.isLoggable(this.mTag, 5)) {
                return Log.w(this.mTag, msg);
            }
            return 0;
        }

        public int w(String format, Object... params) {
            if (Log.isLoggable(this.mTag, 5)) {
                String msg = format(format, params);
                return Log.w(this.mTag, msg);
            }
            return 0;
        }

        public int e(String msg) {
            if (Log.isLoggable(this.mTag, 6)) {
                return Log.e(this.mTag, msg);
            }
            return 0;
        }

        public int e(String format, Object... params) {
            if (Log.isLoggable(this.mTag, 6)) {
                String msg = format(format, params);
                return Log.e(this.mTag, msg);
            }
            return 0;
        }

        public int e(Throwable tr, String msg) {
            if (Log.isLoggable(this.mTag, 6)) {
                if (Log.isLoggable(this.mTag, 3)) {
                    return Log.e(this.mTag, msg, tr);
                }
                return Log.e(this.mTag, msg + ": " + tr);
            }
            return 0;
        }

        public int e(Throwable tr, String format, Object... params) {
            if (Log.isLoggable(this.mTag, 6)) {
                return e(tr, format(format, params));
            }
            return 0;
        }

        public int w(Throwable tr, String format, Object... params) {
            if (Log.isLoggable(this.mTag, 5)) {
                if (Log.isLoggable(this.mTag, 3)) {
                    String msg = format(format, params);
                    return Log.w(this.mTag, msg, tr);
                }
                String msg2 = format(format, params) + ": " + tr;
                return Log.w(this.mTag, msg2);
            }
            return 0;
        }

        @Deprecated
        public int d(String msg, Throwable tr) {
            int result = d(tr, msg, new Object[0]);
            return result;
        }

        @Deprecated
        public int w(String msg, Throwable tr) {
            int result = w(tr, msg, new Object[0]);
            return result;
        }

        @Deprecated
        public int e(String msg, Throwable tr) {
            int result = e(tr, msg);
            return result;
        }

        private static String format(String format, Object... args) {
            return String.format(Locale.US, format, args);
        }
    }
}
