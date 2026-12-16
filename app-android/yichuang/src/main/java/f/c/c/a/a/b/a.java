package f.c.c.a.a.b;

import android.content.Context;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {
    public static String a(Context context, String str, String str2) {
        String a;
        synchronized (a.class) {
            String str3 = null;
            if (context != null) {
                if (!f.c.c.a.a.a.b.d(str) && !f.c.c.a.a.a.b.d(str2)) {
                    try {
                        a = e.a(context, str, str2, BuildConfig.FLAVOR);
                    } catch (Throwable unused) {
                    }
                    if (f.c.c.a.a.a.b.d(a)) {
                        return null;
                    }
                    str3 = f.c.c.a.a.a.a.c.f(f.c.c.a.a.a.a.c.a(), a);
                    return str3;
                }
            }
            return null;
        }
    }

    public static void b(Context context, String str, String str2, String str3) {
        synchronized (a.class) {
            if (f.c.c.a.a.a.b.d(str) || f.c.c.a.a.a.b.d(str2) || context == null) {
                return;
            }
            try {
                String b = f.c.c.a.a.a.a.c.b(f.c.c.a.a.a.a.c.a(), str3);
                HashMap hashMap = new HashMap();
                hashMap.put(str2, b);
                e.b(context, str, hashMap);
            } catch (Throwable unused) {
            }
        }
    }
}
