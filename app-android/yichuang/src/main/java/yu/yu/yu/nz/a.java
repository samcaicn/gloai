package yu.yu.yu.nz;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class a {
    public static boolean a = false;
    public static SharedPreferences b;

    public static void a(Context context, boolean z) {
        if (a) {
            return;
        }
        a = true;
        String str = "report_sp_data";
        if (z) {
            str = yu.yu.yu.ab.a.a(context) + "_SP";
        }
        b = context.getSharedPreferences(str, 0);
    }

    public static void b(String str, long j) {
        if (a) {
            b.edit().putLong(str, j).apply();
        }
    }

    public static void a(String str, String str2) {
        if (a) {
            b.edit().putString(str, str2).apply();
        }
    }

    public static String a(String str) {
        return a ? b.getString(str, "") : "";
    }

    public static void a(String str, int i) {
        if (a) {
            b.edit().putInt(str, i).apply();
        }
    }

    public static long a(String str, long j) {
        return a ? b.getLong(str, j) : j;
    }
}
