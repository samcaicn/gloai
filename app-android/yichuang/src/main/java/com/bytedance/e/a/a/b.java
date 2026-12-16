package com.bytedance.e.a.a;

import android.text.TextUtils;
import android.util.Log;

/* compiled from: WLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static a a;

    public static void a(String str, String str2) {
        String a2 = a(str);
        a aVar = a;
        if (aVar != null) {
            aVar.a(a2, str2);
        } else {
            Log.d(a2, str2);
        }
    }

    public static void b(String str, String str2) {
        String a2 = a(str);
        a aVar = a;
        if (aVar != null) {
            aVar.b(a2, str2);
        } else {
            Log.i(a2, str2);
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

    public static void a(String str, String str2, Throwable th) {
        String a2 = a(str);
        a aVar = a;
        if (aVar != null) {
            aVar.a(a2, str2, th);
        } else {
            Log.e(a2, str2, th);
        }
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "webx";
        }
        if (str.startsWith("webx_")) {
            return str;
        }
        return "webx_" + str;
    }
}
