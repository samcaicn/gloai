package glide.c_.c.a.a.b;

import android.content.Context;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class d {
    public static synchronized void a(Context context, String str, String str2, String str3) {
        synchronized (d.class) {
            if (!glide.c_.c.a.a.a.b.d(str)) {
                if (!glide.c_.c.a.a.a.b.d(str2) && context != null) {
                    try {
                        String b = glide.c_.c.a.a.a.a.c.b(glide.c_.c.a.a.a.a.c.a(), str3);
                        HashMap hashMap = new HashMap();
                        hashMap.put(str2, b);
                        e.b(context, str, hashMap);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }
}
