package ab.yu.yu.ab;

import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class a {
    private static int a = 0;
    private static boolean b = true;

    private static boolean a() {
        return b;
    }

    public static void b(String str, String str2) {
        if (a > 4 || !a()) {
            return;
        }
        Log.e("SILOG_" + str, str2);
    }

    public static void c(String str, String str2) {
        if (a > 2 || !a()) {
            return;
        }
        Log.i("SILOG_" + str, str2);
    }

    public static void d(String str, String str2) {
        if (a > 3 || !a()) {
            return;
        }
        Log.w("SILOG_" + str, str2);
    }

    public static void a(boolean z) {
        b = z;
    }

    public static void a(String str, String str2) {
        if (a > 1 || !a()) {
            return;
        }
        Log.d("SILOG_" + str, str2);
    }

    public static void b(String str, String str2, Throwable th) {
        if (a > 4 || !a()) {
            return;
        }
        Log.e("SILOG_" + str, str2, th);
    }

    public static void a(String str, String str2, Throwable th) {
        if (a > 1 || !a()) {
            return;
        }
        Log.d("SILOG_" + str, str2, th);
    }

    public static void a(String str, String str2, Object... objArr) {
        if (a > 2 || !a()) {
            return;
        }
        if (objArr.length > 0) {
            str2 = String.format(str2, objArr);
        }
        Log.i("SILOG_" + str, str2);
    }
}
