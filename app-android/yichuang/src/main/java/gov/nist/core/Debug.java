package gov.nist.core;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class Debug {
    public static boolean debug = false;
    public static boolean parserDebug = false;
    static StackLogger stackLogger;

    public static void logError(String str, Exception exc) {
        if ((parserDebug || debug) && stackLogger != null) {
            stackLogger.logError(str, exc);
        }
    }

    public static void printStackTrace(Exception exc) {
        if ((parserDebug || debug) && stackLogger != null) {
            stackLogger.logError("Stack Trace", exc);
        }
    }

    public static void println(String str) {
        if ((parserDebug || debug) && stackLogger != null) {
            stackLogger.logDebug(str + Separators.RETURN);
        }
    }

    public static void setStackLogger(StackLogger stackLogger2) {
        stackLogger = stackLogger2;
    }
}
