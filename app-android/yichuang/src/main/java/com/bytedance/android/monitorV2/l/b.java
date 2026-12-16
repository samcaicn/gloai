package com.bytedance.android.monitorV2.l;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;

/* compiled from: MonitorLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static boolean a = false;
    private static final boolean b = Log.isLoggable("HBMonitorSDK_V2", 3);
    private static final boolean c = Log.isLoggable("HBMonitorSDK_Logcat", 3);

    @Deprecated
    private static boolean d = false;

    public static void a(boolean z) {
        a = z;
    }

    public static boolean a() {
        return a || b;
    }

    public static void a(String str, String str2) {
        if (a()) {
            String a2 = a(str);
            while (str2.length() > 3000) {
                if (c || !a.a(a2, str2.substring(0, 3000))) {
                    Log.d("NA_" + a2, str2.substring(0, 3000));
                }
                str2 = str2.substring(3000);
            }
            if (c || !a.a(a2, str2)) {
                Log.d("NA_" + a2, str2);
            }
        }
    }

    public static void b(String str, String str2) {
        String a2 = a(str);
        while (str2.length() > 3000) {
            if (c || !a.b(a2, str2.substring(0, 3000))) {
                Log.i("NA_" + a2, str2.substring(0, 3000));
            }
            str2 = str2.substring(3000);
        }
        if (c || !a.b(a2, str2)) {
            Log.i("NA_" + a2, str2);
        }
    }

    public static void c(String str, String str2) {
        String a2 = a(str);
        while (str2.length() > 3000) {
            if (c || !a.c(a2, str2.substring(0, 3000))) {
                Log.w("NA_" + a2, str2.substring(0, 3000));
            }
            str2 = str2.substring(3000);
        }
        if (c || !a.c(a2, str2)) {
            Log.e("NA_" + a2, str2);
        }
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "HBMonitorSDK_V2";
        }
        if (str.startsWith("HBMonitorSDK_V2")) {
            return str;
        }
        return "HBMonitorSDK_V2_" + str;
    }

    public static String a(WebView webView) {
        return webView == null ? "null" : webView.getClass().toString();
    }
}
