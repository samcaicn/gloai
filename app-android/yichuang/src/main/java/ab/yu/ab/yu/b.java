package ab.yu.ab.yu;

import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class b {
    private static boolean a = true;

    public static void a(boolean z) {
        a = z;
    }

    public static void b(String str) {
        a(3, str);
    }

    public static void c(String str) {
        a(4, str);
    }

    public static void d(String str) {
        a(5, str);
    }

    public static void e(String str) {
        a(6, str);
    }

    public static void a(String str) {
        a(2, str);
    }

    public static void b(String str, Object... objArr) {
        a(3, String.format(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        a(4, String.format(str, objArr));
    }

    public static void d(String str, Object... objArr) {
        a(5, String.format(str, objArr));
    }

    public static void e(String str, Object... objArr) {
        a(6, String.format(str, objArr));
    }

    public static void a(String str, Object... objArr) {
        a(2, String.format(str, objArr));
    }

    private static void a(int i, String str) {
        if (a) {
            Log.println(i, "saturn_ota", str);
        }
    }
}
