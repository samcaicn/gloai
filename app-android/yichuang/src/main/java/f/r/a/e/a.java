package f.r.a.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* compiled from: ConfigManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static a a;
    public static Context b;

    public a(Context context) {
        b = context.getApplicationContext();
    }

    public static a a(Context context) {
        if (a == null) {
            a = new a(context);
        }
        return a;
    }

    public final SharedPreferences b() {
        return PreferenceManager.getDefaultSharedPreferences(b);
    }

    public String c(String str) {
        return b().getString(str, "");
    }

    public boolean d(String str, String str2) {
        return b().edit().putString(str, str2).commit();
    }
}
