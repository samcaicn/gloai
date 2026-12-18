package glide.w_.a.m;

import android.content.SharedPreferences;
import com.six.common.app.CommonApp;

/* compiled from: SharedPfUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public static SharedPreferences f81550a;

    public static boolean a(String str) {
        return b(str, false);
    }

    public static boolean b(String str, boolean z) {
        SharedPreferences g2 = g();
        return g2 != null ? g2.getBoolean(str, z) : z;
    }

    public static int c(String str) {
        return d(str, -1);
    }

    public static int d(String str, int i2) {
        SharedPreferences g2 = g();
        return g2 != null ? g2.getInt(str, i2) : i2;
    }

    public static long e(String str) {
        return f(str, -1L);
    }

    public static long f(String str, long j2) {
        SharedPreferences g2 = g();
        return g2 != null ? g2.getLong(str, j2) : j2;
    }

    public static SharedPreferences g() {
        if (f81550a == null) {
            f81550a = CommonApp.e().getSharedPreferences("shared_data", 0);
        }
        return f81550a;
    }

    public static String h(String str) {
        return i(str, null);
    }

    public static String i(String str, String str2) {
        SharedPreferences g2 = g();
        return g2 != null ? g2.getString(str, str2) : str2;
    }

    public static void j(String str, boolean z) {
        SharedPreferences g2 = g();
        if (g2 != null) {
            g2.edit().putBoolean(str, z).apply();
        }
    }

    public static void k(String str, int i2) {
        SharedPreferences g2 = g();
        if (g2 != null) {
            g2.edit().putInt(str, i2).apply();
        }
    }

    public static void l(String str, long j2) {
        SharedPreferences g2 = g();
        if (g2 != null) {
            g2.edit().putLong(str, j2).apply();
        }
    }

    public static void m(String str, String str2) {
        SharedPreferences g2 = g();
        if (g2 != null) {
            g2.edit().putString(str, str2).apply();
        }
    }

    public static void n(String str) {
        SharedPreferences g2 = g();
        if (g2 != null) {
            g2.edit().remove(str).apply();
        }
    }
}
