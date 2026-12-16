package android.ss.com.vboost.e;

import android.util.Log;

/* compiled from: LogUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static volatile int f156a = 6;

    private static String a(String str) {
        return str;
    }

    private static boolean a(int i) {
        return i >= f156a;
    }

    public static void a(String str, String str2) {
        if (a(3)) {
            Log.d("vboost:" + str, a(str2));
        }
    }

    public static void b(String str, String str2) {
        if (a(4)) {
            Log.i("vboost:" + str, a(str2));
        }
    }

    public static void c(String str, String str2) {
        if (a(5)) {
            Log.w("vboost:" + str, a(str2));
        }
    }

    public static void d(String str, String str2) {
        if (a(6)) {
            Log.e("vboost:" + str, a(str2));
        }
    }
}
