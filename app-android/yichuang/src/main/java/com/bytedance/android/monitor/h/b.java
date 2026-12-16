package com.bytedance.android.monitor.h;

import android.text.TextUtils;
import android.util.Log;

/* compiled from: MonitorLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static a a = null;
    private static boolean b = false;

    public static void a(boolean z) {
        b = z;
    }

    public static boolean a() {
        return b;
    }

    public static void a(String str, String str2) {
        if (a()) {
            String a2 = a(str);
            a aVar = a;
            if (aVar != null) {
                aVar.a(a2, str2);
            } else {
                Log.d(a2, str2);
            }
        }
    }

    public static void b(String str, String str2) {
        if (a()) {
            String a2 = a(str);
            a aVar = a;
            if (aVar != null) {
                aVar.b(a2, str2);
            } else {
                Log.i(a2, str2);
            }
        }
    }

    public static void c(String str, String str2) {
        String a2 = a(str);
        a aVar = a;
        if (aVar != null) {
            aVar.c(a2, str2);
        } else {
            Log.e(a2, str2);
        }
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "hybrid_multi_monitor";
        }
        if (str.startsWith("hybrid_multi_monitor_")) {
            return str;
        }
        return "hybrid_multi_monitor_" + str;
    }
}
