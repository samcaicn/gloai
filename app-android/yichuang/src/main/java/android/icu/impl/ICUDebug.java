package android.icu.impl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class ICUDebug {
    private static boolean debug;
    private static boolean help;
    private static String params;

    static {
        try {
            params = System.getProperty("ICUDebug");
        } catch (SecurityException e) {
        }
        boolean z = true;
        debug = params != null;
        if (!debug || (!params.equals("") && params.indexOf("help") == -1)) {
            z = false;
        }
        help = z;
        if (debug) {
            System.out.println("\nICUDebug=" + params);
        }
    }

    public static boolean enabled() {
        return debug;
    }

    public static boolean enabled(String arg) {
        if (!debug) {
            return false;
        }
        boolean result = params.indexOf(arg) != -1;
        if (help) {
            System.out.println("\nICUDebug.enabled(" + arg + ") = " + result);
        }
        return result;
    }

    public static String value(String arg) {
        String result = "false";
        if (debug) {
            int index = params.indexOf(arg);
            if (index != -1) {
                int index2 = index + arg.length();
                if (params.length() > index2 && params.charAt(index2) == '=') {
                    int index3 = index2 + 1;
                    int limit = params.indexOf(",", index3);
                    result = params.substring(index3, limit == -1 ? params.length() : limit);
                } else {
                    result = "true";
                }
            }
            if (help) {
                System.out.println("\nICUDebug.value(" + arg + ") = " + result);
            }
        }
        return result;
    }
}
