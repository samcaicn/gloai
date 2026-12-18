package glide.c_.b.j;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j {
    public static String a;

    public static String a(Context context) {
        String str;
        if (TextUtils.isEmpty(a)) {
            try {
                str = context.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                d.b(th);
                str = BuildConfig.FLAVOR;
            }
            a = (str + "0000000000000000000000000000").substring(0, 24);
        }
        return a;
    }

    public static void b(Context context, String str, String str2) {
        try {
            String a2 = glide.c_.b.d.e.a(a(context), str2);
            if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(a2)) {
                glide.c_.b.a.k.a.c("cp", "TriDesDecryptError", String.format("%s,%s", str, str2));
            }
            PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, a2).commit();
        } catch (Throwable th) {
            d.b(th);
        }
    }

    public static String c(Context context, String str, String str2) {
        try {
            String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
            r0 = TextUtils.isEmpty(string) ? null : glide.c_.b.d.e.c(a(context), string);
            if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(r0)) {
                glide.c_.b.a.k.a.c("cp", "TriDesEncryptError", String.format("%s,%s", str, string));
            }
        } catch (Exception e2) {
            d.b(e2);
        }
        return r0;
    }

    public static void d(Context context, String str) {
        try {
            PreferenceManager.getDefaultSharedPreferences(context).edit().remove(str).commit();
        } catch (Throwable th) {
            d.b(th);
        }
    }
}
