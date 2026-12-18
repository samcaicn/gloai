package glide.v_.a.h;

import android.util.Log;

/* compiled from: LogUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    public static boolean a;

    public static void a(String str, Object obj) {
        String obj2 = obj.toString();
        if (!a || obj2 == null) {
            return;
        }
        if (obj2.length() <= 3072) {
            Log.d(str, obj2);
            return;
        }
        while (obj2.length() > 3072) {
            String substring = obj2.substring(0, 3072);
            Log.d(str, substring);
            obj2 = obj2.replace(substring, "");
        }
        Log.d(str, obj2);
    }

    public static void b(String str, Object obj) {
        String obj2 = obj.toString();
        if (!a || obj2 == null) {
            return;
        }
        if (obj2.length() <= 3072) {
            Log.i(str, obj2);
            return;
        }
        while (obj2.length() > 3072) {
            String substring = obj2.substring(0, 3072);
            obj2 = obj2.replace(substring, "");
            Log.i(str, substring);
        }
        Log.i(str, obj2);
    }
}
