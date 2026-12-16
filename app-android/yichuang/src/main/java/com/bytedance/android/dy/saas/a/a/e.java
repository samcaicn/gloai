package com.bytedance.android.dy.saas.a.a;

import android.util.Log;

/* compiled from: TTLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f1953a = false;

    /* renamed from: b, reason: collision with root package name */
    private static int f1954b = 4;

    public static void a(int i) {
        f1954b = i;
    }

    public static void a() {
        f1953a = true;
        a(3);
    }

    public static void a(String str) {
        if (f1953a) {
            a("TTLiveLogger", str);
        }
    }

    public static void a(String str, String str2) {
        if (f1953a && str2 != null && f1954b <= 3) {
            Log.d(str, str2);
        }
    }

    public static void b(String str) {
        if (f1953a) {
            b("TTLiveLogger", str);
        }
    }

    public static void b(String str, String str2) {
        if (f1953a && str2 != null && f1954b <= 6) {
            Log.e(str, str2);
        }
    }
}
