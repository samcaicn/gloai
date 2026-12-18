package glide.h_.b.a.b.h;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: MonitorLogSender.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d {
    public static final ConcurrentHashMap<String, c> a = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, b> b = new ConcurrentHashMap<>();

    public static c a(String str) {
        return a.get(str);
    }

    public static void b(String str, b bVar) {
        b.put(str, bVar);
    }

    public static void c(String str, c cVar) {
        a.put(str, cVar);
    }

    public static boolean d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return b.get(str).a(str2);
    }

    public static b e(String str) {
        return b.get(str);
    }
}
